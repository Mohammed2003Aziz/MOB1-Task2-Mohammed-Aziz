package com.example.mohammed;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SCROLL_STATE = "courses_scroll_state";

    private GridLayoutManager layoutManager;
    private Parcelable savedScrollState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            savedScrollState = savedInstanceState.getParcelable(KEY_SCROLL_STATE);
        }

        int spanCount = getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE
                ? 3 : 2;

        RecyclerView rvCourses = findViewById(R.id.rvCourses);
        layoutManager = new GridLayoutManager(this, spanCount);
        rvCourses.setLayoutManager(layoutManager);

        List<Course> courses = Arrays.asList(
                new Course(R.drawable.img1, "Architecture", "58"),
                new Course(R.drawable.img2, "Automotive", "30"),
                new Course(R.drawable.img3, "Biology", "90"),
                new Course(R.drawable.img4, "Business", "78"),
                new Course(R.drawable.img5, "Culinary", "118"),
                new Course(R.drawable.img6, "Ecology", "28"),
                new Course(R.drawable.img7, "Engineering", "67"),
                new Course(R.drawable.img8, "Fashion", "92"),
                new Course(R.drawable.img9, "Architecture", "58"),
                new Course(R.drawable.img10, "Film", "165"),
                new Course(R.drawable.img11, "Gaming", "37"),
                new Course(R.drawable.img12, "Geology", "290")
        );

        rvCourses.setAdapter(new CourseAdapter(courses));

        if (savedScrollState != null) {
            layoutManager.onRestoreInstanceState(savedScrollState);
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (layoutManager != null) {
            outState.putParcelable(KEY_SCROLL_STATE, layoutManager.onSaveInstanceState());
        }
    }
}