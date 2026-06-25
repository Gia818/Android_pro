package com.example.ershisi_jieqi;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FeedbackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        EditText etFeedback = findViewById(R.id.et_feedback);
        TextView tvBack = findViewById(R.id.tv_back);
        TextView btnSubmit = findViewById(R.id.btn_submit);

        tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String content = etFeedback.getText().toString().trim();
                if (TextUtils.isEmpty(content)) {
                    Toast.makeText(FeedbackActivity.this, "请输入反馈内容", Toast.LENGTH_SHORT).show();
                    return;
                }
                Toast.makeText(FeedbackActivity.this, R.string.feedback_thanks, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
