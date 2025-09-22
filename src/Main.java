public class Main {
    public static void main(String[] args) {
        DogWalkCompany c = new DogWalkCompany();
        System.out.println(c);
        int hour = c.addDogs();
        System.out.println(c);
        DogWalker w = new DogWalker(4, c);
        System.out.println(w.walkDogs(hour) + " dog walked.");
        System.out.println(c.numAvailableDogs(hour) + " dogs remaining.");
        hour = c.addDogs();
        w = new DogWalker (3, c);
        for (int i = 7; i < 11; i++){
            c.addDogs();
        }
        System.out.println(w.walkDogs(hour) + " dog walked.");
        System.out.println(c.numAvailableDogs(hour) + " dogs remaining.");
        System.out.println("$" + w.dogWalkShift(7, 10) + ".00 earned");
    }
}

