package stevens.server.toptab;

import androidx.room.Database;
import androidx.room.RoomDatabase;
@Database(version = 1,entities = {LedgerPerson.class, LedgerTransaction.class},exportSchema = false)
abstract public class LedgerDB extends RoomDatabase {
}
