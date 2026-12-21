package edu.monmouth.car;
import java.util.Comparator;

public class ReverseEngineSize implements Comparator <Car> {

    @Override
    public int compare(Car c1, Car c2) {
        return c2.compareTo(c1);
    }

}
