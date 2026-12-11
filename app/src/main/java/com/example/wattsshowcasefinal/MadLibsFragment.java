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

import com.example.wattsshowcasefinal.databinding.FragmentMadLibsBinding;

public class MadLibsFragment extends Fragment {

    private FragmentMadLibsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMadLibsBinding.inflate(inflater, container, false);

        binding.btnGenerateStory.setOnClickListener(v -> generateStory());
        binding.btnResetMadLibs.setOnClickListener(v -> resetFields());

        return binding.getRoot();
    }

    // !!!! MAD LIBS STORY GENERATOR !!!!
    private void generateStory() {
        // grab all the word inputs and mash 'em into a story yo
        String noun = binding.etNoun.getText().toString().trim();
        String verb = binding.etVerb.getText().toString().trim();
        String adjective = binding.etAdjective.getText().toString().trim();
        String place = binding.etPlace.getText().toString().trim();
        String animal = binding.etAnimal.getText().toString().trim();
        String celebrity = binding.etCelebrity.getText().toString().trim();

        if (TextUtils.isEmpty(noun) || TextUtils.isEmpty(verb) || TextUtils.isEmpty(adjective)
                || TextUtils.isEmpty(place) || TextUtils.isEmpty(animal) || TextUtils.isEmpty(celebrity)) {
            Toast.makeText(requireContext(), "Please fill in all word fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        String story = String.format(
                "One sunny afternoon in %s, %s was walking alongside a very %s %s. " +
                "Suddenly, out of nowhere, a giant %s %s right into the scene! " +
                "Together, %s and the %s saved the day and became legendary heroes across %s!",
                place, celebrity, adjective, animal, noun, verb, celebrity, animal, place
        );

        binding.tvStoryResult.setText(story);
        binding.cardStoryResult.setVisibility(View.VISIBLE);
    }

    // !!!! RESET INPUT FIELDS !!!!
    private void resetFields() {
        // clears out all text boxes
        binding.etNoun.setText("");
        binding.etVerb.setText("");
        binding.etAdjective.setText("");
        binding.etPlace.setText("");
        binding.etAnimal.setText("");
        binding.etCelebrity.setText("");
        binding.cardStoryResult.setVisibility(View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}