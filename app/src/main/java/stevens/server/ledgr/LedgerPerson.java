package stevens.server.ledgr;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "people")
public class LedgerPerson {
    @PrimaryKey(autoGenerate = true) public long person_id;
    public String name;
}
