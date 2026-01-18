package fr.ul.demomobile;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Page2 extends AppCompatActivity implements View.OnClickListener {

    public static final int CODE_RETOUR_PAGE2 = 46; // code spécifique
    private static final int CODE_PERMISSION_LOCATION = 100;

    private Button boutonRetour;
    private Button boutonLocalisation;
    private TextView texte;
    private TextView texteLocalisation;

    // Client de localisation
    private FusedLocationProviderClient clientPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Récupération des données
        Intent intent = getIntent();
        String info = intent.getStringExtra("info");
        int val = intent.getIntExtra("val", 0);

        // Affichage des données
        texte = findViewById(R.id.textePage2);
        texte.setText(info + " - valeur de retour = " + val);

        // Bouton Retour
        boutonRetour = findViewById(R.id.boutonRetour);
        boutonRetour.setOnClickListener(this);

        // Bouton localisation
        boutonLocalisation = findViewById(R.id.boutonLocalisation);
        boutonLocalisation.setOnClickListener(this);

        // Récupération de la TextView
        texteLocalisation = findViewById(R.id.texteLocalisation);

        // Initialisation du client de localisation
        clientPosition = LocationServices.getFusedLocationProviderClient(this);
    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.boutonRetour) {

            Date date = Calendar.getInstance().getTime();

            // Intent de retour
            Intent retour = new Intent();
            retour.putExtra("date", date.toString());

            // Envoi du résultat
            setResult(CODE_RETOUR_PAGE2, retour);
            finish();
        }

        if (v.getId() == R.id.boutonLocalisation) {

            // Vérifie que la permission est accordée
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {

                // Demande la permission
                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        CODE_PERMISSION_LOCATION
                );
                return;
            }

            // Tâche construite pour récupérer la position actuelle
            Task<Location> tachePosAct = clientPosition.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    new CancellationTokenSource().getToken()
            );

            // Ajout de l’écouteur de succès
            tachePosAct.addOnSuccessListener(this, new OnSuccessListener<Location>() {
                @Override
                /**
                 * Récupère la position actuelle
                 */
                public void onSuccess(Location loc) {
                    // position peut être null
                    if (loc != null) {
                        /**
                        String message = "Latitude : " + loc.getLatitude()
                                + "\nLongitude : " + loc.getLongitude();
                        texteLocalisation.setText(message);
                         else {
                         texteLocalisation.setText("Localisation non disponible 1");
                         }
                         */
                        double latitude = loc.getLatitude();
                        double longitude = loc.getLongitude();

                        Geocoder geocoder = new Geocoder(Page2.this, Locale.getDefault());

                        try {
                            List<Address> adresses = geocoder.getFromLocation(latitude, longitude, 1);

                            if (adresses != null && !adresses.isEmpty()) {

                                Address adresse = adresses.get(0);

                                String ville = adresse.getLocality();
                                String pays = adresse.getCountryName();

                                texteLocalisation.setText(
                                        "Ville : " + ville +
                                                "\nPays : " + pays +
                                                "\nLatitude : " + latitude +
                                                "\nLongitude : " + longitude
                                );

                            } else {
                                texteLocalisation.setText("Adresse non disponible");
                            }

                        } catch (IOException e) {
                            texteLocalisation.setText("Erreur de géocodage");
                        }

                    } else {
                        texteLocalisation.setText("Localisation non disponible 1");
                    }
                }
            });
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CODE_PERMISSION_LOCATION) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                // Permission acceptée → on relance la localisation
                boutonLocalisation.performClick();

            } else {
                texteLocalisation.setText("Localisation non disponible 2");
            }
        }
    }
}
