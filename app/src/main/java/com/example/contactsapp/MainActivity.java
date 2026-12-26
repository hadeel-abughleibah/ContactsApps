package com.example.contactsapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contactsapp.adapter.ContactAdapter;
import com.example.contactsapp.data.Contact;
import com.example.contactsapp.utils.LayoutPrefs;
import com.example.contactsapp.viewmodel.ContactViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvContacts;
    private SwitchMaterial switchLayout;
    private FloatingActionButton fabAddContact;

    private ContactAdapter adapter;
    private ContactViewModel viewModel;
    private boolean isGridLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvContacts = findViewById(R.id.rvContacts);
        switchLayout = findViewById(R.id.switchLayout);
        fabAddContact = findViewById(R.id.fabAddContact);

        adapter = new ContactAdapter(contact -> {
            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
            intent.putExtra(DetailsActivity.EXTRA_CONTACT_ID, contact.getId());
            startActivity(intent);
        });

        isGridLayout = LayoutPrefs.isGridLayout(this);
        applyLayoutManager(isGridLayout);
        rvContacts.setAdapter(adapter);

        setupLayoutSwitch();

        fabAddContact.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
            startActivity(intent);
        });

        viewModel = new ViewModelProvider(this).get(ContactViewModel.class);
        viewModel.getAllContacts().observe(this, contacts -> adapter.setContacts(contacts));
    }

    private void setupLayoutSwitch() {
        switchLayout.setOnCheckedChangeListener(null);
        switchLayout.setChecked(isGridLayout);
        updateSwitchLabel(isGridLayout);

        switchLayout.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isGridLayout = isChecked;
            LayoutPrefs.setGridLayout(this, isChecked);
            applyLayoutManager(isChecked);
            updateSwitchLabel(isChecked);
        });
    }

    private void applyLayoutManager(boolean grid) {
        if (grid) {
            rvContacts.setLayoutManager(new GridLayoutManager(this, 2));
        } else {
            rvContacts.setLayoutManager(new LinearLayoutManager(this));
        }
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void updateSwitchLabel(boolean grid) {
        switchLayout.setText(grid ? getString(R.string.layout_grid) : getString(R.string.layout_linear));
    }
}
