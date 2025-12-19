public enum TrafficLight {
    RED,
    YELLOW,
    GREEN;

    public static void printAction(TrafficLight trafficLight) {
        switch (trafficLight) {
            case RED -> System.out.println("Stop");
            case YELLOW -> System.out.println("Get ready");
            case GREEN -> System.out.println("Go");
        }
    }
}
