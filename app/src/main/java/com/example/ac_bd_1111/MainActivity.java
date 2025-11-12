package com.example.ac_bd_1111;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_bd_1111.Rol;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements RolAdapter.RolActionListener {

    RecyclerView rv;
    FloatingActionButton fab;
    DBSalar db;
    RolAdapter adapter;
    ArrayList<Rol> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.recyclerRoles);
        fab = findViewById(R.id.fabAdd);

        db = new DBSalar(this);
        adapter = new RolAdapter(new ArrayList<>(), this);

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);
        rv.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        cargar();

        fab.setOnClickListener(v -> mostrarDialogo(null));
    }

    private void cargar() {
        data = db.obtenerRoles();
        adapter.setItems(data);
    }

    private void mostrarDialogo(Rol base) {
        View view = getLayoutInflater().inflate(R.layout.dialog_rol, null);
        TextInputEditText edtNom = view.findViewById(R.id.edtNombre);
        TextInputEditText edtDesc = view.findViewById(R.id.edtDescripcion);

        if (base != null) {
            edtNom.setText(base.getNombre());
            edtDesc.setText(base.getDescripcion());
        }

        new AlertDialog.Builder(this)
                .setTitle(base == null ? "Nuevo rol" : "Editar rol")
                .setView(view)
                .setPositiveButton("Guardar", (d, w) -> {
                    String n = edtNom.getText() == null ? "" : edtNom.getText().toString().trim();
                    String ds = edtDesc.getText() == null ? "" : edtDesc.getText().toString().trim();
                    if (n.isEmpty()) {
                        Toast.makeText(this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    boolean ok = base == null ? db.insertarRol(n, ds)
                            : db.actualizarRol(base.getId(), n, ds);
                    if (ok) {
                        Toast.makeText(this, base == null ? "Rol creado" : "Rol actualizado", Toast.LENGTH_SHORT).show();
                        cargar();
                    } else {
                        Toast.makeText(this, "Operación fallida (¿nombre duplicado?)", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    public void onEditar(Rol rol) {
        mostrarDialogo(rol);
    }

    @Override
    public void onEliminar(Rol rol) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar")
                .setMessage("¿Eliminar \"" + rol.getNombre() + "\"?")
                .setPositiveButton("Sí", (d, w) -> {
                    boolean ok = db.eliminarRol(rol.getId());
                    if (ok) {
                        Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
                        cargar();
                    } else {
                        Toast.makeText(this, "No se pudo eliminar", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
