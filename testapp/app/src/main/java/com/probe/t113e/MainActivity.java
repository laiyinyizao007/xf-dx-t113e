package com.probe.t113e;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int clicks = 0;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.WHITE);
        root.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("安装成功 INSTALL OK");
        title.setTextSize(36);
        title.setTextColor(Color.BLACK);

        TextView info = new TextView(this);
        info.setTextSize(20);
        info.setTextColor(Color.BLACK);
        info.setText("包名: " + getPackageName()
                + "\n机型: " + Build.MANUFACTURER + " " + Build.MODEL
                + "\nAndroid " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")"
                + "\nABI: " + Build.SUPPORTED_ABIS[0]);

        final Button btn = new Button(this);
        btn.setText("点我 (0)");
        btn.setTextSize(28);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                clicks++;
                btn.setText("点我 (" + clicks + ")");
                Toast.makeText(MainActivity.this, "点击 " + clicks, Toast.LENGTH_SHORT).show();
            }
        });

        root.addView(title);
        root.addView(info);
        root.addView(btn);
        setContentView(root);
    }
}
