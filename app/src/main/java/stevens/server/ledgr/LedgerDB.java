package stevens.server.ledgr;

import androidx.room.Database;
import androidx.room.RoomDatabase;
@Database(version = 1,entities = {LedgerPerson.class, LedgerTransaction.class},exportSchema = false)
abstract public class LedgerDB extends RoomDatabase implements AutoCloseable {
    public static String LEDGER_DB_NAME = "ledger.db";
    public abstract LedgerPersonDAO ledgerPersonDAO();
    public abstract LedgerTransactionDAO ledgerTransactionDAO();
}
