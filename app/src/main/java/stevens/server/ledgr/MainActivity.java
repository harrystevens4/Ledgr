package stevens.server.ledgr;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textview.MaterialTextView;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {
    private final ExecutorService threadPoolExecutor = Executors.newFixedThreadPool(3);
    private LedgerPerson[] people = new LedgerPerson[0];
    @Override
    public void onCreate(Bundle savedInstance) {
        //============ initialise some stuff ============
        Context ctx = this;
        super.onCreate(savedInstance);
        this.setContentView(R.layout.main_activity_layout);
        this.updatePeopleList();
        //============ ledger transactions ============
        ArrayAdapter<LedgerTransactionInfo> ledgerListViewAdapter = this.ledgerListViewAdapterFactor();
        ListView ledgerListView = this.findViewById(R.id.ledgerListView);
        ledgerListView.setAdapter(ledgerListViewAdapter);
        //============ add person ============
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
        //============ add transaction ============
        MaterialButton addTransactionButton = this.findViewById(R.id.addTransactionButton);
        addTransactionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dialog inputDialog = new Dialog(ctx);
                Log.d("MainActivity","creating dialog");
                inputDialog.setContentView(R.layout.add_transaction_dialog);
                ArrayAdapter<LedgerPerson> personAdapter = new ArrayAdapter<LedgerPerson>(ctx,android.R.layout.simple_dropdown_item_1line,people){
                    @Override
                    public View getView(int position, View convertView, ViewGroup parent){
                        View listItemView;
                        if (convertView == null) {
                            listItemView = getLayoutInflater().inflate(android.R.layout.simple_dropdown_item_1line,parent,false);
                        } else {
                            listItemView = convertView;
                        }
                        TextView textView = listItemView.findViewById(android.R.id.text1);
                        LedgerPerson person = getItem(position);
                        textView.setText(person.name);
                        return listItemView;
                    }
                };
                Spinner payeeSpinner = inputDialog.findViewById(R.id.addTransactionPayeeSpinner);
                Spinner payerSpinner = inputDialog.findViewById(R.id.addTransactionPayerSpinner);
                TextInputEditText referenceInput = inputDialog.findViewById(R.id.addTransactionReferenceInput);
                TextInputEditText valueInput = inputDialog.findViewById(R.id.addTransactionAmountInput);
                MaterialCheckBox pendingCheckbox = inputDialog.findViewById(R.id.addTransactionPendingCheckbox);
                payeeSpinner.setAdapter(personAdapter);
                payerSpinner.setAdapter(personAdapter);
                MaterialButton createButton = inputDialog.findViewById(R.id.addTransactionCreateButton);
                createButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        LedgerTransaction transaction = new LedgerTransaction();
                        LedgerPerson payee = (LedgerPerson) payeeSpinner.getSelectedItem();
                        LedgerPerson payer = (LedgerPerson) payerSpinner.getSelectedItem();
                        transaction.payee_id = payee.person_id;
                        transaction.payer_id = payer.person_id;
                        transaction.reference = referenceInput.getText().toString();
                        transaction.value = (long)(Double.valueOf(valueInput.getText().toString()) * 100);
                        transaction.time = System.currentTimeMillis() / 1000L;
                        transaction.pending = pendingCheckbox.isChecked();
                        threadPoolExecutor.submit(new AddTransactionRunnable(ctx,transaction));
                        inputDialog.cancel();
                        updatePeopleList();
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

    private void updatePeopleList() {
        Context context = this;
        threadPoolExecutor.submit(new Runnable() {
            @Override
            public void run() {
                LedgerDB ledgerDB = LedgerDB.ledgerDBSingletonFactory(context);
                LedgerPersonDAO personDAO = ledgerDB.ledgerPersonDAO();
                people = personDAO.getAllPeople().toArray(new LedgerPerson[0]);
            }
        });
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
                TextView payerTextView = listItemLayout.findViewById(R.id.ledgerListViewPayer);
                CheckBox pendingCheckbox = listItemLayout.findViewById(R.id.ledgerListViewPending);
                TextView amountTextView = listItemLayout.findViewById(R.id.ledgerListViewAmount);
                TextView refTextView = listItemLayout.findViewById(R.id.ledgerListViewRef);
                payeeTextView.setText(transactionInfo.payeeName);
                payerTextView.setText(transactionInfo.payerName);
                pendingCheckbox.setChecked(transactionInfo.pending);
                amountTextView.setText("£"+(double)transactionInfo.amount/100d);
                refTextView.setText(transactionInfo.ref);
                return listItemLayout;
            }
        };

    }
}

class LedgerTransactionInfo {
    public String payeeName;
    public String payerName;
    public long amount;
    public String ref;
    public boolean pending;
}
