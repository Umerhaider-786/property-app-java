package propertyapp;

import java.util.Date;

public class PropertyApp {
    public static void main(String[] args) {
        // Creating property1 with no-argument constructor
        Property property1 = new Property();

        // Creating property2 with 6-argument constructor
        Property property2 = new Property(1, "House", "123 Elm Street", new Date(), 3, 2);

        // Display default values of property2
        System.out.println("Property2 default values:");
        System.out.println("ID: " + property2.getPropertyId());
        System.out.println("Type: " + property2.getPropertyType());
        System.out.println("Address: " + property2.getPropertyAddress());
        System.out.println("Date of Build: " + property2.getDateOfBuild());
        System.out.println("Number of Bedrooms: " + property2.getNumberOfBedrooms());
        System.out.println("Number of Bathrooms: " + property2.getNumberOfBathrooms());

        // Setting values for property1 using setters
        property1.setPropertyId(2);
        property1.setPropertyType("Apartment");
        property1.setPropertyAddress("456 Oak Avenue");
        property1.setDateOfBuild(new Date());
        property1.setNumberOfBedrooms(2);
        property1.setNumberOfBathrooms(1);

        // Display values of both properties
        System.out.println("\nProperty1 values:");
        System.out.println("ID: " + property1.getPropertyId());
        System.out.println("Type: " + property1.getPropertyType());
        System.out.println("Address: " + property1.getPropertyAddress());
        System.out.println("Date of Build: " + property1.getDateOfBuild());
        System.out.println("Number of Bedrooms: " + property1.getNumberOfBedrooms());
        System.out.println("Number of Bathrooms: " + property1.getNumberOfBathrooms());

        System.out.println("\nProperty2 values:");
        System.out.println("ID: " + property2.getPropertyId());
        System.out.println("Type: " + property2.getPropertyType());
        System.out.println("Address: " + property2.getPropertyAddress());
        System.out.println("Date of Build: " + property2.getDateOfBuild());
        System.out.println("Number of Bedrooms: " + property2.getNumberOfBedrooms());
        System.out.println("Number of Bathrooms: " + property2.getNumberOfBathrooms());
    }
}
