package com.example.calculatorShantanuNew;
import java.util.Stack;
import java.util.ArrayList;
import java.math.BigInteger;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    boolean first=true;
    String ans="0";
    EditText equation;
    TextView result;
    Button add,substract,multiply,divide,equals,one,two,three,four,five,six,seven,eight,nine,zero,anser,ac,del,percentage,dot,bracketopen,bracketclose,power,fact;

    private String calculation(String st){
        String d="";
        boolean san=false;
        Stack<Character> s=new Stack<>();
        ArrayList<String> val=new ArrayList<>();
        for(int i=0;i<st.length();i++){
            char c=st.charAt(i);
            if(san&&(c=='+'||c=='-'||c=='*'||c=='/'||c=='!'||c=='^'||c=='%'||c=='('||c==')')){
                san=false;
                if(!d.equals("")){
                    val.add(d);
                }
                d="";
                if(c==')'){
                    san=true;
                    char ch;
                    while((ch=s.pop())!='('){
                        val.add(""+ch);
                    }
                }
                else if(c=='!'){
                    val.add(c+"");
                    san=true;
                }else if(c=='+'||c=='-'){
                    char ch;
                    while(!s.empty()){
                        ch=s.peek();
                        if(ch=='('){
                            break;
                        }else{
                            val.add(s.pop()+"");
                        }
                    }
                    s.push(c);
                }else if(c=='*'||c=='/'){
                    char ch;
                    while(!s.empty()){
                        ch=s.peek();
                        if(ch=='^'){
                            val.add(s.pop()+"");
                        }else{
                            break;
                        }
                    }
                    s.push(c);
                }else{
                    s.push(c);
                }
            }else if(c=='('){
                s.push(c);
            }
            else{
                san=true;
                d+=c;
            }
        }
        if(!d.equals(""))
            val.add(d);
        while(!s.empty()){
            val.add(s.pop()+"");
        }

        int n=val.size();
        for(int i=0;i<n;i++){
            String v=val.get(i);
            if(v.equals("!")){
                BigInteger f=factorial(new BigInteger(val.get(i-1)));
                val.remove(i);
                val.remove(i-1);
                val.add(i-1,f.toString());
                n--;
                i--;
            }else if(v.equals("+")||v.equals("-")||v.equals("*")||v.equals("/")||v.equals("^")||v.equals("%")){
                n-=2;
                double f=math_operation(Double.valueOf(val.get(i-2)), Double.valueOf(val.get(i-1)), v);
                val.remove(i);
                val.remove(i-1);
                val.remove(i-2);
                val.add(i-2,Double.toString(f));
                i-=2;
            }
        }
        return (val.get(0));
    }
    public double math_operation(double a,double b,String s){
        switch (s) {
            case "+":
                return(a+b);
            case "-":
                return(a-b);
            case "*":
                return(a*b);
            case "/":
                return(a/b);
            case "%":
                return(a*b/100);
            case "^":
                return(Math.pow(a,b));
            default:
                return(0.0);
        }
    }
    public static BigInteger factorial(BigInteger f){
        if(f.compareTo(new BigInteger("1"))<=0){
            return (new BigInteger("1"));
        }else{
            return (f.multiply(factorial(f.subtract(new BigInteger("1")))));
        }
    }
    private String calculating(String eq){
        try{
            for(int i=0;i<equation.length();i++){
                char c=eq.charAt(i);
                if(c=='A'){
                    eq=eq.substring(0,i)+ans+eq.substring(i+1);
                    break;
                }
            }
            ans=calculation(eq);
            return(ans);
        }catch(Exception e){
            return("Syntax Error");
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

            equation=findViewById(R.id.equationText);
            result=findViewById(R.id.answerText);

            add=findViewById(R.id.btnAdd);
            substract=findViewById(R.id.btnSubtract);
            multiply=findViewById(R.id.btnMultiply);
            divide=findViewById(R.id.btnDivide);
            zero=findViewById(R.id.btn0);
            one=findViewById(R.id.btn1);
            two=findViewById(R.id.btn2);
            three=findViewById(R.id.btn3);
            four=findViewById(R.id.btn4);
            five=findViewById(R.id.btn5);
            six=findViewById(R.id.btn6);
            seven=findViewById(R.id.btn7);
            eight=findViewById(R.id.btn8);
            nine=findViewById(R.id.btn9);
            percentage=findViewById(R.id.btnPercentage);
            bracketclose=findViewById(R.id.btnCloseBracket);
            bracketopen=findViewById(R.id.btnOpenBracket);
            power=findViewById(R.id.btnPower);
            dot=findViewById(R.id.btndot);
            del=findViewById(R.id.btnDelete);
            ac=findViewById(R.id.btnClear);
            equals=findViewById(R.id.btnequal);
            fact=findViewById(R.id.btnFact);
            anser=findViewById(R.id.btnAns);

            substract.setOnClickListener(new View.OnClickListener() {
                @Override

                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="-";
                    equation.setText(r);
                }
            });
            add.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="+";
                    equation.setText(r);
                }
            });
            zero.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="0";
                    equation.setText(r);
                }
            });
            one.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="1";
                    equation.setText(r);
                }
            });
            two.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="2";
                    equation.setText(r);
                }
            });
            three.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="3";
                    equation.setText(r);
                }
            });
            four.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="4";
                    equation.setText(r);
                }
            });
            five.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="5";
                    equation.setText(r);
                }
            });
            six.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="6";
                    equation.setText(r);
                }
            });
            seven.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="7";
                    equation.setText(r);
                }
            });
            eight.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="8";
                    equation.setText(r);
                }
            });
            nine.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="9";
                    equation.setText(r);
                }
            });
            multiply.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="*";
                    equation.setText(r);
                }
            });
            divide.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="/";
                    equation.setText(r);
                }
            });
            power.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="^";
                    equation.setText(r);
                }
            });
            percentage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="%";
                    equation.setText(r);
                }
            });
            dot.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="0";
                    }
                    r+=".";
                    equation.setText(r);
                }
            });
            ac.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(!first) {
                        first = true;
                        r="0";
                    }
                    equation.setText(r);
                }
            });
            del.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    r=r.substring(0,r.length()-1);
                    equation.setText(r);
                }
            });
            anser.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+='A';
                    equation.setText(r);
                }
            });
            fact.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="!";
                    equation.setText(r);
                }
            });
            bracketclose.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+=")";
                    equation.setText(r);
                }
            });
            bracketopen.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    if(first) {
                        first = false;
                        r="";
                    }
                    r+="(";
                    equation.setText(r);
                }
            });
            equals.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String r=equation.getText().toString();
                    r=calculating(r);
                    result.setText(r);
                }
            });
    }
}