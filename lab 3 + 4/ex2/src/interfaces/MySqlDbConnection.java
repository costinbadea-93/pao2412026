package interfaces;

public class MySqlDbConnection implements DbConnection {

    @Override
    public void connect() {
        System.out.println("Connected to MySQL database.");
    }

}
