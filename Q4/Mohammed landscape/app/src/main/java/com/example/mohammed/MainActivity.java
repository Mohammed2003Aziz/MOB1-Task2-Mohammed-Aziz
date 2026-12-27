package com.example.mohammed;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SCROLL_STATE = "rv_scroll_state";

    private RecyclerView rvAffirmations;
    private LinearLayoutManager layoutManager;
    private Parcelable savedScrollState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            savedScrollState = savedInstanceState.getParcelable(KEY_SCROLL_STATE);
        }

        rvAffirmations = findViewById(R.id.rvAffirmations);
        layoutManager = new LinearLayoutManager(this);
        rvAffirmations.setLayoutManager(layoutManager);

        List<Artwork> affirmations = Arrays.asList(
                new Artwork(R.drawable.img1, getString(R.string.affirmation_1_title), getString(R.string.affirmation_1_desc)),
                new Artwork(R.drawable.img2, getString(R.string.affirmation_2_title), getString(R.string.affirmation_2_desc)),
                new Artwork(R.drawable.img3, getString(R.string.affirmation_3_title), getString(R.string.affirmation_3_desc)),
                new Artwork(R.drawable.img4, getString(R.string.affirmation_3_title), getString(R.string.affirmation_3_desc))

        );

        ArtworkDetailsActivity adapter = new ArtworkDetailsActivity(affirmations);
        rvAffirmations.setAdapter(adapter);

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