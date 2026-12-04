package br.com.zenon;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class TransactionaSQLRepository implements TransactionRepository {
    @Override
    public Optional<Transaction> findByClientName(String name) {

        String sql = """
                select
                    amount,
                    id,
                    is_flagged_fraud,
                    is_fraud,
                    name_origin,
                    name_recipient,
                    new_balance_origin,
                    new_balance_recipient,
                    old_balance_origin,
                    old_balance_recipient,
                    step,
                    type
                from zenon_frauds.transactions
                where name_origin = ? 
                 """;

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, name);

            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()) {
                    IO.println(rs.getString("name_origin"));
                    Transaction transaction = mapResultSetToTransaction(rs);
                    Optional.of(transaction);
                }else {
                    IO.println("NAO ENCONTRADO");
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    @Override
    public void save(Transaction transaction) {
        String sql = """
                insert into transactions(
                    step,
                    type,
                    amount,
                    name_origin,
                    old_balance_origin,
                    new_balance_origin,
                    name_recipient,
                    old_balance_recipient,
                    new_balance_recipient,
                    is_fraud,
                    is_flagged_fraud)
                values(?,?,?,?,?,?,?,?,?,?,?)
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, transaction.step());
            ps.setString(2, transaction.type().name());
            ps.setBigDecimal(3, transaction.amount());

            ps.setString(4, transaction.origin().name());
            ps.setBigDecimal(5, transaction.origin().oldBalance());
            ps.setBigDecimal(6, transaction.origin().newBalance());

            ps.setString(7, transaction.recipient().name());
            ps.setBigDecimal(8, transaction.recipient().oldBalance());
            ps.setBigDecimal(9, transaction.recipient().newBalance());

            ps.setBoolean(10, transaction.isFraud());
            ps.setBoolean(11, transaction.isFlaggedFraud());


            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar nova transacao",e);
        }


    }

    private Transaction mapResultSetToTransaction(ResultSet rs) {
        try {
            int step = rs.getInt("step");
            TransactionType type = TransactionType.valueOf(rs.getString("type"));
            BigDecimal amount = rs.getBigDecimal("amount");

            String originName = rs.getString("name_origin");
            BigDecimal originOldBalance = rs.getBigDecimal("old_balance_origin");
            BigDecimal originNewBalance = rs.getBigDecimal("new_balance_origin");
            TransactionCustomer origin = new TransactionCustomer(originName, originOldBalance, originNewBalance);

            String recipientName = rs.getString("name_recipient");
            BigDecimal recipientOldBalance = rs.getBigDecimal("old_balance_recipient");
            BigDecimal recipientNewBalance = rs.getBigDecimal("new_balance_recipient");
            TransactionCustomer recipient = new TransactionCustomer(recipientName, recipientOldBalance, recipientNewBalance);

            boolean isFraud = rs.getBoolean("is_fraud");
            boolean isFlaggedFraud = rs.getBoolean("is_flagged_fraud");

            return new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud);

        }catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
