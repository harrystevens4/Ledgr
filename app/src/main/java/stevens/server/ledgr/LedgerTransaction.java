package stevens.server.ledgr;

import static androidx.room.ForeignKey.CASCADE;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "transactions",foreignKeys = {
        //TODO validate that CASCADE is the right thing to do here
        @ForeignKey(entity = LedgerPerson.class, parentColumns = "person_id", childColumns = "payee_id", onUpdate = CASCADE, onDelete = CASCADE),
        @ForeignKey(entity = LedgerPerson.class, parentColumns = "person_id", childColumns = "payer_id", onUpdate = CASCADE, onDelete = CASCADE)
})
public class LedgerTransaction {
    @PrimaryKey(autoGenerate = true) public int transaction_id;
    public int payee_id;
    public int payer_id;
    public int time;
    public int value;
    public String reference;
    public boolean pending;
}
