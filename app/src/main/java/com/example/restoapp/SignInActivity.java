package com.example.restoapp;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SignInActivity extends AppCompatActivity {
    private EditText emailInput, passwordInput;

    private Button btnSignIn;
    FirebaseAuth auth;
    private DatabaseReference databaseReference;

    private FirebaseUser currentUser;


    private TextView signUpText;


    @Override
    protected void onStart() {
        super.onStart();

        auth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = auth.getCurrentUser();

        if(currentUser != null){
            if (currentUser.getUid().equals("QwMz2AiH8GXbrK6zQWRMHQY6Z7Y2")){
                startActivity(new Intent(SignInActivity.this,AdminHomePage.class));
                finish();
            }else {
                Toast.makeText(this, currentUser.toString(), Toast.LENGTH_SHORT).show();
                startActivity(new Intent(SignInActivity.this,MainActivity.class));
                finish();
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        emailInput = findViewById(R.id.email);
        passwordInput = findViewById(R.id.password);
        btnSignIn = findViewById(R.id.btnSignIn);
        signUpText = findViewById(R.id.signUpText);
        auth = FirebaseAuth.getInstance();

        btnSignIn.setOnClickListener(v -> {
            validateInputs();
        });
        signUpText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(SignInActivity.this,SignUpActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void validateInputs() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("Enter a valid email address.");
            return ;
        }

        if (password.isEmpty()) {
            passwordInput.setError("Enter a Password.");
            return ;
        }

        if (email.equals("admin@gmail.com") && password.equals("admin@123")){
            auth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()){
                        Toast.makeText(getApplicationContext(), "Sign-In Successful...as admin...", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(SignInActivity.this, AdminHomePage.class));
                        finish();
                    }
                }
            });
            return;
        }

        auth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if (task.isSuccessful()){
                    Toast.makeText(getApplicationContext(), "Sign-In Successful", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(SignInActivity.this, MainActivity.class));
                    finish();
                }else {
                    Toast.makeText(getApplicationContext(), "Sign In Failed!", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

}
