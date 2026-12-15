package uas.siagakarhutla;

import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class SiagaKarhutlaGUI extends JFrame {

    private static final String CSV_FILE = "hotspot.csv";

    private LinkedListTitikApi listTitikApi;
    private QueueVerifikasi queueVerifikasi;
    private CircularListRegu rotasiRegu;
    private StackUndo stackUndo;
    private BSTTitikApi bstTitikApi;
    private GrafLokasi graf;
    private PetaLahan peta;

    private String[] namaSimpul;
    private int[] daftarSumberAir;

    private JTextArea outputArea;

    public SiagaKarhutlaGUI() {
        // Inisialisasi 7 Struktur Data (P09 - P15)
        listTitikApi = new LinkedListTitikApi();
        queueVerifikasi = new QueueVerifikasi();
        rotasiRegu = new CircularListRegu();
        stackUndo = new StackUndo();
        bstTitikApi = new BSTTitikApi();
        graf = new GrafLokasi(8);
        peta = new PetaLahan(20, 20);

        // Nama 8 Simpul Lokasi & Sumber Air
        namaSimpul = new String[]{
            "0: Posko Utama BPBD",
            "1: Sektor Gambut Utara",
            "2: Sektor Gambut Timur",
            "3: Sektor Semak Belukar",
            "4: Sektor Perkebunan Selatan",
            "5: Sektor Hutan Lindung",
            "6: Embung Air Desa",
            "7: Kanal Irigasi Utama"
        };
        daftarSumberAir = new int[]{6, 7};

        // Inisialisasi 12 Sisi Jalan/Kanal Berbobot
        graf.tambahJalan(0, 1, 10);
        graf.tambahJalan(0, 2, 14);
        graf.tambahJalan(0, 3, 18);
        graf.tambahJalan(1, 2, 8);
        graf.tambahJalan(1, 6, 7);
        graf.tambahJalan(2, 4, 12);
        graf.tambahJalan(2, 6, 9);
        graf.tambahJalan(3, 4, 11);
        graf.tambahJalan(3, 5, 15);
        graf.tambahJalan(4, 7, 6);
        graf.tambahJalan(5, 7, 10);
        graf.tambahJalan(6, 7, 13);

        // Inisialisasi Regu Pemadam (Circular Linked List)
        rotasiRegu.insert(new Regu("R01", "Regu Alpha (Manggala Agni)"));
        rotasiRegu.insert(new Regu("R02", "Regu Bravo (BPBD)"));
        rotasiRegu.insert(new Regu("R03", "Regu Charlie (MPA Desa)"));

        // Setup Antarmuka Swing
        setTitle("SiagaKarhutla - Sistem Manajemen Penanganan Kebakaran Hutan & Lahan");
        setSize(820, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Panel Tombol (5 baris x 2 kolom = 10 tombol)
        JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 6, 6));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JButton btnMuat = new JButton("1. Muat 20 Titik Api (CSV -> Linked List)");
        JButton btnTambahHapus = new JButton("2. Tambah Manual / Hapus Titik Palsu");
        JButton btnAntre = new JButton("3. Masukkan ke Antrean Verifikasi (Queue)");
        JButton btnTugas = new JButton("4. Verifikasi & Tugaskan Regu (Circular)");
        JButton btnRute = new JButton("5. Cari Rute & Sumber Air (Graf Dijkstra)");
        JButton btnLuas = new JButton("6. Hitung Luas Terbakar (Rekursi Flood Fill)");
        JButton btnCariBst = new JButton("7. Cari & Laporan Terurut (BST Inorder)");
        JButton btnPadam = new JButton("8. Tandai Dipadamkan (Simpan ke Stack)");
        JButton btnUndo = new JButton("9. Batalkan Status Terakhir (Stack Undo)");
        JButton btnSimpanCsv = new JButton("10. Simpan Perubahan ke CSV (Pengayaan)");

        buttonPanel.add(btnMuat);
        buttonPanel.add(btnTambahHapus);
        buttonPanel.add(btnAntre);
        buttonPanel.add(btnTugas);
        buttonPanel.add(btnRute);
        buttonPanel.add(btnLuas);
        buttonPanel.add(btnCariBst);
        buttonPanel.add(btnPadam);
        buttonPanel.add(btnUndo);
        buttonPanel.add(btnSimpanCsv);

        add(buttonPanel, BorderLayout.NORTH);

        // Area Output Log
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Log Aktivitas & Hasil Operasi Struktur Data"));
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENT LISTENERS ---

        // 1. Muat CSV ke Linked List, BST, dan Grid
        btnMuat.addActionListener(e -> {
            int count = CsvHelper.muatDariCsv(CSV_FILE, listTitikApi, bstTitikApi, peta);
            printOutput("=== MUAT DATA CSV ===");
            printOutput(count + " data baru berhasil dimuat dari " + CSV_FILE + ".");
            String daftar = tangkapOutputKonsol(() -> listTitikApi.tampilkanSemua());
            printOutput(daftar);
        });

        // 2. Tambah Laporan Manual (Insert Depan) atau Hapus Titik Palsu
        btnTambahHapus.addActionListener(e -> {
            String[] opsi = {"Tambah Laporan Manual (Insert Depan)", "Hapus Titik Palsu"};
            int pilih = JOptionPane.showOptionDialog(this, "Pilih aksi pada Linked List:",
                    "Kelola Titik Api", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, opsi, opsi[0]);

            if (pilih == 0) {
                String idBaru = JOptionPane.showInputDialog(this, "Masukkan ID Baru (misal TA-021):");
                if (idBaru == null || idBaru.trim().isEmpty()) return;
                try {
                    int gx = Integer.parseInt(JOptionPane.showInputDialog(this, "Koordinat Grid X (0-19):"));
                    int gy = Integer.parseInt(JOptionPane.showInputDialog(this, "Koordinat Grid Y (0-19):"));
                    int simpul = Integer.parseInt(JOptionPane.showInputDialog(this, "Simpul Lokasi (1-5):"));

                    TitikApi baru = new TitikApi(idBaru.trim(), gx, gy, 88.0, simpul);
                    listTitikApi.insertDepan(baru);
                    bstTitikApi.insert(baru);
                    peta.setTitikApi(gx, gy);
                    printOutput("[LinkedList - Insert Depan] Laporan manual " + idBaru.trim() + " ditambahkan di urutan teratas.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Koordinat dan simpul harus berupa angka!");
                }
            } else if (pilih == 1) {
                String idHapus = JOptionPane.showInputDialog(this, "Masukkan ID Titik Api yang akan dihapus:");
                if (idHapus != null && !idHapus.trim().isEmpty()) {
                    listTitikApi.hapus(idHapus.trim());
                    printOutput("[LinkedList - Hapus] Proses penghapusan dijalankan untuk ID: " + idHapus.trim());
                }
            }
        });

        // 3. Enqueue ke Antrean Verifikasi
        btnAntre.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Masukkan ID Titik Api untuk antrean verifikasi (misal TA-001):");
            if (id != null && !id.trim().isEmpty()) {
                TitikApi cariApi = listTitikApi.cari(id.trim());
                if (cariApi != null) {
                    queueVerifikasi.enqueue(cariApi);
                    printOutput("[Queue - Enqueue] Titik api " + id.trim() + " masuk antrean verifikasi.");
                    String isiQueue = tangkapOutputKonsol(() -> queueVerifikasi.print());
                    printOutput("Isi Antrean Saat Ini:\n" + isiQueue);
                } else {
                    JOptionPane.showMessageDialog(this, "Titik api " + id.trim() + " tidak ditemukan!");
                }
            }
        });

        // 4. Dequeue Verifikasi & Rotasi Circular List Regu
        btnTugas.addActionListener(e -> {
            TitikApi diproses = queueVerifikasi.dequeue();
            if (diproses != null) {
                Regu reguTugas = rotasiRegu.getGiliranBerikutnya();
                stackUndo.push(diproses, diproses.getStatus());
                diproses.setStatus("TERVERIFIKASI");
                printOutput("[Queue Dequeue + Circular List] " + diproses.getId()
                        + " TERVERIFIKASI -> Ditugaskan kepada: " + reguTugas.toString());
            } else {
                printOutput("[Queue] Antrean verifikasi kosong.");
            }
        });

        // 5. Cari Rute Regu & Sumber Air Terdekat (Graf BFS + Dijkstra)
        btnRute.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this,
                    "Masukkan ID Titik Api (misal TA-004) atau nomor simpul (1-5):");
            if (input == null || input.trim().isEmpty()) return;

            TitikApi cekApi = listTitikApi.cari(input.trim());
            int simpulTarget;
            try {
                simpulTarget = (cekApi != null) ? cekApi.getSimpulLokasi() : Integer.parseInt(input.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID Titik Api tidak ditemukan atau nomor simpul tidak valid!");
                return;
            }

            if (simpulTarget >= 0 && simpulTarget < 8) {
                String hasilGraf = tangkapOutputKonsol(() -> {
                    graf.bfs(0);
                    graf.cariRuteDanSumberAir(0, simpulTarget, daftarSumberAir, namaSimpul);
                });
                printOutput(hasilGraf);
            } else {
                JOptionPane.showMessageDialog(this, "Simpul lokasi harus di antara 0 sampai 7.");
            }
        });

        // 6. Hitung Luas Area Terbakar (Rekursi Flood Fill)
        btnLuas.addActionListener(e -> {
            String idLuas = JOptionPane.showInputDialog(this,
                    "Masukkan ID Titik Api untuk hitung luas klaster (misal TA-004):");
            if (idLuas != null && !idLuas.trim().isEmpty()) {
                TitikApi targetLuas = listTitikApi.cari(idLuas.trim());
                if (targetLuas != null) {
                    double luas = peta.hitungLuasTerbakar(targetLuas.getKoordinatX(), targetLuas.getKoordinatY());
                    int totalSel = peta.hitungTotalSelTerbakar();
                    printOutput("[Rekursi Flood Fill] Estimasi luas klaster di sekitar " + idLuas.trim()
                            + ": " + luas + " hektare (Total sel terbakar di peta: " + totalSel + " sel).");
                } else {
                    JOptionPane.showMessageDialog(this, "ID Titik Api tidak ditemukan!");
                }
            }
        });

        // 7. Pencarian Cepat & Laporan Terurut BST
        btnCariBst.addActionListener(e -> {
            String searchId = JOptionPane.showInputDialog(this, "Masukkan ID Titik Api yang dicari di BST:");
            if (searchId != null && !searchId.trim().isEmpty()) {
                TitikApi hasil = bstTitikApi.search(searchId.trim());
                printOutput("=== PENCARIAN & LAPORAN BST ===");
                printOutput(hasil != null ? "Hasil Search: " + hasil.toString() : "Data tidak ditemukan di BST.");

                TitikApi minApi = bstTitikApi.min();
                TitikApi maxApi = bstTitikApi.max();
                if (minApi != null && maxApi != null) {
                    printOutput("ID Terkecil (Min): " + minApi.getId() + " | ID Terbesar (Max): " + maxApi.getId());
                }

                String laporanInorder = tangkapOutputKonsol(() -> bstTitikApi.inorder());
                printOutput("Laporan Terurut (Inorder):\n" + laporanInorder);
            }
        });

        // 8. Tandai Dipadamkan (Push ke Stack Undo)
        btnPadam.addActionListener(e -> {
            String idPadam = JOptionPane.showInputDialog(this, "Masukkan ID Titik Api yang telah dipadamkan:");
            if (idPadam != null && !idPadam.trim().isEmpty()) {
                TitikApi apiPadam = listTitikApi.cari(idPadam.trim());
                if (apiPadam != null) {
                    stackUndo.push(apiPadam, apiPadam.getStatus());
                    apiPadam.setStatus("DIPADAMKAN");
                    printOutput("[Status Diperbarui] " + idPadam.trim()
                            + " diubah menjadi DIPADAMKAN (riwayat status lama disimpan ke Stack Undo).");
                } else {
                    JOptionPane.showMessageDialog(this, "ID Titik Api tidak ditemukan!");
                }
            }
        });

        // 9. Undo Perubahan Status Terakhir (Stack Pop)
        btnUndo.addActionListener(e -> {
            RiwayatAksi undo = stackUndo.pop();
            if (undo != null) {
                undo.titikApi.setStatus(undo.statusSebelumnya);
                printOutput("[Stack - Pop Undo] BERHASIL! Status " + undo.titikApi.getId()
                        + " dikembalikan ke: " + undo.statusSebelumnya);
            } else {
                printOutput("[Stack - Pop Undo] Stack kosong, tidak ada perubahan status untuk dibatalkan.");
            }
        });

        // 10. Simpan Data ke CSV
        btnSimpanCsv.addActionListener(e -> {
            if (CsvHelper.simpanKeCsv(CSV_FILE, listTitikApi)) {
                printOutput("[Pengayaan CSV] Seluruh perubahan data berhasil disimpan ke " + CSV_FILE);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan file CSV!");
            }
        });
    }

    private void printOutput(String text) {
        outputArea.append(text + "\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    // Helper untuk menangkap output System.out dari kelas struktur data agar tampil di JTextArea
    private String tangkapOutputKonsol(Runnable aksi) {
        PrintStream outLama = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream psBaru = new PrintStream(baos);
        System.setOut(psBaru);
        try {
            aksi.run();
        } finally {
            System.out.flush();
            System.setOut(outLama);
        }
        return baos.toString().trim();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SiagaKarhutlaGUI().setVisible(true);
        });
    }
}