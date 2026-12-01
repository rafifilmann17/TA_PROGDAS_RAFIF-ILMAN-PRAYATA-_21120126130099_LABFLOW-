// Kelompok 35 - Shift 5 | Modul 8 GUI Programming (Java - JavaFX)

package org.example;



import javafx.application.Application;

import javafx.geometry.Insets;

import javafx.geometry.Pos;

import javafx.scene.Scene;

import javafx.scene.control.*;

import javafx.scene.layout.*;

import javafx.scene.paint.Color;

import javafx.scene.text.Font;

import javafx.stage.Stage;



public class Main extends Application {



    @Override

    public void start(Stage stage) {

        Label judul = new Label("FORM DATA MAHASISWA");

        judul.setFont(Font.font("Arial", 24));

        judul.setTextFill(Color.WHITE);



        Label labelNama = new Label("Nama Lengkap");

        TextField inputNama = new TextField();

        inputNama.setPromptText("Masukkan nama");



        Label labelNim = new Label("NIM");

        TextField inputNim = new TextField();

        inputNim.setPromptText("Masukkan NIM");



        Label labelProdi = new Label("Program Studi");

        TextField inputProdi = new TextField();

        inputProdi.setPromptText("Masukkan program studi");



        Button tombol = new Button("Tampilkan Data");



        Label hasil = new Label(

                "Data yang dimasukkan akan muncul di sini."

        );

        hasil.setWrapText(true);

        hasil.setTextFill(Color.WHITE);

        hasil.setFont(Font.font("Arial", 14));



        tombol.setOnAction(event -> {

            String nama = inputNama.getText();

            String nim = inputNim.getText();

            String prodi = inputProdi.getText();



            if (nama.isEmpty() || nim.isEmpty()

                    || prodi.isEmpty()) {

                hasil.setText("Silakan lengkapi semua data!");

            } else {

                hasil.setText(

                        "DATA MAHASISWA\n\n" +

                                "Nama: " + nama + "\n" +

                                "NIM: " + nim + "\n" +

                                "Program Studi: " + prodi

                );

            }

        });



        VBox form = new VBox(

                10,

                labelNama, inputNama,

                labelNim, inputNim,

                labelProdi, inputProdi,

                tombol, hasil

        );

        form.setPadding(new Insets(25));

        form.setMaxWidth(350);

        form.setStyle(

                "-fx-background-color: rgba(255,255,255,0.15);" +

                        "-fx-background-radius: 15;"

        );



        VBox root = new VBox(25, judul, form);

        root.setAlignment(Pos.CENTER);

        root.setPadding(new Insets(30));

        root.setStyle(

                "-fx-background-color: linear-gradient(" +

                        "to bottom right, #141E30, #243B55);"

        );



        Scene scene = new Scene(root, 500, 600);

        stage.setTitle("Form Data Mahasiswa - Kelompok 35");

        stage.setScene(scene);

        stage.show();

    }



    public static void main(String[] args) {

        launch(args);

    }

}