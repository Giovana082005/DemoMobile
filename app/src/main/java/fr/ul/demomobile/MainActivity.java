package fr.ul.demomobile;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;
public class MainActivity extends AppCompatActivity implements  View.OnClickListener{
    private ActivityResultLauncher<Intent> LanceurPhoto;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //Initialisation de lanceur photo
         this.LanceurPhoto = registerForActivityResult(
         new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult result) {
        int resCode = result.getResultCode(); //Code retourné par l'activité
        if (resCode == RESULT_OK) {
        Bundle extras = result.getData().getExtras();
        Bitmap image = (Bitmap) extras.get("data");
            String message = "Bonjour !";

            // Toast pendant 2 secondes (≈ 2000 ms)
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();

            // Message dans les logs
            Log.i("BONJOUR", message);
        } else {
            String message = "Image invalie !";

            // Toast pendant 2 secondes (≈ 2000 ms)
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();

            // Message dans les logs
            Log.i("bouton photo clique", message);
        }
        }
        });

        Button boutonPage2 = findViewById(R.id.button2);
        Button boutonPhoto = findViewById(R.id.button3);
        boutonPage2.setOnClickListener(this);
    }

    public void onBonjour(View view) {
        String message = "Bonjour !";

        // Toast pendant 2 secondes (≈ 2000 ms)
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        // Message dans les logs
        Log.i("BONJOUR", message);
        System.out.println("Bouton appuyé");
    }


    @Override
    public void onClick(View v) {
        //action du bouton page 2
        Snackbar.make(
                v,
                "On est sur la page 2",
                Snackbar.LENGTH_SHORT   // ≈ 2 secondes
        ).setAction("OK", new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.i("SNACKBAR", "Action du bouton page 2");
            }
        }).show();

        //action du bouton photo

    }
}
