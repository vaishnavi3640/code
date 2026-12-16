# code
mainactivity.java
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

xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="16dp">

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Student Registration"
            android:textSize="24sp" />

        <EditText
            android:id="@+id/eduse"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Username" />

        <EditText
            android:id="@+id/pass"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Password"
            android:inputType="textPassword" />

        <EditText
            android:id="@+id/addr"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Address" />

        <EditText
            android:id="@+id/age"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Age"
            android:inputType="number" />

        <EditText
            android:id="@+id/dob"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Date of Birth"
            android:focusable="false" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Gender" />

        <RadioGroup
            android:id="@+id/rg"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content">

            <RadioButton
                android:id="@+id/rb_male"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Male" />

            <RadioButton
                android:id="@+id/rb_female"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Female" />
        </RadioGroup>

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="State" />

        <Spinner
            android:id="@+id/state"
            android:layout_width="match_parent"
            android:layout_height="wrap_content" />

        <Button
            android:id="@+id/btnsbt"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Submit" />

        <TextView
            android:id="@+id/res"
            android:layout_width="match_parent"
            android:layout_height="wrap_content" />

    </LinearLayout>
</ScrollView>
