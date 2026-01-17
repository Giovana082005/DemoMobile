package fr.ul.demomobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.location.FusedLocationProviderClient;

import java.util.Calendar;
import java.util.Date;

public class Page2 extends AppCompatActivity implements View.OnClickListener {

    public static final int CODE_RETOUR_PAGE2 = 46;// code spécifique
    private Button boutonRetour ;
    private TextView texte ;
    private Button boutonLocalisation;
    private FusedLocationProviderClient fusedLocationClient;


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

        //Récupération des données
        Intent intent = getIntent();
        String info = intent.getStringExtra("info");
        int val = intent.getIntExtra("val", 0);

        // Affichage des données
        texte = findViewById(R.id.textePage2);
        texte.setText(info + " - valeur de retour = " + val);

        // Bouton Retour
        boutonRetour = findViewById(R.id.boutonRetour);
        boutonRetour.setOnClickListener(this);

        //Bouton localisation
        boutonLocalisation = findViewById(R.id.boutonLocalisation);



    }

    @Override
    public void onClick(View v) {
        Date date = Calendar.getInstance().getTime();

        // Intent de retour
        Intent retour = new Intent();
        retour.putExtra("date", date.toString());

        // Envoi du résultat
        setResult(CODE_RETOUR_PAGE2, retour);
        finish();
    }
}
