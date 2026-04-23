package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements Fragment2.OnFragment2Listener, Fragment3.OnFragment3Listener {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new Fragment1())
                .commit();
    }

    @Override
    public void onContinueClicked(String name) {
        Fragment3 fragment3 = new Fragment3();

        Bundle bundle = new Bundle();
        bundle.putString("name", name);
        fragment3.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment3)
                .commit();
    }

    @Override
    public void onCheckboxChanged(boolean isChecked) {
        // interface callback from Fragment3
    }
}