// MiscelaActivity.java is part of 'aMiscela' application

package pandafunk.miscela;

import android.app.Activity;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;
import java.text.DecimalFormat;


public class MiscelaActivity extends Activity implements SeekBar.OnSeekBarChangeListener, TextWatcher {
	
	SeekBar seekBar1;
	EditText editText1;
	TextView textView1;
	TextView textView3;
	
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
       
        seekBar1 = (SeekBar)findViewById(R.id.seekBar1);
        editText1 = (EditText)findViewById(R.id.editText1);
        editText1.addTextChangedListener(this);
        seekBar1.setOnSeekBarChangeListener(this);
        textView1 = (TextView)findViewById(R.id.textView1);
        textView3 = (TextView)findViewById(R.id.textView3);
        
        editText1.setText("0.7");
        seekBar1.setProgress(1);
        calcola();
    }
    
    public void calcola () {
    	try {
    		String tmp = editText1.getText().toString();
    		double benzina = Double.parseDouble(tmp);
    		int percentuale = seekBar1.getProgress() + 1;
    		double grammi = benzina*percentuale*10;
    		
    		textView3.setText("Percentuale: " + percentuale);
    		
    		DecimalFormat df = new DecimalFormat("0.0");
    		textView1.setText(
    				"" + df.format(grammi) + " cc" + "\n"
    				);
    	} catch (NumberFormatException e) {
    		//
    	}
    }
    
    // Watchers cambiamenti textView
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
    public void afterTextChanged(Editable s) {
    	calcola();
    }
    
    
    // Ricalcola ad ogni cambiamento della SeekBar
    public void onProgressChanged(SeekBar seekBar1, int quanto, boolean niente) {
    	calcola();
    }
    public void onStartTrackingTouch(SeekBar seekBar) {}
    public void onStopTrackingTouch(SeekBar seekBar) {}

}