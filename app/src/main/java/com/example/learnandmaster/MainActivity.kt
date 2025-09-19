package com.example.learnandmaster
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MainActivity : AppCompatActivity(), View.OnClickListener{
    lateinit var btnadd: Button
    lateinit var btnsub: Button
    lateinit var btnmul: Button
    lateinit var btndiv: Button

    lateinit var et_a: EditText
    lateinit var et_b: EditText
    private lateinit var resultTV: TextView
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnadd = findViewById(R.id.btnadd)
        btnsub = findViewById(R.id.btnsub)
        btnmul = findViewById(R.id.btnmul)
        btndiv = findViewById(R.id.btndiv)
        et_a=findViewById(R.id.et_a)
        et_b=findViewById(R.id.et_b)
        resultTV=findViewById(R.id.result_tv)

        btnadd.setOnClickListener(this)
        btnsub.setOnClickListener(this)
        btnmul.setOnClickListener(this)
        btndiv.setOnClickListener(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    override fun onClick(v: View?) {
        var a = et_a.text.toString().toDouble()
        var b = et_b.text.toString().toDouble()
        var result = 0.0
         when(v?.id){
             R.id.btnadd->{
                 result =a+b
             }
             R.id.btnsub->{
                 result= a-b
             }
             R.id.btnmul->{
                 result=a*b
             }
             R.id.btndiv->{
                 result=a/b
             }
         }
        resultTV.text = "Result is $result"
    }
}