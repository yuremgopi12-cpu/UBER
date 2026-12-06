public static void main(String[] args) {
    //Car car = new Car("AMQ123", new Account("Alexander Perez", "AND123"));
    //car.passenger = 4;
    //car.printDataCar();

    //Car Car2 = new Car("QWE567", new Account( "Eduardo Sanchez", "AND876"));
    //car.passenger = 3;
    //car.printDataCar();

    UberX uberX = new UberX("AMQ123", new Account("Andres Herrera", "AND123"), "Chevrolet", "Sonic");
    uberX.passenger = 4;
    uberX.printDataCar();

    UberPool uberPool = new UberPool("TYU567", new Account("Andres Ferran", "AND765"), "Dodge", "Nisan");
    uberPool.passenger = 3;
    uberPool.printDataCar();

    // Marca aceptadas: Marca -> (Modelo -> año minimo)
    Map<String, Map<String, Integer>> typeCarAccepta = Map.of(
            "Audi", Map.of( "A6", 2018),
            "BMW", Map.of("Series 5", 2019));

    ArrayList<String> seatsMaterial = new ArrayList<>(List.of("Piel", "Tesla premium"));

}
