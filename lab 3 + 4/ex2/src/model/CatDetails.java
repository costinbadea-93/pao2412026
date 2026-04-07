package model;

public class CatDetails {
    private String color;
    private String age;

    public CatDetails(String color, String age) {
        this.color = color;
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public String getAge() {
        return age;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setAge(String age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "CatDetails{" +
                "color='" + color + '\'' +
                ", age='" + age + '\'' +
                '}';
    }
}
