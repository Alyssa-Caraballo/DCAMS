package com.dcams.logic;

import com.dcams.model.AttractionRecord;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * AttractionManager handles all backend database operations for the DCAMS,
 * executing SQL queries directly against the SQLite database tables.
 */
public class AttractionManager {

    // Valid park location zones
    public static final String[] VALID_ZONES = {
            "Magic Kingdom - Tomorrowland",
            "Magic Kingdom - Fantasyland",
            "Magic Kingdom - Adventureland",
            "Magic Kingdom - Frontierland",
            "EPCOT - World Showcase",
            "EPCOT - World Discovery",
            "EPCOT - World Nature",
            "EPCOT - World Celebration",
            "Hollywood Studios - Galaxy's Edge",
            "Hollywood Studios - Toy Story Land",
            "Hollywood Studios - Sunset Boulevard",
            "Animal Kingdom - Pandora",
            "Animal Kingdom - Asia"
    };

    /**
     * Connects to the database and retrieves all attraction records.
     */
    public List<AttractionRecord> getAttractionList() {
        List<AttractionRecord> list = new ArrayList<>();
        String query = "SELECT attraction_id, name, park_location, min_height, daily_capacity, is_active FROM attractions";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                AttractionRecord record = new AttractionRecord(
                        rs.getInt("attraction_id"),
                        rs.getString("name"),
                        rs.getString("park_location"),
                        rs.getDouble("min_height"),
                        rs.getInt("daily_capacity"),
                        rs.getInt("is_active") == 1
                );
                list.add(record);
            }
        } catch (SQLException e) {
            System.err.println("Database Error loading records: " + e.getMessage());
        }
        return list;
    }

    /**
     * set database path and tests the connection.
     */
    public int loadDataFromFile(String dbFilePath) {
        DatabaseManager.setDbPath(dbFilePath);
        List<AttractionRecord> records = getAttractionList();
        return records.size();
    }

    /**
     * Finds an attraction record by its unique ID
     */
    public AttractionRecord findRecordByID(int id) {
        String query = "SELECT attraction_id, name, park_location, min_height, daily_capacity, is_active FROM attractions WHERE attraction_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new AttractionRecord(
                            rs.getInt("attraction_id"),
                            rs.getString("name"),
                            rs.getString("park_location"),
                            rs.getDouble("min_height"),
                            rs.getInt("daily_capacity"),
                            rs.getInt("is_active") == 1
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Database Error finding record: " + e.getMessage());
        }
        return null;
    }

    /**
     * Inserts a new attraction record
     */
    public boolean addRecord(AttractionRecord record) {
        if (record == null || findRecordByID(record.getAttractionID()) != null) {
            return false;
        }

        String sql = "INSERT INTO attractions (attraction_id, name, park_location, min_height, daily_capacity, is_active) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, record.getAttractionID());
            pstmt.setString(2, record.getName());
            pstmt.setString(3, record.getParkLocation());
            pstmt.setDouble(4, record.getMinHeightRequirement());
            pstmt.setInt(5, record.getDailyCapacity());
            pstmt.setInt(6, record.getIsActive() ? 1 : 0);

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Database Error adding record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Removes an attraction record by ID
     */
    public boolean removeRecord(int id) {
        if (findRecordByID(id) == null) {
            return false;
        }

        String sql = "DELETE FROM attractions WHERE attraction_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Database Error removing record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates an existing attraction record
     */
    public boolean updateRecord(AttractionRecord record) {
        if (record == null || findRecordByID(record.getAttractionID()) == null) {
            return false;
        }

        String sql = "UPDATE attractions SET name = ?, park_location = ?, min_height = ?, daily_capacity = ?, is_active = ? WHERE attraction_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, record.getName());
            pstmt.setString(2, record.getParkLocation());
            pstmt.setDouble(3, record.getMinHeightRequirement());
            pstmt.setInt(4, record.getDailyCapacity());
            pstmt.setInt(5, record.getIsActive() ? 1 : 0);
            pstmt.setInt(6, record.getAttractionID());

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Database Error updating record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Calculates the total projected daily guest throughput for a specific park location zone.
     */
    public int calculateProjectedThroughput(String parkLocation) {
        int totalThroughput = 0;
        String query = "SELECT SUM(daily_capacity) AS total FROM attractions WHERE park_location = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, parkLocation);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    totalThroughput = rs.getInt("total");
                }
            }
        } catch (SQLException e) {
            System.err.println("Database Error calculating throughput: " + e.getMessage());
        }
        return totalThroughput;
    }
}