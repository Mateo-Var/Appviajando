package com.example.viajando;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import android.app.DatePickerDialog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.viajando.ReservasFragment;
import com.example.viajando.Reserva;

import java.util.Calendar;

public class ReservaFragment extends Fragment {
    private static final String ARG_NOMBRE = "nombre";
    private static final String ARG_PRECIO = "precio";
    private static final String ARG_IMG = "img";

    public static ReservaFragment newInstance(String nombre, String precio, int imagen) {
        ReservaFragment fragment = new ReservaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NOMBRE, nombre);
        args.putString(ARG_PRECIO, precio);
        args.putInt(ARG_IMG, imagen);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reserva, container, false);

        TextView txtNombre = view.findViewById(R.id.txtNombreDestinoReserva);
        TextView txtPrecio = view.findViewById(R.id.txtPrecioDestinoReserva);
        ImageView imgDestino = view.findViewById(R.id.imgDestinoReserva);
        Button btnConfirmar = view.findViewById(R.id.btnConfirmarReserva);

        if(getArguments() != null) {
            txtNombre.setText(getArguments().getString(ARG_NOMBRE));
            txtPrecio.setText(getArguments().getString(ARG_PRECIO));
            imgDestino.setImageResource(getArguments().getInt(ARG_IMG));
        }

        btnConfirmar.setOnClickListener(v -> {
            Calendar calendario = Calendar.getInstance();
            int año = calendario.get(Calendar.YEAR);
            int mes = calendario.get(Calendar.MONTH);
            int dia = calendario.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    getContext(),
                    (view1, selectedYear, selectedMonth, selectedDay) -> {
                        String fechaReserva = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        ReservaRepository.agregarReserva(new Reserva(
                                txtNombre.getText().toString(),
                                txtPrecio.getText().toString(),
                                getArguments().getInt(ARG_IMG),
                                fechaReserva,
                                "Pendiente"
                        ));
                        Toast.makeText(getContext(), "¡Reserva confirmada para el " + fechaReserva + "!", Toast.LENGTH_SHORT).show();
                        requireActivity().getSupportFragmentManager()
                                .beginTransaction()
                                .replace(R.id.fragment_container, new ReservasFragment())
                                .addToBackStack(null)
                                .commit();
                    },
                    año, mes, dia
            );
            datePickerDialog.show();
        });


        return view;
    }
}
