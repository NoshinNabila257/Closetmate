package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {

    LinearLayout homeNav, wardrobeNav;
    LinearLayout uploadBox, saveBtn;

    TextView categoryBtn, menBtn, womenBtn,
            childBtn, elderBtn,
            itemDetailsBtn, discardBtn;
    TextView fabricText;

    ImageView uploadImage;

    // টপ প্রোফাইল বাটনের ভ্যারিয়েবল
    ImageView topAddProfileBtn;

    String selectedCategory="";
    String selectedFor="";
    String fabric="";
    String color="";
    String origin="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        // ভিউসমূহ আইডি দ্বারা খুঁজে নেওয়া
        topAddProfileBtn = findViewById(R.id.topAddProfileBtn);
        uploadBox=findViewById(R.id.uploadBox);
        uploadImage=findViewById(R.id.uploadImage);

        categoryBtn=findViewById(R.id.categoryBtn);

        menBtn=findViewById(R.id.menBtn);
        womenBtn=findViewById(R.id.womenBtn);
        childBtn=findViewById(R.id.childBtn);
        elderBtn=findViewById(R.id.elderBtn);

        itemDetailsBtn=findViewById(R.id.itemDetailsBtn);

        saveBtn=findViewById(R.id.saveBtn);

        discardBtn=findViewById(R.id.discardBtn);

        fabricText=findViewById(R.id.fabricText);

        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);

        // =========================================================
        // ITEM DETAILS জাস্ট এইখানে ফোর্স ফোকাস ও ক্লিক অ্যাকশন অ্যাড করা হলো
        // =========================================================
        if (itemDetailsBtn != null) {
            itemDetailsBtn.setClickable(true);
            itemDetailsBtn.setFocusable(true);

            itemDetailsBtn.setOnClickListener(v -> {
                String[] items = {"Cotton", "Silk", "Linen", "Denim"};

                AlertDialog.Builder b = new AlertDialog.Builder(this);
                b.setTitle("Select Fabric Type");
                b.setItems(items, (d, i) -> {
                    fabric = items[i];
                    color = "Blue";
                    origin = "Bangladesh";

                    if (fabricText != null) {
                        fabricText.setText(fabric + " | " + color + " | " + origin);
                    } else if (itemDetailsBtn instanceof TextView) {
                        ((TextView) itemDetailsBtn).setText("✔ " + fabric + " | " + color + " | " + origin);
                    }

                    Toast.makeText(this, "Details Selected: " + fabric, Toast.LENGTH_SHORT).show();
                });
                b.show();
            });
        }
        // =========================================================

        // টপ প্রোফাইল বাটনে ক্লিক করলে SettingsActivity ওপেন হবে
        if (topAddProfileBtn != null) {
            topAddProfileBtn.setOnClickListener(v ->
                    startActivity(new Intent(AddActivity.this, SettingsActivity.class))
            );
        }

        homeNav.setOnClickListener(v ->
                startActivity(new Intent(
                        AddActivity.this,
                        DashboardActivity.class)));

        wardrobeNav.setOnClickListener(v ->
                startActivity(new Intent(
                        AddActivity.this,
                        WardrobeActivity.class)));

        uploadBox.setOnClickListener(v -> {
            Intent i=new Intent(Intent.ACTION_PICK,
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(i,1);
        });

        categoryBtn.setOnClickListener(v -> {
            String[] cat={"Shirt","Pant","Saree","Kurti","Panjabi"};

            AlertDialog.Builder b=new AlertDialog.Builder(this);

            b.setItems(cat,(d,i)->{
                selectedCategory=cat[i];
                categoryBtn.setText("✔ "+cat[i]);

                if(cat[i].equals("Shirt"))
                    uploadImage.setImageResource(R.drawable.shirt);

                else if(cat[i].equals("Pant"))
                    uploadImage.setImageResource(R.drawable.pant);

                else if(cat[i].equals("Saree"))
                    uploadImage.setImageResource(R.drawable.saree);

                else if(cat[i].equals("child_wear"))
                    uploadImage.setImageResource(R.drawable.child_wear);

                else if(cat[i].equals("Panjabi"))
                    uploadImage.setImageResource(R.drawable.panjabi);
            });

            b.show();
        });

        menBtn.setOnClickListener(v -> {
            selectedFor="Men";
            uploadImage.setImageResource(R.drawable.shirt);

            menBtn.setBackgroundColor(0xFF4CAF50);
            womenBtn.setBackgroundColor(0xFFC5E1A5);
            childBtn.setBackgroundColor(0xFFBBDEFB);
            elderBtn.setBackgroundColor(0xFFFFE0B2);
        });

        womenBtn.setOnClickListener(v -> {
            selectedFor="Women";
            uploadImage.setImageResource(R.drawable.saree);

            womenBtn.setBackgroundColor(0xFF4CAF50);
            menBtn.setBackgroundColor(0xFFFFCDD2);
            childBtn.setBackgroundColor(0xFFBBDEFB);
            elderBtn.setBackgroundColor(0xFFFFE0B2);
        });

        childBtn.setOnClickListener(v -> {
            selectedFor="Child";
            uploadImage.setImageResource(R.drawable.child_wear);

            childBtn.setBackgroundColor(0xFF4CAF50);
            menBtn.setBackgroundColor(0xFFFFCDD2);
            womenBtn.setBackgroundColor(0xFFC5E1A5);
            elderBtn.setBackgroundColor(0xFFFFE0B2);
        });

        elderBtn.setOnClickListener(v -> {
            selectedFor="Elder";
            uploadImage.setImageResource(R.drawable.panjabi);

            elderBtn.setBackgroundColor(0xFF4CAF50);
            menBtn.setBackgroundColor(0xFFFFCDD2);
            womenBtn.setBackgroundColor(0xFFC5E1A5);
            childBtn.setBackgroundColor(0xFFBBDEFB);
        });

        saveBtn.setOnClickListener(v -> {
            SharedPreferences sp=
                    getSharedPreferences("Wardrobe",
                            MODE_PRIVATE);

            SharedPreferences.Editor e=sp.edit();

            e.putString("category",selectedCategory);
            e.putString("for",selectedFor);
            e.putString("fabric",fabric);

            e.apply();

            Toast.makeText(this,
                    "Saved to Wardrobe",
                    Toast.LENGTH_SHORT).show();

            startActivity(new Intent(
                    AddActivity.this,
                    WeatherActivity.class));
        });

        discardBtn.setOnClickListener(v -> {
            SharedPreferences sp=
                    getSharedPreferences("Draft",
                            MODE_PRIVATE);

            SharedPreferences.Editor e=sp.edit();

            e.putString("draft","saved");

            e.apply();

            Toast.makeText(this,
                    "Draft Saved",
                    Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    Intent data){
        super.onActivityResult(
                requestCode,resultCode,data);

        if(requestCode==1 &&
                resultCode==RESULT_OK){
            Uri image=data.getData();
            uploadImage.setImageURI(image);
        }
    }
}