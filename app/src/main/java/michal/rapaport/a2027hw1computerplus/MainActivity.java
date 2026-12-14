package michal.rapaport.a2027hw1computerplus;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// פתרון שיעורי בית תרגיל 1 חלק 2
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText etNum1, etNum2;
    TextView tvSol;
    Button btnCompute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvSol = findViewById(R.id.tvSol);
        btnCompute = findViewById(R.id.btnCompute);

        btnCompute.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == btnCompute) {
            String str1 = etNum1.getText().toString().trim();
            String str2 = etNum2.getText().toString().trim();

            if (str1.isEmpty() || str2.isEmpty()) {
                Toast.makeText(this, "אנא הזן שני מספרים", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int num1 = Integer.parseInt(str1);
                int num2 = Integer.parseInt(str2);
                int num3 = num1 + num2;
                tvSol.setText(String.valueOf(num3));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "קלט לא תקין", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
