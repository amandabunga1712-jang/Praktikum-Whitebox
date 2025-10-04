package org.praktikum.whitebox.service;

import org.praktikum.whitebox.model.Produk;
import org.praktikum.whitebox.repository.RepositoryProduk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
@DisplayName("Test Service Inventaris dengan Mocking")
public class ServiceInventarisTest {
    @Mock
    private RepositoryProduk mockRepositoryProduk;
    private ServiceInventaris serviceInventaris;
    private Produk produkTest;
    @BeforeEach
    void setUp() {
        serviceInventaris = new ServiceInventaris(mockRepositoryProduk);
        produkTest = new Produk("PROD001", "Laptop Gaming", "Elektronik",
                15000000, 10, 5);
    }
    @Test
    @DisplayName("Tambah produk berhasil - semua kondisi valid")
    void testTambahProdukBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        when(mockRepositoryProduk.simpan(produkTest)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk).simpan(produkTest);
    }
    @Test
    @DisplayName("Tambah produk gagal - produk sudah ada")
    void testTambahProdukGagalSudahAda() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        // Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk, never()).simpan(any(Produk.class));
    }
    @Test
    @DisplayName("Keluar stok berhasil - stok mencukupi")
    void testKeluarStokBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001",
                5)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 5);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 5);
    }
    @Test
    @DisplayName("Keluar stok gagal - stok tidak mencukupi")
    void testKeluarStokGagalStokTidakMencukupi() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 15);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(),
                anyInt());
    }
    @Test
    @DisplayName("Hitung total nilai inventaris")
    void testHitungTotalNilaiInventaris() {
// Arrange
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik",
                10000000, 2, 1);
        Produk produk2 = new Produk("PROD002", "Mouse", "Elektronik",
                500000, 5, 2);
        Produk produkNonAktif = new Produk("PROD003", "Keyboard",
                "Elektronik", 300000, 3, 1);
        produkNonAktif.setAktif(false);
        List<Produk> semuaProduk = Arrays.asList(produk1, produk2,
                produkNonAktif);
        when(mockRepositoryProduk.cariSemua()).thenReturn(semuaProduk);
        // Act
        double totalNilai =
                serviceInventaris.hitungTotalNilaiInventaris();
// Assert
        double expected = (10000000 * 2) + (500000 * 5); // hanya produk aktif
        assertEquals(expected, totalNilai, 0.001);
        verify(mockRepositoryProduk).cariSemua();
    }
    @Test
    @DisplayName("Get produk stok menipis")
    void testGetProdukStokMenipis() {
// Arrange
        Produk produkStokAman = new Produk("PROD001", "Laptop",
                "Elektronik", 10000000, 10, 5);
        Produk produkStokMenipis = new Produk("PROD002", "Mouse",
                "Elektronik", 500000, 3, 5);
        List<Produk> produkMenipis =
                Collections.singletonList(produkStokMenipis);
        when(mockRepositoryProduk.cariProdukStokMenipis()).thenReturn(produkMenipis);
// Act
        List<Produk> hasil = serviceInventaris.getProdukStokMenipis();
// Assert
        assertEquals(1, hasil.size());
        assertEquals("PROD002", hasil.get(0).getKode());
        verify(mockRepositoryProduk).cariProdukStokMenipis();
    }



    // Tambahan Tugas

    @Test
    @DisplayName("Hapus produk gagal - kode invalid")
    void testHapusProdukKodeInvalid() {
        // Arrange & Act
        boolean result = serviceInventaris.hapusProduk("");

        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Hapus produk gagal - produk tidak ditemukan")
    void testHapusProdukGagalProdukTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001"))
                .thenReturn(Optional.empty());

        // Act
        boolean hasil = serviceInventaris.hapusProduk("PROD001");

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Hapus produk berhasil - stok habis")
    void testHapusProdukBerhasil() {
        // Arrange
        produkTest.setStok(0);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.hapus("PROD001")).thenReturn(true);

        // Act
        boolean result = serviceInventaris.hapusProduk("PROD001");

        // Assert
        assertTrue(result);
        verify(mockRepositoryProduk).hapus("PROD001");
    }


    @Test
    @DisplayName("Cari produk berdasarkan kode-kode valid")
    void testCariProdukByKode() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act
        Optional<Produk> hasil = serviceInventaris.cariProdukByKode("PROD001");

        // Assert
        assertTrue(hasil.isPresent());
        assertEquals("PROD001", hasil.get().getKode());
        verify(mockRepositoryProduk).cariByKode("PROD001");
    }

    @Test
    @DisplayName("Cari produk berdasarkan kode - kode invalid")
    void testCariProdukByKodeInvalid() {
        // Arrange & Act
        Optional<Produk> hasil = serviceInventaris.cariProdukByKode(""); // kode kosong = invalid

        // Assert
        assertFalse(hasil.isPresent());
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }


    @Test
    @DisplayName("Cari produk berdasarkan kategori")
    void testCariProdukByKategori() {
        // Arrange
        when(mockRepositoryProduk.cariByKategori("Elektronik")).thenReturn(Collections.singletonList(produkTest));

        // Act
        List<Produk> hasil = serviceInventaris.cariProdukByKategori("Elektronik");

        // Assert
        assertEquals(1, hasil.size());
        assertEquals("Elektronik", hasil.get(0).getKategori());
        verify(mockRepositoryProduk).cariByKategori("Elektronik");
    }

    @Test
    @DisplayName("Cari produk berdasarkan nama")
    void testCariProdukByNama() {
        // Arrange
        when(mockRepositoryProduk.cariByNama("Laptop")).thenReturn(Collections.singletonList(produkTest));

        // Act
        List<Produk> hasil = serviceInventaris.cariProdukByNama("Laptop");

        // Assert
        assertEquals(1, hasil.size());
        assertEquals("Laptop Gaming", hasil.get(0).getNama());
        verify(mockRepositoryProduk).cariByNama("Laptop");
    }



    @Test
    @DisplayName("Hitung total stok - hanya produk aktif dihitung")
    void testHitungTotalStok() {
        // Arrange
        Produk aktif = new Produk("P1", "A", "K", 1000, 5, 1);
        Produk nonAktif = new Produk("P2", "B", "K", 500, 3, 1);
        nonAktif.setAktif(false);
        when(mockRepositoryProduk.cariSemua()).thenReturn(Arrays.asList(aktif, nonAktif));

        // Act
        int total = serviceInventaris.hitungTotalStok();

        // Assert
        assertEquals(5, total);
        verify(mockRepositoryProduk).cariSemua();
    }

    @Test
    @DisplayName("Masuk stok berhasil")
    void testMasukStokBerhasil() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 15)).thenReturn(true);

        // Act
        boolean result = serviceInventaris.masukStok("PROD001", 5);

        // Assert
        assertTrue(result);
        verify(mockRepositoryProduk).updateStok("PROD001", 15);
    }

    @Test
    @DisplayName("Masuk stok gagal - jumlah <= 0")
    void testMasukStokJumlahInvalid() {
        // Arrange & Act
        boolean result = serviceInventaris.masukStok("PROD001", 0);

        // Assert
        assertFalse(result);
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Masuk stok gagal - kode invalid")
    void testMasukStokKodeInvalid() {
        // Arrange & Act
        boolean result = serviceInventaris.masukStok("", 5);

        // Assert
        assertFalse(result);
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Update stok gagal - kode invalid")
    void testUpdateStokKodeInvalid() {
        // Arrange & Act
        boolean result = serviceInventaris.updateStok("", 5);

        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal - stok negatif")
    void testUpdateStokStokNegatif() {
        // Arrange & Act
        boolean result = serviceInventaris.updateStok("PROD001", -1);

        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal - produk tidak ditemukan")
    void testUpdateStokProdukTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());

        // Act
        boolean result = serviceInventaris.updateStok("PROD001", 5);

        // Assert
        assertFalse(result);
        verify(mockRepositoryProduk).cariByKode("PROD001");
    }

    @Test
    @DisplayName("Update stok berhasil")
    void testUpdateStokBerhasil() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 20)).thenReturn(true);

        // Act
        boolean result = serviceInventaris.updateStok("PROD001", 20);

        // Assert
        assertTrue(result);
        verify(mockRepositoryProduk).updateStok("PROD001", 20);
    }


    @Test
    @DisplayName("Get produk stok habis")
    void testGetProdukStokHabis() {
        // Arrange
        when(mockRepositoryProduk.cariProdukStokHabis()).thenReturn(Collections.singletonList(produkTest));

        // Act
        List<Produk> hasil = serviceInventaris.getProdukStokHabis();

        // Assert
        assertEquals(1, hasil.size());
        assertEquals("PROD001", hasil.get(0).getKode());
        verify(mockRepositoryProduk).cariProdukStokHabis();
    }



    @Test
    @DisplayName("Keluar stok gagal - kode invalid")
    void testKeluarStokKodeInvalid() {
        // Arrange & Act
        boolean result = serviceInventaris.keluarStok("", 5);

        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Keluar stok gagal - jumlah <= 0")
    void testKeluarStokJumlahInvalid() {
        // Arrange & Act
        boolean result = serviceInventaris.keluarStok("PROD001", 0);

        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Keluar stok gagal - produk tidak aktif")
    void testKeluarStokProdukTidakAktif() {
        // Arrange
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act
        boolean result = serviceInventaris.keluarStok("PROD001", 5);

        // Assert
        assertFalse(result);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }


}
