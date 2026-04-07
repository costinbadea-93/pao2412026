package interfaces;

public class OracleDbConnection implements DbConnection{

    @Override
    public void connect() {
        System.out.println("Connected to Oracle database.");
    }
}
