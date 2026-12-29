package com.lightsourcelabs.droidlab.ambient;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import com.lightsourcelabs.droidlab.ambient.EdgeLightingActivity;
import p005B.AbstractC0025a;
import p018D2.C0301i0;
import p018D2.C0331o0;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p060M2.AbstractC1082f;
import p060M2.InterfaceC1078b;
import p071P.C1192b;
import p117b.AbstractActivityC1798l;
import p191r0.C2941a0;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class EdgeLightingActivity extends AbstractActivityC1798l {

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ int f6895E = 0;

    /* JADX INFO: renamed from: B */
    public final String f6896B = "DroidLab:EdgeLighting";

    /* JADX INFO: renamed from: C */
    public final Handler f6897C = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: D */
    public PowerManager.WakeLock f6898D;

    /* JADX WARN: Code duplicated, block: B:101:0x0343  */
    /* JADX WARN: Code duplicated, block: B:102:0x0345  */
    /* JADX WARN: Code duplicated, block: B:103:0x034a A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0352  */
    /* JADX WARN: Code duplicated, block: B:106:0x0353  */
    /* JADX WARN: Code duplicated, block: B:107:0x0357 A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x035f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0360  */
    /* JADX WARN: Code duplicated, block: B:111:0x0364 A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x036a  */
    /* JADX WARN: Code duplicated, block: B:114:0x036b A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0371  */
    /* JADX WARN: Code duplicated, block: B:117:0x0372  */
    /* JADX WARN: Code duplicated, block: B:118:0x0375 A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x037d  */
    /* JADX WARN: Code duplicated, block: B:121:0x037e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0382 A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x038a  */
    /* JADX WARN: Code duplicated, block: B:125:0x038b  */
    /* JADX WARN: Code duplicated, block: B:126:0x038f A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0397  */
    /* JADX WARN: Code duplicated, block: B:129:0x0398  */
    /* JADX WARN: Code duplicated, block: B:130:0x039b A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:133:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x03e0 A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03ec A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0234  */
    /* JADX WARN: Code duplicated, block: B:71:0x025d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0268  */
    /* JADX WARN: Code duplicated, block: B:77:0x026c A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x029e A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0331 A[Catch: Exception -> 0x021f, TRY_ENTER, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0339  */
    /* JADX WARN: Code duplicated, block: B:99:0x033b A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:47:0x0204, B:50:0x0218, B:63:0x0236, B:73:0x0262, B:77:0x026c, B:78:0x0278, B:80:0x029e, B:83:0x02c1, B:86:0x02c8, B:88:0x02f3, B:91:0x02fa, B:92:0x031f, B:96:0x0331, B:99:0x033b, B:103:0x034a, B:107:0x0357, B:111:0x0364, B:114:0x036b, B:118:0x0375, B:122:0x0382, B:126:0x038f, B:130:0x039b, B:134:0x03a7, B:136:0x03b1, B:145:0x03c7, B:149:0x03d2, B:151:0x03e0, B:152:0x03e5, B:154:0x03ec, B:155:0x03f1, B:56:0x0224, B:59:0x022c), top: B:166:0x0204 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p117b.AbstractActivityC1798l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Float fM1030X;
        String str;
        String str2;
        final long j4;
        ViewGroup viewGroup;
        View c0331o0;
        String string;
        Drawable drawableLoadIcon;
        float f;
        LinearLayout linearLayout;
        int i4;
        FrameLayout.LayoutParams layoutParams;
        boolean z4;
        int i5;
        int i6;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        }
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
        Window window = getWindow();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.flags |= 768;
        if (i7 >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        getWindow().addFlags(2621568);
        int intExtra = getIntent().getIntExtra("PROFILE_ID", 1);
        SharedPreferences sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("CUSTOM_TIMEOUT_ENABLED", sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + intExtra + "_custom_timeout_enabled", false)));
        Object obj = sharedPreferences.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
        if (obj == null) {
            obj = sharedPreferences.getAll().get("flutter.edge_lighting_profile_" + intExtra + "_screen_timeout_seconds");
        }
        float floatExtra = getIntent().getFloatExtra("SCREEN_TIMEOUT_SECONDS", obj instanceof Number ? ((Number) obj).floatValue() : (!(obj instanceof String) || (fM1030X = AbstractC0443m.m1030X((String) obj)) == null) ? 10.0f : fM1030X.floatValue());
        long j5 = 3500;
        if (booleanExtra) {
            long j6 = (long) (1000.0f * floatExtra);
            if (j6 >= 3500) {
                j5 = j6;
            }
        }
        String str3 = this.f6896B;
        Log.d(str3, "[Activity] onCreate: profileId=" + intExtra + ", isCustomTimeout=" + booleanExtra + ", customTimeoutSec=" + floatExtra + " -> totalDurationMs=" + j5 + "ms");
        try {
            Object systemService = getSystemService("power");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(805306378, "DroidLab:EdgeLightingActivityWakeLock");
            long j7 = 2000 + j5;
            wakeLockNewWakeLock.acquire(j7);
            this.f6898D = wakeLockNewWakeLock;
            Log.d(str3, "[Activity] Acquired WakeLock for " + j7 + "ms");
        } catch (Exception e2) {
            AbstractC0025a.m60v("[Activity] Failed to acquire wake lock: ", e2.getMessage(), str3);
        }
        String stringExtra = getIntent().getStringExtra("PRESET");
        String stringExtra2 = getIntent().getStringExtra("STYLE");
        String stringExtra3 = getIntent().getStringExtra("PACKAGE_NAME");
        String stringExtra4 = getIntent().getStringExtra("TITLE");
        String stringExtra5 = getIntent().getStringExtra("TEXT");
        Float fValueOf = getIntent().hasExtra("CORNER_RADIUS_DP") ? Float.valueOf(getIntent().getFloatExtra("CORNER_RADIUS_DP", 96.0f)) : null;
        String stringExtra6 = getIntent().getStringExtra("APP_INFO_POSITION");
        if (stringExtra6 == null) {
            stringExtra6 = "center";
        }
        ViewGroup frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setKeepScreenOn(true);
        String str4 = stringExtra6;
        InterfaceC1078b interfaceC1078bM1963c = AbstractC1082f.m1963c(stringExtra);
        if (interfaceC1078bM1963c != null) {
            long j8 = j5;
            C2941a0 c2941a0 = new C2941a0(this);
            viewGroup = frameLayout;
            str = stringExtra3;
            str2 = stringExtra5;
            c2941a0.setContent(new C1192b(22721839, true, new C0301i0(sharedPreferences, str, c2941a0, fValueOf, interfaceC1078bM1963c, 0)));
            c0331o0 = c2941a0;
            j4 = j8;
        } else {
            long j9 = j5;
            str = stringExtra3;
            str2 = stringExtra5;
            Float f4 = fValueOf;
            j4 = j9;
            viewGroup = frameLayout;
            c0331o0 = new C0331o0(this, stringExtra, stringExtra2, f4 != null ? f4.floatValue() : 32.0f);
        }
        viewGroup.addView(c0331o0, new FrameLayout.LayoutParams(-1, -1));
        try {
            if (getIntent().getBooleanExtra("SHOW_APP_INFO", sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_show_app_info", true))) {
                if (stringExtra4 != null && stringExtra4.length() != 0) {
                    if (str != null) {
                        string = null;
                        drawableLoadIcon = null;
                    } else {
                        string = null;
                        drawableLoadIcon = null;
                    }
                    if (string != null) {
                        string = stringExtra4;
                    } else {
                        string = stringExtra4;
                    }
                    if (drawableLoadIcon == null) {
                        drawableLoadIcon = getApplicationInfo().loadIcon(getPackageManager());
                    }
                    f = getResources().getDisplayMetrics().density;
                    linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(1);
                    int i8 = (int) (24 * f);
                    int i9 = (int) (20 * f);
                    linearLayout.setPadding(i8, i9, i8, i9);
                    if (drawableLoadIcon != null) {
                        ImageView imageView = new ImageView(this);
                        imageView.setImageDrawable(drawableLoadIcon);
                        int i10 = (int) (48 * f);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i10, i10);
                        layoutParams2.bottomMargin = (int) (12 * f);
                        imageView.setLayoutParams(layoutParams2);
                        linearLayout.addView(imageView);
                    }
                    i4 = 17;
                    if (string != null) {
                        TextView textView = new TextView(this);
                        textView.setText(string);
                        textView.setTextColor(-1);
                        textView.setTextSize(2, 16.0f);
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                        textView.setGravity(17);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams3.bottomMargin = (int) (6 * f);
                        textView.setLayoutParams(layoutParams3);
                        linearLayout.addView(textView);
                    }
                    if (str2 != null) {
                        TextView textView2 = new TextView(this);
                        textView2.setText(str2);
                        textView2.setTextColor(Color.parseColor("#CCCCCC"));
                        textView2.setTextSize(2, 13.0f);
                        textView2.setGravity(17);
                        textView2.setMaxLines(3);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        linearLayout.addView(textView2);
                    }
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    switch (str4.hashCode()) {
                        case -1664084604:
                            if (!str4.equals("upper_left")) {
                                i4 = 8388659;
                            }
                            break;
                        case -1425218606:
                            if (!str4.equals("upper_middle")) {
                                i4 = 49;
                            }
                            break;
                        case -619426978:
                            if (!str4.equals("lower_right")) {
                                i4 = 8388693;
                            }
                            break;
                        case -41354177:
                            if (!str4.equals("upper_right")) {
                                i4 = 8388661;
                            }
                            break;
                        case 103164673:
                            if (!str4.equals("lower")) {
                                i4 = 81;
                            }
                            break;
                        case 111499426:
                            if (!str4.equals("upper")) {
                                i4 = 49;
                            }
                            break;
                        case 292527538:
                            if (!str4.equals("center_right")) {
                                i4 = 8388629;
                            }
                            break;
                        case 1226761861:
                            if (!str4.equals("lower_left")) {
                                i4 = 8388691;
                            }
                            break;
                        case 1671821745:
                            if (!str4.equals("center_left")) {
                                i4 = 8388627;
                            }
                            break;
                        case 2129361043:
                            if (!str4.equals("lower_middle")) {
                                i4 = 81;
                            }
                            break;
                    }
                    layoutParams.gravity = i4;
                    if (str4.endsWith("_left")) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        i5 = 48;
                    } else {
                        i5 = 32;
                    }
                    layoutParams.leftMargin = (int) (i5 * f);
                    if (z4) {
                        i6 = 48;
                    } else {
                        i6 = 32;
                    }
                    layoutParams.rightMargin = (int) (i6 * f);
                    if (AbstractC0444n.m1036d0(str4, "upper", false)) {
                        layoutParams.topMargin = (int) (112 * f);
                    }
                    if (AbstractC0444n.m1036d0(str4, "lower", false)) {
                        layoutParams.bottomMargin = (int) (112 * f);
                    }
                    viewGroup.addView(linearLayout, layoutParams);
                } else if ((str2 != null && str2.length() != 0) || (str != null && str.length() != 0)) {
                    if (str != null || str.length() == 0) {
                        string = null;
                        drawableLoadIcon = null;
                    } else {
                        try {
                            PackageManager packageManager = getPackageManager();
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                            AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                            drawableLoadIcon = packageManager.getApplicationIcon(applicationInfo);
                            try {
                                string = packageManager.getApplicationLabel(applicationInfo).toString();
                            } catch (Exception unused) {
                                string = null;
                            }
                        } catch (Exception unused2) {
                            drawableLoadIcon = null;
                        }
                    }
                    if (string != null || string.length() == 0) {
                        string = stringExtra4;
                    }
                    if (drawableLoadIcon == null) {
                        drawableLoadIcon = getApplicationInfo().loadIcon(getPackageManager());
                    }
                    f = getResources().getDisplayMetrics().density;
                    linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(1);
                    int i11 = (int) (24 * f);
                    int i12 = (int) (20 * f);
                    linearLayout.setPadding(i11, i12, i11, i12);
                    if (drawableLoadIcon != null) {
                        ImageView imageView2 = new ImageView(this);
                        imageView2.setImageDrawable(drawableLoadIcon);
                        int i13 = (int) (48 * f);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i13, i13);
                        layoutParams4.bottomMargin = (int) (12 * f);
                        imageView2.setLayoutParams(layoutParams4);
                        linearLayout.addView(imageView2);
                    }
                    i4 = 17;
                    if (string != null && string.length() != 0) {
                        TextView textView3 = new TextView(this);
                        textView3.setText(string);
                        textView3.setTextColor(-1);
                        textView3.setTextSize(2, 16.0f);
                        textView3.setTypeface(Typeface.DEFAULT_BOLD);
                        textView3.setGravity(17);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams5.bottomMargin = (int) (6 * f);
                        textView3.setLayoutParams(layoutParams5);
                        linearLayout.addView(textView3);
                    }
                    if (str2 != null && str2.length() != 0) {
                        TextView textView4 = new TextView(this);
                        textView4.setText(str2);
                        textView4.setTextColor(Color.parseColor("#CCCCCC"));
                        textView4.setTextSize(2, 13.0f);
                        textView4.setGravity(17);
                        textView4.setMaxLines(3);
                        textView4.setEllipsize(TextUtils.TruncateAt.END);
                        linearLayout.addView(textView4);
                    }
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    switch (str4.hashCode()) {
                        case -1664084604:
                            if (!str4.equals("upper_left")) {
                                i4 = 8388659;
                            }
                            break;
                        case -1425218606:
                            if (!str4.equals("upper_middle")) {
                                i4 = 49;
                            }
                            break;
                        case -619426978:
                            if (!str4.equals("lower_right")) {
                                i4 = 8388693;
                            }
                            break;
                        case -41354177:
                            if (!str4.equals("upper_right")) {
                                i4 = 8388661;
                            }
                            break;
                        case 103164673:
                            if (!str4.equals("lower")) {
                                i4 = 81;
                            }
                            break;
                        case 111499426:
                            if (!str4.equals("upper")) {
                                i4 = 49;
                            }
                            break;
                        case 292527538:
                            if (!str4.equals("center_right")) {
                                i4 = 8388629;
                            }
                            break;
                        case 1226761861:
                            if (!str4.equals("lower_left")) {
                                i4 = 8388691;
                            }
                            break;
                        case 1671821745:
                            if (!str4.equals("center_left")) {
                                i4 = 8388627;
                            }
                            break;
                        case 2129361043:
                            if (!str4.equals("lower_middle")) {
                                i4 = 81;
                            }
                            break;
                    }
                    layoutParams.gravity = i4;
                    if (str4.endsWith("_left") || str4.endsWith("_right")) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        i5 = 48;
                    } else {
                        i5 = 32;
                    }
                    layoutParams.leftMargin = (int) (i5 * f);
                    if (z4) {
                        i6 = 48;
                    } else {
                        i6 = 32;
                    }
                    layoutParams.rightMargin = (int) (i6 * f);
                    if (AbstractC0444n.m1036d0(str4, "upper", false)) {
                        layoutParams.topMargin = (int) (112 * f);
                    }
                    if (AbstractC0444n.m1036d0(str4, "lower", false)) {
                        layoutParams.bottomMargin = (int) (112 * f);
                    }
                    viewGroup.addView(linearLayout, layoutParams);
                }
            }
        } catch (Exception e4) {
            AbstractC0025a.m60v("[Activity] Failed to build notification card UI: ", e4.getMessage(), str3);
        }
        setContentView(viewGroup);
        C0331o0 c0331o1 = c0331o0 instanceof C0331o0 ? (C0331o0) c0331o0 : null;
        if (c0331o1 != null) {
            c0331o1.m700b();
        }
        this.f6897C.postDelayed(new Runnable() { // from class: D2.j0
            @Override // java.lang.Runnable
            public final void run() {
                EdgeLightingActivity edgeLightingActivity = this.f1286i;
                String str5 = edgeLightingActivity.f6896B;
                Log.d(str5, "[Activity] Total duration " + j4 + "ms elapsed: Locking screen via AccessibilityService and finishing activity.");
                try {
                    edgeLightingActivity.getWindow().clearFlags(2097280);
                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (tapAccessibilityService == null || Build.VERSION.SDK_INT < 28) {
                        Log.w(str5, "[Activity] TapAccessibilityService.instance is null or SDK < P. Unable to lock screen via AccessibilityService.");
                    } else {
                        tapAccessibilityService.performGlobalAction(8);
                    }
                } catch (Exception e5) {
                    AbstractC0025a.m60v("[Activity] Failed to lock screen via AccessibilityService: ", e5.getMessage(), str5);
                }
                edgeLightingActivity.finish();
            }
        }, j4);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        String str = "[Activity] onDestroy called (isFinishing=" + isFinishing() + ")";
        String str2 = this.f6896B;
        Log.d(str2, str);
        this.f6897C.removeCallbacksAndMessages(null);
        try {
            PowerManager.WakeLock wakeLock = this.f6898D;
            if (wakeLock != null && wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.f6898D;
                if (wakeLock2 != null) {
                    wakeLock2.release();
                }
                Log.d(str2, "[Activity] Released WakeLock");
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("[Activity] Error releasing WakeLock: ", e2.getMessage(), str2);
        }
        this.f6898D = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        Log.d(this.f6896B, "[Activity] onPause called (isFinishing=" + isFinishing() + ")");
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        Log.d(this.f6896B, "[Activity] onStop called (isFinishing=" + isFinishing() + ")");
    }
}
