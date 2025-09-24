package Setting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.MainActivity2;
import com.example.myapplication.R;

public class Setting extends AppCompatActivity {
    Button button_Home1,buttonUser;
    TextView help_and_support;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setting);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        button_Home1 = findViewById(R.id.button_Home1);
        button_Home1.setOnClickListener(v -> {
            Intent homes = new Intent(Setting.this, MainActivity2.class);
            startActivity(homes);
        });
        help_and_support = findViewById(R.id.textView5);
        help_and_support.setOnClickListener(v -> {
            Intent help = new Intent(Setting.this, Help_and_Support.class);
            startActivity(help);
        });
        buttonUser = findViewById(R.id.button2);
        buttonUser.setOnClickListener(v -> {
            Intent user = new Intent(Setting.this, setting_Profile.class);
            startActivity(user);
        });
    }
}