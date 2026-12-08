package stevens.server.ledgr;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
@Database(version = 1,entities = {LedgerPerson.class, LedgerTransaction.class},exportSchema = false)
abstract public class LedgerDB extends RoomDatabase implements AutoCloseable {
    public static String LEDGER_DB_NAME = "ledger.db";
    public abstract LedgerPersonDAO ledgerPersonDAO();
    public abstract LedgerTransactionDAO ledgerTransactionDAO();

    static LedgerDB ledgerDBSingletonInstance = null;
    static LedgerDB ledgerDBSingletonFactory(Context context) {
        if (ledgerDBSingletonInstance != null) {
            return ledgerDBSingletonInstance;
        } else {
            return Room.databaseBuilder(context.getApplicationContext(),LedgerDB.class,LedgerDB.LEDGER_DB_NAME)
                    .build();
        }
    }
}
