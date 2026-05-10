package com.example.myqrcodegenerator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.myqrcodegenerator.databinding.FragmentSecondBinding;
import com.example.myqrcodegenerator.ui.HistoryAdapter;
import com.example.myqrcodegenerator.ui.QrViewModel;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;
    private QrViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSecondBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(QrViewModel.class);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        HistoryAdapter adapter = new HistoryAdapter();
        binding.rvHistory.setAdapter(adapter);

        viewModel.getAllHistory().observe(getViewLifecycleOwner(), adapter::setHistoryList);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
