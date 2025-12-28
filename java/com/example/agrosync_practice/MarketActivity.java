//package com.example.agrosync_practice;
//
//
//import android.annotation.SuppressLint;
//import android.content.Intent;
//import android.os.AsyncTask;
//import android.os.Bundle;
//import android.os.Handler;
//import android.util.Log;
//import android.view.Menu;
//import android.view.MenuItem;
//import android.view.View;
//import android.view.WindowManager;
//import android.widget.AbsListView;
//import android.widget.ProgressBar;
//
//import androidx.annotation.NonNull;
//import androidx.appcompat.app.ActionBar;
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
//import java.util.List;
//
//
//public class MarketActivity extends AppCompatActivity {
//    private GoiAdapter goiAdapter;
//    private RecyclerView recyclerView;
//    private List<GoiDetail> goiDetails;
//    private LinearLayoutManager linearLayoutManager;
//    private Toolbar toolbar;
//    private ProgressBar progressBar;
//    private  Boolean isScrolling=false;
//    int currentItem, totalItem, scrolledItem;
//    int offset=20;
//
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_market);
//
//        MarketActivity.this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
//        recyclerView =findViewById(R.id.recyclerView);
//        goiDetails = new ArrayList<>();
//        linearLayoutManager = new LinearLayoutManager(this);
//        goiAdapter = new GoiAdapter(MarketActivity.this,goiDetails);
//        progressBar = findViewById(R.id.progressBar);
//        progressBar.setVisibility(View.GONE);
//
//        recyclerView.setHasFixedSize(true);
//        recyclerView.setLayoutManager(linearLayoutManager);
//        recyclerView.setAdapter(goiAdapter);
//
//        toolbar = findViewById(R.id.BarLayout);
//        setSupportActionBar(toolbar);
//        ActionBar actionBar = getSupportActionBar();
//        actionBar.setTitle("Market Prices");
//
//        try{
//            DownloadTask task = new DownloadTask();
//            task.execute("https://api.data.gov.in/resource/9ef84268-d588-465a-a308-a864a43d0070?api-key=579b464db66ec23bdd000001cdd3946e44ce4aad7209ff7b23ac571b&format=json&offset=0&limit=20");
//            System.out.println("Reached on line 72");
//        }
//        catch(Exception e){
//            e.printStackTrace();
//        }
//        loadData();
//        System.out.println("Reached on line 78");
//    }
//
//    @SuppressLint("StaticFieldLeak")
//    public class DownloadTask extends AsyncTask<String, Void , String>{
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
//                while (data != -1) {
//                    char current = (char) data;
//                    result += current;
//                    data = reader.read();
//                }
//                System.out.println("Printing result"+ result);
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
//                        Log.i("WorkingAPI", part.getString("district"));
//                        goiDetails.add(details);
//                    }
//                    goiAdapter = new GoiAdapter(MarketActivity.this, goiDetails);
//                    goiAdapter.notifyDataSetChanged();
//                    recyclerView.setAdapter(goiAdapter);
//                    recyclerView.scrollToPosition(totalItem - currentItem+1);
//                    progressBar.setVisibility(View.GONE);
//                }
//                catch(Exception e){
//                    e.printStackTrace();
//                }
//            }
//            else {
//                try{
//                    DownloadTask task = new DownloadTask();
//                    task.execute("https://api.data.gov.in/resource/9ef84268-d588-465a-a308-a864a43d0070?api-key=579b464db66ec23bdd000001cdd3946e44ce4aad7209ff7b23ac571b&format=json&offset=0&limit=20");
//                }
//                catch(Exception e){
//                    e.printStackTrace();
//                }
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
//                    DownloadTask task = new DownloadTask();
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
//
//    public boolean onOptionItemSelected(@NonNull MenuItem item){
//        super.onOptionsItemSelected(item);
//        if(item.getItemId()==R.id.searchByDistrict){
//            Intent filterIntent = new Intent(MarketActivity.this, FilterActivity.class);
//            startActivity(filterIntent);
//        }
//        return true;
//    }
//}
package com.example.agrosync_practice;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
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

public class MarketActivity extends AppCompatActivity {
    private GoiAdapter goiAdapter;
    private RecyclerView recyclerView;
    private List<GoiDetail> goiDetails;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_market);

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.GONE);

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        goiDetails = new ArrayList<>();
        goiAdapter = new GoiAdapter(MarketActivity.this, goiDetails);
        recyclerView.setAdapter(goiAdapter);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setTitle("Market Prices");
        }

        loadMarketData();
    }

    private void loadMarketData() {
        try {
            String jsonString = readJsonFromRaw();
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                GoiDetail detail = new GoiDetail();
                detail.setGroceryName(obj.getString("Commodity"));
                detail.setGroceryPlace(obj.getString("Market"));
                detail.setGroceryPrice(String.valueOf(obj.getInt("Modal Price")));
                detail.setGroceryMinPrice(String.valueOf(obj.getInt("Min Price")));
                detail.setGroceryMaxPrice(String.valueOf(obj.getInt("Max Price")));
                detail.setGroceryDate(obj.getString("Arrival_Date"));
                goiDetails.add(detail);
            }
            goiAdapter.notifyDataSetChanged();
        } catch (JSONException e) {
            Log.e("MarketActivity", "Error parsing JSON", e);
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
            Log.e("MarketActivity", "Error reading JSON from raw", e);
        }
        return builder.toString();
    }
}

