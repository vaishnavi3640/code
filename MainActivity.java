package com.example.student_registration;

import android.app.*;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText eduse, pass, addr, age, dob;
    RadioGroup rg;
    Spinner state;
    Button btnsbt;
    TextView res;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        eduse = findViewById(R.id.eduse);
        pass = findViewById(R.id.pass);
        addr = findViewById(R.id.addr);
        age = findViewById(R.id.age);
        dob = findViewById(R.id.dob);

        rg = findViewById(R.id.rg);
        state = findViewById(R.id.state);
        btnsbt = findViewById(R.id.btnsbt);
        res = findViewById(R.id.res);

        // State Spinner
        String s[] = {"Maharashtra", "Karnataka",
                      "Goa", "Gujarat", "Kerala"};

        ArrayAdapter<String> a = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, s);

        state.setAdapter(a);

        // Date Picker
        dob.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            new DatePickerDialog(this, (view, y, m, d) ->
                    dob.setText(d + "/" + (m + 1) + "/" + y),
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // Submit Button
        btnsbt.setOnClickListener(v -> {

            int id = rg.getCheckedRadioButtonId();
            String gender = "Not Selected";

            if (id != -1) {
                RadioButton rb = findViewById(id);
                gender = rb.getText().toString();
            }

            res.setText(
                "Username: " + eduse.getText() +
                "\nPassword: " + pass.getText() +
                "\nAddress: " + addr.getText() +
                "\nAge: " + age.getText() +
                "\nDOB: " + dob.getText() +
                "\nGender: " + gender +
                "\nState: " + state.getSelectedItem()
            );
        });
    }
}
