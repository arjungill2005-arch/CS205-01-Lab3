package edu.monmouth.car;

public class Car implements Comparable<Car> {
    private int engineSize;
    private String manufacturer;
    private String model;

    public Car(int engineSize, String manufacturer, String model) {
        setEngineSize(engineSize);
        setManufacturer(manufacturer);
        setModel(model);
    }

    public int getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(int engineSize) {
        this.engineSize = engineSize;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Car other = (Car) obj;
        return this.engineSize == other.engineSize;
    }

    @Override
    public int hashCode() {
    return Integer.hashCode(engineSize);
    }

    @Override
    public String toString() {
        return "Car{" +
                "engineSize=" + engineSize +
                ", manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                '}';
    }

    @Override
    public int compareTo(Car other) {
        return Integer.compare(this.engineSize, other.engineSize);
    }
}
