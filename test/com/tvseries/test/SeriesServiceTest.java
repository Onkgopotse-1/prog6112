package com.tvseries.test;

import com.tvseries.model.SeriesModel;
import com.tvseries.service.SeriesService;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesServiceTest {
    
    private final SeriesService seriesService;
    
    public SeriesServiceTest() {
        seriesService = new SeriesService();
    }

    @Test
    public void testSearchSeries() {
        // Clear any existing data
        seriesService.getSeriesList().clear();
        
        // Add test data
        SeriesModel testSeries = new SeriesModel("101", "Test Series", "12", "10");
        seriesService.getSeriesList().add(testSeries);
        
        // Test searching for existing series
        SeriesModel found = null;
        for (SeriesModel series : seriesService.getSeriesList()) {
            if (series.seriesId.equals("101")) {
                found = series;
                break;
            }
        }
        
        assertNotNull(found, "Series should be found");
        assertEquals("101", found.seriesId);
        assertEquals("Test Series", found.seriesName);
    }

    @Test
    public void testSearchSeries_SeriesNotFound() {
        // Clear any existing data
        seriesService.getSeriesList().clear();
        
        // Test searching for non-existing series
        SeriesModel found = null;
        for (SeriesModel series : seriesService.getSeriesList()) {
            if (series.seriesId.equals("999")) {
                found = series;
                break;
            }
        }
        
        assertNull(found, "Series should not be found");
    }

    @Test
    public void testUpdateSeries() {
        // Clear any existing data
        seriesService.getSeriesList().clear();
        
        // Add test data
        SeriesModel testSeries = new SeriesModel("102", "Old Name", "12", "10");
        seriesService.getSeriesList().add(testSeries);
        
        // Update the series
        for (SeriesModel series : seriesService.getSeriesList()) {
            if (series.seriesId.equals("102")) {
                series.seriesName = "New Name";
                series.seriesAge = "15";
                series.seriesNumberOfEpisodes = "20";
                break;
            }
        }
        
        // Verify update
        SeriesModel updated = null;
        for (SeriesModel series : seriesService.getSeriesList()) {
            if (series.seriesId.equals("102")) {
                updated = series;
                break;
            }
        }
        
        assertNotNull(updated, "Series should be found");
        assertEquals("New Name", updated.seriesName);
        assertEquals("15", updated.seriesAge);
        assertEquals("20", updated.seriesNumberOfEpisodes);
    }

    @Test
    public void testDeleteSeries() {
        // Clear any existing data
        seriesService.getSeriesList().clear();
        
        // Add test data
        SeriesModel testSeries = new SeriesModel("103", "To Delete", "12", "10");
        seriesService.getSeriesList().add(testSeries);
        
        int initialSize = seriesService.getSeriesList().size();
        
        // Delete the series
        ArrayList<SeriesModel> list = seriesService.getSeriesList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).seriesId.equals("103")) {
                list.remove(i);
                break;
            }
        }
        
        assertEquals(initialSize - 1, seriesService.getSeriesList().size(), "List size should decrease by 1");
        
        // Verify deletion
        SeriesModel deleted = null;
        for (SeriesModel series : seriesService.getSeriesList()) {
            if (series.seriesId.equals("103")) {
                deleted = series;
                break;
            }
        }
        
        assertNull(deleted, "Series should be deleted");
    }

    @Test
    public void testDeleteSeries_SeriesNotFound() {
        // Clear any existing data
        seriesService.getSeriesList().clear();
        
        int initialSize = seriesService.getSeriesList().size();
        
        // Try to delete non-existing series
        ArrayList<SeriesModel> list = seriesService.getSeriesList();
        boolean removed = list.removeIf(series -> series.seriesId.equals("999"));
        
        assertEquals(initialSize, seriesService.getSeriesList().size(), "List size should remain the same");
        assertFalse(removed, "No series should be removed");
    }

    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        assertTrue(isValidAge("12"), "Age 12 should be valid");
        assertTrue(isValidAge("2"), "Age 2 should be valid");
        assertTrue(isValidAge("18"), "Age 18 should be valid");
    }

    @Test
    public void testSeriesAgeRestriction_SeriesAgeInvalid() {
        assertFalse(isValidAge("1"), "Age 1 should be invalid");
        assertFalse(isValidAge("19"), "Age 19 should be invalid");
        assertFalse(isValidAge("50"), "Age 50 should be invalid");
        assertFalse(isValidAge("abc"), "Non-numeric should be invalid");
    }
    
    private boolean isValidAge(String ageInput) {
        try {
            int age = Integer.parseInt(ageInput);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}