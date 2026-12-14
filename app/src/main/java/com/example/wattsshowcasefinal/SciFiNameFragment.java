//I had Sam send me his SciFiNameGenerator since I didnt have a working version of it
//(which is why it wasn't originally present)
//and then just kinda used the other fragments as a layout base for this one :thumbs up emoji:

package com.example.wattsshowcasefinal;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.wattsshowcasefinal.databinding.FragmentSciFiNameBinding;

public class SciFiNameFragment extends Fragment {

    private FragmentSciFiNameBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSciFiNameBinding.inflate(inflater, container, false);

        binding.btnGenerateSciFi.setOnClickListener(v -> generateSciFiName());
        binding.btnResetSciFi.setOnClickListener(v -> resetFields());

        return binding.getRoot();
    }

    private void generateSciFiName() {
        String firstName = binding.etFirstName.getText().toString().trim();
        String lastName = binding.etLastName.getText().toString().trim();
        String city = binding.etCity.getText().toString().trim();
        String school = binding.etSchool.getText().toString().trim();
        String pet = binding.etPet.getText().toString().trim();
        String food = binding.etFood.getText().toString().trim();

        if (TextUtils.isEmpty(firstName) || TextUtils.isEmpty(lastName) || TextUtils.isEmpty(city)
                || TextUtils.isEmpty(school) || TextUtils.isEmpty(pet) || TextUtils.isEmpty(food)) {
            Toast.makeText(requireContext(), "Please fill in all Sci-Fi info fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        String sciFiFirstName = capitalize(getStartChars(firstName, 2) + getEndChars(lastName, 2));
        String sciFiLastName = capitalize(getStartChars(city, 3) + getEndChars(school, 3));
        String sciFiOrigin = capitalize(getStartChars(pet, 2) + getEndChars(food, 2));

        String result = String.format("Greetings %s %s from Planet %s!", sciFiFirstName, sciFiLastName, sciFiOrigin);

        binding.tvSciFiResult.setText(result);
        binding.cardSciFiResult.setVisibility(View.VISIBLE);
    }
    private void resetFields() {
        binding.etFirstName.setText("");
        binding.etLastName.setText("");
        binding.etCity.setText("");
        binding.etSchool.setText("");
        binding.etPet.setText("");
        binding.etFood.setText("");
        binding.cardSciFiResult.setVisibility(View.GONE);
    }

    private String getStartChars(String input, int count) {
        if (input.length() <= count) return input;
        return input.substring(0, count);
    }

    private String getEndChars(String input, int count) {
        if (input.length() <= count) return input;
        return input.substring(input.length() - count);
    }

    private String capitalize(String text) {
        if (TextUtils.isEmpty(text)) return "";
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}