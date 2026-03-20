package com.example.projectx;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class Second extends AppCompatActivity {
    private TextView txtResult,txtResult1,txtResult2,txtResult3,txtResult4,txtResult5;
    private Spinner spnPrefer,spnPrefer1,spnPrefer2,spnPrefer3;
    private double[] num1 = {1,10,100,1000,10000,100000,1000000,10000000,100000000,1000000000,0.1,0.01};
    private double ans1 = 0,ans2 = 0,ans3 = 1, ans4;
    private long ans5 = 0;
    private Button btngo,btnstore;
    private String ans6 = "";
    private String[] num2 = {"± 1%","± 2%","± 0.5%","± 0.25%","± 0.1%","± 0.05%","± 5%","± 10%"};
    private String[] num3 = {"×1 Ω","×10 Ω","×100 Ω","×1 kΩ","×10 kΩ","×100 kΩ","×1 MΩ","×10 MΩ","×100 MΩ","×1 GΩ","×0.1 Ω","×0.01 Ω"};
    private String[] colors1 = {"#FFFFFF","#844200","#EA0000","#FF9224","#F9F900","#64A600","#0000C6","#5B00AE","#8E8E8E","#FFFFFF"};
    private String[] colors2 = {"#FFFFFF","#844200","#EA0000","#FF9224","#F9F900","#64A600","#0000C6","#5B00AE","#8E8E8E","#FFFFFF","#FFDC35","#E0E0E0"};
    private String[] colors3 = {"#844200","#EA0000","#64A600","#0000C6","#5B00AE","#8E8E8E","#FFDC35","#E0E0E0"};
    private String[] buncolor = {"0","0","0","0"},buncolorS = {"0","0","0","0"};
    private MyDB db=null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second);

        db =new MyDB(this);       // 建立 MyDB 物件
        db.open();

//        txtResult=(TextView) findViewById(R.id.txtResult);
//        txtResult1=(TextView) findViewById(R.id.txtResult1);
//        txtResult2=(TextView) findViewById(R.id.txtResult2);
//        txtResult3=(TextView) findViewById(R.id.txtResult3);
        txtResult4=(TextView) findViewById(R.id.txtResult4);
        txtResult5=(TextView) findViewById(R.id.txtResult5);

        spnPrefer=(Spinner) findViewById(R.id.spnPrefer);
        spnPrefer1=(Spinner) findViewById(R.id.spnPrefer1);
        spnPrefer2=(Spinner) findViewById(R.id.spnPrefer2);
        spnPrefer3=(Spinner) findViewById(R.id.spnPrefer3);

        btngo = (Button) findViewById(R.id.btngo);
        btnstore = (Button) findViewById(R.id.btnstore);
        // 建立ArrayAdapter
        ArrayAdapter<CharSequence> adapterBalls = ArrayAdapter.createFromResource(
                this, R.array.colors1,android.R.layout.simple_spinner_item);

        ArrayAdapter<CharSequence> adaptercolors = ArrayAdapter.createFromResource(
                this, R.array.colors2,android.R.layout.simple_spinner_item);

        ArrayAdapter<CharSequence> adaptercolors1 = ArrayAdapter.createFromResource(
                this, R.array.colors3,android.R.layout.simple_spinner_item);

        ArrayAdapter<CharSequence> adaptercolors2 = ArrayAdapter.createFromResource(
                this, R.array.colors4,android.R.layout.simple_spinner_item);

//        ArrayAdapter<CharSequence> adaptercolors3 = ArrayAdapter.createFromResource(
//               this, R.array.colors1,R.layout.simple_spinner_item1);

        // 設定Spinner顯示的格式
        adapterBalls.setDropDownViewResource(android.R.layout.
                simple_spinner_dropdown_item);

        adaptercolors.setDropDownViewResource(android.R.layout.
                simple_spinner_dropdown_item);

        adaptercolors1.setDropDownViewResource(android.R.layout.
                simple_spinner_dropdown_item);

        adaptercolors2.setDropDownViewResource(android.R.layout.
                simple_spinner_dropdown_item);

        // 設定Spinner的資料來源
        spnPrefer.setAdapter(adapterBalls);
        spnPrefer1.setAdapter(adaptercolors);
        spnPrefer2.setAdapter(adaptercolors1);
        spnPrefer3.setAdapter(adaptercolors2);

        // 設定 spnPrefer 元件 ItemSelected 事件的 listener 為  spnPreferListener
        spnPrefer.setOnItemSelectedListener(spnPreferListener);
        spnPrefer1.setOnItemSelectedListener(spnPreferListener1);
        spnPrefer2.setOnItemSelectedListener(spnPreferListener2);
        spnPrefer3.setOnItemSelectedListener(spnPreferListener3);

        btngo.setOnClickListener(myListener);
        btnstore.setOnClickListener(myListener);
    }

    protected void onDestroy(){
        super.onDestroy();
        db.close(); // 關閉資料庫
    }

    //  定義  onItemSelected 方法
    private Spinner.OnItemSelectedListener spnPreferListener=
            new Spinner.OnItemSelectedListener(){

                @Override
                public void onItemSelected(AdapterView<?> parent, View v,
                                           int position, long id) {

                    try{//第一環
                        parent.setBackgroundColor(Color.parseColor(colors1[position-1]));
                        buncolorS[0] = parent.getSelectedItem().toString().substring(0,1)+colors1[position-1];


                    }catch (Exception e){

                    }

                    ans1 = (position-1)*10;
                    anscau();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    // TODO Auto-generated method stub
                }
            };
    private Spinner.OnItemSelectedListener spnPreferListener1=
            new Spinner.OnItemSelectedListener(){

                @Override
                public void onItemSelected(AdapterView<?> parent, View v,
                                           int position, long id) {

                    try{//第二環
                        parent.setBackgroundColor(Color.parseColor(colors1[position-1]));
                        buncolorS[1] = parent.getSelectedItem().toString().substring(0,1)+colors1[position-1];


                    }catch (Exception e){

                    }

                    ans2 = (position-1);
                    anscau();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    // TODO Auto-generated method stub
                }
            };
    private Spinner.OnItemSelectedListener spnPreferListener2=
            new Spinner.OnItemSelectedListener(){

                @Override
                public void onItemSelected(AdapterView<?> parent, View v,
                                           int position, long id) {

                    try {//第三環
                        ans3 = num1[position-1];
                        anscau();
                        parent.setBackgroundColor(Color.parseColor(colors2[position-1]));
                        buncolorS[2] = parent.getSelectedItem().toString().substring(0,1)+colors2[position-1];
                    }catch (Exception e){
                        System.out.println(e);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    // TODO Auto-generated method stub
                }
            };
    private Spinner.OnItemSelectedListener spnPreferListener3=
            new Spinner.OnItemSelectedListener(){

                @Override
                public void onItemSelected(AdapterView<?> parent, View v,
                                           int position, long id) {

                        if(position!=0){//第四環
                            String sel=parent.getSelectedItem().toString();
                            ans6 = sel;
                            parent.setBackgroundColor(Color.parseColor(colors3[position-1]));
                            buncolorS[3] = parent.getSelectedItem().toString().substring(0,1)+colors3[position-1];
                            anscau();
                        }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    // TODO Auto-generated method stub
                }
            };
    private Button.OnClickListener myListener=new Button.OnClickListener(){
        public void onClick(View v){
            try{
                switch (v.getId()){
                    case R.id.btngo:{ // 新增
                        Intent intent = new Intent();
                        intent.setClass(Second.this,MainActivity.class);
                        startActivity(intent);
                        break;
                    }
                    case R.id.btnstore:{ // 新增
                        System.out.println(txtResult5.getText().toString());
                        String name = txtResult5.getText().toString();
                        db.append(name,buncolorS[0],buncolorS[1],buncolorS[2],buncolorS[3]);
                        break;
                    }
                }
            }catch (Exception err){
                Toast.makeText(getApplicationContext(), "資料不正確!", Toast.LENGTH_SHORT).show();
                System.out.println(err.getMessage());
                err.printStackTrace();
            }
        }
    };
    private void anscau(){//計算電阻值:實際值、kMG值
        try {
            printcolor();
            ans4 = (ans1+ans2)*ans3;
            txtResult4.setText(String.valueOf((long)ans4));
            ans5 = (long)ans4;
            if(ans5>=1000 && ans5<=1000000){
                ans5 = ans5/1000;
                txtResult5.setText(String.valueOf(ans5)+"kΩ ."+(ans6.substring(3)));
            }else if(ans5>=1000000 &&  ans5<=1000000000){
                ans5 = ans5/1000000;
                txtResult5.setText(String.valueOf(ans5)+"MΩ ."+(ans6.substring(3)));
            }else if(ans5>=1000000000){
                ans5 = ans5/1000000000;
                txtResult5.setText(String.valueOf(ans5)+"GΩ ."+(ans6.substring(3)));
            }else{
                txtResult5.setText(String.valueOf(ans5)+"Ω ."+(ans6.substring(3)));
            }


        }catch (Exception e){
            System.out.println(e);
        }
    }

    private void printcolor(){
        for(int i = 0;i<4;i++){
            System.out.println(buncolorS[i]);
        }
    }

}