package org.praktikum.whitebox.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.praktikum.whitebox.model.Produk;
import org.praktikum.whitebox.model.Kategori;
import org.praktikum.whitebox.repository.RepositoryProduk;


import static org.junit.jupiter.api.Assertions.*;

// tambahan tugas
class ValidationUtilsTest {

    @Test
    @DisplayName("isValidKodeProduk - valid dan invalid")
    void testIsValidKodeProduk() {
        assertTrue(ValidationUtils.isValidKodeProduk("PRD01"));   // valid
        assertFalse(ValidationUtils.isValidKodeProduk(null));     // null
        assertFalse(ValidationUtils.isValidKodeProduk(""));       // kosong
        assertFalse(ValidationUtils.isValidKodeProduk("A"));      // terlalu pendek
        assertFalse(ValidationUtils.isValidKodeProduk("KODE1234567890")); // terlalu panjang
    }


    @Test
    @DisplayName("isValidNama - valid dan invalid")
    void testIsValidNama() {
        assertTrue(ValidationUtils.isValidNama("Laptop Gaming"));  // valid
        assertFalse(ValidationUtils.isValidNama(""));              // kosong
        assertFalse(ValidationUtils.isValidNama("AB"));            // < 3 karakter
        assertFalse(ValidationUtils.isValidNama("A".repeat(101))); // > 100 karakter
    }

    @Test
    @DisplayName("isValidNama - null value")
    void testIsValidNamaNull() {
        assertFalse(ValidationUtils.isValidNama(null));
    }


    @Test
    @DisplayName("isValidHarga - boundary value")
    void testIsValidHarga() {
        assertTrue(ValidationUtils.isValidHarga(1000));    // valid
        assertFalse(ValidationUtils.isValidHarga(0));      // harga nol invalid
        assertFalse(ValidationUtils.isValidHarga(-5000));  // harga negatif
    }

    @Test
    @DisplayName("isValidStok - boundary value")
    void testIsValidStok() {
        assertTrue(ValidationUtils.isValidStok(0));     // 0 valid sesuai implementasi
        assertTrue(ValidationUtils.isValidStok(5));     // valid
        assertFalse(ValidationUtils.isValidStok(-1));   // stok negatif invalid
    }

    @Test
    @DisplayName("isValidStokMinimum - boundary value")
    void testIsValidStokMinimum() {
        assertTrue(ValidationUtils.isValidStokMinimum(0)); // 0 valid sesuai implementasi
        assertTrue(ValidationUtils.isValidStokMinimum(1)); // valid
        assertFalse(ValidationUtils.isValidStokMinimum(-2));// negatif invalid
    }


    @Test
    @DisplayName("isValidPersentase - boundary value")
    void testIsValidPersentase() {
        assertTrue(ValidationUtils.isValidPersentase(0));    // batas bawah
        assertTrue(ValidationUtils.isValidPersentase(100));  // batas atas
        assertFalse(ValidationUtils.isValidPersentase(-1));  // <0
        assertFalse(ValidationUtils.isValidPersentase(101)); // >100
    }

    @Test
    @DisplayName("isValidKuantitas - boundary value")
    void testIsValidKuantitas() {
        assertTrue(ValidationUtils.isValidKuantitas(1));  // valid
        assertFalse(ValidationUtils.isValidKuantitas(0)); // nol invalid
        assertFalse(ValidationUtils.isValidKuantitas(-3));// negatif invalid
    }

    @Test
    @DisplayName("isValidKategori - nama invalid")
    void testIsValidKategoriNamaInvalid() {
        Kategori kategori = new Kategori("KAT002", "", "Deskripsi"); // nama kosong
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("isValidKategori - deskripsi boleh kosong (tetap valid)")
    void testIsValidKategoriDeskripsiKosong() {
        Kategori kategori = new Kategori("KAT003", "Elektronik", "");
        assertTrue(ValidationUtils.isValidKategori(kategori)); // sesuai implementasi
    }

    @Test
    @DisplayName("isValidKategori - nama null invalid")
    void testIsValidKategoriNamaNull() {
        Kategori kategori = new Kategori("KAT009", null, "Deskripsi");
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("isValidKategori - nama terlalu pendek (<3 karakter)")
    void testIsValidKategoriNamaTerlaluPendek() {
        Kategori kategori = new Kategori("KAT004", "AB", "Deskripsi");
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("isValidKategori - nama terlalu panjang (>100 karakter)")
    void testIsValidKategoriNamaTerlaluPanjang() {
        Kategori kategori = new Kategori("KAT005", "A".repeat(101), "Deskripsi");
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("isValidKategori - kode kosong invalid")
    void testIsValidKategoriKodeNull() {
        Kategori kategori = new Kategori("", "Elektronik", "Deskripsi");
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }


    @Test
    @DisplayName("isValidKategori - deskripsi terlalu panjang invalid")
    void testIsValidKategoriDeskripsiTerlaluPanjang() {
        Kategori kategori = new Kategori("KAT011", "Elektronik", "A".repeat(501));
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }


    @Test
    @DisplayName("isValidProduk - semua kondisi")
    void testIsValidProduk() {
        Produk produkValid = new Produk("P001", "Laptop", "Elektronik", 5000000, 5, 1);
        assertTrue(ValidationUtils.isValidProduk(produkValid)); // valid

        assertFalse(ValidationUtils.isValidProduk(null)); // null

        Produk produkInvalid = new Produk();
        produkInvalid.setKode("");  // kode invalid
        produkInvalid.setNama("AB"); // nama invalid
        produkInvalid.setHarga(-1); // harga invalid
        produkInvalid.setStok(0);   // stok invalid
        produkInvalid.setStokMinimum(0); // stok min invalid
        produkInvalid.setKategori("");   // kategori invalid
        assertFalse(ValidationUtils.isValidProduk(produkInvalid));
    }

    @Test
    @DisplayName("isValidProduk - produk tidak aktif tetap valid")
    void testIsValidProdukTidakAktif() {
        Produk produk = new Produk("P002", "Monitor", "Elektronik", 2000000, 5, 1);
        produk.setAktif(false);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }


    @Test
    @DisplayName("isValidProduk - kategori invalid walau field lain valid")
    void testIsValidProdukKategoriInvalid() {
        Produk produk = new Produk("P003", "Kulkas", "", 3000000, 3, 1); // kategori kosong
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("isValidProduk - nama null")
    void testIsValidProdukNamaNull() {
        Produk produk = new Produk("P010", null, "Elektronik", 1000000, 5, 1);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("isValidProduk - kategori null")
    void testIsValidProdukKategoriNull() {
        Produk produk = new Produk("P009", "TV", null, 2000000, 5, 1);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("isValidProduk - harga invalid tapi field lain valid")
    void testIsValidProdukHargaInvalid() {
        Produk produk = new Produk("P100", "Laptop", "Elektronik", 0, 5, 1);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("isValidProduk - stokMinimum invalid tapi field lain valid")
    void testIsValidProdukStokMinimumInvalid() {
        Produk produk = new Produk("P102", "Laptop", "Elektronik", 2000000, 5, -1);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }


    @Test
    @DisplayName("Menutup constructor ValidationUtils dengan reflection")
    void testPrivateConstructor() throws Exception {
        // Ambil constructor default
        java.lang.reflect.Constructor<ValidationUtils> constructor =
                ValidationUtils.class.getDeclaredConstructor();

        // Ubah akses jadi boleh dipanggil
        constructor.setAccessible(true);

        // Buat instance pakai reflection
        constructor.newInstance();
    }


}
