package lambda_lesson.education;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Course {
    private double price;
    private int duration;
    private final String name;

    public Course(String name, double price, int duration) {
        this.name = name;
        this.price = price;
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Course{" +
                "price=" + price +
                ", duration=" + duration +
                ", name='" + name + '\'' +
                '}';
    }

    public static Course getInstance() {
        String[] names = {"Java", "Python", "C++", "Node JS"};
        return new Course(
          names[(int)(Math.random() * names.length)],
                (int)((Math.random() * 4) + 1),
                (int)(Math.random() * 60000)
        );
    }



    public static List<Course> getInstance(int count) {
        ArrayList<Course> courses = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            courses.add(getInstance());
        }
        return courses;
     }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Double.compare(price, course.price) == 0 && duration == course.duration && Objects.equals(name, course.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, duration, name);
    }
}
