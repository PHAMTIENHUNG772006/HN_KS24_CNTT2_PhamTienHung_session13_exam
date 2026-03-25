import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        try (

                Connection connection = DB_Connection.openConnection();

        ){
            CallableStatement callableStatement = connection.prepareCall("call sp_UpdateBalance(?,?)");
            PreparedStatement preparedStatement = connection.prepareStatement("select AccountId,Fullname,Balance from accounts where AccountId = ?");

            List<Account> list = new ArrayList<>();
            preparedStatement.setNString(1,"ACC01");
            ResultSet resultSet = preparedStatement.executeQuery();

            Account account = new Account(resultSet.getString(1), resultSet.getNString(2), resultSet.getDouble(3) );

            callableStatement.registerOutParameter(2, Types.DOUBLE);



        } catch (Exception e) {
            throw new RuntimeException(e);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}