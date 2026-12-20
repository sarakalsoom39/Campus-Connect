package com.example.campusconnect;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DepartmentDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_department_detail);
        String deptName = getIntent().getStringExtra("dept_name");
        String deptInfo = getIntent().getStringExtra("dept_info");

        TextView tvTitle = findViewById(R.id.tvDeptTitle);
        TextView tvInfo = findViewById(R.id.tvDeptInfo);

        if (tvTitle != null) {
            tvTitle.setText(deptName != null ? deptName : "Department Details");
        }
        if (tvInfo != null) {
            tvInfo.setText(deptInfo != null ? deptInfo : "No details available");
        }
    }
}