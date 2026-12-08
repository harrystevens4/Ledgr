package stevens.server.ledgr;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface LedgerPersonDAO {
    @Query("SELECT * FROM people")
    public List<LedgerPerson> getAllPeople();
    @Insert
    public void insertPerson(LedgerPerson p);
    @Query("SELECT * FROM people WHERE person_id = :personId")
    public LedgerPerson getPersonById(long personId);
}
