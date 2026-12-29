package com.lightsourcelabs.droidlab.widget;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.os.Bundle;
import com.lightsourcelabs.droidlab.MainActivity;
import java.util.concurrent.ExecutorService;
import p056L2.RunnableC1032e;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class HomescreenWidgetConfigureActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        Intent intent = getIntent();
        int i4 = 0;
        if (intent != null && (extras = intent.getExtras()) != null) {
            i4 = extras.getInt("appWidgetId", 0);
        }
        if (i4 != 0) {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this);
            ExecutorService executorService = HomescreenWidgetProvider.f6906a;
            AbstractC3284h.m5895b(appWidgetManager);
            HomescreenWidgetProvider.f6906a.execute(new RunnableC1032e(this, appWidgetManager, i4, 1));
            Intent intent2 = new Intent();
            intent2.putExtra("appWidgetId", i4);
            setResult(-1, intent2);
            Intent intent3 = new Intent(this, (Class<?>) MainActivity.class);
            intent3.addFlags(268435456);
            intent3.putExtra("open_feature", "homescreen_widgets");
            intent3.putExtra("appWidgetId", i4);
            startActivity(intent3);
        }
        finish();
    }
}
