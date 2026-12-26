package com.example.courseslist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.courseslist.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    private ArrayList<Course> courses = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        courses.add(new Course(R.drawable.image1, "Architecture", 58));
        courses.add(new Course(R.drawable.image2, "Automotive", 30));
        courses.add(new Course(R.drawable.image3, "Biology", 90));
        courses.add(new Course(R.drawable.image4, "Crafts", 121));
        courses.add(new Course(R.drawable.image5, "Business", 78));
        courses.add(new Course(R.drawable.image6, "Culinary", 118));
        courses.add(new Course(R.drawable.image7, "Design", 423));
        courses.add(new Course(R.drawable.image8, "Ecology", 28));
        courses.add(new Course(R.drawable.image9, "Engineering", 67));
        courses.add(new Course(R.drawable.image10, "Fashion", 92));
        courses.add(new Course(R.drawable.image11, "Finance", 100));
        courses.add(new Course(R.drawable.image12, "Film", 165));
        courses.add(new Course(R.drawable.image13, "Gaming", 37));
        courses.add(new Course(R.drawable.image14, "Geology", 290));

        CourseAdapter adapter = new CourseAdapter(this, courses);
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
    }
}
