package stevens.server.ledgr;
import android.app.Activity;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.room.Room;

public class PopulateLedgerRunnable implements Runnable {
    private final Activity context;
    public PopulateLedgerRunnable(Activity context){
        this.context = context;
    }
    @NonNull
    @Override
    public void run() {
        ListView ledgerListView = context.findViewById(R.id.ledgerListView);
        ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapter = (ArrayAdapter<LedgerTransactionInfo>) ledgerListView.getAdapter();
        LedgerDB ledgerDB = LedgerDB.ledgerDBSingletonFactory(context);
        LedgerTransactionDAO transactionDAO = ledgerDB.ledgerTransactionDAO();
        LedgerPersonDAO personDAO = ledgerDB.ledgerPersonDAO();
        ledgerListViewAdapter.clear();
        LedgerTransaction newTransaction = new LedgerTransaction();
        newTransaction.payee_id = 0;
        newTransaction.payer_id = 0;
        newTransaction.value = 67;
        assert transactionDAO != null;
        try {
            transactionDAO.addTransaction(newTransaction);
        } catch (Exception e) {
            Log.e("PopulateLedgerRunnable","exception adding transaction: "+e);
        }
        for (LedgerTransaction transaction : transactionDAO.getAllTransactions()) {
            Log.d("PopulateLedgerRunnable","adding john smith");
            LedgerTransactionInfo transactionInfo = new LedgerTransactionInfo();
            transactionInfo.payeeName = "john smith";
            transactionInfo.amount = transaction.value;
            transactionInfo.ref = transaction.reference;
            transactionInfo.payeeName = personDAO.getPersonById(transaction.payee_id).name;
            transactionInfo.payerName = personDAO.getPersonById(transaction.payer_id).name;
            transactionInfo.pending = transaction.pending;
            ledgerListViewAdapter.add(transactionInfo);
        }
    }
}
