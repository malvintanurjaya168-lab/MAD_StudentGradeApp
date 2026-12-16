package com.example.madfinalexam;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Arrays;

public class ViewSubjectActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SubjectAdapter adapter;
    private ArrayList<SubjectModel> subjectList;
    private FirebaseFirestore db;
    private Button btnAll, btnPassed, btnFailed, btnSortAsc, btnSortDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_subject);

        db = FirebaseFirestore.getInstance();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        subjectList = new ArrayList<>();
        adapter = new SubjectAdapter(this, subjectList);
        recyclerView.setAdapter(adapter);

        btnAll = findViewById(R.id.btnAll);
        btnPassed = findViewById(R.id.btnPassed);
        btnFailed = findViewById(R.id.btnFailed);
        btnSortAsc = findViewById(R.id.btnSortAsc);
        btnSortDesc = findViewById(R.id.btnSortDesc);

        loadSubjects(db.collection("Subjects"));

        btnAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadSubjects(db.collection("Subjects"));
            }
        });

        btnPassed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadSubjects(db.collection("Subjects").whereIn("grade", Arrays.asList("A", "B", "C")));
            }
        });

        btnFailed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadSubjects(db.collection("Subjects").whereIn("grade", Arrays.asList("D", "E")));
            }
        });

        btnSortAsc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadSubjects(db.collection("Subjects").orderBy("subjectName", Query.Direction.ASCENDING));
            }
        });

        btnSortDesc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadSubjects(db.collection("Subjects").orderBy("subjectName", Query.Direction.DESCENDING));
            }
        });
    }

    private void loadSubjects(Query query) {
        query.get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    subjectList.clear();
                    for (QueryDocumentSnapshot document : task.getResult()) {
                        SubjectModel subject = document.toObject(SubjectModel.class);
                        subjectList.add(subject);
                    }
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(ViewSubjectActivity.this, "Error getting documents", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}