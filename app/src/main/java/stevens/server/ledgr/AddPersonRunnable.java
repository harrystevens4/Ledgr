package stevens.server.ledgr;

import android.content.Context;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class AddPersonRunnable implements Runnable {
    private final Context context;
    private final String name;
    public AddPersonRunnable(Context context, String name) {
        this.context = context;
        this.name = name;
    }
    @Override
    public void run() {
        LedgerDB ledgerDB = LedgerDB.ledgerDBSingletonFactory(context);
        LedgerPersonDAO personDAO = ledgerDB.ledgerPersonDAO();
        LedgerPerson person = new LedgerPerson();
        person.name = name;
        personDAO.insertPerson(person);
    }
}
