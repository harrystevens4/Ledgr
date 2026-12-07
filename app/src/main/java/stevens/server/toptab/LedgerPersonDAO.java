package stevens.server.toptab;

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
}
