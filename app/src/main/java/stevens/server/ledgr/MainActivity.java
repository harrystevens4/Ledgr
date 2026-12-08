package stevens.server.ledgr;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textview.MaterialTextView;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {
    private final ExecutorService threadPoolExecutor = Executors.newFixedThreadPool(3);
    @Override
    public void onCreate(Bundle savedInstance) {
        Context ctx = this;
        super.onCreate(savedInstance);
        this.setContentView(R.layout.main_activity_layout);
        //============ ledger transactions ============
        ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapter = this.ledgerListViewAdapterFactor();
        ListView ledgerListView = this.findViewById(R.id.ledgerListView);
        ledgerListView.setAdapter(ledgerListViewAdapter);
        //============ ledger transactions ============
        MaterialButton addPersonButton = this.findViewById(R.id.addPersonButton);
        addPersonButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dialog inputDialog = new Dialog(ctx);
                Log.d("MainActivity","creating dialog");
                inputDialog.setContentView(R.layout.add_person_dialog);
                TextInputEditText nameEntry = inputDialog.findViewById(R.id.addPersonDialogNameEntry);
                MaterialButton createButton = inputDialog.findViewById(R.id.addPersonDialogCreateButton);
                createButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String name = nameEntry.getText().toString();
                        threadPoolExecutor.submit(new AddPersonRunnable(ctx,name));
                        inputDialog.cancel();
                    }
                });
                inputDialog.create();
                inputDialog.show();
            }
        });
        //============ load all of the ui data ============
        populateUI();
    }
    private void populateUI() {
        PopulateLedgerRunnable populateLedgerRunnable = new PopulateLedgerRunnable(this);
        threadPoolExecutor.submit(populateLedgerRunnable);
    }
    private ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapterFactor() {
        return new ArrayAdapter<LedgerTransactionInfo>(this,R.layout.main_activity_ledger_list_view_item,R.id.ledgerListViewPayee) {
            @NonNull
            @Override
            public View getView(int position, View conververView, @NonNull ViewGroup parent){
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
