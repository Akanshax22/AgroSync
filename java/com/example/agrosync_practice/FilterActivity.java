//package com.example.agrosync_practice;
//
//import android.annotation.SuppressLint;
//import android.os.AsyncTask;
//import android.os.Bundle;
//import android.os.Handler;
//import android.util.Log;
//import android.view.Menu;
//import android.view.MenuItem;
//import android.view.View;
//import android.view.WindowManager;
//import android.widget.AbsListView;
//import android.widget.EditText;
//import android.widget.ImageButton;
//import android.widget.ProgressBar;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.widget.Toolbar;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import org.json.JSONArray;
//import org.json.JSONObject;
//
//import java.io.InputStream;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Comparator;
//import java.util.List;
//import java.util.Objects;
//
//public class FilterActivity extends AppCompatActivity {
//    private GoiAdapter goiAdapter;
//    private RecyclerView recyclerView;
//    private List<GoiDetail> goiDetails;
//    private LinearLayoutManager linearLayoutManager;
//    private Toolbar toolbar;
//    private ProgressBar progressBar;
//    private ProgressBar progressBar2;
//    private  Boolean isScrolling=false;
//    int currentItem, totalItem, scrolledItem;
//    int offset=20;
//    private EditText searchText;
//    private ImageButton searchButton;
//    private String text = null;
//
//    protected void onCrete(Bundle savedInstanceState){
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_filter);
//        FilterActivity.this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
//
//        toolbar = findViewById(R.id.BarLayout);
//        setSupportActionBar(toolbar);
//        Objects.requireNonNull(getSupportActionBar()).setTitle("Market Prices");
//
//        progressBar = findViewById(R.id.progressBar2);
//        progressBar2 = findViewById(R.id.progressBar3);
//        progressBar.setVisibility(View.GONE);
//        progressBar2.setVisibility(View.GONE);
//
//        recyclerView =findViewById(R.id.recyclerView);
//        goiDetails = new ArrayList<>();
//        linearLayoutManager = new LinearLayoutManager(this);
//        goiAdapter = new GoiAdapter(FilterActivity.this,goiDetails);
//
//        recyclerView.setHasFixedSize(true);
//        recyclerView.setLayoutManager(linearLayoutManager);
//        recyclerView.setAdapter(goiAdapter);
//
//        searchText=findViewById(R.id.searchByDistrict);
//        searchButton =findViewById(R.id.searchButton);
//
//        searchText.requestFocus();
//        try{
//            searchButton.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    progressBar2.setVisibility(View.VISIBLE);
//                    text = String.valueOf(searchText.getText());
//                    offset=20;
//                    DownloadTask task = new DownloadTask();
//                    task.execute("https://api.data.gov.in/resource/9ef84268-d588-465a-a308-a864a43d0070?api-key=579b464db66ec23bdd000001cdd3946e44ce4aad7209ff7b23ac571b&format=json&offset=0&limit=20");
//
//                }
//            });
//            loadData();
//        }
//        catch (Exception e){
//            e.printStackTrace();
//    }
//    }
//
//    @SuppressLint("StaticFieldLeak")
//    public class DownloadTask extends AsyncTask<String, Void , String> {
//        @Override
//        protected String doInBackground(String... urls){
//            URL url;
//            HttpURLConnection urlConnection=null;
//            String result = "";
//            try{
//                url = new URL(urls[0]);
//                urlConnection = (HttpURLConnection)url.openConnection();
//                InputStream inputStream = urlConnection.getInputStream();
//                InputStreamReader reader = new InputStreamReader(inputStream);
//                int data = reader.read();
//                while (data!=1){
//                    char current = (char)data;
//                    result+=current;
//                    data=reader.read();
//                }
//                return  result;
//            }
//            catch (Exception e){
//                e.printStackTrace();
//                return null;
//            }
//        }
//
//        @Override
//        protected void onPostExecute(String s) {
//            super.onPostExecute(s);
//            if (s!=null){
//                try{
//                    JSONObject jsonObject = new JSONObject(s);
//                    String records = "";
//                    records = jsonObject.getString("records");
//                    JSONArray arr = new JSONArray(records);
//                    for(int i=0; i<arr.length(); i++){
//                        JSONObject part = arr.getJSONObject(i);
//                        GoiDetail details = new GoiDetail();
//                        details.setGroceryName(part.getString("commodity"));
//                        details.setGroceryPlace(part.getString("district")+","+part.getString("state"));
//                        details.setGroceryPrice(part.getString("modal_price"));
//                        details.setGroceryTime(Long.valueOf(part.getString("timestamp")));
//
//                        Log.i("WorkingAPI", part.getString("District"));
//                        goiDetails.add(details);
//                    }
//                    goiAdapter = new GoiAdapter(FilterActivity.this, goiDetails);
//                    goiAdapter.notifyDataSetChanged();
//                    recyclerView.setAdapter(goiAdapter);
//                    if (totalItem ==(currentItem+scrolledItem))
//                    recyclerView.scrollToPosition(totalItem - currentItem+1);
//                    progressBar.setVisibility(View.GONE);
//                }
//                catch(Exception e){
//                    e.printStackTrace();
//                }
//            }
//            else {
//                Toast.makeText(FilterActivity.this, "Try Again", Toast.LENGTH_SHORT).show();
//            }
//            progressBar2.setVisibility(View.GONE);
//            if(goiDetails.isEmpty()){
//                Toast.makeText(FilterActivity.this, "Data not fetched...Enter first letter Capital always", Toast.LENGTH_LONG).show();
//            }
//        }
//    }
//    private void loadData(){
//        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
//            @Override
//            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
//                super.onScrollStateChanged(recyclerView, newState);
//                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL){
//                    isScrolling = true;
//                }
//            }
//            @Override
//            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy){
//                super.onScrolled(recyclerView, dx ,dy);
//                currentItem = linearLayoutManager.getChildCount();
//                totalItem = linearLayoutManager.getItemCount();
//                scrolledItem = linearLayoutManager.findFirstVisibleItemPosition();
//                if(isScrolling && (currentItem+scrolledItem)==totalItem){
//                    isScrolling = false;
//                    progressBar.setVisibility(View.VISIBLE);
//                    fetchData();
//                }
//            }
//        });
//    }
//    private void fetchData(){
//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                try{
//                    FilterActivity.DownloadTask task = new FilterActivity.DownloadTask();
//                    task.execute("https://api.data.gov.in/resource/9ef84268-d588-465a-a308-a864a43d0070?api-key=579b464db66ec23bdd000001cdd3946e44ce4aad7209ff7b23ac571b&format=json&offset=0&limit=20");
//                    offset+=20;
//                }
//                catch(Exception e){
//                    e.printStackTrace();
//                }
//            }
//        },5000);
//    }
//
//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        super.onCreateOptionsMenu(menu);
//        getMenuInflater().inflate(R.menu.mainmenu,menu);
//        return true;
//    }
//
//    public boolean onOptionItemSelected(@NonNull MenuItem item){
//        super.onOptionsItemSelected(item);
//       if(item.getItemId()==R.id.sortByPrice){
//           if(goiDetails.isEmpty()){
//               Toast.makeText(this, "No data for sorting", Toast.LENGTH_SHORT).show();
//           }
//           else{
//               Collections.sort(goiDetails, new Comparator<GoiDetail>() {
//                   @Override
//                   public int compare(GoiDetail g1, GoiDetail o2) {
//                       return Integer.valueOf(g1.getGroceryPrice()).compareTo(Integer.valueOf(o2.getGroceryPrice()));
//                   }
//               });
//               goiAdapter.notifyDataSetChanged();
//           }
//       }
//       else if(item.getItemId()==R.id.sortByDate){
//           if(goiDetails.isEmpty()){
//               Toast.makeText(this, "No data available", Toast.LENGTH_SHORT).show();
//           }
//           else{
//               Collections.sort(goiDetails, new Comparator<GoiDetail>() {
//                   @Override
//                   public int compare(GoiDetail g1, GoiDetail o2) {
//                       return Integer.compare(Math.toIntExact(g1.getGroceryTime()),Math.toIntExact(o2.getGroceryTime()));
//                   }
//               });
//               goiAdapter.notifyDataSetChanged();
//           }
//       }
//       else if (item.getItemId()==android.R.id.home) {
//           finish();
//       }
//       return true;
//    }
//}
//
package com.example.agrosync_practice;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class FilterActivity extends AppCompatActivity {
    private GoiAdapter goiAdapter;
    private RecyclerView recyclerView;
    private List<GoiDetail> goiDetails;
    private ProgressBar progressBar2;
    private EditText searchText;
    private ImageButton searchButton;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter);
        Toolbar toolbar = findViewById(R.id.BarLayout);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Filter Market Prices");

        progressBar2 = findViewById(R.id.progressBar2);
        progressBar2.setVisibility(View.GONE);

        recyclerView = findViewById(R.id.recyclerView);
        goiDetails = new ArrayList<>();
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        goiAdapter = new GoiAdapter(FilterActivity.this, goiDetails);
        recyclerView.setAdapter(goiAdapter);

        searchText = findViewById(R.id.searchByMarket);
        searchButton = findViewById(R.id.searchButton);

        searchButton.setOnClickListener(v -> {
            progressBar2.setVisibility(View.VISIBLE);
            String filterText = searchText.getText().toString();
            filterData(filterText);
        });
    }

    private void filterData(String filterText) {
        List<GoiDetail> filteredList = new ArrayList<>();
        try {
            String jsonString = readJsonFromRaw();
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                if (obj.getString("Market").equalsIgnoreCase(filterText)) {
                    GoiDetail detail = new GoiDetail();
                    detail.setGroceryName(obj.getString("Commodity"));
                    detail.setGroceryPlace(obj.getString("Market"));
                    detail.setGroceryPrice(String.valueOf(obj.getInt("Modal Price")));
                    detail.setGroceryMinPrice(String.valueOf(obj.getInt("Min Price")));
                    detail.setGroceryMaxPrice(String.valueOf(obj.getInt("Max Price")));
                    detail.setGroceryDate(obj.getString("Arrival_Date"));
                    filteredList.add(detail);
                }
            }
            goiDetails.clear();
            goiDetails.addAll(filteredList);
            goiAdapter.notifyDataSetChanged();
            progressBar2.setVisibility(View.GONE);
            if (filteredList.isEmpty()) {
                Toast.makeText(this, "No data found for " + filterText, Toast.LENGTH_LONG).show();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private String readJsonFromRaw() {
        StringBuilder builder = new StringBuilder();
        try {
            InputStream in = getResources().openRawResource(R.raw.markets);
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return builder.toString();
    }
}

