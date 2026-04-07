import functionainterfaces.MyFunctionalInterface;
import interfaces.DbConnection;
import interfaces.MySqlDbConnection;
import interfaces.OracleDbConnection;
import model.Cat;
import model.CatDetails;
import model.Dog;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) throws IOException {
        DbConnection dbCon1 = new MySqlDbConnection();
        DbConnection dbCon2 = new OracleDbConnection();

        dbCon1.connect();
        dbCon2.connect();


        //interfete marker -> Serializable(un camp marcat ca transient nu va fi serializat), Cloneable;
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("C:\\Users\\Costin Badea\\IdeaProjects\\ex_interfaces\\src\\model\\data.txt"));
        Dog dog = new Dog("Rex", 5);
        oos.writeObject(dog);

        CatDetails catDetails = new model.CatDetails("Siamese", "3");
        Cat cat1 = new Cat("Whiskers", catDetails);
        // shallow copy -> cat1 și cat2 referă același obiect CatDetails
        // deep copy -> cat1 și cat2 au propriile obiecte CatDetails, modificările la unul nu afectează celălalt
        Cat cat2 = cat1.clone();

        System.out.println(cat1);
        System.out.println(cat2);

        cat2.getDetails().setAge("10");

        System.out.println(cat1);
        System.out.println(cat2);


        List<Integer> list = List.of(1, 2, 3);
        Predicate<Integer> isEven = x -> x % 2 == 0;

        /**
         * predicate, bipredicate,supplier,consummer, unaryoperator, binaryoperator, function, bifunction
         */

        //orice variabila folosita in lambda este effectively final, adica nu poate fi modificata dupa ce a fost initializata

        list.stream()
//                .filter(isEven)
                .filter(x -> {
                  return   x % 2 == 0;
                })
                .forEach(e -> System.out.println(e));

        int count = 0; //atomicInteger
        Runnable r = () -> {
            //this -> this in Main class
            //count++;
        };

        MyFunctionalInterface myFunctionalInterface = new MyFunctionalInterface() {
            @Override
            public void m1() {
                //this -> this in MyFunctionalInterface
            }
        };


    }
}
