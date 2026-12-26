package com.example.contactsapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.contactsapp.data.Contact;
import com.example.contactsapp.viewmodel.ContactViewModel;
import com.google.android.material.textfield.TextInputEditText;

public class DetailsActivity extends AppCompatActivity {

    public static final String EXTRA_CONTACT_ID = "extra_contact_id";

    private TextInputEditText etName, etPhone, etEmail, etNote;
    private Button btnCall, btnEmail, btnSave, btnDelete;

    private ContactViewModel contactViewModel;
    private int currentContactId = -1;
    private Contact loadedContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etNote = findViewById(R.id.etNote);

        btnCall = findViewById(R.id.btnCall);
        btnEmail = findViewById(R.id.btnEmail);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        contactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);

        currentContactId = getIntent().getIntExtra(EXTRA_CONTACT_ID, -1);

        if (currentContactId != -1) {
            btnDelete.setVisibility(View.VISIBLE);
            contactViewModel.getContactById(currentContactId).observe(this, contact -> {
                if (contact != null) {
                    loadedContact = contact;
                    etName.setText(contact.getName());
                    etPhone.setText(contact.getPhone());
                    etEmail.setText(contact.getEmail());
                    etNote.setText(contact.getNote());
                }
            });
        }

        btnSave.setOnClickListener(v -> saveContact());
        btnDelete.setOnClickListener(v -> deleteContact());
        btnCall.setOnClickListener(v -> dialPhone());
        btnEmail.setOnClickListener(v -> sendEmail());
    }

    private void saveContact() {
        String name = etName.getText() != null ? etName.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String note = etNote.getText() != null ? etNote.getText().toString().trim() : "";

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "Please enter name and phone", Toast.LENGTH_SHORT).show();
            return;
        }

        if (loadedContact == null) {
            Contact newContact = new Contact(name, phone, email, note);
            contactViewModel.insert(newContact);
            Toast.makeText(this, "Contact saved", Toast.LENGTH_SHORT).show();
        } else {
            loadedContact.setName(name);
            loadedContact.setPhone(phone);
            loadedContact.setEmail(email);
            loadedContact.setNote(note);
            contactViewModel.update(loadedContact);
            Toast.makeText(this, "Contact updated", Toast.LENGTH_SHORT).show();
        }
        finish();
    }

    private void deleteContact() {
        if (loadedContact != null) {
            contactViewModel.delete(loadedContact);
            Toast.makeText(this, "Contact deleted", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void dialPhone() {
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        if (TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "No phone number", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
        startActivity(intent);
    }

    private void sendEmail() {
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "No email address", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
        startActivity(intent);
    }
}
