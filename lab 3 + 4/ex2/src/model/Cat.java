package model;

public class Cat implements Cloneable {
    private String name;
    private CatDetails details;

    public Cat(String name, CatDetails details) {
        this.name = name;
        this.details = details;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CatDetails getDetails() {
        return details;
    }

    public void setDetails(CatDetails details) {
        this.details = details;
    }


    @Override
    public Cat clone() {
        try {
            // Shallow copy
            Cat clone = (Cat) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", details=" + details +
                '}';
    }
}
