

package com.example.lab4;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_survey);
    }

    public void submitSurvey(View view) {
        EditText edtFeedback = (EditText) findViewById(R.id.edt_feedback);
        String feedback = edtFeedback.getText().toString();

        CheckBox chkAndroid = (CheckBox) findViewById(R.id.chk_android);
        boolean likesAndroid = chkAndroid.isChecked();

        CheckBox chkWeb = (CheckBox) findViewById(R.id.chk_web);
        boolean likesWeb = chkWeb.isChecked();

        CheckBox chkData = (CheckBox) findViewById(R.id.chk_data);
        boolean likesData = chkData.isChecked();

        RadioGroup rgLanguage = (RadioGroup) findViewById(R.id.rg_language);
        int selectedId = rgLanguage.getCheckedRadioButtonId();
        String language = (selectedId == R.id.rb_java) ? "Java" : "Kotlin";

        Switch swNotify = (Switch) findViewById(R.id.sw_notifications);
        boolean notifyEnabled = swNotify.isChecked();

        String result = "Feedback: " + feedback + "\nLanguage: " + language;
        Toast.makeText(this, result, Toast.LENGTH_LONG).show();
        Log.i("Survey", result);
    }
}