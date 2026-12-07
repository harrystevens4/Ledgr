package stevens.server.toptab;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "people")
public class LedgerPerson {
    @PrimaryKey(autoGenerate = true) public int person_id;
    public String name;
}
