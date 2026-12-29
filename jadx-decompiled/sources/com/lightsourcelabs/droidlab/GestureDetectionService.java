package com.lightsourcelabs.droidlab;

import android.app.AlarmManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.appwidget.AppWidgetHost;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.ambient.StandByActivity;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import com.lightsourcelabs.droidlab.receiver.RestartReceiver;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p013C2.C0101a0;
import p013C2.C0112g;
import p013C2.C0126n;
import p013C2.C0128o;
import p013C2.C0129p;
import p013C2.C0132s;
import p013C2.C0134u;
import p013C2.C0135v;
import p013C2.C0137x;
import p013C2.C0138y;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0095V;
import p013C2.RunnableC0104c;
import p013C2.RunnableC0130q;
import p013C2.RunnableC0131r;
import p013C2.RunnableC0136w;
import p018D2.AbstractC0196J2;
import p018D2.AbstractC0225R0;
import p018D2.AbstractC0262a1;
import p018D2.AbstractC0363v2;
import p018D2.AbstractC0370x1;
import p018D2.C0159A1;
import p018D2.C0171D1;
import p018D2.C0203L1;
import p018D2.C0205M;
import p018D2.C0230S1;
import p018D2.C0231S2;
import p018D2.C0244W;
import p018D2.C0246W1;
import p018D2.C0265b;
import p018D2.C0279d3;
import p018D2.C0291g0;
import p018D2.C0337p1;
import p018D2.C0339p3;
import p018D2.C0340q;
import p018D2.C0343q2;
import p018D2.C0353t0;
import p018D2.C0357u0;
import p018D2.C0376z;
import p018D2.C0378z1;
import p018D2.ComponentCallbacks2C0314k3;
import p018D2.RunnableC0177F;
import p018D2.RunnableC0185H;
import p018D2.RunnableC0356u;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p047J2.C0920a;
import p047J2.C0921b;
import p047J2.C0922c;
import p047J2.C0924e;
import p047J2.C0925f;
import p047J2.C0926g;
import p047J2.C0927h;
import p047J2.C0928i;
import p047J2.C0929j;
import p047J2.C0930k;
import p047J2.C0931l;
import p047J2.C0932m;
import p047J2.C0933n;
import p047J2.C0937r;
import p047J2.RunnableC0923d;
import p052K2.C0975a;
import p052K2.C0976b;
import p052K2.C0977c;
import p052K2.C0978d;
import p052K2.C0979e;
import p052K2.C0980f;
import p080R0.AbstractC1312d;
import p106Y2.AbstractC1489d;
import p110Z2.C1529h;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.C2359v;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: loaded from: classes.dex */
public final class GestureDetectionService extends Service implements SensorEventListener {

    /* JADX INFO: renamed from: O0 */
    public static boolean f6735O0;

    /* JADX INFO: renamed from: P0 */
    public static C0128o f6736P0;

    /* JADX INFO: renamed from: Q0 */
    public static C0101a0 f6737Q0;

    /* JADX INFO: renamed from: R0 */
    public static GestureDetectionService f6738R0;

    /* JADX INFO: renamed from: A */
    public C0230S1 f6739A;

    /* JADX INFO: renamed from: A0 */
    public Sensor f6740A0;

    /* JADX INFO: renamed from: B */
    public ComponentCallbacks2C0314k3 f6741B;

    /* JADX INFO: renamed from: B0 */
    public Sensor f6742B0;

    /* JADX INFO: renamed from: C */
    public C0340q f6743C;

    /* JADX INFO: renamed from: C0 */
    public boolean f6744C0;

    /* JADX INFO: renamed from: D */
    public C0291g0 f6745D;

    /* JADX INFO: renamed from: D0 */
    public long f6746D0;

    /* JADX INFO: renamed from: E */
    public C0357u0 f6747E;

    /* JADX INFO: renamed from: E0 */
    public final float f6748E0;

    /* JADX INFO: renamed from: F */
    public C0279d3 f6749F;

    /* JADX INFO: renamed from: F0 */
    public final float f6750F0;

    /* JADX INFO: renamed from: G */
    public C0975a f6751G;

    /* JADX INFO: renamed from: G0 */
    public final C0135v f6752G0;

    /* JADX INFO: renamed from: H0 */
    public final C0135v f6754H0;

    /* JADX INFO: renamed from: I */
    public boolean f6755I;

    /* JADX INFO: renamed from: I0 */
    public final RunnableC0136w f6756I0;

    /* JADX INFO: renamed from: J0 */
    public final Handler f6758J0;

    /* JADX INFO: renamed from: K0 */
    public RunnableC0130q f6760K0;

    /* JADX INFO: renamed from: L0 */
    public RunnableC0131r f6762L0;

    /* JADX INFO: renamed from: M0 */
    public boolean f6764M0;

    /* JADX INFO: renamed from: N0 */
    public final C0134u f6766N0;

    /* JADX INFO: renamed from: S */
    public String f6771S;

    /* JADX INFO: renamed from: Z */
    public boolean f6778Z;

    /* JADX INFO: renamed from: a0 */
    public float f6779a0;

    /* JADX INFO: renamed from: b0 */
    public float f6780b0;

    /* JADX INFO: renamed from: d0 */
    public boolean f6782d0;

    /* JADX INFO: renamed from: e0 */
    public final float[] f6783e0;

    /* JADX INFO: renamed from: f0 */
    public int f6784f0;

    /* JADX INFO: renamed from: g0 */
    public float f6785g0;

    /* JADX INFO: renamed from: h0 */
    public float f6786h0;

    /* JADX INFO: renamed from: i */
    public SensorManager f6787i;

    /* JADX INFO: renamed from: i0 */
    public boolean f6788i0;

    /* JADX INFO: renamed from: j */
    public Sensor f6789j;

    /* JADX INFO: renamed from: j0 */
    public int f6790j0;

    /* JADX INFO: renamed from: k */
    public Sensor f6791k;

    /* JADX INFO: renamed from: k0 */
    public float f6792k0;

    /* JADX INFO: renamed from: l */
    public Sensor f6793l;

    /* JADX INFO: renamed from: l0 */
    public long f6794l0;

    /* JADX INFO: renamed from: m */
    public Sensor f6795m;

    /* JADX INFO: renamed from: m0 */
    public float f6796m0;

    /* JADX INFO: renamed from: n */
    public C0920a f6797n;

    /* JADX INFO: renamed from: n0 */
    public float f6798n0;

    /* JADX INFO: renamed from: o */
    public C0937r f6799o;

    /* JADX INFO: renamed from: o0 */
    public float f6800o0;

    /* JADX INFO: renamed from: p */
    public C0921b f6801p;

    /* JADX INFO: renamed from: p0 */
    public long f6802p0;

    /* JADX INFO: renamed from: q */
    public C0922c f6803q;

    /* JADX INFO: renamed from: q0 */
    public float f6804q0;

    /* JADX INFO: renamed from: r */
    public C0927h f6805r;

    /* JADX INFO: renamed from: r0 */
    public long f6806r0;

    /* JADX INFO: renamed from: s */
    public C0924e f6807s;

    /* JADX INFO: renamed from: s0 */
    public long f6808s0;

    /* JADX INFO: renamed from: t */
    public C0925f f6809t;

    /* JADX INFO: renamed from: t0 */
    public long f6810t0;

    /* JADX INFO: renamed from: u */
    public C0933n f6811u;

    /* JADX INFO: renamed from: u0 */
    public boolean f6812u0;

    /* JADX INFO: renamed from: v */
    public C0932m f6813v;

    /* JADX INFO: renamed from: v0 */
    public C0112g f6814v0;

    /* JADX INFO: renamed from: w */
    public C0926g f6815w;

    /* JADX INFO: renamed from: w0 */
    public PowerManager f6816w0;

    /* JADX INFO: renamed from: x */
    public C0171D1 f6817x;

    /* JADX INFO: renamed from: x0 */
    public PowerManager.WakeLock f6818x0;

    /* JADX INFO: renamed from: y */
    public C0246W1 f6819y;

    /* JADX INFO: renamed from: y0 */
    public boolean f6820y0;

    /* JADX INFO: renamed from: z */
    public C0343q2 f6821z;

    /* JADX INFO: renamed from: z0 */
    public C0132s f6822z0;

    /* JADX INFO: renamed from: H */
    public Object f6753H = C2359v.f8138i;

    /* JADX INFO: renamed from: J */
    public final C0137x f6757J = new C0137x(0.92f);

    /* JADX INFO: renamed from: K */
    public final C0137x f6759K = new C0137x(0.92f);

    /* JADX INFO: renamed from: L */
    public final C0137x f6761L = new C0137x(0.92f);

    /* JADX INFO: renamed from: M */
    public final C0138y f6763M = new C0138y(1.0f);

    /* JADX INFO: renamed from: N */
    public final C0138y f6765N = new C0138y(1.0f);

    /* JADX INFO: renamed from: O */
    public final C0138y f6767O = new C0138y(1.0f);

    /* JADX INFO: renamed from: P */
    public final C0138y f6768P = new C0138y(0.18f);

    /* JADX INFO: renamed from: Q */
    public float f6769Q = 50.0f;

    /* JADX INFO: renamed from: R */
    public String f6770R = "TOGGLE_FLASHLIGHT";

    /* JADX INFO: renamed from: T */
    public boolean f6772T = true;

    /* JADX INFO: renamed from: U */
    public float f6773U = 3.5f;

    /* JADX INFO: renamed from: V */
    public float f6774V = 300.0f;

    /* JADX INFO: renamed from: W */
    public float f6775W = 0.04f;

    /* JADX INFO: renamed from: X */
    public float f6776X = 6.0f;

    /* JADX INFO: renamed from: Y */
    public long f6777Y = 120;

    /* JADX INFO: renamed from: c0 */
    public float f6781c0 = 9.8f;

    public GestureDetectionService() {
        float[] fArr = new float[40];
        for (int i4 = 0; i4 < 40; i4++) {
            fArr[i4] = 0.0f;
        }
        this.f6783e0 = fArr;
        this.f6790j0 = -1;
        this.f6812u0 = true;
        this.f6820y0 = true;
        this.f6748E0 = 0.25f;
        this.f6750F0 = 0.15f;
        this.f6752G0 = new C0135v(this, 0);
        this.f6754H0 = new C0135v(this, 1);
        this.f6756I0 = new RunnableC0136w(0, this);
        this.f6758J0 = new Handler(Looper.getMainLooper());
        this.f6766N0 = new C0134u(0, this);
    }

    /* JADX INFO: renamed from: a */
    public static final void m4088a(GestureDetectionService gestureDetectionService) {
        if (gestureDetectionService.f6820y0) {
            return;
        }
        Sensor sensor = gestureDetectionService.f6740A0;
        if (sensor != null) {
            SensorManager sensorManager = gestureDetectionService.f6787i;
            if (sensorManager == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager.cancelTriggerSensor(gestureDetectionService.f6752G0, sensor);
        }
        Sensor sensor2 = gestureDetectionService.f6742B0;
        if (sensor2 != null) {
            SensorManager sensorManager2 = gestureDetectionService.f6787i;
            if (sensorManager2 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager2.cancelTriggerSensor(gestureDetectionService.f6754H0, sensor2);
        }
        gestureDetectionService.f6744C0 = false;
        gestureDetectionService.m4104k(false, true);
    }

    /* JADX INFO: renamed from: f */
    public static String m4089f() {
        AccessibilityNodeInfo accessibilityNodeInfoM2366L;
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            String strM4171y = tapAccessibilityService.m4171y();
            if (strM4171y == null) {
                strM4171y = tapAccessibilityService.f6881n;
            }
            if (strM4171y != null) {
                return strM4171y;
            }
        }
        String string = null;
        if (tapAccessibilityService != null && (accessibilityNodeInfoM2366L = AbstractC1312d.m2366L(tapAccessibilityService)) != null) {
            CharSequence packageName = accessibilityNodeInfoM2366L.getPackageName();
            string = packageName != null ? packageName.toString() : null;
            try {
                accessibilityNodeInfoM2366L.recycle();
            } catch (Throwable unused) {
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: j */
    public static float m4090j(SharedPreferences sharedPreferences, String str, float f) {
        try {
            return sharedPreferences.getFloat(str, f);
        } catch (ClassCastException unused) {
            try {
                return sharedPreferences.getInt(str, (int) f);
            } catch (ClassCastException unused2) {
                try {
                    return sharedPreferences.getLong(str, (long) f);
                } catch (ClassCastException unused3) {
                    return f;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m4091A(int i4) {
        try {
            PendingIntent broadcast = PendingIntent.getBroadcast(getApplicationContext(), i4, new Intent(getApplicationContext(), (Class<?>) RestartReceiver.class), 1140850688);
            Object systemService = getApplicationContext().getSystemService("alarm");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            ((AlarmManager) systemService).setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + 300, broadcast);
            Log.d("GestureDetection", "Successfully scheduled service restart alarm in 300ms");
        } catch (Exception e2) {
            AbstractC0025a.m60v("scheduleRestart failed: ", e2.getMessage(), "GestureDetection");
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m4092B() {
        C0291g0 c0291g0;
        if (!m4108o("clipboard") || (c0291g0 = this.f6745D) == null) {
            return;
        }
        c0291g0.m671i();
    }

    /* JADX INFO: renamed from: C */
    public final void m4093C() {
        try {
            try {
                m4100e();
                Notification notificationM4097b = m4097b();
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 34) {
                    if (i4 >= 29) {
                        startForeground(1105, notificationM4097b);
                        return;
                    } else {
                        startForeground(1105, notificationM4097b);
                        return;
                    }
                }
                try {
                    startForeground(1105, notificationM4097b, 1073741824);
                } catch (Exception e2) {
                    Log.w("GestureDetection", "SpecialUse foreground start failed, falling back: " + e2.getMessage());
                    startForeground(1105, notificationM4097b);
                }
            } catch (Throwable th) {
                Log.e("GestureDetection", "Throwable in startForegroundSafely: " + th.getMessage(), th);
            }
        } catch (Exception e4) {
            AbstractC0025a.m54p("Unable to start foreground service (background restriction or ForegroundServiceStartNotAllowedException): ", e4.getMessage(), "GestureDetection", e4);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m4094D(float f, double d3, double d4, double d5, double d6, String str) {
        C0101a0 c0101a0 = f6737Q0;
        if (c0101a0 != null) {
            Double dValueOf = Double.valueOf(f);
            Double dValueOf2 = Double.valueOf(d3);
            Double dValueOf3 = Double.valueOf(d4);
            Double dValueOf4 = Double.valueOf(d5);
            Double dValueOf5 = Double.valueOf(d6);
            final MainActivity mainActivity = c0101a0.f288i;
            final double dDoubleValue = dValueOf.doubleValue();
            final double dDoubleValue2 = dValueOf2.doubleValue();
            final double dDoubleValue3 = dValueOf3.doubleValue();
            final double dDoubleValue4 = dValueOf4.doubleValue();
            final double dDoubleValue5 = dValueOf5.doubleValue();
            mainActivity.runOnUiThread(new Runnable() { // from class: C2.b0
                @Override // java.lang.Runnable
                public final void run() {
                    HashMap map = new HashMap();
                    map.put("strength", Double.valueOf(dDoubleValue));
                    map.put("confidence", Double.valueOf(dDoubleValue2));
                    map.put("interval", Double.valueOf(dDoubleValue3));
                    map.put("gyroPeak", Double.valueOf(dDoubleValue4));
                    map.put("peakWidth", Double.valueOf(dDoubleValue5));
                    C1529h c1529h = mainActivity.f6856u;
                    if (c1529h != null) {
                        c1529h.m2769a(map);
                    }
                }
            });
        }
        Log.d("GestureDetection", "Executing active action '" + this.f6770R + "' triggered by " + str);
        m4095E("back_tap", this.f6770R, this.f6771S);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX INFO: renamed from: E */
    public final void m4095E(String str, String str2, String str3) {
        String string;
        boolean z4;
        long j4;
        long j5;
        AbstractC3284h.m5898e(str, "featureKey");
        AbstractC3284h.m5898e(str2, "actionId");
        String str4 = "GestureDetection";
        if (str2.equals("NONE")) {
            AbstractC0025a.m55q("Suppressed trigger for ", str, " because action is set to NONE", "GestureDetection");
            return;
        }
        String str5 = AbstractC0444n.m1036d0(str, "wrist_twist_", false) ? "wrist_twist" : str;
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = getSharedPreferences("FlutterSharedPreferences", 0);
        if (str.equals("smart_sidebar") && str3 == null) {
            string = AbstractC0025a.m49k("feature_config_smart_sidebar_tool_", str2, "_extra", sharedPreferences, null);
            if (string == null) {
                string = AbstractC0025a.m49k("flutter.smart_sidebar_tool_", str2, "_extra", sharedPreferences2, null);
            }
        } else if (str.equals("floatwidget") && str3 == null) {
            string = sharedPreferences.getString("feature_config_floatwidget_floating_button_target", null);
            if (string == null) {
                string = sharedPreferences2.getString("flutter.feature_config_floatwidget_floating_button_target", null);
            }
        } else {
            string = str3;
        }
        String strM4089f = m4089f();
        if (m4105l(strM4089f)) {
            StringBuilder sbM52n = AbstractC0025a.m52n("Suppressed action for ", str, " / ", str2, " because ");
            sbM52n.append(strM4089f);
            sbM52n.append(" is blacklisted");
            Log.d("GestureDetection", sbM52n.toString());
            return;
        }
        if (m4109p()) {
            Log.d("GestureDetection", "Suppressed action for " + str + " / " + str2 + " due to active Quiet Hours schedule");
            return;
        }
        boolean z5 = sharedPreferences2.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences2.getBoolean("droidlab_is_premium", false);
        boolean z6 = sharedPreferences.getBoolean("is_trial_expired", false);
        long j6 = sharedPreferences.getLong("trial_start_time", 0L);
        try {
            z4 = z5;
            try {
                j4 = getPackageManager().getPackageInfo(getPackageName(), 0).firstInstallTime;
            } catch (Exception unused) {
                j4 = 0;
            }
        } catch (Exception unused2) {
            z4 = z5;
        }
        if (j6 <= 0) {
            j6 = j4;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z7 = !z4 && (z6 || (j6 > 0 && jCurrentTimeMillis > j6 + 604800000));
        if (str2.equals("STUDIO_ROUTINE")) {
            boolean z8 = C0112g.f323c;
            if (!AbstractC1312d.m2393z(this)) {
                Log.d("GestureDetection", "Block trigger for " + str5 + " / " + str2 + " - Studio Trial Expired");
                m4113t(str5, str2);
                return;
            }
            if (string != null && string.length() != 0) {
                if (this.f6814v0 == null) {
                    AbstractC3284h.m5903j("actionExecutor");
                    throw null;
                }
                if (!C0112g.m251b(this, string)) {
                    Log.d("GestureDetection", "Suppressed STUDIO_ROUTINE " + string + " for " + str5 + ": constraints not met");
                    return;
                }
            }
        }
        if (z7) {
            boolean zEquals = str2.equals("STUDIO_ROUTINE");
            long j7 = sharedPreferences.getLong("droidlab_studio_trial_start", 0L);
            long j8 = j7 > 0 ? j7 : sharedPreferences2.getLong("flutter.droidlab_studio_trial_start", 0L);
            boolean z9 = (sharedPreferences.getBoolean("droidlab_studio_trial_active", false) || sharedPreferences2.getBoolean("flutter.droidlab_studio_trial_active", false)) || ((j8 > 0L ? 1 : (j8 == 0L ? 0 : -1)) > 0 && (jCurrentTimeMillis > (j8 + 259200000) ? 1 : (jCurrentTimeMillis == (j8 + 259200000) ? 0 : -1)) <= 0);
            if (!zEquals || !z9) {
                SharedPreferences sharedPreferences3 = getSharedPreferences("droidlab_prefs", 0);
                SharedPreferences sharedPreferences4 = getSharedPreferences("FlutterSharedPreferences", 0);
                boolean z10 = sharedPreferences4.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences4.getBoolean("droidlab_is_premium", false);
                boolean z11 = sharedPreferences3.getBoolean("is_trial_expired", false);
                long j9 = sharedPreferences3.getLong("trial_start_time", 0L);
                try {
                    j5 = getPackageManager().getPackageInfo(getPackageName(), 0).firstInstallTime;
                } catch (Exception unused3) {
                    j5 = 0;
                }
                if (j9 <= 0) {
                    j9 = j5;
                }
                boolean z12 = !z10 && (z11 || (j9 > 0 && System.currentTimeMillis() > j9 + 604800000));
                List<String> listM4531m0 = AbstractC2348k.m4531m0(new String[]{"back_tap", "chop_chop", "wrist_twist", "flip_to_shhh", "lift_to_silence", "standby", "edge_lighting", "notch_touch", "side_sense", "smart_backlight", "pocket_shield", "pocket_wake", "wave_to_silence", "smart_ear", "proximity_reader"});
                if (z12) {
                    ArrayList arrayList = new ArrayList();
                    for (String str6 : listM4531m0) {
                        if (sharedPreferences3.getBoolean("feature_" + str6, false)) {
                            arrayList.add(str6);
                            if (arrayList.size() == 2) {
                                break;
                            }
                        }
                    }
                    listM4531m0 = arrayList;
                }
                boolean zContains = listM4531m0.contains(str5);
                boolean zContains2 = AbstractC2348k.m4531m0(new String[]{"TAKE_SCREENSHOT", "LOCK_SCREEN", "LOCK_SCREEN_FX", "LAUNCH_APP", "LAUNCH_SHORTCUT", "TASKER_TASK", "TOGGLE_BLUETOOTH", "OPEN_WALLET", "TOGGLE_WIFI", "TOGGLE_NFC", "QUICK_NOTE", "TIMER_TRIGGER", "UNDO", "REDO", "OPEN_RECENT_APPS", "OPEN_MOST_USED_APPS", "CALL_CONTACT", "TOGGLE_SPLIT_SCREEN", "KEEP_SCREEN_AWAKE", "RECORD_VIDEO", "READ_CLIPBOARD", "COPY_SCREEN_TEXT", "TRIGGER_FLOATPIN", "TRIGGER_SIDE_DECK", "TOGGLE_SIDE_DECK", "OPEN_FLOAT_WEB", "TRIGGER_FLOAT_WEB", "TOGGLE_FLOAT_WIDGET", "MINIMIZE_FLOAT_WIDGET", "TRIGGER_FLOATING_APPS", "OPEN_FLOATING_APPS", "OPEN_APP_BUBBLE", "LAUNCH_APP_BUBBLE", "TRIGGER_CLIPBOARD", "TRIGGER_SPOTLIGHT", "TRIGGER_LIVE_TEXT", "TRIGGER_MULTI_FINGER_SWIPE", "TRIGGER_TOUCHPAD", "TOGGLE_TOUCHPAD", "SWITCH_AUDIO_OUTPUT", "CREATE_ALARM", "MEDIA_FORWARD", "MEDIA_REWIND", "ADAPTIVE_VOLUME", "STUDIO_ROUTINE"}).contains(str2);
                if (!zContains || zContains2) {
                    StringBuilder sbM52n2 = AbstractC0025a.m52n("Block trigger for ", str5, " / ", str2, " - Trial Expired (allowed features: ");
                    sbM52n2.append(listM4531m0);
                    sbM52n2.append(")");
                    Log.d("GestureDetection", sbM52n2.toString());
                    m4113t(str5, str2);
                    return;
                }
            }
            str4 = "GestureDetection";
        }
        AbstractC1312d.m2360F(this);
        C0112g c0112g = this.f6814v0;
        if (c0112g == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        boolean z13 = C0112g.f323c;
        c0112g.m300j(str2, string, false);
        String[] strArr = KineticGlassWallpaperService.f6905i;
        if (AbstractC2686a.m5172B(this)) {
            try {
                Intent intent = new Intent("com.lightsourcelabs.droidlab.KINETIC_GLASS_REACTION");
                intent.setPackage(getPackageName());
                intent.putExtra("gesture", str5);
                intent.putExtra("action", str2);
                sendBroadcast(intent);
            } catch (Exception e2) {
                AbstractC0025a.m54p("Failed to send gesture reaction broadcast: ", e2.getMessage(), str4, e2);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m4096F() {
        C0279d3 c0279d3;
        PowerManager.WakeLock wakeLock;
        SensorManager sensorManager = this.f6787i;
        if (sensorManager == null) {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
        sensorManager.unregisterListener(this);
        C0975a c0975a = this.f6751G;
        if (c0975a != null) {
            c0975a.m1773a();
        }
        this.f6751G = null;
        C0920a c0920a = this.f6797n;
        if (c0920a != null) {
            SensorManager sensorManager2 = this.f6787i;
            if (sensorManager2 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager2.unregisterListener(c0920a);
            c0920a.m1735a();
        }
        C0937r c0937r = this.f6799o;
        if (c0937r != null) {
            SensorManager sensorManager3 = this.f6787i;
            if (sensorManager3 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager3.unregisterListener(c0937r);
        }
        C0921b c0921b = this.f6801p;
        if (c0921b != null) {
            SensorManager sensorManager4 = this.f6787i;
            if (sensorManager4 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager4.unregisterListener(c0921b);
            if (c0921b.f3568n) {
                c0921b.m1738b(false);
            }
        }
        C0922c c0922c = this.f6803q;
        if (c0922c != null) {
            SensorManager sensorManager5 = this.f6787i;
            if (sensorManager5 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager5.unregisterListener(c0922c);
        }
        C0927h c0927h = this.f6805r;
        int i4 = 1;
        char c2 = 1;
        if (c0927h != null) {
            SensorManager sensorManager6 = this.f6787i;
            if (sensorManager6 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager6.unregisterListener(c0927h);
            try {
                PowerManager.WakeLock wakeLock2 = c0927h.f3598j;
                if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = c0927h.f3598j) != null) {
                    wakeLock.release();
                }
            } catch (Exception unused) {
            }
            c0927h.f3598j = null;
        }
        C0924e c0924e = this.f6807s;
        if (c0924e != null) {
            SensorManager sensorManager7 = this.f6787i;
            if (sensorManager7 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager7.unregisterListener(c0924e);
            c0924e.f3577l.post(new RunnableC0923d(c0924e, i4));
        }
        C0925f c0925f = this.f6809t;
        if (c0925f != null) {
            SensorManager sensorManager8 = this.f6787i;
            if (sensorManager8 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager8.unregisterListener(c0925f);
        }
        C0933n c0933n = this.f6811u;
        if (c0933n != null) {
            SensorManager sensorManager9 = this.f6787i;
            if (sensorManager9 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager9.unregisterListener(c0933n);
        }
        C0932m c0932m = this.f6813v;
        if (c0932m != null) {
            SensorManager sensorManager10 = this.f6787i;
            if (sensorManager10 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            if (C0932m.f3607w == c0932m) {
                C0932m.f3607w = null;
            }
            sensorManager10.unregisterListener(c0932m);
            AudioManager audioManager = c0932m.f3609j;
            TelephonyManager telephonyManager = c0932m.f3610k;
            if (telephonyManager != null) {
                try {
                    if (Build.VERSION.SDK_INT < 31 || c0932m.f3617r == null) {
                        C0931l c0931l = c0932m.f3618s;
                        if (c0931l != null) {
                            telephonyManager.listen(c0931l, 0);
                        }
                    } else {
                        C0929j c0929j = c0932m.f3617r;
                        AbstractC3284h.m5896c(c0929j, "null cannot be cast to non-null type android.telephony.TelephonyCallback");
                        telephonyManager.unregisterTelephonyCallback(c0929j);
                    }
                } catch (Exception e2) {
                    AbstractC0025a.m53o("Error unregistering telephony callback: ", e2.getMessage(), "DroidLab.SmartEar");
                }
            }
            c0932m.f3617r = null;
            c0932m.f3618s = null;
            if (Build.VERSION.SDK_INT >= 31 && c0932m.f3619t != null) {
                try {
                    C0928i c0928i = c0932m.f3619t;
                    AbstractC3284h.m5896c(c0928i, "null cannot be cast to non-null type android.media.AudioManager.OnModeChangedListener");
                    audioManager.removeOnModeChangedListener(c0928i);
                } catch (Exception e4) {
                    AbstractC0025a.m53o("Error removing mode changed listener: ", e4.getMessage(), "DroidLab.SmartEar");
                }
            }
            c0932m.f3619t = null;
            C0930k c0930k = c0932m.f3620u;
            if (c0930k != null) {
                try {
                    audioManager.unregisterAudioDeviceCallback(c0930k);
                } catch (Exception e5) {
                    AbstractC0025a.m53o("Error unregistering AudioDeviceCallback: ", e5.getMessage(), "DroidLab.SmartEar");
                }
            }
            c0932m.f3620u = null;
            c0932m.f3614o.removeCallbacks(c0932m.f3621v);
            c0932m.f3615p = false;
            RunnableC0095V runnableC0095V = c0932m.f3616q;
            if (runnableC0095V != null) {
                c0932m.f3614o.removeCallbacks(runnableC0095V);
            }
            c0932m.f3616q = null;
            c0932m.m1749f();
            c0932m.f3612m = false;
            c0932m.f3611l = -1.0f;
            Log.d("DroidLab.SmartEar", "SmartEarDetector stopped");
        }
        C0926g c0926g = this.f6815w;
        if (c0926g != null) {
            SensorManager sensorManager11 = this.f6787i;
            if (sensorManager11 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager11.unregisterListener(c0926g);
            Log.d("DroidLab.ProximityReader", "ProximityReader stopped");
        }
        C0246W1 c0246w1 = this.f6819y;
        if (c0246w1 != null) {
            c0246w1.m602j();
        }
        C0171D1 c0171d1 = this.f6817x;
        if (c0171d1 != null) {
            c0171d1.m455f();
        }
        C0343q2 c0343q2 = this.f6821z;
        if (c0343q2 != null) {
            c0343q2.m816m();
        }
        C0340q c0340q = this.f6743C;
        if (c0340q != null) {
            c0340q.m791c();
        }
        if (this.f6755I && (c0279d3 = this.f6749F) != null) {
            c0279d3.m656s();
        }
        C0291g0 c0291g0 = this.f6745D;
        if (c0291g0 != null) {
            c0291g0.m664b(true);
            FrameLayout frameLayout = c0291g0.f1177h;
            if (frameLayout != null) {
                try {
                    c0291g0.f1172c.removeView(frameLayout);
                } catch (Exception unused2) {
                }
            }
            c0291g0.f1177h = null;
        }
        C0357u0 c0357u0 = this.f6747E;
        if (c0357u0 != null) {
            c0357u0.m843c(true);
        }
        C0230S1 c0230s1 = this.f6739A;
        if (c0230s1 != null) {
            c0230s1.m550c();
        }
        C0230S1 c0230s2 = this.f6739A;
        if (c0230s2 != null) {
            c0230s2.m555i();
        }
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f6741B;
        if (componentCallbacks2C0314k3 != null) {
            componentCallbacks2C0314k3.m679b(false);
        }
        C0231S2.f852q.m4366t(this).m561a(true);
        C0203L1.f644j.m4365s(this).m493a(true);
        C0376z c0376zM4367v = C0376z.f1869r.m4367v(this);
        int i5 = 3;
        c0376zM4367v.f1872b.post(new RunnableC0356u(c0376zM4367v, i5));
        C0244W.f925i.m4368w(this).m590e();
        AbstractC0370x1.m867a();
        WindowManager windowManager = AbstractC0225R0.f807a;
        new Handler(Looper.getMainLooper()).post(new RunnableC0083I(i5));
        AbstractC0262a1.m609d();
        AppWidgetHost appWidgetHost = C0337p1.f1581a;
        C0337p1.m759g();
        AbstractC0196J2.m482a();
        AbstractC0363v2.m852b();
        int i6 = C0205M.f657a;
        C0205M.f658b.post(new RunnableC0177F(c2 == true ? 1 : 0));
        this.f6788i0 = false;
        this.f6778Z = false;
        this.f6782d0 = false;
    }

    /* JADX INFO: renamed from: b */
    public final Notification m4097b() {
        Notification notificationBuild = new Notification.Builder(this, "DroidLabServiceChannel").setContentTitle("DroidLab Listening").setContentText("Gesture Sense engine active").setSmallIcon(R.drawable.ic_stat_logo).setContentIntent(PendingIntent.getActivity(this, 0, getPackageManager().getLaunchIntentForPackage(getPackageName()), 67108864)).build();
        AbstractC3284h.m5897d(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m4098c() {
        try {
            Object systemService = getSystemService("alarm");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            AlarmManager alarmManager = (AlarmManager) systemService;
            Intent intent = new Intent(this, (Class<?>) GestureDetectionService.class);
            intent.setAction("ACTION_QUIET_HOURS_TRANSITION");
            PendingIntent service = PendingIntent.getService(this, 2207, intent, 603979776);
            if (service != null) {
                alarmManager.cancel(service);
                service.cancel();
                Log.d("GestureDetection", "Cancelled quiet hours transition alarm");
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("Error cancelling quiet hours alarm: ", e2.getMessage(), "GestureDetection");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX INFO: renamed from: d */
    public final void m4099d(boolean z4) {
        if (!m4108o("standby")) {
            Log.d("GestureDetection", "StandBy Trigger Ignored: feature is disabled.");
            return;
        }
        Object systemService = getSystemService("batterymanager");
        BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
        boolean z5 = false;
        if (batteryManager == null || !batteryManager.isCharging()) {
            Intent intentRegisterReceiver = registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", 0);
                if (intExtra != 2 && intExtra != 5 && intExtra2 <= 0) {
                    if (!z4) {
                        Log.d("GestureDetection", "StandBy Trigger Ignored: device is not charging.");
                        return;
                    }
                }
            } else if (!z4) {
                Log.d("GestureDetection", "StandBy Trigger Ignored: device is not charging.");
                return;
            }
        }
        boolean z6 = StandByActivity.f6900F;
        if (StandByActivity.f6900F) {
            Log.d("GestureDetection", "StandBy Trigger Ignored: StandByActivity is already showing.");
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        boolean z7 = sharedPreferences.getBoolean("feature_config_standby_require_upright", true);
        if (z7) {
            float f = this.f6779a0;
            float f4 = this.f6780b0;
            float f5 = (f4 * f4) + (f * f);
            float f6 = this.f6781c0;
            float fSqrt = (float) Math.sqrt((f6 * f6) + f5);
            if (fSqrt > 6.0f) {
                boolean z8 = Math.abs(this.f6781c0) / fSqrt > 0.8f;
                String string = sharedPreferences.getString("feature_config_standby_orientation", "landscape");
                String str = string != null ? string : "landscape";
                boolean z9 = !z8 && Math.abs(this.f6779a0) / fSqrt > 0.7f && Math.abs(this.f6781c0) / fSqrt < 0.65f;
                boolean z10 = !z8 && Math.abs(this.f6780b0) / fSqrt > 0.7f && Math.abs(this.f6781c0) / fSqrt < 0.65f;
                if (str.equals("portrait")) {
                    z9 = z10;
                }
                if (z9) {
                    z5 = true;
                } else {
                    Log.d("GestureDetection", "StandBy Trigger Ignored: Device not in upright " + str + " (isFlat=" + z8 + ", gravityX=" + this.f6779a0 + ", gravityZ=" + this.f6781c0 + ")");
                }
            }
        } else {
            z5 = true;
        }
        if (!z5) {
            return;
        }
        Object systemService2 = getSystemService("keyguard");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.app.KeyguardManager");
        KeyguardManager keyguardManager = (KeyguardManager) systemService2;
        PowerManager powerManager = this.f6816w0;
        if (powerManager == null) {
            AbstractC3284h.m5903j("powerManager");
            throw null;
        }
        boolean zIsInteractive = powerManager.isInteractive();
        boolean zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
        if (zIsInteractive && !zIsKeyguardLocked && !z4) {
            Log.d("GestureDetection", "StandBy Trigger Ignored: Screen is interactive and unlocked.");
            return;
        }
        Log.d("GestureDetection", "StandBy Trigger: Charging + (requireUpright=" + z7 + ", isPowerConnected=" + z4 + "). Launching nightstand clock directly.");
        try {
            PowerManager powerManager2 = this.f6816w0;
            if (powerManager2 == null) {
                AbstractC3284h.m5903j("powerManager");
                throw null;
            }
            powerManager2.newWakeLock(268435466, "DroidLab:StandByWakeLock").acquire(5000L);
            Intent intent = new Intent(this, (Class<?>) StandByActivity.class);
            intent.addFlags(872415232);
            try {
                startActivity(intent);
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to start StandByActivity directly: ", e2.getMessage(), "GestureDetection");
            }
            PendingIntent activity = PendingIntent.getActivity(this, 2205, intent, 201326592);
            AbstractC3284h.m5895b(activity);
            Object systemService3 = getSystemService("notification");
            AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService3;
            NotificationChannel notificationChannel = new NotificationChannel("standby_channel", "StandBy Activation", 4);
            notificationChannel.setDescription("Used to activate StandBy mode on top of the lockscreen");
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
            Notification notificationBuild = new Notification.Builder(this, "standby_channel").setSmallIcon(R.mipmap.ic_launcher).setContentTitle("Nightstand Active").setContentText("Tap to return to StandBy clock").setContentIntent(activity).setFullScreenIntent(activity, true).setOngoing(true).setAutoCancel(true).build();
            AbstractC3284h.m5897d(notificationBuild, "build(...)");
            notificationManager.notify(1106, notificationBuild);
        } catch (Exception e4) {
            AbstractC0025a.m60v("Failed to acquire wake lock for StandBy: ", e4.getMessage(), "GestureDetection");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4100e() {
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("DroidLabServiceChannel", "DroidLab Background Service", 2));
    }

    /* JADX INFO: renamed from: g */
    public final C0171D1 m4101g() {
        return this.f6817x;
    }

    /* JADX INFO: renamed from: h */
    public final String m4102h() {
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_quiet_hours_end")) {
            String string = sharedPreferences.getString("feature_config_quiet_hours_end", "07:00");
            return string == null ? "07:00" : string;
        }
        String string2 = getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_quiet_hours_end", "07:00");
        return string2 == null ? "07:00" : string2;
    }

    /* JADX INFO: renamed from: i */
    public final String m4103i() {
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_quiet_hours_start")) {
            String string = sharedPreferences.getString("feature_config_quiet_hours_start", "23:00");
            return string == null ? "23:00" : string;
        }
        String string2 = getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_quiet_hours_start", "23:00");
        return string2 == null ? "23:00" : string2;
    }

    /* JADX INFO: renamed from: k */
    public final void m4104k(boolean z4, boolean z5) {
        Sensor sensor;
        C0926g c0926g;
        C0932m c0932m;
        C0933n c0933n;
        C0925f c0925f;
        C0922c c0922c;
        C0921b c0921b;
        C0937r c0937r;
        C0920a c0920a;
        Sensor sensor2;
        Sensor sensor3;
        PowerManager.WakeLock wakeLock;
        C0926g c0926g2;
        C0921b c0921b2;
        PowerManager.WakeLock wakeLock2;
        boolean z6 = this.f6820y0;
        this.f6820y0 = z4;
        if (!z5 && z6 == z4 && this.f6778Z) {
            if (z4) {
                m4119z();
                m4117x();
                return;
            }
            return;
        }
        if (!z4) {
            WindowManager windowManager = AbstractC0225R0.f807a;
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(this, 2));
            WindowManager windowManager2 = AbstractC0262a1.f1031a;
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(this, 7));
            AppWidgetHost appWidgetHost = C0337p1.f1581a;
            C0337p1.f1585e.post(new RunnableC0185H(this, 14));
            AbstractC0370x1.m867a();
        }
        m4096F();
        C0135v c0135v = this.f6754H0;
        C0135v c0135v2 = this.f6752G0;
        RunnableC0136w runnableC0136w = this.f6756I0;
        Handler handler = this.f6758J0;
        int i4 = 1;
        boolean z7 = false;
        if (z4) {
            Sensor sensor4 = this.f6740A0;
            if (sensor4 != null) {
                SensorManager sensorManager = this.f6787i;
                if (sensorManager == null) {
                    AbstractC3284h.m5903j("sensorManager");
                    throw null;
                }
                sensorManager.cancelTriggerSensor(c0135v2, sensor4);
            }
            Sensor sensor5 = this.f6742B0;
            if (sensor5 != null) {
                SensorManager sensorManager2 = this.f6787i;
                if (sensorManager2 == null) {
                    AbstractC3284h.m5903j("sensorManager");
                    throw null;
                }
                sensorManager2.cancelTriggerSensor(c0135v, sensor5);
            }
            this.f6744C0 = false;
            handler.removeCallbacks(runnableC0136w);
            PowerManager.WakeLock wakeLock3 = this.f6818x0;
            if (wakeLock3 != null && wakeLock3.isHeld() && (wakeLock2 = this.f6818x0) != null) {
                wakeLock2.release();
            }
            if (m4109p()) {
                Log.d("GestureDetection", "Screen ON: Suppressed sensor registration due to active quiet hours");
            } else {
                m4118y();
            }
            WindowManager windowManager3 = AbstractC0225R0.f807a;
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(this, i4));
            WindowManager windowManager4 = AbstractC0262a1.f1031a;
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(this, 9));
            AppWidgetHost appWidgetHost2 = C0337p1.f1581a;
            C0337p1.f1585e.post(new RunnableC0185H(this, 13));
            return;
        }
        if (m4109p()) {
            Log.d("GestureDetection", "Screen OFF: Suppressed sensor registration and wake lock due to active quiet hours");
            return;
        }
        boolean z8 = m4108o("back_tap") && m4107n("back_tap_allow_when_locked");
        boolean zM4108o = m4108o("standby");
        boolean z9 = m4108o("chop_chop") && m4107n("chop_chop_allow_when_locked");
        boolean z10 = m4108o("wrist_twist") && m4107n("wrist_twist_allow_when_locked");
        boolean z11 = m4108o("flip_to_shhh") && (m4107n("flip_to_shhh_allow_when_locked") || m4107n("flip_to_shhh_lock_screen") || ((c0921b2 = this.f6801p) != null && c0921b2.f3568n));
        boolean z12 = m4108o("lift_to_silence") && m4111r();
        boolean zM4108o2 = m4108o("pocket_wake");
        boolean z13 = m4108o("wave_to_silence") && m4107n("wave_to_silence_allow_when_locked") && m4111r();
        boolean zM4108o3 = m4108o("smart_ear");
        boolean z14 = m4108o("proximity_reader") && m4107n("proximity_reader_allow_when_locked") && (c0926g2 = this.f6815w) != null && c0926g2.m1742c();
        boolean z15 = AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_MODE") || AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_TEST_MODE");
        if (!z8 && !z15 && !zM4108o && !z9 && !z10 && !z11 && !z12 && !zM4108o2 && !z13 && !zM4108o3 && !z14) {
            Log.d("GestureDetection", "Screen off - No active lockscreen gestures configured. Skipping sensors and letting CPU sleep.");
            return;
        }
        Log.d("GestureDetection", "Screen off - Active lockscreen gestures found. Registering sensors and acquiring wake lock.");
        try {
            PowerManager.WakeLock wakeLock4 = this.f6818x0;
            if (wakeLock4 != null && !wakeLock4.isHeld() && (wakeLock = this.f6818x0) != null) {
                wakeLock.acquire();
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to acquire wake lock: ", e2.getMessage(), "GestureDetection");
        }
        Sensor sensor6 = this.f6740A0;
        if (sensor6 != null) {
            SensorManager sensorManager3 = this.f6787i;
            if (sensorManager3 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager3.cancelTriggerSensor(c0135v2, sensor6);
        }
        Sensor sensor7 = this.f6742B0;
        if (sensor7 != null) {
            SensorManager sensorManager4 = this.f6787i;
            if (sensorManager4 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager4.cancelTriggerSensor(c0135v, sensor7);
        }
        this.f6746D0 = SystemClock.elapsedRealtime();
        this.f6744C0 = false;
        handler.removeCallbacks(runnableC0136w);
        if (this.f6740A0 != null || this.f6742B0 != null) {
            handler.postDelayed(runnableC0136w, 600000L);
            Log.d("GestureDetection", "Scheduled suspendSensorsRunnable in 10 minutes");
        }
        if (!z8 && !z15 && !zM4108o && (sensor3 = this.f6791k) != null) {
            SensorManager sensorManager5 = this.f6787i;
            if (sensorManager5 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager5.registerListener(this, sensor3, 3);
        }
        if (z8 || z15) {
            this.f6751G = new C0975a(new float[]{0.75f, 0.53f, 0.4f, 0.25f, 0.1f, 0.05f, 0.04f, 0.03f, 0.02f, 0.01f, 0.0f}[AbstractC3457a.m6059p((int) (this.f6769Q / 10.0f), 0, 10)]);
            SensorManager sensorManager6 = this.f6787i;
            if (sensorManager6 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager6.registerListener(this, this.f6791k, 0);
            Sensor sensor8 = this.f6793l;
            if (sensor8 != null) {
                SensorManager sensorManager7 = this.f6787i;
                if (sensorManager7 == null) {
                    AbstractC3284h.m5903j("sensorManager");
                    throw null;
                }
                sensorManager7.registerListener(this, sensor8, 0);
            }
        } else if (zM4108o && (sensor2 = this.f6791k) != null) {
            SensorManager sensorManager8 = this.f6787i;
            if (sensorManager8 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager8.registerListener(this, sensor2, 3);
        }
        boolean z16 = z9 && m4107n("chop_chop_pocketguard");
        if (z10 && m4107n("wrist_twist_pocketguard")) {
            z7 = true;
        }
        if ((((z8 || z15) && (this.f6772T || m4107n("back_tap_pocketguard"))) || z16 || z7) && (sensor = this.f6795m) != null) {
            SensorManager sensorManager9 = this.f6787i;
            if (sensorManager9 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager9.registerListener(this, sensor, 3);
        }
        if (z9 && (c0920a = this.f6797n) != null) {
            SensorManager sensorManager10 = this.f6787i;
            if (sensorManager10 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0920a.m1736b(sensorManager10);
        }
        if (z10 && (c0937r = this.f6799o) != null) {
            SensorManager sensorManager11 = this.f6787i;
            if (sensorManager11 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0937r.m1755b(sensorManager11);
        }
        if (z11 && (c0921b = this.f6801p) != null) {
            SensorManager sensorManager12 = this.f6787i;
            if (sensorManager12 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0921b.m1739c(sensorManager12);
        }
        if (z12 && (c0922c = this.f6803q) != null) {
            SensorManager sensorManager13 = this.f6787i;
            if (sensorManager13 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            Sensor defaultSensor = sensorManager13.getDefaultSensor(1);
            if (defaultSensor != null) {
                sensorManager13.registerListener(c0922c, defaultSensor, 3);
                Log.d("DroidLab.LiftToSilence", "LiftToSilence registered accelerometer");
            }
        }
        if (zM4108o2 && (c0925f = this.f6809t) != null) {
            SensorManager sensorManager14 = this.f6787i;
            if (sensorManager14 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            Sensor defaultSensor2 = sensorManager14.getDefaultSensor(8);
            if (defaultSensor2 != null) {
                sensorManager14.registerListener(c0925f, defaultSensor2, 3);
                Log.d("DroidLab.PocketWake", "PocketWake registered proximity sensor");
            }
            c0925f.f3583k = -1.0f;
        }
        if (z13 && (c0933n = this.f6811u) != null) {
            SensorManager sensorManager15 = this.f6787i;
            if (sensorManager15 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0933n.m1752a(sensorManager15);
        }
        if (zM4108o3 && (c0932m = this.f6813v) != null) {
            SensorManager sensorManager16 = this.f6787i;
            if (sensorManager16 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0932m.m1751h(sensorManager16);
        }
        if (!z14 || (c0926g = this.f6815w) == null) {
            return;
        }
        SensorManager sensorManager17 = this.f6787i;
        if (sensorManager17 != null) {
            c0926g.m1743d(sensorManager17);
        } else {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4105l(String str) {
        int i4 = 0;
        if (str != null || (str = m4089f()) != null) {
            String string = getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_blacklisted_packages", "");
            String str2 = string != null ? string : "";
            if (str2.length() != 0) {
                List listM1026y0 = AbstractC0437g.m1026y0(str2, new String[]{","}, 6);
                ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                Iterator it = listM1026y0.iterator();
                while (it.hasNext()) {
                    arrayList.add(AbstractC0437g.m1008E0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2.contains(str);
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Set] */
    /* JADX INFO: renamed from: m */
    public final boolean m4106m(String str) {
        if (str == null) {
            return false;
        }
        return this.f6753H.contains(str) || AbstractC0437g.m1009h0(str, "camera", true);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4107n(String str) {
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        boolean zEquals = str.equals("proximity_reader_allow_when_locked");
        return sharedPreferences.contains("feature_config_".concat(str)) ? sharedPreferences.getBoolean("feature_config_".concat(str), zEquals) : getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_".concat(str), zEquals);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m4108o(String str) {
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        return sharedPreferences.contains("feature_".concat(str)) ? sharedPreferences.getBoolean("feature_".concat(str), false) : getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_".concat(str), false);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Log.d("GestureDetection", "onConfigurationChanged: orientation=" + configuration.orientation);
        m4117x();
    }

    @Override // android.app.Service
    public final void onCreate() {
        String str;
        super.onCreate();
        Log.d("GestureDetection", "Service onCreate");
        f6738R0 = this;
        this.f6814v0 = new C0112g(this);
        Object systemService = getSystemService("sensor");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.f6787i = sensorManager;
        this.f6789j = sensorManager.getDefaultSensor(10);
        SensorManager sensorManager2 = this.f6787i;
        if (sensorManager2 == null) {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
        this.f6791k = sensorManager2.getDefaultSensor(1);
        SensorManager sensorManager3 = this.f6787i;
        if (sensorManager3 == null) {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
        this.f6793l = sensorManager3.getDefaultSensor(4);
        SensorManager sensorManager4 = this.f6787i;
        if (sensorManager4 == null) {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
        this.f6795m = sensorManager4.getDefaultSensor(8);
        try {
            PackageManager packageManager = getPackageManager();
            List listM4531m0 = AbstractC2348k.m4531m0(new Intent[]{new Intent("android.media.action.IMAGE_CAPTURE"), new Intent("android.media.action.VIDEO_CAMERA"), new Intent("android.media.action.STILL_IMAGE_CAMERA")});
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listM4531m0.iterator();
            while (it.hasNext()) {
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities((Intent) it.next(), 0);
                AbstractC3284h.m5897d(listQueryIntentActivities, "queryIntentActivities(...)");
                Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
                while (it2.hasNext()) {
                    ActivityInfo activityInfo = it2.next().activityInfo;
                    if (activityInfo != null && (str = activityInfo.packageName) != null) {
                        linkedHashSet.add(str);
                    }
                }
            }
            this.f6753H = linkedHashSet;
            Log.d("GestureDetection", "Queried camera packages: " + linkedHashSet);
        } catch (Exception e2) {
            Log.w("GestureDetection", "Failed to query camera packages", e2);
        }
        m4093C();
        Object systemService2 = getSystemService("power");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService2;
        this.f6816w0 = powerManager;
        this.f6820y0 = powerManager.isInteractive();
        PowerManager powerManager2 = this.f6816w0;
        if (powerManager2 == null) {
            AbstractC3284h.m5903j("powerManager");
            throw null;
        }
        this.f6818x0 = powerManager2.newWakeLock(1, "DroidLab::SensorWakeLock");
        SensorManager sensorManager5 = this.f6787i;
        if (sensorManager5 == null) {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
        this.f6740A0 = sensorManager5.getDefaultSensor(17);
        SensorManager sensorManager6 = this.f6787i;
        if (sensorManager6 == null) {
            AbstractC3284h.m5903j("sensorManager");
            throw null;
        }
        Sensor defaultSensor = sensorManager6.getDefaultSensor(22);
        this.f6742B0 = defaultSensor;
        Log.d("GestureDetection", "Significant Motion Sensor available: " + (this.f6740A0 != null) + ", Tilt Sensor available: " + (defaultSensor != null));
        Object systemService3 = getSystemService("camera");
        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        C0132s c0132s = new C0132s();
        this.f6822z0 = c0132s;
        ((CameraManager) systemService3).registerTorchCallback(c0132s, this.f6758J0);
        int i4 = 0;
        this.f6797n = new C0920a(this, new C0126n(i4, this));
        this.f6799o = new C0937r(this, new C0128o(i4, this));
        this.f6801p = new C0921b(this);
        this.f6803q = new C0922c(this);
        this.f6805r = new C0927h(this);
        this.f6807s = new C0924e(this);
        this.f6809t = new C0925f(this);
        this.f6811u = new C0933n(this);
        this.f6813v = new C0932m(this);
        this.f6815w = new C0926g(this);
        try {
            new Handler(Looper.getMainLooper());
        } catch (Throwable th) {
            AbstractC0025a.m60v("Failed to init EdgeLightingManager: ", th.getMessage(), "GestureDetectionService");
        }
        C0112g c0112g = this.f6814v0;
        if (c0112g == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        this.f6817x = new C0171D1(this, c0112g);
        C0112g c0112g2 = this.f6814v0;
        if (c0112g2 == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        this.f6819y = new C0246W1(this, c0112g2);
        C0112g c0112g3 = this.f6814v0;
        if (c0112g3 == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        C0343q2 c0343q2 = new C0343q2(this, c0112g3);
        C0343q2.f1666w = c0343q2;
        this.f6821z = c0343q2;
        C0112g c0112g4 = this.f6814v0;
        if (c0112g4 == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        this.f6739A = new C0230S1(this, c0112g4);
        C0112g c0112g5 = this.f6814v0;
        if (c0112g5 == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        this.f6741B = new ComponentCallbacks2C0314k3(this, c0112g5);
        this.f6743C = new C0340q(this, new C0129p(this, 0));
        C0291g0 c0291g0 = new C0291g0(this);
        c0291g0.m667e();
        this.f6745D = c0291g0;
        C0129p c0129p = new C0129p(this, 1);
        C0357u0 c0357u0 = new C0357u0();
        c0357u0.f1787i = this;
        c0357u0.f1788j = c0129p;
        C0357u0.f1786p = c0357u0;
        c0357u0.f1789k = AbstractC2348k.m4531m0(new C0353t0[]{new C0353t0("outdoor_mode", "outdoor_mode_floating_button", "TOGGLE_OUTDOOR_MODE", 983726, 0.16f), new C0353t0("audio_screen", "audio_screen_floating_button", "TRIGGER_AUDIO_SCREEN", 983346, 0.29f), new C0353t0("floatpin_notes", "floatpin_notes_floating_button", "TRIGGER_FLOATPIN", 983195, 0.42f), new C0353t0("floatweb", "floatweb_floating_button", "TRIGGER_FLOAT_WEB", 63551, 0.5f), new C0353t0("floating_apps", "floating_apps_floating_button", "TRIGGER_FLOATING_APPS", 62960, 0.46f), new C0353t0("floatwidget", "floatwidget_floating_button", "TOGGLE_FLOAT_WIDGET", 983688, 0.54f), new C0353t0("spotlight_search", "omnisearch_floating_button", "TRIGGER_SPOTLIGHT", 983357, 0.58f), new C0353t0("screen_off_fx", "screen_off_fx_floating_button", "LOCK_SCREEN_FX", 983644, 0.65f), new C0353t0("live_text", "snaptext_floating_button", "TRIGGER_LIVE_TEXT", 983582, 0.71f), new C0353t0("multi_finger_swipe", "multi_finger_swipe_floating_button", "TRIGGER_MULTI_FINGER_SWIPE", 983550, 0.84f)});
        c0357u0.f1790l = getSharedPreferences("droidlab_prefs", 0);
        Object systemService4 = getSystemService("window");
        AbstractC3284h.m5896c(systemService4, "null cannot be cast to non-null type android.view.WindowManager");
        c0357u0.f1791m = (WindowManager) systemService4;
        c0357u0.f1792n = new LinkedHashMap();
        c0357u0.f1793o = AbstractC2686a.m5179I(new C0126n(4, c0357u0));
        c0357u0.m843c(m4105l(null));
        this.f6747E = c0357u0;
        C0112g c0112g6 = this.f6814v0;
        if (c0112g6 == null) {
            AbstractC3284h.m5903j("actionExecutor");
            throw null;
        }
        C0279d3 c0279d3 = C0279d3.f1096w;
        if (c0279d3 == null) {
            c0279d3 = new C0279d3(this, c0112g6);
            C0279d3.f1096w = c0279d3;
        }
        this.f6749F = c0279d3;
        m4118y();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(this.f6766N0, intentFilter, 2);
            } else {
                registerReceiver(this.f6766N0, intentFilter);
            }
            this.f6764M0 = true;
        } catch (Exception e4) {
            AbstractC0025a.m54p("Failed to register screenReceiver: ", e4.getMessage(), "GestureDetection", e4);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        DisplayManager displayManager;
        PowerManager.WakeLock wakeLock;
        Handler handler = this.f6758J0;
        Log.d("GestureDetection", "Service onDestroy");
        f6738R0 = null;
        try {
            RunnableC0130q runnableC0130q = this.f6760K0;
            if (runnableC0130q != null) {
                handler.removeCallbacks(runnableC0130q);
            }
        } catch (Throwable unused) {
        }
        this.f6760K0 = null;
        try {
            RunnableC0131r runnableC0131r = this.f6762L0;
            if (runnableC0131r != null) {
                handler.removeCallbacks(runnableC0131r);
            }
        } catch (Throwable unused2) {
        }
        this.f6762L0 = null;
        try {
            Sensor sensor = this.f6740A0;
            if (sensor != null) {
                SensorManager sensorManager = this.f6787i;
                if (sensorManager == null) {
                    AbstractC3284h.m5903j("sensorManager");
                    throw null;
                }
                sensorManager.cancelTriggerSensor(this.f6752G0, sensor);
            }
        } catch (Throwable unused3) {
        }
        try {
            Sensor sensor2 = this.f6742B0;
            if (sensor2 != null) {
                SensorManager sensorManager2 = this.f6787i;
                if (sensorManager2 == null) {
                    AbstractC3284h.m5903j("sensorManager");
                    throw null;
                }
                sensorManager2.cancelTriggerSensor(this.f6754H0, sensor2);
            }
        } catch (Throwable unused4) {
        }
        try {
            handler.removeCallbacks(this.f6756I0);
        } catch (Throwable unused5) {
        }
        if (this.f6764M0) {
            try {
                unregisterReceiver(this.f6766N0);
            } catch (Throwable unused6) {
            }
            this.f6764M0 = false;
        }
        try {
            m4096F();
        } catch (Throwable unused7) {
        }
        try {
            m4098c();
        } catch (Throwable unused8) {
        }
        try {
            PowerManager.WakeLock wakeLock2 = this.f6818x0;
            if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = this.f6818x0) != null) {
                wakeLock.release();
            }
        } catch (Throwable unused9) {
        }
        if (this.f6822z0 != null) {
            try {
                Object systemService = getSystemService("camera");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
                CameraManager cameraManager = (CameraManager) systemService;
                C0132s c0132s = this.f6822z0;
                if (c0132s != null) {
                    cameraManager.unregisterTorchCallback(c0132s);
                }
            } catch (Throwable unused10) {
            }
        }
        try {
            C0926g c0926g = this.f6815w;
            if (c0926g != null) {
                c0926g.m1740a();
            }
        } catch (Throwable unused11) {
        }
        this.f6815w = null;
        this.f6739A = null;
        try {
            C0246W1 c0246w1 = this.f6819y;
            if (c0246w1 != null) {
                c0246w1.m602j();
            }
        } catch (Throwable unused12) {
        }
        this.f6819y = null;
        try {
            C0171D1 c0171d1 = this.f6817x;
            if (c0171d1 != null) {
                c0171d1.m455f();
                try {
                    C0378z1 c0378z1 = c0171d1.f476h;
                    if (c0378z1 != null && (displayManager = (DisplayManager) c0171d1.f475g.getValue()) != null) {
                        displayManager.unregisterDisplayListener(c0378z1);
                    }
                } catch (Exception unused13) {
                }
                c0171d1.f476h = null;
                try {
                    C0159A1 c0159a1 = c0171d1.f477i;
                    if (c0159a1 != null) {
                        c0159a1.disable();
                    }
                } catch (Exception unused14) {
                }
                c0171d1.f477i = null;
            }
        } catch (Throwable unused15) {
            C0171D1 c0171d2 = this.f6817x;
            if (c0171d2 != null) {
                c0171d2.m455f();
            }
        }
        this.f6817x = null;
        try {
            C0343q2 c0343q2 = this.f6821z;
            if (c0343q2 != null) {
                c0343q2.m816m();
            }
        } catch (Throwable unused16) {
        }
        this.f6821z = null;
        try {
            ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = this.f6741B;
            if (componentCallbacks2C0314k3 != null) {
                componentCallbacks2C0314k3.m679b(true);
                try {
                    componentCallbacks2C0314k3.f1376i.unregisterComponentCallbacks(componentCallbacks2C0314k3);
                } catch (Exception unused17) {
                }
                if (AbstractC3284h.m5894a(ComponentCallbacks2C0314k3.f1355U, componentCallbacks2C0314k3)) {
                    ComponentCallbacks2C0314k3.f1355U = null;
                }
            }
        } catch (Throwable unused18) {
        }
        this.f6741B = null;
        try {
            C0340q c0340q = this.f6743C;
            if (c0340q != null) {
                c0340q.m791c();
            }
        } catch (Throwable unused19) {
        }
        this.f6743C = null;
        try {
            C0279d3 c0279d3 = this.f6749F;
            if (c0279d3 != null) {
                c0279d3.m656s();
            }
        } catch (Throwable unused20) {
        }
        this.f6749F = null;
        try {
            C0291g0 c0291g0 = this.f6745D;
            if (c0291g0 != null) {
                c0291g0.m673k();
            }
        } catch (Throwable unused21) {
        }
        this.f6745D = null;
        try {
            C0357u0 c0357u0 = this.f6747E;
            if (c0357u0 != null) {
                c0357u0.m841a();
            }
        } catch (Throwable unused22) {
        }
        this.f6747E = null;
        try {
            boolean z4 = getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false);
            if (!this.f6755I && z4) {
                Log.d("GestureDetection", "onDestroy — unexpected kill, scheduling restart.");
                m4091A(2);
            }
        } catch (Throwable unused23) {
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0249  */
    /* JADX WARN: Code duplicated, block: B:149:0x0392  */
    /* JADX WARN: Code duplicated, block: B:154:0x03af A[EDGE_INSN: B:154:0x03af->B:213:0x04fc BREAK  A[LOOP:2: B:156:0x03bc->B:212:0x04f6]] */
    /* JADX WARN: Code duplicated, block: B:155:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:158:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:172:0x040d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0415  */
    /* JADX WARN: Code duplicated, block: B:177:0x0423  */
    /* JADX WARN: Code duplicated, block: B:179:0x0429  */
    /* JADX WARN: Code duplicated, block: B:181:0x0431  */
    /* JADX WARN: Code duplicated, block: B:208:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:210:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:212:0x04f6 A[LOOP:2: B:156:0x03bc->B:212:0x04f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x0500  */
    /* JADX WARN: Code duplicated, block: B:228:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:210:0x04bb, please report this as an issue */
    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        C0975a c0975a;
        ArrayDeque arrayDeque;
        long j4;
        Iterator it;
        Iterator it2;
        Long l4;
        long jLongValue;
        boolean z4;
        long jCurrentTimeMillis;
        long j5;
        String str;
        GestureDetectionService gestureDetectionService;
        Long l5;
        int i4;
        ArrayDeque arrayDeque2;
        boolean z5;
        boolean z6;
        GestureDetectionService gestureDetectionService2 = this;
        if (sensorEvent == null) {
            return;
        }
        if (gestureDetectionService2.f6820y0 || !gestureDetectionService2.f6744C0) {
            int type = sensorEvent.sensor.getType();
            float f = gestureDetectionService2.f6748E0;
            z = false;
            boolean z7 = false;
            if (type != 1) {
                if (type != 4) {
                    if (type == 8) {
                        gestureDetectionService2.f6746D0 = SystemClock.elapsedRealtime();
                        float f4 = sensorEvent.values[0];
                        Sensor sensor = gestureDetectionService2.f6795m;
                        if (f4 < (sensor != null ? sensor.getMaximumRange() : 5.0f) && f4 < 5.0f) {
                            z7 = true;
                        }
                        gestureDetectionService2.f6788i0 = z7;
                        return;
                    }
                    if (type != 10) {
                        return;
                    }
                    float[] fArr = sensorEvent.values;
                    float f5 = fArr[0];
                    float f6 = fArr[1];
                    float f7 = fArr[2];
                    if (((float) Math.sqrt((f7 * f7) + (f6 * f6) + (f5 * f5))) > f) {
                        gestureDetectionService2.f6746D0 = SystemClock.elapsedRealtime();
                    }
                    float[] fArr2 = sensorEvent.values;
                    gestureDetectionService2.m4116w(fArr2[0], fArr2[1], fArr2[2], sensorEvent.timestamp);
                    return;
                }
                float[] fArr3 = sensorEvent.values;
                float f8 = fArr3[0];
                float f9 = fArr3[1];
                float f10 = fArr3[2];
                float fSqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9) + (f8 * f8));
                gestureDetectionService2.f6786h0 = fSqrt;
                if (fSqrt > gestureDetectionService2.f6750F0) {
                    gestureDetectionService2.f6746D0 = SystemClock.elapsedRealtime();
                }
                int i5 = gestureDetectionService2.f6784f0;
                float f11 = gestureDetectionService2.f6786h0;
                float[] fArr4 = gestureDetectionService2.f6783e0;
                fArr4[i5] = f11;
                gestureDetectionService2.f6784f0 = (i5 + 1) % fArr4.length;
                float f12 = 0.0f;
                for (float f13 : fArr4) {
                    f12 += f13;
                }
                gestureDetectionService2.f6785g0 = f12 / fArr4.length;
                return;
            }
            if (gestureDetectionService2.f6782d0) {
                float f14 = gestureDetectionService2.f6779a0 * 0.98f;
                float f15 = 1 - 0.98f;
                float[] fArr5 = sensorEvent.values;
                gestureDetectionService2.f6779a0 = (fArr5[0] * f15) + f14;
                gestureDetectionService2.f6780b0 = (fArr5[1] * f15) + (gestureDetectionService2.f6780b0 * 0.98f);
                gestureDetectionService2.f6781c0 = (f15 * fArr5[2]) + (gestureDetectionService2.f6781c0 * 0.98f);
            } else {
                float[] fArr6 = sensorEvent.values;
                gestureDetectionService2.f6779a0 = fArr6[0];
                gestureDetectionService2.f6780b0 = fArr6[1];
                gestureDetectionService2.f6781c0 = fArr6[2];
                gestureDetectionService2.f6782d0 = true;
            }
            float[] fArr7 = sensorEvent.values;
            float f16 = fArr7[0];
            float f17 = fArr7[1];
            float f18 = fArr7[2];
            if (Math.abs(((float) Math.sqrt((f18 * f18) + ((f17 * f17) + (f16 * f16)))) - 9.80665f) > f) {
                gestureDetectionService2.f6746D0 = SystemClock.elapsedRealtime();
            }
            float f19 = gestureDetectionService2.f6779a0;
            float f20 = gestureDetectionService2.f6780b0;
            float f21 = (f20 * f20) + (f19 * f19);
            float f22 = gestureDetectionService2.f6781c0;
            float fSqrt2 = (float) Math.sqrt((f22 * f22) + f21);
            if (fSqrt2 > 6.0f) {
                boolean z8 = Math.abs(gestureDetectionService2.f6781c0) / fSqrt2 > 0.8f;
                int i6 = z8 ? 0 : !z8 && Math.abs(gestureDetectionService2.f6779a0) / fSqrt2 > 0.7f && Math.abs(gestureDetectionService2.f6781c0) / fSqrt2 < 0.65f ? 1 : 2;
                int i7 = gestureDetectionService2.f6790j0;
                if (i7 != -1 && i7 != i6) {
                    System.currentTimeMillis();
                    Log.d("GestureDetection", "Orientation Zone Changed: " + gestureDetectionService2.f6790j0 + " -> " + i6 + ". Locking triggers for 500ms.");
                    String string = gestureDetectionService2.getSharedPreferences("droidlab_prefs", 0).getString("feature_config_standby_orientation", "landscape");
                    if (i6 == ((string != null ? string : "landscape").equals("portrait") ? 2 : 1)) {
                        gestureDetectionService2.m4099d(false);
                    }
                }
                gestureDetectionService2.f6790j0 = i6;
            }
            String str2 = "CALIBRATION_TEST_MODE";
            boolean z9 = AbstractC3284h.m5894a(gestureDetectionService2.f6770R, "CALIBRATION_MODE") || AbstractC3284h.m5894a(gestureDetectionService2.f6770R, "CALIBRATION_TEST_MODE");
            if ((gestureDetectionService2.m4108o("back_tap") || z9) && (c0975a = gestureDetectionService2.f6751G) != null) {
                ArrayDeque arrayDeque3 = c0975a.f3740h;
                int type2 = sensorEvent.sensor.getType();
                float[] fArr8 = sensorEvent.values;
                int i8 = 2;
                float f23 = fArr8[0];
                int i9 = 1;
                float f24 = fArr8[1];
                float f25 = fArr8[2];
                long j6 = sensorEvent.timestamp;
                C0978d c0978d = c0975a.f3736d;
                C0979e c0979e = c0975a.f3735c;
                boolean z10 = z9;
                C0039g c0039g = c0975a.f3734b;
                C0977c c0977c = c0975a.f3733a;
                c0975a.f3742j = 0;
                if (type2 != 4) {
                    if (c0975a.f3741i != 0) {
                        long j7 = c0977c.f3751c;
                        if (j6 - j7 > 500000000) {
                            Log.d("DoubleTapHeuristicRT", "Sensor gap detected (t=" + j6 + ", lastResampled=" + j7 + "). Resetting resampler queues.");
                            c0975a.m1773a();
                        }
                    }
                    if (c0975a.f3741i != 0) {
                        while (true) {
                            long j8 = c0977c.f3750b;
                            if (j6 != j8) {
                                long j9 = c0977c.f3749a;
                                arrayDeque = arrayDeque3;
                                long j10 = (j9 > 0 ? j9 : j6 - j8) + c0977c.f3751c;
                                if (j6 < j10) {
                                    c0977c.f3750b = j6;
                                    c0977c.f3752d = f23;
                                    c0977c.f3753e = f24;
                                    c0977c.f3754f = f25;
                                    break;
                                }
                                C0975a c0975a2 = c0975a;
                                float f26 = (j10 - j8) / (j6 - j8);
                                float f27 = c0977c.f3752d;
                                float fM2672v = AbstractC1489d.m2672v(f23, f27, f26, f27);
                                float f28 = c0977c.f3753e;
                                float fM2672v2 = AbstractC1489d.m2672v(f24, f28, f26, f28);
                                float f29 = c0977c.f3754f;
                                float fM2672v3 = AbstractC1489d.m2672v(f25, f29, f26, f29);
                                c0977c.f3751c = j10;
                                if (j8 < j10) {
                                    c0977c.f3750b = j6;
                                    c0977c.f3752d = f23;
                                    c0977c.f3753e = f24;
                                    c0977c.f3754f = f25;
                                }
                                float f30 = 2500000.0f / j9;
                                c0039g.getClass();
                                ((C0980f) c0039g.f98j).f3761b = fM2672v * f30;
                                ((C0980f) c0039g.f99k).f3761b = fM2672v2 * f30;
                                C0980f c0980f = (C0980f) c0039g.f100l;
                                float f31 = fM2672v3 * f30;
                                float f32 = f31 - c0980f.f3761b;
                                c0980f.f3761b = f31;
                                float f33 = c0979e.f3758a;
                                float f34 = ((1.0f - f33) * c0979e.f3759b) + (f32 * f33);
                                c0979e.f3759b = f34;
                                float f35 = f34 - c0978d.f3756b;
                                float f36 = c0978d.f3755a;
                                float f37 = (c0978d.f3757c * f36) + (f35 * f36);
                                c0978d.f3757c = f37;
                                c0978d.f3756b = f34;
                                C0976b c0976b = c0975a2.f3737e;
                                c0976b.m1774a(f37);
                                C0976b c0976b2 = c0975a2.f3738f;
                                c0976b2.m1774a(-f37);
                                ArrayDeque arrayDeque4 = c0975a2.f3739g;
                                arrayDeque4.add(Float.valueOf(f37));
                                long j11 = j6;
                                int i10 = (int) (160000000 / c0977c.f3749a);
                                while (arrayDeque4.size() > i10) {
                                    arrayDeque4.removeFirst();
                                }
                                if (arrayDeque4.size() == i10) {
                                    int i11 = c0976b.f3745c;
                                    int i12 = c0976b2.f3745c - i11;
                                    if (i11 == 4) {
                                        i4 = i9;
                                        c0975a2.f3742j = (i4 > i12 || i12 >= 3) ? 0 : i4;
                                    } else {
                                        i4 = i9;
                                    }
                                } else {
                                    i4 = i9;
                                }
                                if (c0975a2.f3742j == i4) {
                                    arrayDeque2 = arrayDeque;
                                    arrayDeque2.addLast(Long.valueOf(j11));
                                } else {
                                    arrayDeque2 = arrayDeque;
                                }
                                c0975a = c0975a2;
                                arrayDeque3 = arrayDeque2;
                                j6 = j11;
                                i9 = 1;
                            }
                        }
                        j4 = sensorEvent.timestamp;
                        it = arrayDeque.iterator();
                        AbstractC3284h.m5897d(it, "iterator(...)");
                        while (it.hasNext()) {
                            l5 = (Long) it.next();
                            AbstractC3284h.m5895b(l5);
                            if (j4 - l5.longValue() > 500000000) {
                                it.remove();
                            }
                        }
                        if (arrayDeque.isEmpty()) {
                            gestureDetectionService = this;
                            str = "back_tap";
                            z5 = z10;
                            break;
                        }
                        it2 = arrayDeque.iterator();
                        AbstractC3284h.m5897d(it2, "iterator(...)");
                        while (true) {
                            if (it2.hasNext()) {
                                gestureDetectionService = this;
                                str = "back_tap";
                                z5 = z10;
                                break;
                            }
                            Long l6 = (Long) arrayDeque.getLast();
                            l4 = (Long) it2.next();
                            jLongValue = l6.longValue();
                            AbstractC3284h.m5895b(l4);
                            if (jLongValue - l4.longValue() > 100000000) {
                                arrayDeque.clear();
                                gestureDetectionService2 = this;
                                if (!AbstractC3284h.m5894a(gestureDetectionService2.f6770R, "CALIBRATION_MODE") || AbstractC3284h.m5894a(gestureDetectionService2.f6770R, str2)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (gestureDetectionService2.m4108o("back_tap") || z4) {
                                    if (!gestureDetectionService2.m4107n("back_tap_flat_rejection") && gestureDetectionService2.m4110q()) {
                                        Log.d("GestureDetection", "Gesture Rejected: Phone is lying flat");
                                    } else if ((!gestureDetectionService2.f6772T || gestureDetectionService2.m4107n("back_tap_pocketguard")) && gestureDetectionService2.f6788i0) {
                                        Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    } else {
                                        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                                        if (!AbstractC3457a.m6011F() || AbstractC3284h.m5894a(gestureDetectionService2.f6770R, "UNDO") || AbstractC3284h.m5894a(gestureDetectionService2.f6770R, "REDO")) {
                                            try {
                                                Object systemService = gestureDetectionService2.getSystemService("audio");
                                                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                                                int mode = ((AudioManager) systemService).getMode();
                                                if (!(mode == 3 && C0112g.f323c) && (mode == i8 || mode == 3)) {
                                                    Log.d("GestureDetection", "Gesture Rejected: Phone call is active");
                                                } else {
                                                    String strM4089f = m4089f();
                                                    if (gestureDetectionService2.m4106m(strM4089f)) {
                                                        AbstractC0025a.m55q("Gesture Rejected: Camera app is in foreground (", strM4089f, ")", "GestureDetection");
                                                    } else if (strM4089f == null) {
                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                        j5 = gestureDetectionService2.f6806r0;
                                                        if (jCurrentTimeMillis < j5) {
                                                            Log.d("GestureDetection", "Gesture Rejected: Cooldown active (" + (j5 - jCurrentTimeMillis) + "ms remaining)");
                                                        } else {
                                                            Log.d("GestureDetection", "Columbus Heuristic Back-Tap Confirmed!");
                                                            gestureDetectionService2.f6806r0 = jCurrentTimeMillis + 600;
                                                            str = "back_tap";
                                                            gestureDetectionService2.m4094D(5.0f, 1.0d, 300.0d, 0.0d, 64.0d, "Columbus Heuristic Tap");
                                                            z6 = z10;
                                                        }
                                                    } else {
                                                        try {
                                                            ApplicationInfo applicationInfo = gestureDetectionService2.getPackageManager().getApplicationInfo(strM4089f, 0);
                                                            AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                            if (applicationInfo.category == 0) {
                                                                AbstractC0025a.m55q("Gesture Rejected: Game app is in foreground (", strM4089f, ")", "GestureDetection");
                                                            } else {
                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                j5 = gestureDetectionService2.f6806r0;
                                                                if (jCurrentTimeMillis < j5) {
                                                                    Log.d("GestureDetection", "Gesture Rejected: Cooldown active (" + (j5 - jCurrentTimeMillis) + "ms remaining)");
                                                                } else {
                                                                    Log.d("GestureDetection", "Columbus Heuristic Back-Tap Confirmed!");
                                                                    gestureDetectionService2.f6806r0 = jCurrentTimeMillis + 600;
                                                                    str = "back_tap";
                                                                    gestureDetectionService2.m4094D(5.0f, 1.0d, 300.0d, 0.0d, 64.0d, "Columbus Heuristic Tap");
                                                                    z6 = z10;
                                                                }
                                                            }
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        } else {
                                            Log.d("GestureDetection", "Gesture Rejected: Keyboard is open");
                                        }
                                    }
                                }
                                gestureDetectionService = gestureDetectionService2;
                                str = "back_tap";
                                z5 = z10;
                                break;
                            }
                            i8 = 2;
                        }
                        if (gestureDetectionService.f6789j == null || gestureDetectionService.m4108o(str) || z5) {
                            return;
                        }
                        float[] fArr9 = sensorEvent.values;
                        gestureDetectionService.m4116w(fArr9[0], fArr9[1], fArr9[2], sensorEvent.timestamp);
                        return;
                    }
                    c0975a.f3741i = j6;
                    c0977c.f3752d = f23;
                    c0977c.f3750b = j6;
                    c0977c.f3749a = 2500000L;
                    c0977c.f3753e = f24;
                    c0977c.f3754f = f25;
                    c0977c.f3751c = j6;
                    c0039g.getClass();
                    ((C0980f) c0039g.f98j).f3761b = f23;
                    ((C0980f) c0039g.f99k).f3761b = f24;
                    ((C0980f) c0039g.f100l).f3761b = f25;
                    c0979e.f3759b = 0.0f;
                    c0978d.f3756b = 0.0f;
                    c0978d.f3757c = 0.0f;
                } else {
                    str2 = "CALIBRATION_TEST_MODE";
                }
                arrayDeque = arrayDeque3;
                j4 = sensorEvent.timestamp;
                it = arrayDeque.iterator();
                AbstractC3284h.m5897d(it, "iterator(...)");
                while (it.hasNext()) {
                    l5 = (Long) it.next();
                    AbstractC3284h.m5895b(l5);
                    if (j4 - l5.longValue() > 500000000) {
                        it.remove();
                    }
                }
                if (arrayDeque.isEmpty()) {
                    gestureDetectionService = this;
                    str = "back_tap";
                    z5 = z10;
                    break;
                }
                it2 = arrayDeque.iterator();
                AbstractC3284h.m5897d(it2, "iterator(...)");
                while (true) {
                    if (it2.hasNext()) {
                        gestureDetectionService = this;
                        str = "back_tap";
                        z5 = z10;
                        break;
                    }
                    Long l7 = (Long) arrayDeque.getLast();
                    l4 = (Long) it2.next();
                    jLongValue = l7.longValue();
                    AbstractC3284h.m5895b(l4);
                    if (jLongValue - l4.longValue() > 100000000) {
                        arrayDeque.clear();
                        gestureDetectionService2 = this;
                        if (AbstractC3284h.m5894a(gestureDetectionService2.f6770R, "CALIBRATION_MODE")) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (gestureDetectionService2.m4108o("back_tap")) {
                            if (!gestureDetectionService2.m4107n("back_tap_flat_rejection")) {
                                if (gestureDetectionService2.f6772T) {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                } else {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                }
                            } else if (gestureDetectionService2.f6772T) {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                            } else {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                            }
                        } else if (!gestureDetectionService2.m4107n("back_tap_flat_rejection")) {
                            if (gestureDetectionService2.f6772T) {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                            } else {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                            }
                        } else if (gestureDetectionService2.f6772T) {
                            Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                        } else {
                            Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                        }
                        gestureDetectionService = gestureDetectionService2;
                        str = "back_tap";
                        z5 = z10;
                        break;
                    }
                    i8 = 2;
                }
                if (gestureDetectionService.f6789j == null) {
                }
            }
            str = "back_tap";
            z6 = z9;
            gestureDetectionService = gestureDetectionService2;
            z5 = z6;
            if (gestureDetectionService.f6789j == null) {
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i5) {
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        Bundle bundleExtra;
        C0291g0 c0291g0;
        ComponentCallbacks2C0314k3 componentCallbacks2C0314k3;
        PowerManager.WakeLock wakeLock;
        Log.d("GestureDetection", "Service onStartCommand");
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        m4093C();
        if (intent != null && AbstractC3284h.m5894a(intent.getAction(), "ACTION_QUIET_HOURS_TRANSITION")) {
            Log.d("GestureDetection", "Quiet hours transition alarm received");
        }
        if (intent != null && AbstractC3284h.m5894a(intent.getAction(), "ACTION_STOP")) {
            this.f6755I = true;
            sharedPreferences.edit().putBoolean("service_active", false).apply();
            m4096F();
            C0231S2.f852q.m4366t(this).m561a(false);
            C0203L1.f644j.m4365s(this).m493a(false);
            PowerManager.WakeLock wakeLock2 = this.f6818x0;
            if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = this.f6818x0) != null) {
                wakeLock.release();
            }
            m4098c();
            stopForeground(true);
            stopSelf();
            return 2;
        }
        if (!sharedPreferences.getBoolean("service_active", false) && intent == null) {
            stopSelf();
            return 2;
        }
        this.f6769Q = m4090j(sharedPreferences, "sensitivity", 50.0f);
        String string = sharedPreferences.getString("active_action", "TOGGLE_FLASHLIGHT");
        this.f6770R = string != null ? string : "TOGGLE_FLASHLIGHT";
        this.f6771S = sharedPreferences.getString("active_action_extra", null);
        this.f6772T = sharedPreferences.getBoolean("pocket_detection", false) || m4107n("back_tap_pocketguard");
        this.f6773U = AbstractC3457a.m6058o(m4090j(sharedPreferences, "calibrated_intensity", 3.5f), 2.8f, 8.0f);
        this.f6774V = AbstractC3457a.m6058o(m4090j(sharedPreferences, "calibrated_interval", 300.0f), 220.0f, 450.0f);
        this.f6775W = m4090j(sharedPreferences, "calibrated_min_gyro", 0.04f);
        this.f6776X = m4090j(sharedPreferences, "calibrated_max_gyro", 6.0f);
        this.f6777Y = sharedPreferences.getLong("calibrated_max_peak_width", 120L);
        sharedPreferences.edit().putBoolean("service_active", true).apply();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (intent != null) {
            if (intent.hasExtra("SENSITIVITY")) {
                this.f6769Q = intent.getFloatExtra("SENSITIVITY", this.f6769Q);
                sharedPreferences.edit().putFloat("sensitivity", this.f6769Q).apply();
                Log.d("GestureDetection", "Updated sensitivity: " + this.f6769Q);
            }
            if (intent.hasExtra("ACTION")) {
                String stringExtra = intent.getStringExtra("ACTION");
                if (stringExtra == null) {
                    stringExtra = this.f6770R;
                }
                if (AbstractC3284h.m5894a(stringExtra, this.f6770R)) {
                    z5 = false;
                } else {
                    this.f6770R = stringExtra;
                    z5 = true;
                }
                this.f6771S = intent.getStringExtra("ACTION_EXTRA");
                sharedPreferences.edit().putString("active_action", this.f6770R).putString("active_action_extra", this.f6771S).apply();
                Log.d("GestureDetection", "Updated action: " + this.f6770R + " (extra: " + this.f6771S + ")");
                if (AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_MODE")) {
                    this.f6773U = 3.5f;
                    this.f6774V = 300.0f;
                    this.f6775W = 0.04f;
                    this.f6776X = 6.0f;
                    this.f6777Y = 120L;
                    Log.d("GestureDetection", "Calibration mode active: forced baseline values");
                }
            } else {
                z5 = false;
            }
            if (intent.hasExtra("POCKET_DETECTION")) {
                this.f6772T = intent.getBooleanExtra("POCKET_DETECTION", this.f6772T);
                sharedPreferences.edit().putBoolean("pocket_detection", this.f6772T).apply();
            }
            if (intent.hasExtra("CALIBRATED_INTENSITY")) {
                this.f6773U = AbstractC3457a.m6058o(intent.getFloatExtra("CALIBRATED_INTENSITY", this.f6773U), 2.8f, 8.0f);
                sharedPreferences.edit().putFloat("calibrated_intensity", this.f6773U).apply();
                Log.d("GestureDetection", "Updated calibratedIntensity: " + this.f6773U);
            }
            if (intent.hasExtra("CALIBRATED_INTERVAL")) {
                this.f6774V = AbstractC3457a.m6058o(intent.getFloatExtra("CALIBRATED_INTERVAL", this.f6774V), 220.0f, 450.0f);
                sharedPreferences.edit().putFloat("calibrated_interval", this.f6774V).apply();
                Log.d("GestureDetection", "Updated calibratedInterval: " + this.f6774V);
            }
            if (intent.hasExtra("CALIBRATED_MIN_GYRO")) {
                this.f6775W = intent.getFloatExtra("CALIBRATED_MIN_GYRO", this.f6775W);
                sharedPreferences.edit().putFloat("calibrated_min_gyro", this.f6775W).apply();
                Log.d("GestureDetection", "Updated calibratedMinGyro: " + this.f6775W);
            }
            if (intent.hasExtra("CALIBRATED_MAX_GYRO")) {
                this.f6776X = intent.getFloatExtra("CALIBRATED_MAX_GYRO", this.f6776X);
                sharedPreferences.edit().putFloat("calibrated_max_gyro", this.f6776X).apply();
                Log.d("GestureDetection", "Updated calibratedMaxGyro: " + this.f6776X);
            }
            if (intent.hasExtra("CALIBRATED_MAX_PEAK_WIDTH")) {
                this.f6777Y = intent.getLongExtra("CALIBRATED_MAX_PEAK_WIDTH", this.f6777Y);
                sharedPreferences.edit().putLong("calibrated_max_peak_width", this.f6777Y).apply();
                Log.d("GestureDetection", "Updated calibratedMaxPeakWidth: " + this.f6777Y);
            }
            if (intent.hasExtra("SCREEN_STATE")) {
                m4104k(intent.getBooleanExtra("SCREEN_STATE", true), false);
            }
            if (!intent.hasExtra("ENABLED_FEATURES") || (bundleExtra = intent.getBundleExtra("ENABLED_FEATURES")) == null) {
                z7 = false;
            } else {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Iterator<String> it = bundleExtra.keySet().iterator();
                z7 = false;
                while (it.hasNext()) {
                    String next = it.next();
                    boolean z8 = bundleExtra.getBoolean(next);
                    it = it;
                    if (z8 != sharedPreferences.getBoolean("feature_" + next, false)) {
                        AbstractC3284h.m5895b(next);
                        linkedHashSet.add(next);
                        editorEdit.putBoolean("feature_".concat(next), z8);
                        z7 = true;
                    }
                }
                editorEdit.apply();
                Log.d("GestureDetection", "Updated enabled features (changed: " + z7 + ")");
                if (bundleExtra.containsKey("touchpad") && (componentCallbacks2C0314k3 = this.f6741B) != null) {
                    componentCallbacks2C0314k3.m680c();
                }
                if (bundleExtra.containsKey("action_orb")) {
                    if (bundleExtra.getBoolean("action_orb")) {
                        C0340q c0340q = this.f6743C;
                        if (c0340q != null) {
                            c0340q.m796h(new C0265b(c0340q, 1));
                        }
                    } else {
                        C0340q c0340q2 = this.f6743C;
                        if (c0340q2 != null) {
                            c0340q2.m791c();
                        }
                    }
                }
                if (bundleExtra.containsKey("clipboard") && (c0291g0 = this.f6745D) != null) {
                    c0291g0.m667e();
                }
                if (bundleExtra.containsKey("volume_keys")) {
                    C0339p3.f1592d0.m4370y(this).m783e();
                    TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                    if (tapAccessibilityService != null) {
                        tapAccessibilityService.m4168i();
                    }
                }
                if (bundleExtra.containsKey("notch_touch")) {
                    m4117x();
                }
            }
            if (intent.hasExtra("FEATURE_CONFIGS")) {
                Bundle bundleExtra2 = intent.getBundleExtra("FEATURE_CONFIGS");
                if (bundleExtra2 != null) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                    for (String str2 : bundleExtra2.keySet()) {
                        Object obj = bundleExtra2.get(str2);
                        if (obj instanceof Boolean) {
                            editorEdit2.putBoolean(AbstractC0025a.m58t("feature_config_", str2), ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Float) {
                            editorEdit2.putFloat(AbstractC0025a.m58t("feature_config_", str2), ((Number) obj).floatValue());
                        } else if (obj instanceof Double) {
                            editorEdit2.putFloat(AbstractC0025a.m58t("feature_config_", str2), (float) ((Number) obj).doubleValue());
                        } else if (obj instanceof Integer) {
                            editorEdit2.putInt(AbstractC0025a.m58t("feature_config_", str2), ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit2.putLong(AbstractC0025a.m58t("feature_config_", str2), ((Number) obj).longValue());
                        } else if (obj instanceof String) {
                            editorEdit2.putString(AbstractC0025a.m58t("feature_config_", str2), (String) obj);
                        }
                    }
                    editorEdit2.apply();
                    Log.d("GestureDetection", "Updated feature configurations bundle");
                }
                m4117x();
                C0291g0 c0291g1 = this.f6745D;
                if (c0291g1 != null) {
                    c0291g1.m667e();
                }
            }
            z4 = z7;
        } else {
            z4 = false;
            z5 = false;
        }
        String str3 = "null cannot be cast to non-null type java.util.Calendar";
        SharedPreferences sharedPreferences2 = getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences2.contains("feature_config_quiet_hours_enabled") ? sharedPreferences2.getBoolean("feature_config_quiet_hours_enabled", false) : getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_quiet_hours_enabled", false)) {
            try {
                Object systemService = getSystemService("alarm");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                AlarmManager alarmManager = (AlarmManager) systemService;
                Intent intent2 = new Intent(this, (Class<?>) GestureDetectionService.class);
                str = "ACTION_QUIET_HOURS_TRANSITION";
                try {
                    intent2.setAction(str);
                    PendingIntent service = PendingIntent.getService(this, 2207, intent2, 201326592);
                    String strM4103i = m4103i();
                    String strM4102h = m4102h();
                    List listM1026y0 = AbstractC0437g.m1026y0(strM4103i, new String[]{":"}, 6);
                    ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                    Iterator it2 = listM1026y0.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                    }
                    List listM1026y1 = AbstractC0437g.m1026y0(strM4102h, new String[]{":"}, 6);
                    ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM1026y1));
                    Iterator it3 = listM1026y1.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(Integer.valueOf(Integer.parseInt((String) it3.next())));
                    }
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.set(11, ((Number) arrayList.get(0)).intValue());
                    calendar2.set(12, ((Number) arrayList.get(1)).intValue());
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.set(11, ((Number) arrayList2.get(0)).intValue());
                    calendar3.set(12, ((Number) arrayList2.get(1)).intValue());
                    calendar3.set(13, 0);
                    calendar3.set(14, 0);
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = -1;
                    while (i6 < 3) {
                        Object objClone = calendar2.clone();
                        AbstractC3284h.m5896c(objClone, str3);
                        Calendar calendar4 = (Calendar) objClone;
                        calendar4.add(6, i6);
                        Object objClone2 = calendar3.clone();
                        AbstractC3284h.m5896c(objClone2, str3);
                        Calendar calendar5 = (Calendar) objClone2;
                        calendar5.add(6, i6);
                        arrayList3.add(Long.valueOf(calendar4.getTimeInMillis()));
                        arrayList3.add(Long.valueOf(calendar5.getTimeInMillis()));
                        i6++;
                        str3 = str3;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        if (((Number) obj2).longValue() > calendar.getTimeInMillis()) {
                            arrayList4.add(obj2);
                        }
                    }
                    Long l4 = (Long) AbstractC2349l.m4554Z(arrayList4);
                    if (l4 != null) {
                        Log.d("GestureDetection", "Next Quiet Hours transition scheduled at: " + new Date(l4.longValue()));
                        alarmManager.setExactAndAllowWhileIdle(0, l4.longValue(), service);
                    } else {
                        Log.w("GestureDetection", "Could not calculate next quiet hours transition time.");
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.e("GestureDetection", "Error scheduling quiet hours alarm: " + e.getMessage());
                    e.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
                str = "ACTION_QUIET_HOURS_TRANSITION";
            }
        } else {
            m4098c();
            str = "ACTION_QUIET_HOURS_TRANSITION";
        }
        if (!z4 || linkedHashSet.isEmpty()) {
            z6 = false;
            break;
        }
        Iterator it4 = linkedHashSet.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z6 = false;
                break;
            }
            if (!AbstractC3284h.m5894a((String) it4.next(), "clipboard")) {
                z6 = true;
                break;
            }
        }
        if (this.f6778Z && !z6 && !z5 && (intent == null || !AbstractC3284h.m5894a(intent.getAction(), str))) {
            return 1;
        }
        if (!m4109p()) {
            Log.d("GestureDetection", "Quiet hours inactive: updating screen state to register sensors if needed");
            PowerManager powerManager = this.f6816w0;
            if (powerManager == null) {
                AbstractC3284h.m5903j("powerManager");
                throw null;
            }
            boolean zIsInteractive = powerManager.isInteractive();
            this.f6820y0 = !zIsInteractive;
            m4104k(zIsInteractive, false);
            return 1;
        }
        Log.d("GestureDetection", "Quiet hours active: unregistering sensors and releasing wake lock");
        m4096F();
        PowerManager.WakeLock wakeLock3 = this.f6818x0;
        if (wakeLock3 == null || !wakeLock3.isHeld()) {
            return 1;
        }
        try {
            PowerManager.WakeLock wakeLock4 = this.f6818x0;
            if (wakeLock4 == null) {
                return 1;
            }
            wakeLock4.release();
            return 1;
        } catch (Exception e5) {
            AbstractC0025a.m60v("Failed to release wake lock: ", e5.getMessage(), "GestureDetection");
            return 1;
        }
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        if (!getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            super.onTaskRemoved(intent);
        } else {
            Log.d("GestureDetection", "Task removed — pre-scheduling restart before kill.");
            m4091A(1);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4109p() {
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_quiet_hours_enabled") ? sharedPreferences.getBoolean("feature_config_quiet_hours_enabled", false) : getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_quiet_hours_enabled", false)) {
            try {
                Calendar calendar = Calendar.getInstance();
                int i4 = (calendar.get(11) * 60) + calendar.get(12);
                String strM4103i = m4103i();
                String strM4102h = m4102h();
                List listM1026y0 = AbstractC0437g.m1026y0(strM4103i, new String[]{":"}, 6);
                ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                Iterator it = listM1026y0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                List listM1026y1 = AbstractC0437g.m1026y0(strM4102h, new String[]{":"}, 6);
                ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM1026y1));
                Iterator it2 = listM1026y1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
                int iIntValue = (((Number) arrayList.get(0)).intValue() * 60) + ((Number) arrayList.get(1)).intValue();
                int iIntValue2 = (((Number) arrayList2.get(0)).intValue() * 60) + ((Number) arrayList2.get(1)).intValue();
                if (iIntValue <= iIntValue2 ? !(i4 < iIntValue || i4 >= iIntValue2) : !(i4 < iIntValue && i4 >= iIntValue2)) {
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m4110q() {
        float f = this.f6779a0;
        float f4 = this.f6780b0;
        float f5 = (f4 * f4) + (f * f);
        float f6 = this.f6781c0;
        float fSqrt = (float) Math.sqrt((f6 * f6) + f5);
        return fSqrt >= 6.0f && Math.abs(this.f6781c0) / fSqrt > 0.8f;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m4111r() {
        boolean z4;
        Object systemService = getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        boolean z5 = ((AudioManager) systemService).getMode() == 1;
        Object systemService2 = getSystemService("phone");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        try {
            z4 = AbstractC2686a.m5197l(this, "android.permission.READ_PHONE_STATE") == 0 && ((TelephonyManager) systemService2).getCallState() == 1;
        } catch (Exception unused) {
        }
        return z5 || z4;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m4112s() {
        SharedPreferences sharedPreferences = getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_smart_sidebar_edge_handle")) {
            return sharedPreferences.getBoolean("feature_config_smart_sidebar_edge_handle", false);
        }
        SharedPreferences sharedPreferences2 = getSharedPreferences("FlutterSharedPreferences", 0);
        return sharedPreferences2.contains("flutter.feature_config_smart_sidebar_edge_handle") ? sharedPreferences2.getBoolean("flutter.feature_config_smart_sidebar_edge_handle", false) : sharedPreferences.getBoolean("feature_smart_sidebar", false);
    }

    /* JADX INFO: renamed from: t */
    public final void m4113t(String str, String str2) {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(872415232);
            launchIntentForPackage.putExtra("trial_expired_trigger", true);
            launchIntentForPackage.putExtra("blocked_feature", str);
            launchIntentForPackage.putExtra("blocked_action", str2);
        } else {
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("droidlab_prefs", 0).edit();
            editorEdit.putBoolean("show_trial_expired_dialog", true);
            editorEdit.putString("blocked_feature", str);
            editorEdit.putString("blocked_action", str2);
            editorEdit.apply();
            if (!MainActivity.f6824U) {
                startActivity(launchIntentForPackage);
                return;
            }
            MainActivity mainActivity = MainActivity.f6823T;
            if (mainActivity != null) {
                mainActivity.m4130u(str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m4114u() {
        if (this.f6762L0 != null) {
            return;
        }
        Log.d("GestureDetection", "Ringer muted by gesture. Starting audio mode check polling to unmute once call ringing transitions.");
        Object systemService = getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        RunnableC0131r runnableC0131r = new RunnableC0131r((AudioManager) systemService, 0, this);
        this.f6762L0 = runnableC0131r;
        this.f6758J0.postDelayed(runnableC0131r, 500L);
    }

    /* JADX INFO: renamed from: v */
    public final void m4115v(String str, String str2, String str3) {
        C0926g c0926g;
        String strM1005B0;
        AbstractC3284h.m5898e(str3, "text");
        if (!m4108o("proximity_reader") || (c0926g = this.f6815w) == null) {
            return;
        }
        PowerManager powerManager = c0926g.f3589n;
        Handler handler = c0926g.f3595t;
        GestureDetectionService gestureDetectionService = c0926g.f3584i;
        try {
            PackageManager packageManager = gestureDetectionService.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
            strM1005B0 = packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (Exception unused) {
            strM1005B0 = AbstractC0437g.m1005B0(str, '.', str);
        }
        StringBuilder sbM52n = AbstractC0025a.m52n("Received notification details: App=", strM1005B0, ", Title=", str2, ", Text=");
        sbM52n.append(str3);
        Log.d("DroidLab.ProximityReader", sbM52n.toString());
        c0926g.f3591p = strM1005B0;
        c0926g.f3592q = str2;
        c0926g.f3593r = str3;
        c0926g.f3594s = System.currentTimeMillis();
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        float f = 1000L;
        long j4 = (long) (sharedPreferences.getFloat("feature_config_proximity_reader_window_seconds", 15.0f) * f);
        RunnableC0104c runnableC0104c = c0926g.f3596u;
        if (runnableC0104c != null) {
            handler.removeCallbacks(runnableC0104c);
        }
        RunnableC0104c runnableC0104c2 = new RunnableC0104c(17, c0926g);
        c0926g.f3596u = runnableC0104c2;
        handler.postDelayed(runnableC0104c2, j4);
        if (!powerManager.isInteractive() && sharedPreferences.getBoolean("feature_config_proximity_reader_allow_when_locked", gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_proximity_reader_allow_when_locked", true))) {
            try {
                long j5 = (long) (gestureDetectionService.getSharedPreferences("droidlab_prefs", 0).getFloat("feature_config_proximity_reader_window_seconds", 15.0f) * f);
                PowerManager.WakeLock wakeLock = c0926g.f3590o;
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(805306378, "DroidLab:ProximityReaderWakeLock");
                wakeLockNewWakeLock.acquire(j5);
                c0926g.f3590o = wakeLockNewWakeLock;
                Log.d("DroidLab.ProximityReader", "Woke up screen for proximity reader readout window (" + j5 + "ms)");
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to acquire screen wake lock: ", e2.getMessage(), "DroidLab.ProximityReader");
            }
        }
        GestureDetectionService gestureDetectionService2 = f6738R0;
        if (gestureDetectionService2 != null) {
            gestureDetectionService2.f6758J0.post(new RunnableC0130q(gestureDetectionService2, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:38:0x0151  */
    /* JADX WARN: Code duplicated, block: B:39:0x0154  */
    /* JADX WARN: Code duplicated, block: B:41:0x0158  */
    /* JADX WARN: Code duplicated, block: B:43:0x015e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0185  */
    /* JADX WARN: Code duplicated, block: B:48:0x0189  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:62:0x021a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0222  */
    /* JADX WARN: Code duplicated, block: B:67:0x0248  */
    /* JADX WARN: Code duplicated, block: B:69:0x024c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0254  */
    /* JADX WARN: Code duplicated, block: B:83:0x028c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0296  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0356  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0119, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x015e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0189, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x01ab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x01f8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0296, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: w */
    public final void m4116w(float f, float f4, float f5, long j4) {
        float f6;
        boolean z4;
        boolean zM5894a;
        float f7;
        long jCurrentTimeMillis;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        float f8;
        float f9;
        float f10;
        float fM397a = this.f6763M.m397a(this.f6757J.m396a(f));
        float fM397a2 = this.f6765N.m397a(this.f6759K.m396a(f4));
        float fM397a3 = this.f6767O.m397a(this.f6761L.m396a(f5));
        float fM397a4 = this.f6768P.m397a(fM397a3);
        C0128o c0128o = f6736P0;
        if (c0128o != null) {
            c0128o.mo64h(new float[]{fM397a, fM397a2, fM397a3});
        }
        float fAbs = Math.abs(fM397a3);
        long j10 = j4 / 1000000;
        float fM6058o = AbstractC3457a.m6058o((1.5f - (this.f6769Q / 100.0f)) * this.f6773U * 0.7f, 1.0f, 6.0f);
        float fSqrt = (float) Math.sqrt((fM397a2 * fM397a2) + (fM397a * fM397a));
        if (fAbs > 1.0f) {
            StringBuilder sbM5505c = AbstractC2864i.m5505c("Sensor Impulse: Mag(Z) = ", fAbs, ", Lateral = ", fSqrt, " (Threshold: ");
            sbM5505c.append(fM6058o);
            sbM5505c.append(")");
            Log.d("GestureDetection", sbM5505c.toString());
        }
        if (fAbs > fM6058o) {
            this.f6810t0 = j10;
            this.f6812u0 = false;
            if (this.f6802p0 == 0) {
                this.f6802p0 = j10;
                this.f6804q0 = Math.signum(fM397a4);
            }
            if (fAbs > this.f6792k0) {
                this.f6792k0 = fAbs;
                this.f6794l0 = j10;
                this.f6796m0 = this.f6786h0;
                this.f6798n0 = fAbs;
                this.f6800o0 = fSqrt;
                return;
            }
            return;
        }
        if (!this.f6812u0 && j10 - this.f6810t0 > 200) {
            m4119z();
        }
        if (this.f6792k0 > 0.0f) {
            long j11 = j10 - this.f6802p0;
            float f11 = this.f6798n0;
            long j12 = this.f6794l0;
            float f12 = this.f6796m0;
            float f13 = this.f6800o0;
            float f14 = this.f6804q0;
            if (!AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_MODE")) {
                f6 = 0.0f;
                if (!AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_TEST_MODE")) {
                    z4 = false;
                }
                zM5894a = AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_MODE");
                if (!m4108o("back_tap") || z4) {
                    Log.d("GestureDetection", "Peak Detected: strength=" + f11 + ", width=" + j11 + "ms, gyro=" + f12 + ", lateral=" + f13 + ", initialSign=" + f14);
                    if (f13 > 0.1f) {
                        f7 = f11 / f13;
                    } else {
                        f7 = 99.0f;
                    }
                    if (zM5894a) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j5 = this.f6806r0;
                        if (jCurrentTimeMillis < j5) {
                            Log.d("GestureDetection", "Gesture Rejected: Cooldown active (" + (j5 - jCurrentTimeMillis) + "ms remaining)");
                            j8 = 0;
                            this.f6808s0 = 0L;
                            j7 = j8;
                        } else {
                            j6 = j12 - this.f6808s0;
                            if (100 <= j6) {
                                j7 = 0;
                                this.f6808s0 = j12;
                            } else {
                                j7 = 0;
                                this.f6808s0 = j12;
                            }
                        }
                    } else {
                        j9 = this.f6777Y;
                        if (j11 > j9) {
                            Log.d("GestureDetection", "Gesture Rejected: Peak width too wide (" + j11 + " ms > " + j9 + " ms), not a sharp tap");
                            j8 = 0;
                            this.f6808s0 = 0L;
                        } else if (f14 < f6) {
                            Log.d("GestureDetection", "Gesture Rejected: Negative smoothed Z polarity (" + f14 + "), likely screen touch/swipe");
                            j8 = 0;
                            this.f6808s0 = 0L;
                        } else if (f7 <= 0.6f) {
                            Log.d("GestureDetection", "Gesture Rejected: Side Tap / Non-Z impulse (zRatio: " + f7 + " <= 0.6f)");
                            j8 = 0;
                            this.f6808s0 = 0L;
                        } else {
                            f8 = this.f6775W;
                            if (f8 > f6 || f11 <= 6.0f || f12 >= f8) {
                                f9 = this.f6785g0;
                                f10 = this.f6776X;
                                if (f9 > f10) {
                                    Log.d("GestureDetection", "Gesture Rejected: Sustained Rotation/Pickup (Avg Gyro Mag: " + f9 + " > " + f10 + ")");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else if (!m4107n("back_tap_flat_rejection") && m4110q()) {
                                    Log.d("GestureDetection", "Gesture Rejected: Phone is lying flat (Strength: " + f11 + ", Gyro: " + f12 + ")");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else if ((!this.f6772T || m4107n("back_tap_pocketguard")) && this.f6788i0) {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else if (TapAccessibilityService.f6868F == null || !AbstractC3457a.m6011F() || AbstractC3284h.m5894a(this.f6770R, "UNDO") || AbstractC3284h.m5894a(this.f6770R, "REDO")) {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    j5 = this.f6806r0;
                                    if (jCurrentTimeMillis < j5) {
                                        Log.d("GestureDetection", "Gesture Rejected: Cooldown active (" + (j5 - jCurrentTimeMillis) + "ms remaining)");
                                        j8 = 0;
                                        this.f6808s0 = 0L;
                                    } else {
                                        j6 = j12 - this.f6808s0;
                                        if (100 <= j6 || j6 > 600) {
                                            j7 = 0;
                                            this.f6808s0 = j12;
                                        } else {
                                            long j13 = (long) this.f6774V;
                                            double dM6057n = 1.0d - AbstractC3457a.m6057n(Math.abs(j6 - j13) / j13, 0.0d, 1.0d);
                                            float f15 = this.f6773U;
                                            double dM6057n2 = AbstractC3457a.m6057n((((f11 > f15 * 2.0f || 0.5f * f15 > f11) ? 0.7d : 1.0d) * 0.3d) + (dM6057n * 0.7d), 0.1d, 1.0d);
                                            Log.d("GestureDetection", "Back Tap Confirmed! Strength: " + f11 + ", Interval: " + j6 + ", Confidence: " + dM6057n2 + ", GyroPeak: " + f12 + ", PeakWidth: " + j11 + "ms");
                                            this.f6806r0 = jCurrentTimeMillis + 200;
                                            m4094D(f11, dM6057n2, (double) j6, (double) f12, (double) j11, "Back Tap");
                                            j7 = 0;
                                            this.f6808s0 = 0L;
                                        }
                                    }
                                } else {
                                    Log.d("GestureDetection", "Gesture Rejected: Keyboard is open");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                }
                            } else {
                                StringBuilder sbM5505c2 = AbstractC2864i.m5505c("Gesture Rejected: Table Drop/Placement (Strength: ", f11, ", Gyro: ", f12, ", Threshold: ");
                                sbM5505c2.append(f8);
                                sbM5505c2.append(")");
                                Log.d("GestureDetection", sbM5505c2.toString());
                                j8 = 0;
                                this.f6808s0 = 0L;
                            }
                        }
                        j7 = j8;
                    }
                } else {
                    Log.d("GestureDetection", "Gesture Rejected: Back-Tap Shortcuts feature is disabled");
                    this.f6808s0 = 0L;
                    j7 = 0;
                }
                this.f6792k0 = f6;
                this.f6796m0 = f6;
                this.f6798n0 = f6;
                this.f6800o0 = f6;
                this.f6802p0 = j7;
                this.f6804q0 = f6;
            }
            f6 = 0.0f;
            z4 = true;
            zM5894a = AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_MODE");
            if (m4108o("back_tap")) {
                Log.d("GestureDetection", "Peak Detected: strength=" + f11 + ", width=" + j11 + "ms, gyro=" + f12 + ", lateral=" + f13 + ", initialSign=" + f14);
                if (f13 > 0.1f) {
                    f7 = f11 / f13;
                } else {
                    f7 = 99.0f;
                }
                if (zM5894a) {
                    j9 = this.f6777Y;
                    if (j11 > j9) {
                        Log.d("GestureDetection", "Gesture Rejected: Peak width too wide (" + j11 + " ms > " + j9 + " ms), not a sharp tap");
                        j8 = 0;
                        this.f6808s0 = 0L;
                    } else if (f14 < f6) {
                        Log.d("GestureDetection", "Gesture Rejected: Negative smoothed Z polarity (" + f14 + "), likely screen touch/swipe");
                        j8 = 0;
                        this.f6808s0 = 0L;
                    } else if (f7 <= 0.6f) {
                        Log.d("GestureDetection", "Gesture Rejected: Side Tap / Non-Z impulse (zRatio: " + f7 + " <= 0.6f)");
                        j8 = 0;
                        this.f6808s0 = 0L;
                    } else {
                        f8 = this.f6775W;
                        if (f8 > f6) {
                            f9 = this.f6785g0;
                            f10 = this.f6776X;
                            if (f9 > f10) {
                                Log.d("GestureDetection", "Gesture Rejected: Sustained Rotation/Pickup (Avg Gyro Mag: " + f9 + " > " + f10 + ")");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else if (!m4107n("back_tap_flat_rejection")) {
                                if (this.f6772T) {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                }
                            } else if (this.f6772T) {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            }
                        } else {
                            f9 = this.f6785g0;
                            f10 = this.f6776X;
                            if (f9 > f10) {
                                Log.d("GestureDetection", "Gesture Rejected: Sustained Rotation/Pickup (Avg Gyro Mag: " + f9 + " > " + f10 + ")");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else if (!m4107n("back_tap_flat_rejection")) {
                                if (this.f6772T) {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                }
                            } else if (this.f6772T) {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            }
                        }
                    }
                    j7 = j8;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j5 = this.f6806r0;
                    if (jCurrentTimeMillis < j5) {
                        Log.d("GestureDetection", "Gesture Rejected: Cooldown active (" + (j5 - jCurrentTimeMillis) + "ms remaining)");
                        j8 = 0;
                        this.f6808s0 = 0L;
                        j7 = j8;
                    } else {
                        j6 = j12 - this.f6808s0;
                        if (100 <= j6) {
                            j7 = 0;
                            this.f6808s0 = j12;
                        } else {
                            j7 = 0;
                            this.f6808s0 = j12;
                        }
                    }
                }
            } else {
                Log.d("GestureDetection", "Peak Detected: strength=" + f11 + ", width=" + j11 + "ms, gyro=" + f12 + ", lateral=" + f13 + ", initialSign=" + f14);
                if (f13 > 0.1f) {
                    f7 = f11 / f13;
                } else {
                    f7 = 99.0f;
                }
                if (zM5894a) {
                    j9 = this.f6777Y;
                    if (j11 > j9) {
                        Log.d("GestureDetection", "Gesture Rejected: Peak width too wide (" + j11 + " ms > " + j9 + " ms), not a sharp tap");
                        j8 = 0;
                        this.f6808s0 = 0L;
                    } else if (f14 < f6) {
                        Log.d("GestureDetection", "Gesture Rejected: Negative smoothed Z polarity (" + f14 + "), likely screen touch/swipe");
                        j8 = 0;
                        this.f6808s0 = 0L;
                    } else if (f7 <= 0.6f) {
                        Log.d("GestureDetection", "Gesture Rejected: Side Tap / Non-Z impulse (zRatio: " + f7 + " <= 0.6f)");
                        j8 = 0;
                        this.f6808s0 = 0L;
                    } else {
                        f8 = this.f6775W;
                        if (f8 > f6) {
                            f9 = this.f6785g0;
                            f10 = this.f6776X;
                            if (f9 > f10) {
                                Log.d("GestureDetection", "Gesture Rejected: Sustained Rotation/Pickup (Avg Gyro Mag: " + f9 + " > " + f10 + ")");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else if (!m4107n("back_tap_flat_rejection")) {
                                if (this.f6772T) {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                }
                            } else if (this.f6772T) {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            }
                        } else {
                            f9 = this.f6785g0;
                            f10 = this.f6776X;
                            if (f9 > f10) {
                                Log.d("GestureDetection", "Gesture Rejected: Sustained Rotation/Pickup (Avg Gyro Mag: " + f9 + " > " + f10 + ")");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else if (!m4107n("back_tap_flat_rejection")) {
                                if (this.f6772T) {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                } else {
                                    Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                    j8 = 0;
                                    this.f6808s0 = 0L;
                                }
                            } else if (this.f6772T) {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            } else {
                                Log.d("GestureDetection", "Gesture Rejected: Device in Pocket (Proximity sensor covered)");
                                j8 = 0;
                                this.f6808s0 = 0L;
                            }
                        }
                    }
                    j7 = j8;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j5 = this.f6806r0;
                    if (jCurrentTimeMillis < j5) {
                        Log.d("GestureDetection", "Gesture Rejected: Cooldown active (" + (j5 - jCurrentTimeMillis) + "ms remaining)");
                        j8 = 0;
                        this.f6808s0 = 0L;
                        j7 = j8;
                    } else {
                        j6 = j12 - this.f6808s0;
                        if (100 <= j6) {
                            j7 = 0;
                            this.f6808s0 = j12;
                        } else {
                            j7 = 0;
                            this.f6808s0 = j12;
                        }
                    }
                }
            }
            this.f6792k0 = f6;
            this.f6796m0 = f6;
            this.f6798n0 = f6;
            this.f6800o0 = f6;
            this.f6802p0 = j7;
            this.f6804q0 = f6;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m4117x() {
        this.f6758J0.post(new RunnableC0130q(this, 0));
    }

    /* JADX INFO: renamed from: y */
    public final void m4118y() {
        Sensor sensor;
        C0171D1 c0171d1;
        C0340q c0340q;
        C0343q2 c0343q2;
        C0246W1 c0246w1;
        C0926g c0926g;
        C0926g c0926g2;
        C0932m c0932m;
        C0933n c0933n;
        C0924e c0924e;
        C0927h c0927h;
        C0922c c0922c;
        C0921b c0921b;
        C0937r c0937r;
        C0920a c0920a;
        Sensor sensor2;
        if (m4109p()) {
            Log.d("GestureDetection", "registerSensors: Suppressed sensor registration due to active quiet hours");
            return;
        }
        m4119z();
        boolean zM4108o = m4108o("back_tap");
        boolean zM4108o2 = m4108o("standby");
        int i4 = 1;
        boolean z4 = false;
        boolean z5 = AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_MODE") || AbstractC3284h.m5894a(this.f6770R, "CALIBRATION_TEST_MODE");
        if (zM4108o || z5) {
            this.f6751G = new C0975a(new float[]{0.75f, 0.53f, 0.4f, 0.25f, 0.1f, 0.05f, 0.04f, 0.03f, 0.02f, 0.01f, 0.0f}[AbstractC3457a.m6059p((int) (this.f6769Q / 10.0f), 0, 10)]);
            SensorManager sensorManager = this.f6787i;
            if (sensorManager == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager.registerListener(this, this.f6791k, 0);
            Sensor sensor3 = this.f6793l;
            if (sensor3 != null) {
                SensorManager sensorManager2 = this.f6787i;
                if (sensorManager2 == null) {
                    AbstractC3284h.m5903j("sensorManager");
                    throw null;
                }
                sensorManager2.registerListener(this, sensor3, 0);
            }
        } else if (zM4108o2 && (sensor2 = this.f6791k) != null) {
            SensorManager sensorManager3 = this.f6787i;
            if (sensorManager3 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager3.registerListener(this, sensor2, 3);
        }
        boolean z6 = m4108o("chop_chop") && m4107n("chop_chop_pocketguard");
        if (m4108o("wrist_twist") && m4107n("wrist_twist_pocketguard")) {
            z4 = true;
        }
        if ((((zM4108o || z5) && (this.f6772T || m4107n("back_tap_pocketguard"))) || z6 || z4) && (sensor = this.f6795m) != null) {
            SensorManager sensorManager4 = this.f6787i;
            if (sensorManager4 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            sensorManager4.registerListener(this, sensor, 3);
        }
        if (m4108o("chop_chop") && (c0920a = this.f6797n) != null) {
            SensorManager sensorManager5 = this.f6787i;
            if (sensorManager5 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0920a.m1736b(sensorManager5);
        }
        if (m4108o("wrist_twist") && (c0937r = this.f6799o) != null) {
            SensorManager sensorManager6 = this.f6787i;
            if (sensorManager6 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0937r.m1755b(sensorManager6);
        }
        if (m4108o("flip_to_shhh") && (c0921b = this.f6801p) != null) {
            SensorManager sensorManager7 = this.f6787i;
            if (sensorManager7 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0921b.m1739c(sensorManager7);
        }
        if (m4108o("lift_to_silence") && m4111r() && (c0922c = this.f6803q) != null) {
            SensorManager sensorManager8 = this.f6787i;
            if (sensorManager8 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            Sensor defaultSensor = sensorManager8.getDefaultSensor(1);
            if (defaultSensor != null) {
                sensorManager8.registerListener(c0922c, defaultSensor, 3);
                Log.d("DroidLab.LiftToSilence", "LiftToSilence registered accelerometer");
            }
        }
        if (m4108o("smart_backlight") && (c0927h = this.f6805r) != null) {
            SensorManager sensorManager9 = this.f6787i;
            if (sensorManager9 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            Sensor defaultSensor2 = sensorManager9.getDefaultSensor(4);
            if (defaultSensor2 != null) {
                sensorManager9.registerListener(c0927h, defaultSensor2, 3);
                c0927h.f3598j = c0927h.f3597i.newWakeLock(536870922, "DroidLab::SmartBacklightWake");
                Log.d("DroidLab.SmartBacklight", "SmartBacklight registered with Gyroscope");
            }
        }
        if (m4108o("pocket_shield") && (c0924e = this.f6807s) != null) {
            SensorManager sensorManager10 = this.f6787i;
            if (sensorManager10 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            Sensor defaultSensor3 = sensorManager10.getDefaultSensor(8);
            Sensor defaultSensor4 = sensorManager10.getDefaultSensor(5);
            if (defaultSensor3 != null) {
                sensorManager10.registerListener(c0924e, defaultSensor3, 3);
            }
            if (defaultSensor4 != null) {
                sensorManager10.registerListener(c0924e, defaultSensor4, 3);
            }
            Object systemService = c0924e.f3574i.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            c0924e.f3575j = (WindowManager) systemService;
            Log.d("DroidLab.PocketShield", "PocketShield registered proximity & light sensor listeners.");
        }
        if (m4108o("wave_to_silence") && m4111r() && (c0933n = this.f6811u) != null) {
            SensorManager sensorManager11 = this.f6787i;
            if (sensorManager11 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0933n.m1752a(sensorManager11);
        }
        if (m4108o("smart_ear") && (c0932m = this.f6813v) != null) {
            SensorManager sensorManager12 = this.f6787i;
            if (sensorManager12 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0932m.m1751h(sensorManager12);
        }
        if (m4108o("proximity_reader") && (c0926g = this.f6815w) != null && c0926g.m1742c() && (c0926g2 = this.f6815w) != null) {
            SensorManager sensorManager13 = this.f6787i;
            if (sensorManager13 == null) {
                AbstractC3284h.m5903j("sensorManager");
                throw null;
            }
            c0926g2.m1743d(sensorManager13);
        }
        if (m4108o("side_sense") && (c0246w1 = this.f6819y) != null) {
            c0246w1.m604m();
        }
        if ((m4108o("notch_touch") || m4107n("notch_touch_visualize")) && (c0171d1 = this.f6817x) != null) {
            c0171d1.m457i();
        }
        if (m4112s() && (c0343q2 = this.f6821z) != null) {
            c0343q2.m823v();
        }
        if (m4108o("action_orb") && (c0340q = this.f6743C) != null) {
            c0340q.m796h(new C0265b(c0340q, i4));
        }
        C0279d3 c0279d3 = this.f6749F;
        if (c0279d3 != null) {
            c0279d3.m632C();
        }
        if (m4108o("status_progress")) {
            C0231S2.f852q.m4366t(this).m575q();
        }
        this.f6778Z = true;
    }

    /* JADX INFO: renamed from: z */
    public final void m4119z() {
        C0137x c0137x = this.f6757J;
        c0137x.f398d = false;
        c0137x.f396b = 0.0f;
        c0137x.f397c = 0.0f;
        C0137x c0137x2 = this.f6759K;
        c0137x2.f398d = false;
        c0137x2.f396b = 0.0f;
        c0137x2.f397c = 0.0f;
        C0137x c0137x3 = this.f6761L;
        c0137x3.f398d = false;
        c0137x3.f396b = 0.0f;
        c0137x3.f397c = 0.0f;
        C0138y c0138y = this.f6763M;
        c0138y.f401c = false;
        c0138y.f400b = 0.0f;
        C0138y c0138y2 = this.f6765N;
        c0138y2.f401c = false;
        c0138y2.f400b = 0.0f;
        C0138y c0138y3 = this.f6767O;
        c0138y3.f401c = false;
        c0138y3.f400b = 0.0f;
        C0138y c0138y4 = this.f6768P;
        c0138y4.f401c = false;
        c0138y4.f400b = 0.0f;
        this.f6812u0 = true;
        Log.d("GestureDetection", "DSP Filters Reset");
    }
}
