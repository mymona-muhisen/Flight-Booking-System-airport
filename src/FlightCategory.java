enum FlightCategory {
    FIRST_CLASS(500),
    BUSINESS_CLASS(300),
    ECONOMY(150);
    private final int price;

    FlightCategory(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
   // private  String category;
//    private Services s;
//    private Flight flight;
//    private String fristClass;
//    private String businessClass;
//    private String economy;


     /*    public FlightCategory(String category,Services s) {
        this.category=category;
//        this.flight= flight;
             if (category.equalsIgnoreCase("firstClass")) {
                 flight.setPrice(500);
             } else if (category.equalsIgnoreCase("businessClass")) {
                 flight.setPrice(300);

             } else if (category.equalsIgnoreCase("economy")) {
                 flight.setPrice(200);
             }
         }
//        this.fristClass = fristClass;
//        this.businessClass = businessClass;
//        this.economy = economy;


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }*/

