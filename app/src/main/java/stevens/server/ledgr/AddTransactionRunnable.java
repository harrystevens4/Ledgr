package stevens.server.ledgr;

import android.content.Context;

public class AddTransactionRunnable implements Runnable {
    final private Context context;
    final private LedgerTransaction transaction;
    public AddTransactionRunnable(Context context, LedgerTransaction transaction){
        this.context = context;
        this.transaction = transaction;
    }
    @Override
    public void run() {
        LedgerDB ledgerDB = LedgerDB.ledgerDBSingletonFactory(context);
        ledgerDB.ledgerTransactionDAO().addTransaction(transaction);
    }
}
