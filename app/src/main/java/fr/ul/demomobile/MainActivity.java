package fr.ul.demomobile;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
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

import java.util.Locale;

public class MainActivity extends AppCompatActivity implements  View.OnClickListener{
    private ActivityResultLauncher<Intent> LanceurPhoto;
    private ActivityResultLauncher<Intent> lanceurPage2;
    private Button boutonPage2;
    private Button boutonPhoto;
    private ImageView impagePhoto;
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
        //recuperastion des boutons
         boutonPage2 = findViewById(R.id.button2);
        boutonPhoto = findViewById(R.id.button3);
        impagePhoto = findViewById(R.id.imagePhoto);

        boutonPage2.setOnClickListener(this);
        boutonPhoto.setOnClickListener(this);
        //Initialisation de lanceur photo
        this.LanceurPhoto = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        int resCode = result.getResultCode(); //Code retourné par l'activité
                        if (resCode == RESULT_OK) {
                            assert result.getData() != null;
                            Bundle extras = result.getData().getExtras();
                            assert extras != null;
                            Bitmap image = (Bitmap) extras.get("data");
                            impagePhoto.setImageBitmap(image);
                            assert image != null;
                            String message = "Photo !" + image.getWidth() + " x " + image.getHeight();
                            ;

                            // Toast pendant 2 secondes (≈ 2000 ms)
                            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();

                            // Message dans les logs
                            Log.i("BONJOUR", message);
                        } else {
                            String message = "Image invalide !";

                            // Toast pendant 2 secondes (≈ 2000 ms)
                            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();

                        }
                    }
                });
        // Initialisation du lanceur Page2
        this.lanceurPage2 = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult o) {

                        // Identification du retour de Page2
                        if (o.getResultCode() == Page2.CODE_RETOUR_PAGE2) {

                            Intent data = o.getData();
                            if (data != null) {

                                // Récupération de la date
                                String date = data.getStringExtra("date");

                                // Affichage dans un Toast de 3 secondes
                                Toast.makeText(
                                        MainActivity.this,
                                        "Date reçue : " + date,
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        }
                    }
                }
        );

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

        // Vérification que la vue cliquée est le bouton Page 2
        if (v.getId() == R.id.button2) {
            /**
            Snackbar.make(
                    v,
                    "On est sur la page 2",
                    Snackbar.LENGTH_SHORT   // ≈ 2 secondes
            ).setAction("OK", new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Log.i("SNACKBAR", "Action du bouton Page 2");
                }
            }).show();
             */
            //lancement de  la deuxième activité
            Intent intent = new Intent(MainActivity.this, Page2.class);
            intent.putExtra("info", "Bienvenue sur page 2");
            intent.putExtra("val", 46);
            lanceurPage2.launch(intent);
            //startActivity(intent);
        }
        //action du bouton photo
        else if (v.getId() == R.id.button3) {
            // Bouton Photo → lancement de l'appareil photo

            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            LanceurPhoto.launch(intent);

        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_langue, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_langue) {

            Locale locale;
            String langueActuelle = Locale.getDefault().getLanguage();

            if (langueActuelle.equals("fr")) {
                locale = new Locale("en");
            } else {
                locale = new Locale("fr");
            }

            Locale.setDefault(locale);

            Configuration config = new Configuration();
            config.setLocale(locale);

            getResources().updateConfiguration(
                    config,
                    getResources().getDisplayMetrics()
            );

            // Recharge l’activité pour appliquer la langue
            recreate();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }



}
