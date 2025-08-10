public class Car {
  private String make = "BMW";
  private String model = "SUVs";
  private String color = "White";
  private int doors = 4;
  private boolean convertible = true;

  public String getMake() {
    return make;
  }

  public String getModel() {
    return model;
  }

  public String getColor() {
    return color;
  }

  public int getDoors() {
    return doors;
  }

  public boolean isConvertible() {
    return convertible;
  }

  public void describeCar() {
    System.out
        .println("Door " + doors + " " + make + " " + model + " " + color + " " + (convertible ? "Convertible" : " "));
  }
}
