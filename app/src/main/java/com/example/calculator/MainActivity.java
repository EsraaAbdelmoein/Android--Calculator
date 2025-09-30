package com.example.calculator;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNum1;
    private EditText editTextNum2;
    private TextView textAnswer;
    private TextView deviceInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNum1 = findViewById(R.id.editText_Num1);
        editTextNum2 = findViewById(R.id.editText_Num2);
        textAnswer   = findViewById(R.id.textView_Answer);
        deviceInfo   = findViewById(R.id.deviceInfo);

        Log.d("Calculator", "THIS IS A TEST LOG");

        deviceInfo.setText(buildDeviceInfo());
    }

    public void onAdd(View v) {
        double a = parse(editTextNum1);
        double b = parse(editTextNum2);
        setAnswer(a + b);
    }

    public void onSub(View v) {
        double a = parse(editTextNum1);
        double b = parse(editTextNum2);
        setAnswer(a - b);
    }

    public void onMul(View v) {
        double a = parse(editTextNum1);
        double b = parse(editTextNum2);
        setAnswer(a * b);
    }

    public void onDiv(View v) {
        double a = parse(editTextNum1);
        double b = parse(editTextNum2);
        if (b == 0.0) {
            textAnswer.setText("Answer: Infinity");
        } else {
            setAnswer(a / b);
        }
    }

    private double parse(EditText et) {
        String s = et.getText().toString().trim();
        if (TextUtils.isEmpty(s)) return 0.0;
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private void setAnswer(double value) {
        String result = String.valueOf(value);
        textAnswer.setText("Answer: " + result);
    }

    private String buildDeviceInfo() {
        DisplayMetrics dm = getResources().getDisplayMetrics();
        int dpi = dm.densityDpi;

        Configuration cfg = getResources().getConfiguration();
        String sizeBucket;
        int sizeMask = cfg.screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK;
        if (sizeMask == Configuration.SCREENLAYOUT_SIZE_SMALL)      sizeBucket = "small";
        else if (sizeMask == Configuration.SCREENLAYOUT_SIZE_NORMAL) sizeBucket = "normal";
        else if (sizeMask == Configuration.SCREENLAYOUT_SIZE_LARGE)  sizeBucket = "large";
        else if (sizeMask == Configuration.SCREENLAYOUT_SIZE_XLARGE) sizeBucket = "xlarge";
        else sizeBucket = "unknown";

        String orientation = (cfg.orientation == Configuration.ORIENTATION_LANDSCAPE)
                ? "landscape" : "portrait";

        return "API-" + Build.VERSION.SDK_INT +
                " | density-" + dpi + "dpi" +
                " | size=" + sizeBucket +
                " | " + orientation;
    }
}
