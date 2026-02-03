package com.gfm.offcialappgsm;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFilename, editTextExtension;
    private AppCompatButton btnCheck, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFileExtCheckResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFilename = findViewById(R.id.editTextFilename);
        editTextExtension = findViewById(R.id.editTextExtension);
        btnCheck = findViewById(R.id.btnCheckFileExt);
        btnCopy = findViewById(R.id.btnCopyFileExtCheck);
        btnShare = findViewById(R.id.btnShareFileExtCheck);
        btnReset = findViewById(R.id.btnResetFileExtCheck);
        resultCard = findViewById(R.id.resultCardFileExtCheck);
        textFileExtCheckResult = findViewById(R.id.textFileExtCheckResult);

        resultCard.setVisibility(View.VISIBLE);
        textFileExtCheckResult.setText("Match result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkFileExt();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void checkFileExt() {
        String filename = editTextFilename.getText().toString().trim();
        String extension = editTextExtension.getText().toString().trim();

        if (filename.isEmpty() || extension.isEmpty()) {
            Toast.makeText(this, "Enter filename and extension.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Remove dot from extension if present
        if (extension.startsWith(".")) {
            extension = extension.substring(1);
        }

        // Get file extension (after last dot, ignore others)
        int dotIdx = filename.lastIndexOf(".");
        String fileExt = "";
        if (dotIdx != -1 && dotIdx < filename.length() - 1) {
            fileExt = filename.substring(dotIdx + 1);
        }

        if (!fileExt.isEmpty() && fileExt.equalsIgnoreCase(extension)) {
            resultText = String.format("YES: '%s' extension matches '%s'", filename, extension);
        } else {
            resultText = String.format("NO: '%s' extension does not match '%s'", filename, extension);
        }
        textFileExtCheckResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FileExtCheck Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextFilename.setText("");
        editTextExtension.setText("");
        resultText = "";
        textFileExtCheckResult.setText("Match result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}