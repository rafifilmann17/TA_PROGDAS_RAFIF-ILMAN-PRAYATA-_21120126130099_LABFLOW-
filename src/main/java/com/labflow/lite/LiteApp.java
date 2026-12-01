package com.labflow.lite;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

/**
 * LabFlow Lite: tampilan (MODUL 8: GUI dengan JavaFX).
 * LiteApp mewarisi Application (MODUL 6) dan hanya mengatur tampilan dan tombol.
 * Semua data dan aturan ada di class Pengelola.
 */
public class LiteApp extends Application {

    private final Pengelola pengelola = new Pengelola();

    // Komponen yang dipakai di lebih dari satu method
    private final ListView<Kegiatan> listKegiatan = new ListView<>();
    private final ListView<String> listAntrean = new ListView<>();
    private final Label labelRingkas = new Label();
    private final Label labelInfo = new Label("Pilih kegiatan untuk melihat tenggatnya.");
    private final Label labelPanggil = new Label("Belum ada yang dipanggil.");
    private final ProgressBar progres = new ProgressBar(0);
    private final Button tombolUrungkan = new Button();
    private final ComboBox<String> pilihJenis = new ComboBox<>();
    private final TextField inputNama = new TextField();
    private final TextField inputMataKuliah = new TextField();
    private final DatePicker inputTenggat = new DatePicker();
    private final TextField inputAntrean = new TextField();

    @Override
    public void start(Stage stage) {
        // Data contoh. Praktikum dan Tugas dimasukkan ke satu daftar yang sama (polimorfisme).
        pengelola.tambah(new Praktikum("Praktikum Java", "Pemrograman Dasar", LocalDate.now().plusDays(3)));
        pengelola.tambah(new Tugas("Tugas Pendahuluan Modul 1", LocalDate.now().plusDays(1)));

        // ----- bagian atas: judul, ringkasan, progres -----
        Label judul = new Label("LabFlow Lite - Pencatat Praktikum");
        judul.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        progres.setMaxWidth(Double.MAX_VALUE);
        VBox atas = new VBox(6, judul, labelRingkas, progres);

        // ----- bagian kiri: kegiatan -----
        pilihJenis.getItems().addAll("Praktikum", "Tugas");
        pilihJenis.setValue("Praktikum");
        pilihJenis.setOnAction(e -> inputMataKuliah.setDisable(pilihJenis.getValue().equals("Tugas")));
        inputNama.setPromptText("Nama kegiatan");
        inputNama.setPrefWidth(260);
        inputMataKuliah.setPromptText("Mata kuliah (khusus praktikum)");
        inputTenggat.setPromptText("Tenggat");

        Button tombolTambah = new Button("Tambah");
        tombolTambah.setOnAction(e -> tambahKegiatan());
        Button tombolSelesai = new Button("Tandai Selesai");
        tombolSelesai.setOnAction(e -> tandaiSelesai());
        Button tombolHapus = new Button("Hapus");
        tombolHapus.setOnAction(e -> hapusTerpilih());
        tombolUrungkan.setOnAction(e -> urungkanHapus());

        // saat satu kegiatan dipilih, tampilkan sisa waktunya
        listKegiatan.getSelectionModel().selectedItemProperty().addListener((o, lama, baru) -> {
            if (baru != null) {
                labelInfo.setText("Tenggat: " + pengelola.labelTenggat(baru));
            }
        });
        VBox.setVgrow(listKegiatan, Priority.ALWAYS);

        VBox kiri = new VBox(10,
                bagian("Daftar Kegiatan"),
                new HBox(8, pilihJenis, inputNama),
                new HBox(8, inputMataKuliah, inputTenggat, tombolTambah),
                listKegiatan,
                labelInfo,
                new HBox(8, tombolSelesai, tombolHapus, tombolUrungkan));

        // ----- bagian kanan: antrean asistensi (Queue) -----
        inputAntrean.setPromptText("Nama mahasiswa");
        Button tombolMasuk = new Button("Masuk Antrean");
        tombolMasuk.setOnAction(e -> masukAntrean());
        Button tombolPanggil = new Button("Panggil Berikutnya");
        tombolPanggil.setOnAction(e -> panggilBerikutnya());
        VBox.setVgrow(listAntrean, Priority.ALWAYS);

        VBox kanan = new VBox(10,
                bagian("Antrean Asistensi"),
                new HBox(8, inputAntrean, tombolMasuk),
                listAntrean,
                tombolPanggil,
                labelPanggil);
        kanan.setPrefWidth(300);

        // ----- susun semuanya -----
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(16));
        root.setTop(atas);
        root.setCenter(kiri);
        root.setRight(kanan);
        BorderPane.setMargin(atas, new Insets(0, 0, 12, 0));
        BorderPane.setMargin(kanan, new Insets(0, 0, 0, 16));

        segarkan();
        stage.setTitle("LabFlow Lite");
        stage.setScene(new Scene(root, 1000, 620));
        stage.show();
    }

    // ---------- aksi tombol ----------

    private void tambahKegiatan() {
        String nama = inputNama.getText().trim();
        LocalDate tenggat = inputTenggat.getValue();

        // MODUL 2: pengkondisian untuk validasi input
        if (nama.isEmpty() || tenggat == null) {
            pesan("Nama kegiatan dan tenggat wajib diisi.");
            return;
        }
        if (pilihJenis.getValue().equals("Praktikum")) {
            String mataKuliah = inputMataKuliah.getText().trim();
            if (mataKuliah.isEmpty()) {
                pesan("Mata kuliah wajib diisi untuk praktikum.");
                return;
            }
            pengelola.tambah(new Praktikum(nama, mataKuliah, tenggat));
        } else {
            pengelola.tambah(new Tugas(nama, tenggat));
        }
        inputNama.clear();
        inputMataKuliah.clear();
        inputTenggat.setValue(null);
        segarkan();
    }

    private void tandaiSelesai() {
        Kegiatan k = listKegiatan.getSelectionModel().getSelectedItem();
        if (k == null) {
            pesan("Pilih kegiatan di daftar dulu.");
            return;
        }
        k.setSelesai(true);
        segarkan();
    }

    private void hapusTerpilih() {
        Kegiatan k = listKegiatan.getSelectionModel().getSelectedItem();
        if (k == null) {
            pesan("Pilih kegiatan di daftar dulu.");
            return;
        }
        pengelola.hapus(k);                 // masuk ke Stack, bisa diurungkan
        segarkan();
    }

    private void urungkanHapus() {
        Kegiatan kembali = pengelola.urungkanHapus();
        if (kembali == null) {
            pesan("Tidak ada kegiatan yang bisa dikembalikan.");
        } else {
            segarkan();
        }
    }

    private void masukAntrean() {
        String nama = inputAntrean.getText().trim();
        if (nama.isEmpty()) {
            pesan("Isi nama mahasiswa dulu.");
            return;
        }
        pengelola.masukAntrean(nama);
        inputAntrean.clear();
        segarkan();
    }

    private void panggilBerikutnya() {
        String nama = pengelola.panggilBerikutnya();
        if (nama == null) {
            labelPanggil.setText("Antrean kosong.");
        } else {
            labelPanggil.setText("Sekarang dipanggil: " + nama);
        }
        segarkan();
    }

    // ---------- menampilkan data ----------

    /** Menggambar ulang semua tampilan dari data di Pengelola. */
    private void segarkan() {
        listKegiatan.getItems().setAll(pengelola.getDaftar());
        listAntrean.getItems().setAll(pengelola.getAntrean());

        int selesai = pengelola.hitungSelesai();
        int total = pengelola.getDaftar().size();
        labelRingkas.setText(selesai + " dari " + total + " kegiatan selesai (" + pengelola.persenSelesai() + "%)");
        progres.setProgress(total == 0 ? 0 : (double) selesai / total);
        tombolUrungkan.setText("Urungkan Hapus (" + pengelola.jumlahSampah() + ")");
    }

    private Label bagian(String teks) {
        Label l = new Label(teks);
        l.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
        return l;
    }

    private void pesan(String teks) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, teks);
        a.setHeaderText(null);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
