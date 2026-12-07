package stevens.server.ledgr;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.room.Room;

public class MainActivity extends Activity {
    static LedgerDB ledgerDBSingletonInstance = null;
    LedgerDB ledgerDBSingletonFactory() {
        if (ledgerDBSingletonInstance != null) {
            return ledgerDBSingletonInstance;
        } else {
            return Room.databaseBuilder(this.getApplicationContext(),LedgerDB.class,LedgerDB.LEDGER_DB_NAME)
                    .build();
        }

    }
    @Override
    public void onCreate(Bundle savedInstance) {
        Context ctx = this;
        super.onCreate(savedInstance);
        this.setContentView(R.layout.main_activity_layout);
        ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapter = this.ledgerListViewAdapterFactor();
        ListView ledgerListView = this.findViewById(R.id.ledgerListView);
        ledgerListView.setAdapter(ledgerListViewAdapter);
        populateUI();
    }
    private void populateUI() {
        ListView ledgerListView = this.findViewById(R.id.ledgerListView);
        ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapter = (ArrayAdapter<LedgerTransactionInfo>) ledgerListView.getAdapter();
        LedgerDB ledgerDB = this.ledgerDBSingletonFactory();
        LedgerTransactionDAO transactionDAO = ledgerDB.ledgerTransactionDAO();
        ledgerListViewAdapter.clear();
        LedgerTransaction newTransaction = new LedgerTransaction();
        newTransaction.payee_id = 0;
        newTransaction.payer_id = 0;
        newTransaction.value = 67;
        transactionDAO.addTransaction(newTransaction);
        for (LedgerTransaction transaction : transactionDAO.getAllTransactions()) {
            LedgerTransactionInfo transactionInfo = new LedgerTransactionInfo();
            transactionInfo.payeeName = "john smith";
            ledgerListViewAdapter.add(transactionInfo);
        }
    }
    private ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapterFactor() {
        return new ArrayAdapter<LedgerTransactionInfo>(this,R.layout.main_activity_ledger_list_view_item,R.id.ledgerListViewPayee) {
            @Override
            public View getView(int position, View conververView, ViewGroup parent){
                LedgerTransactionInfo transactionInfo = getItem(position);
                View listItemLayout;
                if (conververView != null) {
                    listItemLayout = conververView;
                } else {
                    listItemLayout = getLayoutInflater().inflate(R.layout.main_activity_ledger_list_view_item,parent,false);
                }
                TextView payeeTextView = listItemLayout.findViewById(R.id.ledgerListViewPayee);
                payeeTextView.setText(transactionInfo.payeeName);
                return listItemLayout;
            }
        };

    }
}

class LedgerTransactionInfo {
    public String payeeName;
    public String payerName;
    public int amount;
    public String ref;
}
