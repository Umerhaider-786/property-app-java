package propertyapp;

import java.util.Date;

public class Property {
    private int propertyId;
    private String propertyType;
    private String propertyAddress;
    private Date dateOfBuild;
    private int numberOfBedrooms;
    private int numberOfBathrooms;

    // No-argument constructor
    public Property() {
    }

    // Constructor with 1 argument
    public Property(int propertyId) {
        this.propertyId = propertyId;
    }

    // Constructor with 2 arguments
    public Property(int propertyId, String propertyType) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
    }

    // Constructor with 3 arguments
    public Property(int propertyId, String propertyType, String propertyAddress) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
        this.propertyAddress = propertyAddress;
    }

    // Constructor with 4 arguments
    public Property(int propertyId, String propertyType, String propertyAddress, Date dateOfBuild) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
        this.propertyAddress = propertyAddress;
        this.dateOfBuild = dateOfBuild;
    }

    // Constructor with 5 arguments
    public Property(int propertyId, String propertyType, String propertyAddress, Date dateOfBuild, int numberOfBedrooms) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
        this.propertyAddress = propertyAddress;
        this.dateOfBuild = dateOfBuild;
        this.numberOfBedrooms = numberOfBedrooms;
    }

    // Constructor with 6 arguments
    public Property(int propertyId, String propertyType, String propertyAddress, Date dateOfBuild, int numberOfBedrooms, int numberOfBathrooms) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
        this.propertyAddress = propertyAddress;
        this.dateOfBuild = dateOfBuild;
        this.numberOfBedrooms = numberOfBedrooms;
        this.numberOfBathrooms = numberOfBathrooms;
    }

    // Setters
    public void setPropertyId(int propertyId) {
        this.propertyId = propertyId;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }

    public void setDateOfBuild(Date dateOfBuild) {
        this.dateOfBuild = dateOfBuild;
    }

    public void setNumberOfBedrooms(int numberOfBedrooms) {
        this.numberOfBedrooms = numberOfBedrooms;
    }

    public void setNumberOfBathrooms(int numberOfBathrooms) {
        this.numberOfBathrooms = numberOfBathrooms;
    }

    public void setAllProperties(int propertyId, String propertyType, String propertyAddress, Date dateOfBuild, int numberOfBedrooms, int numberOfBathrooms) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
        this.propertyAddress = propertyAddress;
        this.dateOfBuild = dateOfBuild;
        this.numberOfBedrooms = numberOfBedrooms;
        this.numberOfBathrooms = numberOfBathrooms;
    }

    // Getters
    public int getPropertyId() {
        return propertyId;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public String getPropertyAddress() {
        return propertyAddress;
    }

    public Date getDateOfBuild() {
        return dateOfBuild;
    }

    public int getNumberOfBedrooms() {
        return numberOfBedrooms;
    }

    public int getNumberOfBathrooms() {
        return numberOfBathrooms;
    }
}
