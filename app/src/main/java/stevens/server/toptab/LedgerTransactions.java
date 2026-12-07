package stevens.server.toptab;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transactions")
public class LedgerTransactions {
    @PrimaryKey(autoGenerate = true) public int transaction_id;
    public int payee_id;
    public int payer_id;
    public int time;
    public String reference;
    public boolean pending;
}
