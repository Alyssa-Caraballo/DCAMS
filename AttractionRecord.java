package com.dcams.model;

/**
 * AttractionRecord represents an individual attraction or character meet-and-greet in the
 * Disney Character/Attraction Management System (DCAMS).
 * <p>
 * This the core domain model passed between {@code AttractionManager} and {@code MainFrame}.
 */
public class AttractionRecord {
    private int attractionID;
    private String name;
    private String parkLocation;
    private double minHeightRequirement;
    private int dailyCapacity;
    private boolean isActive;

    /**
     * Constructs {@code AttractionRecord} with attribute values.
     *
     * @param attractionID          unique ID for an attraction
     * @param name                  display name of attraction
     * @param parkLocation          park zone where the attraction is located
     * @param minHeightRequirement  minimum height requirement for rider in inches
     * @param dailyCapacity         projected daily guest capacity
     * @param isActive              {@code true} if attraction active and operating
     *                                          otherwise {@code false}
     */

    public AttractionRecord(int attractionID, String name, String parkLocation, double minHeightRequirement, int dailyCapacity, boolean isActive) {
        this.attractionID = attractionID;
        this.name = name;
        this.parkLocation = parkLocation;
        this.minHeightRequirement = minHeightRequirement;
        this.dailyCapacity = dailyCapacity;
        this.isActive = isActive;
    }

    /**
     * Get unique ID for an attraction
     *
     * @return the attractionID
     */
    public int getAttractionID() {
        return attractionID;
    }

    /**
     * Sets attractionID if provided value is greater than zero
     *
     * @param attractionID assigned to new attraction
     * @return {@code true} if updated, or {@code false} if {@code attractionID <=0}
     */
    public boolean setAttractionID(int attractionID) {
        if (attractionID > 0) {
            this.attractionID = attractionID;
            return true;
        }
        return false;
    }

    /**
     * retrieves attraction name
     *
     * @return attraction name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates attraction name
     *
     * @param name new attraction to assign
     * @return {@code true} if updated, or {@code false} if null/empty
     */
    public boolean setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
            return true;
        }
        return false;
    }

    /**
     * retrieves park zone Location for attraction
     *
     * @return the park location zone
     */
    public String getParkLocation() {
        return parkLocation;
    }

    /**
     * sets park location
     *
     * @param parkLocation zone to assign
     * @return {@code true} if updated, or {@code false} if null/empty
     */
    public boolean setParkLocation(String parkLocation) {
        if (parkLocation != null && !parkLocation.trim().isEmpty()) {
            this.parkLocation = parkLocation;
            return true;
        }
        return false;
    }

    /**
     * retrieve min height requirement in inches
     *
     * @return the minimum height requirement
     */
    public double getMinHeightRequirement() {
        return minHeightRequirement;
    }

    /**
     * set min height requirement with range validation, must be >= 0
     *
     * @param minHeightRequirement in inches
     * @return {@code true} if information updated, or {@code false} if not
     */
    public boolean setMinHeightRequirement(double minHeightRequirement) {
        if (minHeightRequirement >= 0.0 && minHeightRequirement <= 72.0) {
            this.minHeightRequirement = minHeightRequirement;
            return true;
        }
        return false;
    }

    /**
     * retrieve daily capacity
     *
     * @return daily guest capacity
     */
    public int getDailyCapacity() {
        return dailyCapacity;
    }

    /**
     * set daily capacity must be >= 0
     *
     * @param dailyCapacity calculation of daily guest capacity
     * @return {@code true} if updated, {@code false} if not
     */
    public boolean setDailyCapacity(int dailyCapacity) {
        if (dailyCapacity >= 0) {
            this.dailyCapacity = dailyCapacity;
            return true;
        }
        return false;
    }

    /**
     * check if attraction is active
     *
     * @return {@code true} if updated, {@code false} if not
     */
    public boolean getIsActive() {
        return isActive;
    }

    /**
     * set active operational status flag
     *
     * @param active {@code true} if active, or {@code false} if inactive
     * @return {@code true} after active status is updated
     */
    public boolean setIsActive(boolean active) {
        this.isActive = active;
        return true;
    }

    /**
     * format attraction record into clean string
     *
     * @return string of attraction record
     */
    @Override
    public String toString() {
        return String.format("ID: %-4d | Name: %-28s | Location: %-38s | Height: %-4.1fin | Capacity: %-6d | Active: %-5b",
                attractionID, name, parkLocation, minHeightRequirement, dailyCapacity, isActive);
    }
}