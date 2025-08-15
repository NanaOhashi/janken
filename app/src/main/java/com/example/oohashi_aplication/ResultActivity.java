package com.example.oohashi_aplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity
{
    //1.お約束
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.androidmanifest);

        public void LoopImage()
        {
            //Threadを使う
            new Thread(()->{
              while (IsRunnning){

            //メインスレッドでのUI操作は禁止なので例外になる
                  // imageView.setImageResource(…)はここではできない
                  // →MainActivityから画像表示だけを呼ぶようにする
                  try{
                      Thread.sleep(100);//0.5秒ごとに進めたい

                      imageView.post(()->showNextImage(imageView));
                  }catch (InterruptedException e){
                      break;
                  }
                  }
              }).start();
        }

        public void showNextImage(ImageView imageView)
        {
            imageView.setImageResource(imagelds[currentIndex]);
                currentIndex = (currentIndex + 1) % imagelds.length;
        }

        private boolean IsRunnning = true;

        private ImageView imageView;

        private int[] imagelds = new int[]{
                R.drawable.guu,
                R.drawable.choki,
                R.drawable.paa,
        };

        private int currentIndex = 0;


    }
}
