package com.example.heltysteps;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AiActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RecyclerView rvChatMessages;
    private EditText etPrompt;
    private ImageView btnSend;

    private Button btnChipChicken;
    private Button btnChipSquat;
    private Button btnChipPushup;
    private Button btnChipOats;

    private ChatAdapter adapter;
    private List<ChatMessage> chatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ai);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        // 1. Initialize views
        btnBack = findViewById(R.id.btnBack);
        rvChatMessages = findViewById(R.id.rvChatMessages);
        etPrompt = findViewById(R.id.etPrompt);
        btnSend = findViewById(R.id.btnSend);

        btnChipChicken = findViewById(R.id.btnChipChicken);
        btnChipSquat = findViewById(R.id.btnChipSquat);
        btnChipPushup = findViewById(R.id.btnChipPushup);
        btnChipOats = findViewById(R.id.btnChipOats);

        // 2. Setup RecyclerView
        chatList = new ArrayList<>();
        // Add initial AI welcome message
        chatList.add(new ChatMessage("שלום! אני עוזר ה-AI של HeltySteps. 🤖\nאני יכול לעזור לך להחליף תרגילי כושר או לשנות מאכלים בתפריט. שאל אותי כל שאלה!", false));

        adapter = new ChatAdapter(this, chatList);
        rvChatMessages.setLayoutManager(new LinearLayoutManager(this));
        rvChatMessages.setAdapter(adapter);

        // 3. Back button listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 4. Send button listener
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendPrompt(etPrompt.getText().toString());
            }
        });

        // 5. Quick Suggestion Chip Listeners
        btnChipChicken.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendPrompt("במה להחליף חזה עוף?");
            }
        });

        btnChipSquat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendPrompt("במה להחליף סקוואט?");
            }
        });

        btnChipPushup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendPrompt("תחליף לשכיבות שמיכה");
            }
        });

        btnChipOats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendPrompt("תחליף לשיבולת שועל");
            }
        });
    }

    private void sendPrompt(String text) {
        if (TextUtils.isEmpty(text) || text.trim().isEmpty()) {
            Toast.makeText(this, "אנא הזן שאלה ל-AI", Toast.LENGTH_SHORT).show();
            return;
        }

        String userQuery = text.trim();

        // Add user message
        chatList.add(new ChatMessage(userQuery, true));
        adapter.notifyItemInserted(chatList.size() - 1);
        rvChatMessages.smoothScrollToPosition(chatList.size() - 1);

        // Clear input field
        etPrompt.setText("");

        // Get AI response
        String aiResponse = AiAssistant.getAiResponse(userQuery);

        // Add AI response
        chatList.add(new ChatMessage(aiResponse, false));
        adapter.notifyItemInserted(chatList.size() - 1);
        rvChatMessages.smoothScrollToPosition(chatList.size() - 1);
    }
}
