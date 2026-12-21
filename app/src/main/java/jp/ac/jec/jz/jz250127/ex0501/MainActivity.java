package jp.ac.jec.jz.jz250127.ex0501;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btConfirm = findViewById(R.id.btConfirm);
        Button btSend = findViewById(R.id.btSend);
        Button btClear = findViewById(R.id.btClear);
        ButtonClickListener listener = new ButtonClickListener();
        btConfirm.setOnClickListener(listener);
        btSend.setOnClickListener(listener);
        btClear.setOnClickListener(listener);
    }

    private class ButtonClickListener implements View.OnClickListener {
        @Override
        public void onClick(View view) {
            EditText etName = findViewById(R.id.etName);
            EditText etMail = findViewById(R.id.etMail);
            EditText etComment = findViewById(R.id.etComment);

            int id = view.getId();
            if (id == R.id.btConfirm) {
                String name = etName.getText().toString();
                String mail = etMail.getText().toString();
                String comment = etComment.getText().toString();
                String show = "名前：" + name + "\nメール：" + mail + "\n質問：" + comment;
                Toast.makeText(MainActivity.this, show, Toast.LENGTH_LONG).show();

            } else if (id == R.id.btSend) {
                Toast.makeText(MainActivity.this, R.string.toast_send, Toast.LENGTH_LONG).show();

            } else if (id == R.id.btClear) {
                etName.setText("");
                etMail.setText("");
                etComment.setText("");
            }
        }
    }
}
