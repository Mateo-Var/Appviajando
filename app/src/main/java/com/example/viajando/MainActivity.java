package com.example.viajando;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);

        // Mostrar DestinosFragment por defecto al iniciar
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new DestinosFragment())
                    .commit();
        }

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            int id = item.getItemId();
            if (id == R.id.navPerfil) selected = new PerfilFragment();
            else if (id == R.id.navDestinos) selected = new DestinosFragment();
            else if (id == R.id.navAcciones) selected = new AccionesFragment();
            else if (id == R.id.navFavoritos) selected = new FavoritosFragment();
            else if (id == R.id.navReservas) selected = new ReservasFragment(); // <-- EL CORRECTO
            else if (id == R.id.navMensajes) selected = new BandejaMensajesFragment();

            if (selected != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selected)
                        .commit();
            }
            return true;
        });
    }
}
