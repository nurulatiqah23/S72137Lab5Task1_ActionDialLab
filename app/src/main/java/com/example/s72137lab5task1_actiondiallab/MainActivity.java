package com.example.s72137lab5task1_actiondiallab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial, btnPolice, btnAmbulance, btnFire;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);

        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = etPhone.getText().toString().trim();

                if (phoneNumber.isEmpty()) {
                    // If no number is entered, default to "999"
                    phoneNumber = "999";
                } else if (phoneNumber.startsWith("0")) {
                    // If the number starts with 0, prepend +60
                    phoneNumber = "+60" + phoneNumber.substring(1);
                }
                dialPhoneNumber(phoneNumber);
            }
        });

        // Set OnClickListener for emergency buttons
        View.OnClickListener emergencyDialerListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // All three emergency services use the same number: 999
                dialPhoneNumber("999");
            }
        };

        btnPolice.setOnClickListener(emergencyDialerListener);
        btnAmbulance.setOnClickListener(emergencyDialerListener);
        btnFire.setOnClickListener(emergencyDialerListener);
    }

    /**
     * Creates an Intent to open the dialer with the specified number.
     * @param phoneNumber The number to dial.
     */
    private void dialPhoneNumber(String phoneNumber) {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(dialIntent);
    }
}
