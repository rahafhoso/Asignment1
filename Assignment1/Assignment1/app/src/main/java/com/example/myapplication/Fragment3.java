package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

public class Fragment3 extends Fragment {

    TextView tvResult;
    CheckBox checkBoxConfirm;
    Button buttonFinish;

    OnFragment3Listener listener;

    public interface OnFragment3Listener {
        void onCheckboxChanged(boolean isChecked);
    }

    public Fragment3() {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        listener = (OnFragment3Listener) context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_3, container, false);

        tvResult = view.findViewById(R.id.tvResult);
        checkBoxConfirm = view.findViewById(R.id.checkBoxConfirm);
        buttonFinish = view.findViewById(R.id.buttonFinish);

        if (getArguments() != null) {
            String name = getArguments().getString("name");
            tvResult.setText("Hello " + name);
        }

        buttonFinish.setEnabled(false);
        buttonFinish.setText("Continue");

        checkBoxConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            listener.onCheckboxChanged(isChecked);

            if (isChecked) {
                buttonFinish.setEnabled(true);
                buttonFinish.setText("Finish");
            } else {
                buttonFinish.setEnabled(false);
                buttonFinish.setText("Continue");
            }
        });

        return view;
    }
}