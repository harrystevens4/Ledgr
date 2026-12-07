package stevens.server.toptab;

import android.app.Activity;
import android.content.Context;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import kotlin.LateinitKt;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle savedInstance) {
        Context ctx = this;
        super.onCreate(savedInstance);
        this.setContentView(R.layout.main_activity_layout);
        ArrayAdapter ledgerListViewAdapter = this.ledgerListViewAdapterFactor();
        ListView ledgerListView = this.findViewById(R.id.ledgerListView);
        ledgerListView.setAdapter(ledgerListViewAdapter);
    }
    public void populateUI() {
        ListView ledgerListView = this.findViewById(R.id.ledgerListView);
        ArrayAdapter legerListViewAdapter = (ArrayAdapter) ledgerListView.getAdapter();
    }
    public ArrayAdapter ledgerListViewAdapterFactor() {
        return new ArrayAdapter<String>(this,R.layout.main_activity_ledger_list_view_item,R.id.ledgerListViewPayee) {
            @Override
            public View getView(int position, View conververView, ViewGroup parent){
                View listItemLayout;
                if (conververView != null) {
                    listItemLayout = conververView;
                } else {
                    listItemLayout = getLayoutInflater().inflate(R.layout.main_activity_ledger_list_view_item,parent,false);
                }
                TextView payeeTextView = listItemLayout.findViewById(R.id.ledgerListViewPayee);
                payeeTextView.setText("pluh");
                return listItemLayout;
            }
        };

    }
}
