package com.example.wattsshowcasefinal;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.wattsshowcasefinal.databinding.FragmentGuessNumberBinding;

import java.util.Locale;

public class GuessNumberFragment extends Fragment {

    private static final int INITIAL_STRIKES = 10;
    private static final int BASE_POINTS = 50;
    private static final int POINTS_PER_STRIKE = 5;

    private FragmentGuessNumberBinding binding;

    private int secretNumber;
    private int strikesLeft;
    private int totalScore;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentGuessNumberBinding.inflate(inflater, container, false);

        binding.btnSubmitGuess.setOnClickListener(v -> processGuess());
        binding.btnNewGame.setOnClickListener(v -> startNewGame(true));

        startNewGame(false);

        return binding.getRoot();
    }

    // !!!! NEW GAME INITIALIZER !!!!
    private void startNewGame(boolean resetScore) {
        // pick secret number between 1 and 100 and reset strikes
        secretNumber = (int) (Math.random() * 100) + 1;
        strikesLeft = INITIAL_STRIKES;

        if (resetScore) {
            totalScore = 0;
        }

        updateStatusDisplay();
        binding.tvFeedback.setText(R.string.guess_instruction);
        binding.tvFeedback.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_blue));
        binding.etGuess.setText("");
        binding.etGuess.setEnabled(true);
        binding.btnSubmitGuess.setEnabled(true);
        binding.cardWinState.setVisibility(View.GONE);
        binding.cardLossState.setVisibility(View.GONE);
    }

    // !!!! GUESS CHECKER LOGIC !!!!
    private void processGuess() {
        // check if user guess is high low or right on the dot
        String input = binding.etGuess.getText().toString().trim();
        if (TextUtils.isEmpty(input)) {
            Toast.makeText(requireContext(), "Please enter a valid number between 1 and 100!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userGuess;
        try {
            userGuess = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            Toast.makeText(requireContext(), "Invalid integer format!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (userGuess < 1 || userGuess > 100) {
            Toast.makeText(requireContext(), "Guess must be between 1 and 100!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (userGuess == secretNumber) {
            // user got it right so add up the points
            int roundBonus = strikesLeft * POINTS_PER_STRIKE;
            int roundScore = BASE_POINTS + roundBonus;
            totalScore += roundScore;

            binding.tvFeedback.setText(R.string.feedback_win);
            binding.tvFeedback.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_green));

            String winMessage = String.format(Locale.US, "Awarded %d base pts + %d strike bonus! (Round: %d pts)",
                    BASE_POINTS, roundBonus, roundScore);
            binding.tvWinDetails.setText(winMessage);
            binding.cardWinState.setVisibility(View.VISIBLE);
            binding.cardLossState.setVisibility(View.GONE);

            // Auto reset secret number and strikes for next round
            secretNumber = (int) (Math.random() * 100) + 1;
            strikesLeft = INITIAL_STRIKES;
            updateStatusDisplay();
            binding.etGuess.setText("");
        } else {
            strikesLeft--;
            updateStatusDisplay();

            binding.cardWinState.setVisibility(View.GONE);

            if (strikesLeft <= 0) {
                // out of strikes game over man
                binding.tvFeedback.setText(R.string.feedback_game_over);
                binding.tvFeedback.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_red));

                String lossMessage = String.format(Locale.US, "Out of strikes! The secret number was %d.", secretNumber);
                binding.tvLossDetails.setText(lossMessage);
                binding.cardLossState.setVisibility(View.VISIBLE);

                binding.btnSubmitGuess.setEnabled(false);
                binding.etGuess.setEnabled(false);
            } else {
                binding.tvFeedback.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_amber));
                binding.etGuess.setText("");
                if (userGuess > secretNumber) {
                    binding.tvFeedback.setText(R.string.feedback_too_high);
                } else {
                    binding.tvFeedback.setText(R.string.feedback_too_low);
                }
            }
        }
    }

    // !!!! UI SCORE AND STRIKES UPDATE !!!!
    private void updateStatusDisplay() {
        // updates strikes left and score on screen
        binding.tvStrikes.setText(String.format(Locale.US, "Strikes Left: %d", strikesLeft));
        binding.tvScore.setText(String.format(Locale.US, "Current Score: %d", totalScore));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}