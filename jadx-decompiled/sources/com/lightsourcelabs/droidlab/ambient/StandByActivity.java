package com.lightsourcelabs.droidlab.ambient;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.C1760Y;
import androidx.lifecycle.C1777q;
import androidx.lifecycle.C1778r;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.InterfaceC1759X;
import java.util.concurrent.atomic.AtomicReference;
import p013C2.C0134u;
import p018D2.C0200K2;
import p019D3.AbstractC0387h;
import p028F2.AbstractC0481H;
import p028F2.AbstractC0505c;
import p028F2.C0478F0;
import p028F2.C0480G0;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0603m0;
import p043I3.C0870Q;
import p053K3.AbstractC0994n;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p071P.C1192b;
import p076Q0.AbstractC1260b;
import p076Q0.AbstractC1262d;
import p080R0.AbstractC1312d;
import p106Y2.C1496k;
import p113a1.AbstractC1589G;
import p113a1.C1604W;
import p113a1.C1606Y;
import p117b.AbstractActivityC1798l;
import p122c.AbstractC1846a;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p191r0.C2941a0;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class StandByActivity extends AbstractActivityC1798l implements SensorEventListener {

    /* JADX INFO: renamed from: F */
    public static volatile boolean f6900F;

    /* JADX INFO: renamed from: B */
    public SensorManager f6901B;

    /* JADX INFO: renamed from: C */
    public long f6902C;

    /* JADX INFO: renamed from: D */
    public boolean f6903D;

    /* JADX INFO: renamed from: E */
    public final C0134u f6904E = new C0134u(1, this);

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // p117b.AbstractActivityC1798l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        StandByActivity standByActivity;
        super.onCreate(bundle);
        int i4 = 0;
        this.f6903D = getIntent().getBooleanExtra("is_preview", false);
        setShowWhenLocked(true);
        setTurnScreenOn(true);
        getWindow().addFlags(128);
        Window window = getWindow();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            AbstractC1589G.m3010a(window, false);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
        Window window2 = getWindow();
        C1496k c1496k = new C1496k(getWindow().getDecorView());
        AbstractC1312d c1606y = Build.VERSION.SDK_INT >= 30 ? new C1606Y(window2, c1496k) : new C1604W(window2, c1496k);
        c1606y.mo2401x();
        c1606y.mo2396Q();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("com.lightsourcelabs.droidlab.ambient.ACTION_EXIT_STANDBY");
        C0134u c0134u = this.f6904E;
        if (i5 >= 33) {
            standByActivity = this;
            AbstractC1262d.m2259a(standByActivity, c0134u, intentFilter, null, null, 4);
        } else {
            standByActivity = this;
            AbstractC1260b.m2256a(standByActivity, c0134u, intentFilter, null, null, 4);
        }
        if (AbstractC1312d.f4761c == null) {
            SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("nightstand", 0);
            AbstractC3284h.m5897d(sharedPreferences, "getSharedPreferences(...)");
            AbstractC1312d.f4761c = sharedPreferences;
        }
        if (AbstractC1312d.f4762d == null) {
            SharedPreferences sharedPreferences2 = getApplicationContext().getSharedPreferences("droidlab_prefs", 0);
            AbstractC3284h.m5897d(sharedPreferences2, "getSharedPreferences(...)");
            AbstractC1312d.f4762d = sharedPreferences2;
        }
        if (!AbstractC0505c.f2351c) {
            AbstractC0505c.f2351c = true;
            Context applicationContext = getApplicationContext();
            Object systemService = applicationContext.getSystemService("batterymanager");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            BatteryManager batteryManager = (BatteryManager) systemService;
            Intent intentRegisterReceiver = applicationContext.registerReceiver(new C0134u(3, batteryManager), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                AbstractC0505c.m1079a(batteryManager, intentRegisterReceiver);
            }
        }
        if (!AbstractC0481H.f2250e) {
            AbstractC0481H.f2250e = true;
            AbstractC0481H.m1070a(this);
            AbstractC0481H.f2249d.post(AbstractC0481H.f2252g);
        }
        SharedPreferences sharedPreferences3 = AbstractC1312d.f4762d;
        if (sharedPreferences3 == null) {
            AbstractC3284h.m5903j("mainSp");
            throw null;
        }
        String string = sharedPreferences3.getString("feature_config_standby_orientation", "landscape");
        setRequestedOrientation((string != null ? string : "landscape").equals("portrait") ? 7 : 6);
        Object systemService2 = getSystemService((Class<Object>) SensorManager.class);
        AbstractC3284h.m5897d(systemService2, "getSystemService(...)");
        standByActivity.f6901B = (SensorManager) systemService2;
        C1192b c1192b = new C1192b(1153916653, true, new C0200K2(i4, this));
        ViewGroup.LayoutParams layoutParams = AbstractC1846a.f6416a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C2941a0 c2941a0 = childAt instanceof C2941a0 ? (C2941a0) childAt : null;
        if (c2941a0 != null) {
            c2941a0.setParentCompositionContext(null);
            c2941a0.setContent(c1192b);
            return;
        }
        C2941a0 c2941a1 = new C2941a0(this);
        c2941a1.setParentCompositionContext(null);
        c2941a1.setContent(c1192b);
        View decorView2 = getWindow().getDecorView();
        if (AbstractC1750N.m3580e(decorView2) == null) {
            AbstractC1750N.m3582g(decorView2, this);
        }
        if (((InterfaceC1759X) AbstractC0387h.m898b0(AbstractC0387h.m900d0(AbstractC0387h.m899c0(decorView2, C1760Y.f6108m), C1760Y.f6109n))) == null) {
            decorView2.setTag(com.lightsourcelabs.droidlab.R.id.view_tree_view_model_store_owner, this);
        }
        if (C2528a.m4943l(decorView2) == null) {
            decorView2.setTag(com.lightsourcelabs.droidlab.R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(c2941a1, AbstractC1846a.f6416a);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        try {
            unregisterReceiver(this.f6904E);
        } catch (Exception unused) {
        }
        AbstractC0481H.f2250e = false;
        AbstractC0481H.f2249d.removeCallbacks(AbstractC0481H.f2252g);
        AbstractC0481H.m1071b();
        AbstractC0481H.f2248c = null;
        AbstractC0481H.f2246a.m1670f(null);
        super.onDestroy();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f6903D) {
            return;
        }
        SharedPreferences sharedPreferences = AbstractC1312d.f4762d;
        if (sharedPreferences == null) {
            AbstractC3284h.m5903j("mainSp");
            throw null;
        }
        boolean z4 = true;
        if (sharedPreferences.getBoolean("feature_config_standby_require_upright", true) && sensorEvent != null) {
            SharedPreferences sharedPreferences2 = AbstractC1312d.f4762d;
            if (sharedPreferences2 == null) {
                AbstractC3284h.m5903j("mainSp");
                throw null;
            }
            String string = sharedPreferences2.getString("feature_config_standby_orientation", "landscape");
            if (!(string != null ? string : "landscape").equals("portrait") ? Math.abs(sensorEvent.values[1]) <= 7.5f : Math.abs(sensorEvent.values[0]) <= 7.5f) {
                z4 = false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!z4) {
                this.f6902C = 0L;
                return;
            }
            if (this.f6902C == 0) {
                this.f6902C = jElapsedRealtime;
            }
            if (jElapsedRealtime - this.f6902C > 1200) {
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        C1778r c1778r;
        super.onStart();
        f6900F = true;
        if (!this.f6903D) {
            SensorManager sensorManager = this.f6901B;
            if (sensorManager == null) {
                AbstractC3284h.m5903j("sensors");
                throw null;
            }
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            if (defaultSensor != null) {
                SensorManager sensorManager2 = this.f6901B;
                if (sensorManager2 == null) {
                    AbstractC3284h.m5903j("sensors");
                    throw null;
                }
                sensorManager2.registerListener(this, defaultSensor, 3);
            }
        }
        AbstractC0481H.m1070a(this);
        C0870Q c0870q = C0480G0.f2243a;
        C1785y c1785y = this.f6280i;
        AbstractC3284h.m5898e(c1785y, "<this>");
        AtomicReference atomicReference = c1785y.f6129a;
        loop0: while (true) {
            c1778r = (C1778r) atomicReference.get();
            if (c1778r != null) {
                break;
            }
            C0603m0 c0603m0M1200c = AbstractC0624y.m1200c();
            C1090e c1090e = AbstractC0557E.f2515a;
            c1778r = new C1778r(c1785y, AbstractC2517d.m4923p(c0603m0M1200c, AbstractC0994n.f3799a.f2716n));
            do {
                if (atomicReference.compareAndSet(null, c1778r)) {
                    C1090e c1090e2 = AbstractC0557E.f2515a;
                    AbstractC0624y.m1215r(c1778r, AbstractC0994n.f3799a.f2716n, new C1777q(c1778r, null), 2);
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        if (System.currentTimeMillis() - C0480G0.f2245c >= 1800000 || C0480G0.f2243a.getValue() == null) {
            Context applicationContext = getApplicationContext();
            C1090e c1090e3 = AbstractC0557E.f2515a;
            AbstractC0624y.m1215r(c1778r, ExecutorC1089d.f4068k, new C0478F0(applicationContext, null), 2);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        f6900F = false;
        if (!this.f6903D) {
            SensorManager sensorManager = this.f6901B;
            if (sensorManager == null) {
                AbstractC3284h.m5903j("sensors");
                throw null;
            }
            sensorManager.unregisterListener(this);
        }
        super.onStop();
    }
}
