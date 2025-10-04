package org.praktikum.whitebox.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;


// tambahan tugas
public class KategoriTest {

    @Test
    @DisplayName("Test constructor dan getter")
    void testConstructorAndGetter() {
        // Arrange
        Kategori kategori = new Kategori("KAT001", "Elektronik", "Barang elektronik");

        // Act & Assert
        assertEquals("KAT001", kategori.getKode());
        assertEquals("Elektronik", kategori.getNama());
        assertEquals("Barang elektronik", kategori.getDeskripsi());
        assertTrue(kategori.isAktif());
    }

    @Test
    @DisplayName("Test setter dan getter")
    void testSetterGetter() {
        // Arrange
        Kategori kategori = new Kategori();
        kategori.setKode("KAT002");
        kategori.setNama("Fashion");
        kategori.setDeskripsi("Kategori pakaian");
        kategori.setAktif(false);

        // Act & Assert
        assertEquals("KAT002", kategori.getKode());
        assertEquals("Fashion", kategori.getNama());
        assertEquals("Kategori pakaian", kategori.getDeskripsi());
        assertFalse(kategori.isAktif());
    }

    @Test
    @DisplayName("Test equals dan hashCode - objek sama")
    void testEqualsAndHashCode_Sama() {
        // Arrange
        Kategori k1 = new Kategori("KAT003", "Makanan", "Kategori makanan");
        Kategori k2 = new Kategori("KAT003", "Snack", "Deskripsi lain");

        // Act & Assert
        assertEquals(k1, k2);
        assertEquals(k1.hashCode(), k2.hashCode());
    }

    @Test
    @DisplayName("Test equals - objek berbeda")
    void testEqualsBerbeda() {
        // Arrange
        Kategori k1 = new Kategori("KAT004", "Minuman", "Kategori minuman");
        Kategori k2 = new Kategori("KAT005", "Obat", "Kategori obat");

        // Act & Assert
        assertNotEquals(k1, k2);
    }

    @Test
    @DisplayName("Test equals - dibandingkan dengan null")
    void testEqualsNull() {
        // Arrange
        Kategori k1 = new Kategori("KAT006", "Kosmetik", "Kategori kosmetik");

        // Act & Assert
        assertNotEquals(k1, null);
    }

    @Test
    @DisplayName("Test equals - dibandingkan dengan object lain")
    void testEqualsDenganObjekLain() {
        // Arrange
        Kategori k1 = new Kategori("KAT007", "Peralatan", "Kategori alat");

        // Act & Assert
        assertNotEquals(k1, "String Biasa");
    }

    @Test
    @DisplayName("Test toString menghasilkan format yang benar")
    void testToString() {
        // Arrange
        Kategori kategori = new Kategori("KAT008", "Olahraga", "Kategori olahraga");

        // Act
        String result = kategori.toString();

        // Assert
        assertTrue(result.contains("KAT008"));
        assertTrue(result.contains("Olahraga"));
        assertTrue(result.contains("Kategori olahraga"));
    }
}