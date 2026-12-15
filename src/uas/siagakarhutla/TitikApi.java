package uas.siagakarhutla;

public class TitikApi {

    private String id;
    private double lintang;
    private double bujur;
    private String waktu;
    private int koordinatX;
    private int koordinatY;
    private int simpulLokasi;
    private double tingkatKepercayaan;
    private String status; // "DILAPORKAN", "TERVERIFIKASI", "DIPADAMKAN"

    // Konstruktor lengkap untuk pembacaan CSV
    public TitikApi(String id, double lintang, double bujur, String waktu,
                    double kepercayaan, int x, int y, int simpulLokasi, String status) {
        this.id = id;
        this.lintang = lintang;
        this.bujur = bujur;
        this.waktu = waktu;
        this.tingkatKepercayaan = kepercayaan;
        this.koordinatX = x;
        this.koordinatY = y;
        this.simpulLokasi = simpulLokasi;
        this.status = status;
    }

    // Konstruktor ringkas untuk input laporan manual warga
    public TitikApi(String id, int x, int y, double kepercayaan, int simpulLokasi) {
        this(id, -3.4500, 114.7500, "MANUAL", kepercayaan, x, y, simpulLokasi, "DILAPORKAN");
    }

    public String getId() { return id; }
    public int getKoordinatX() { return koordinatX; }
    public int getKoordinatY() { return koordinatY; }
    public int getSimpulLokasi() { return simpulLokasi; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String toCsvRow() {
        return id + "," + lintang + "," + bujur + "," + waktu + ","
                + tingkatKepercayaan + "," + koordinatX + "," + koordinatY + ","
                + simpulLokasi + "," + status;
    }

    @Override
    public String toString() {
        return String.format("ID: %-6s | Grid: (%2d,%2d) | Simpul: %d | Conf: %5.1f%% | Status: %s",
                id, koordinatX, koordinatY, simpulLokasi, tingkatKepercayaan, status);
    }
}