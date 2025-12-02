package fitness.base;

import java.time.LocalDate;
import java.time.LocalTime;

public class Fitness {
    public Client[] zoneSwim = new Client[20];
    public Client[] zoneGym = new Client[50];
    public Client[] zoneGroupExercise = new Client[10];
    LocalDate startWork = LocalDate.from(LocalTime.of(6,00));
    LocalDate finishWork = LocalDate.from(LocalTime.of(23, 59));
}
