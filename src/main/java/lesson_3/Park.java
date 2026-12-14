package lesson_3;

public class Park {

    public class Attraction {
        private String name;
        private String openingHours;
        private double cost;

        public Attraction(String name,
                          String openingHours,
                          double cost) {
            this.name = name;
            this.openingHours = openingHours;
            this.cost = cost;
        }

        public void printInfo() {
            System.out.println("Название: " + name + "; часы работы: " + openingHours + "; стоимость: " + cost);
        }
    }
}




