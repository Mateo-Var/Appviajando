package com.example.viajando;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import java.io.IOException;

public class PerfilFragment extends Fragment {

    private ImageView imgPerfil;
    private EditText edtNombreUsuario, edtCorreo, edtFechaNacimiento;
    private Button btnGuardar;
    private Button btnCerrarSesion;

    // Lanzador moderno para seleccionar imagen
    private final ActivityResultLauncher<Intent> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    try {
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(requireActivity().getContentResolver(), imageUri);
                        imgPerfil.setImageBitmap(bitmap);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_perfil, container, false);

        // Referencias a los elementos del XML
        imgPerfil = view.findViewById(R.id.imgPerfil);
        edtNombreUsuario = view.findViewById(R.id.edtNombreUsuario);
        edtCorreo = view.findViewById(R.id.edtCorreo);
        edtFechaNacimiento = view.findViewById(R.id.edtFechaNacimiento);
        btnGuardar = view.findViewById(R.id.btnGuardar);
        btnCerrarSesion = view.findViewById(R.id.btnCerrarSesion);

        edtNombreUsuario.setText("Mateo Vargas");
        edtCorreo.setText("mateo@example.com");
        edtFechaNacimiento.setText("01/01/2000");

        imgPerfil.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            pickImageLauncher.launch(intent);
        });

        btnGuardar.setOnClickListener(v -> {
            String nombre = edtNombreUsuario.getText().toString();
            String correo = edtCorreo.getText().toString();
            String fecha = edtFechaNacimiento.getText().toString();

            // Aquí puedes guardar en SharedPreferences o base de datos
            Toast.makeText(getContext(),
                    "Datos guardados:\n" + nombre + "\n" + correo + "\n" + fecha,
                    Toast.LENGTH_SHORT).show();
        });

        // === FUNCIONALIDAD CERRAR SESIÓN ===
        btnCerrarSesion.setOnClickListener(v -> {
            // 1. Borra datos guardados de usuario
            requireActivity().getSharedPreferences("mi_app_pref", Context.MODE_PRIVATE)
                    .edit().clear().apply();

            // 2. Lleva al usuario a pantalla de login, reemplaza LoginActivity.class por la tuya si es diferente
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            requireActivity().finish();
        });

        return view;
    }
}
