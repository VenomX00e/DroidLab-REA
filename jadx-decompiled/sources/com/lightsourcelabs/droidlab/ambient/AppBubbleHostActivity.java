package com.lightsourcelabs.droidlab.ambient;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.List;
import p005B.AbstractC0025a;
import p024E3.AbstractC0437g;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class AppBubbleHostActivity extends Activity {

    /* JADX INFO: renamed from: i */
    public boolean f6894i;

    /* JADX INFO: renamed from: a */
    public final Intent m4173a(String str) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(intent, 0);
        AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
        ResolveInfo resolveInfo = (ResolveInfo) AbstractC2349l.m4548T(listQueryIntentActivities);
        if (resolveInfo != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return Intent.makeMainActivity(new ComponentName(activityInfo.packageName, activityInfo.name));
        }
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() & (-268435457));
        return launchIntentForPackage;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().getDecorView().setBackgroundColor(0);
        getWindow().clearFlags(2);
        getWindow().setDimAmount(0.0f);
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(2621440);
        }
        if (bundle != null) {
            this.f6894i = bundle.getBoolean("launched", false);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        String stringExtra = getIntent().getStringExtra("host_target_package");
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        try {
            if (AbstractC0437g.m1009h0(stringExtra, "/", false)) {
                stringExtra = AbstractC0437g.m1006C0(stringExtra, "/");
            }
            Object systemService = getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            int iHashCode = stringExtra.hashCode() & Integer.MAX_VALUE;
            if (notificationManager != null) {
                notificationManager.cancel(iHashCode);
            }
        } catch (Exception e2) {
            AbstractC0025a.m53o("Error cancelling bubble notification on destroy: ", e2.getMessage(), "AppBubbleHostActivity");
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f6894i) {
            return;
        }
        this.f6894i = true;
        String stringExtra = getIntent().getStringExtra("host_target_component");
        String stringExtra2 = getIntent().getStringExtra("host_target_package");
        Intent intentM4173a = null;
        if (stringExtra != null) {
            try {
                if (stringExtra.length() != 0) {
                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(stringExtra);
                    if (componentNameUnflattenFromString != null) {
                        intentM4173a = Intent.makeMainActivity(componentNameUnflattenFromString);
                    } else if (stringExtra2 != null && stringExtra2.length() != 0) {
                        intentM4173a = m4173a(stringExtra2);
                    }
                } else if (stringExtra2 != null && stringExtra2.length() != 0) {
                    intentM4173a = m4173a(stringExtra2);
                }
            } catch (Throwable th) {
                Log.e("AppBubbleHostActivity", "Could not start app inside bubble: " + th.getMessage(), th);
                finish();
                return;
            }
        } else if (stringExtra2 != null) {
            intentM4173a = m4173a(stringExtra2);
        }
        if (intentM4173a != null) {
            intentM4173a.setFlags(intentM4173a.getFlags() & (-268435457));
            startActivity(intentM4173a);
            overridePendingTransition(0, 0);
        } else {
            Log.w("AppBubbleHostActivity", "No valid launch intent found for " + stringExtra + " / " + stringExtra2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        AbstractC3284h.m5898e(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("launched", this.f6894i);
    }
}
