package com.example.borrowu.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.example.borrowu.databinding.DialogRequestBinding;

public class RequestDialog extends DialogFragment {

    public interface OnSubmitListener {
        void onSubmit(String item, String duration, String location, boolean isUrgent);
    }

    private DialogRequestBinding binding;
    private final OnSubmitListener onSubmit;

    public RequestDialog(OnSubmitListener onSubmit) {
        this.onSubmit = onSubmit;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        binding = DialogRequestBinding.inflate(LayoutInflater.from(requireContext()));

        setupSpinner();

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle("렌탈 요청 등록")
                .setView(binding.getRoot())
                .setPositiveButton("등록하기", null)
                .setNegativeButton("취소", null)
                .create();

        dialog.setOnShowListener(dialogInterface -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                String item = binding.etItem.getText().toString().trim();
                String duration = binding.spinnerDuration.getSelectedItem().toString();
                String location = binding.etLocation.getText().toString().trim();
                boolean isUrgent = binding.switchUrgent.isChecked();

                if (item.isEmpty()) {
                    binding.etItem.setError("필요한 물건을 입력해주세요");
                    return;
                }

                if (location.isEmpty()) {
                    binding.etLocation.setError("현재 위치를 입력해주세요");
                    return;
                }

                onSubmit.onSubmit(item, duration, location, isUrgent);
                dismiss();
            });
        });

        return dialog;
    }

    private void setupSpinner() {
        String[] durations = new String[]{"30분", "1시간", "2시간", "3시간"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                durations
        );

        binding.spinnerDuration.setAdapter(adapter);
        binding.spinnerDuration.setSelection(1);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}