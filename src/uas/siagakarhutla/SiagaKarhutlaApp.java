package uas.siagakarhutla;

import java.util.Scanner;

public class SiagaKarhutlaApp {

    private static final String CSV_FILE = "hotspot.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Inisialisasi 7 Struktur Data (P09 - P15)
        LinkedListTitikApi listTitikApi = new LinkedListTitikApi(); // P10
        QueueVerifikasi queueVerifikasi = new QueueVerifikasi();    // P13
        CircularListRegu rotasiRegu = new CircularListRegu();       // P11
        StackUndo stackUndo = new StackUndo();                      // P12
        BSTTitikApi bstTitikApi = new BSTTitikApi();                // P14
        GrafLokasi graf = new GrafLokasi(8);                        // P15 (8 simpul)
        PetaLahan peta = new PetaLahan(20, 20);                     // P09 (Grid 20x20)

        // Nama 8 Simpul Lokasi & Sumber Air
        String[] namaSimpul = {
            "0: Posko Utama BPBD",
            "1: Sektor Gambut Utara",
            "2: Sektor Gambut Timur",
            "3: Sektor Semak Belukar",
            "4: Sektor Perkebunan Selatan",
            "5: Sektor Hutan Lindung",
            "6: Embung Air Desa",
            "7: Kanal Irigasi Utama"
        };
        int[] daftarSumberAir = {6, 7};

        // Inisialisasi 12 Sisi Jalan/Kanal Berbobot (menit tempuh)
        graf.tambahJalan(0, 1, 10); // 1
        graf.tambahJalan(0, 2, 14); // 2
        graf.tambahJalan(0, 3, 18); // 3
        graf.tambahJalan(1, 2, 8);  // 4
        graf.tambahJalan(1, 6, 7);  // 5 (akses ke Embung)
        graf.tambahJalan(2, 4, 12); // 6
        graf.tambahJalan(2, 6, 9);  // 7 (akses ke Embung)
        graf.tambahJalan(3, 4, 11); // 8
        graf.tambahJalan(3, 5, 15); // 9
        graf.tambahJalan(4, 7, 6);  // 10 (akses ke Kanal)
        graf.tambahJalan(5, 7, 10); // 11 (akses ke Kanal)
        graf.tambahJalan(6, 7, 13); // 12 (penghubung antar sumber air)

        // Inisialisasi Regu Pemadam (Circular Linked List)
        rotasiRegu.insert(new Regu("R01", "Regu Alpha (Manggala Agni)"));
        rotasiRegu.insert(new Regu("R02", "Regu Bravo (BPBD)"));
        rotasiRegu.insert(new Regu("R03", "Regu Charlie (MPA Desa)"));

        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n================ SISTEM SIAGA KARHUTLA ================");
            System.out.println("1. Muat 20 Titik Api dari CSV & Tampilkan (Linked List)");
            System.out.println("2. Tambah Laporan Manual / Hapus Titik Palsu (Linked List)");
            System.out.println("3. Masukkan Titik Api ke Antrean Verifikasi (Queue)");
            System.out.println("4. Verifikasi & Tugaskan Regu Bergiliran (Queue + Circular List)");
            System.out.println("5. Cari Rute Regu & Sumber Air Terdekat (Graf + BFS + Dijkstra)");
            System.out.println("6. Hitung Estimasi Luas Terbakar (Rekursi Flood Fill)");
            System.out.println("7. Cari & Laporan Terurut Titik Api (BST)");
            System.out.println("8. Tandai Dipadamkan / Batalkan Perubahan Status (Stack Undo)");
            System.out.println("9. Simpan Perubahan Data ke CSV (Pengayaan)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan;
            try {
                pilihan = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka menu.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    int count = CsvHelper.muatDariCsv(CSV_FILE, listTitikApi, bstTitikApi, peta);
                    System.out.println(count + " data baru berhasil dimuat dari " + CSV_FILE + ".");
                    System.out.println("\nDaftar Seluruh Titik Api:");
                    listTitikApi.tampilkanSemua();
                    break;

                case 2:
                    System.out.println("1. Tambah Laporan Manual (Insert Depan)");
                    System.out.println("2. Hapus Titik Api Palsu");
                    System.out.print("Pilih aksi: ");
                    String sub = scanner.nextLine().trim();
                    if (sub.equals("1")) {
                        System.out.print("ID Baru (misal TA-021): ");
                        String idBaru = scanner.nextLine().trim();
                        System.out.print("Koordinat Grid X (0-19): ");
                        int gx = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Koordinat Grid Y (0-19): ");
                        int gy = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Simpul Lokasi (1-5): ");
                        int simpul = Integer.parseInt(scanner.nextLine().trim());

                        TitikApi baru = new TitikApi(idBaru, gx, gy, 88.0, simpul);
                        listTitikApi.insertDepan(baru);
                        bstTitikApi.insert(baru);
                        peta.setTitikApi(gx, gy);
                        System.out.println("Laporan manual berhasil ditambahkan di urutan teratas.");
                    } else if (sub.equals("2")) {
                        System.out.print("Masukkan ID Titik Api yang akan dihapus: ");
                        String idHapus = scanner.nextLine().trim();
                        listTitikApi.hapus(idHapus);
                        System.out.println("Proses hapus selesai untuk ID: " + idHapus);
                    }
                    break;

                case 3:
                    System.out.print("Masukkan ID Titik Api untuk antrean verifikasi (misal TA-001): ");
                    String idAntre = scanner.nextLine().trim();
                    TitikApi apiAntre = listTitikApi.cari(idAntre);
                    if (apiAntre != null) {
                        queueVerifikasi.enqueue(apiAntre);
                        System.out.println("Berhasil masuk antrean. Isi antrean saat ini:");
                        queueVerifikasi.print();
                    } else {
                        System.out.println("ID Titik Api tidak ditemukan!");
                    }
                    break;

                case 4:
                    TitikApi diproses = queueVerifikasi.dequeue();
                    if (diproses != null) {
                        Regu reguTugas = rotasiRegu.getGiliranBerikutnya();
                        stackUndo.push(diproses, diproses.getStatus());
                        diproses.setStatus("TERVERIFIKASI");
                        System.out.println("Titik Api " + diproses.getId() + " TERVERIFIKASI.");
                        System.out.println("Regu ditugaskan: " + reguTugas.toString());
                    } else {
                        System.out.println("Antrean verifikasi kosong.");
                    }
                    break;

                case 5:
                    System.out.println("Daftar Lokasi Simpul:");
                    for (String s : namaSimpul) {
                        System.out.println("  " + s);
                    }
                    graf.bfs(0);
                    System.out.print("Masukkan ID Titik Api tujuan (misal TA-001) atau nomor simpul (1-5): ");
                    String inputTujuan = scanner.nextLine().trim();
                    TitikApi cekApi = listTitikApi.cari(inputTujuan);
                    int simpulTarget = (cekApi != null) ? cekApi.getSimpulLokasi() : Integer.parseInt(inputTujuan);
                    if (simpulTarget >= 0 && simpulTarget < 8) {
                        graf.cariRuteDanSumberAir(0, simpulTarget, daftarSumberAir, namaSimpul);
                    } else {
                        System.out.println("Simpul lokasi tidak valid.");
                    }
                    break;

                case 6:
                    System.out.print("Masukkan ID Titik Api untuk hitung luas klaster (misal TA-004): ");
                    String idLuas = scanner.nextLine().trim();
                    TitikApi targetLuas = listTitikApi.cari(idLuas);
                    if (targetLuas != null) {
                        double luas = peta.hitungLuasTerbakar(targetLuas.getKoordinatX(), targetLuas.getKoordinatY());
                        System.out.println("Estimasi luas klaster terbakar di sekitar " + idLuas + ": " + luas + " hektare.");
                        System.out.println("Total seluruh sel terbakar di peta (Rekursi ke-2): " + peta.hitungTotalSelTerbakar() + " sel.");
                    } else {
                        System.out.println("ID Titik Api tidak ditemukan.");
                    }
                    break;

                case 7:
                    System.out.print("Cari cepat ID Titik Api di BST: ");
                    String searchId = scanner.nextLine().trim();
                    TitikApi hasil = bstTitikApi.search(searchId);
                    System.out.println(hasil != null ? "Ditemukan -> " + hasil : "Data tidak ditemukan.");

                    TitikApi minApi = bstTitikApi.min();
                    TitikApi maxApi = bstTitikApi.max();
                    if (minApi != null && maxApi != null) {
                        System.out.println("ID Terkecil (Min): " + minApi.getId() + " | ID Terbesar (Max): " + maxApi.getId());
                    }
                    System.out.println("\nLaporan Terurut (Inorder Traversal):");
                    bstTitikApi.inorder();
                    break;

                case 8:
                    System.out.println("1. Ubah Status Titik Api menjadi DIPADAMKAN");
                    System.out.println("2. Undo Perubahan Status Terakhir (Stack Pop)");
                    System.out.print("Pilih aksi: ");
                    String aksiUndo = scanner.nextLine().trim();
                    if (aksiUndo.equals("1")) {
                        System.out.print("Masukkan ID Titik Api yang telah padam: ");
                        String idPadam = scanner.nextLine().trim();
                        TitikApi apiPadam = listTitikApi.cari(idPadam);
                        if (apiPadam != null) {
                            stackUndo.push(apiPadam, apiPadam.getStatus());
                            apiPadam.setStatus("DIPADAMKAN");
                            System.out.println("Status " + idPadam + " diubah menjadi DIPADAMKAN (tersimpan di Stack Undo).");
                        } else {
                            System.out.println("ID tidak ditemukan.");
                        }
                    } else if (aksiUndo.equals("2")) {
                        RiwayatAksi undo = stackUndo.pop();
                        if (undo != null) {
                            undo.titikApi.setStatus(undo.statusSebelumnya);
                            System.out.println("UNDO BERHASIL! Status " + undo.titikApi.getId()
                                    + " dikembalikan ke: " + undo.statusSebelumnya);
                        } else {
                            System.out.println("Stack Undo kosong, tidak ada aksi untuk dibatalkan.");
                        }
                    }
                    break;

                case 9:
                    if (CsvHelper.simpanKeCsv(CSV_FILE, listTitikApi)) {
                        System.out.println("Seluruh data terbaru berhasil disimpan kembali ke " + CSV_FILE);
                    }
                    break;

                case 0:
                    isRunning = false;
                    System.out.println("Sistem SiagaKarhutla ditutup.");
                    break;

                default:
                    System.out.println("Pilihan menu tidak tersedia.");
            }
        }
        scanner.close();
    }
}