package stevens.server.toptab;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao()
public interface LedgerTransactionDAO {
    @Query("SELECT * FROM transactions")
    public List<LedgerTransaction>getAllTransactions();
    @Insert
    public void addTransaction(LedgerTransaction t);
}
