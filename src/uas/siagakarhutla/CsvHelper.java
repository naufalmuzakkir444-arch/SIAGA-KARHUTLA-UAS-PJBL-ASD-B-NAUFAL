package uas.siagakarhutla;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CsvHelper {

    public static int muatDariCsv(String filePath, LinkedListTitikApi list, BSTTitikApi bst, PetaLahan peta) {
        int jumlahDimuat = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String baris = br.readLine(); // Lewati header CSV
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }
                String[] kolom = baris.split(",");
                if (kolom.length >= 9) {
                    String id = kolom[0].trim();
                    // Cegah duplikasi jika menu muat ditekan lebih dari sekali
                    if (list.cari(id) != null) {
                        continue;
                    }
                    double lintang = Double.parseDouble(kolom[1].trim());
                    double bujur = Double.parseDouble(kolom[2].trim());
                    String waktu = kolom[3].trim();
                    double kepercayaan = Double.parseDouble(kolom[4].trim());
                    int gridX = Integer.parseInt(kolom[5].trim());
                    int gridY = Integer.parseInt(kolom[6].trim());
                    int simpulLokasi = Integer.parseInt(kolom[7].trim());
                    String status = kolom[8].trim();

                    TitikApi titik = new TitikApi(id, lintang, bujur, waktu, kepercayaan,
                            gridX, gridY, simpulLokasi, status);

                    list.insertBelakang(titik);
                    bst.insert(titik);
                    peta.setTitikApi(gridX, gridY);
                    jumlahDimuat++;
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file CSV (" + filePath + "): " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Format angka pada CSV tidak valid: " + e.getMessage());
        }
        return jumlahDimuat;
    }

    public static boolean simpanKeCsv(String filePath, LinkedListTitikApi list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("id,lintang,bujur,waktu,kepercayaan,gridX,gridY,simpulLokasi,status");
            bw.newLine();

            NodeTitikApi current = list.getHead();
            while (current != null) {
                bw.write(current.data.toCsvRow());
                bw.newLine();
                current = current.next;
            }
            return true;
        } catch (IOException e) {
            System.out.println("Gagal menyimpan ke CSV: " + e.getMessage());
            return false;
        }
    }
}