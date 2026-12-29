package p018D2;

import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.Iterator;
import java.util.Set;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.C0126n;
import p013C2.RunnableC0088N;
import p152i3.C2239f;
import p152i3.C2243j;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2361x;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.D1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0171D1 {

    /* JADX INFO: renamed from: x */
    public static C0171D1 f468x;

    /* JADX INFO: renamed from: a */
    public final GestureDetectionService f469a;

    /* JADX INFO: renamed from: b */
    public final C0112g f470b;

    /* JADX INFO: renamed from: c */
    public final String f471c;

    /* JADX INFO: renamed from: d */
    public WindowManager f472d;

    /* JADX INFO: renamed from: e */
    public View f473e;

    /* JADX INFO: renamed from: f */
    public final Handler f474f;

    /* JADX INFO: renamed from: g */
    public final C2243j f475g;

    /* JADX INFO: renamed from: h */
    public C0378z1 f476h;

    /* JADX INFO: renamed from: i */
    public C0159A1 f477i;

    /* JADX INFO: renamed from: j */
    public int f478j;

    /* JADX INFO: renamed from: k */
    public int f479k;

    /* JADX INFO: renamed from: l */
    public volatile String f480l;

    /* JADX INFO: renamed from: m */
    public volatile String f481m;

    /* JADX INFO: renamed from: n */
    public volatile String f482n;

    /* JADX INFO: renamed from: o */
    public volatile String f483o;

    /* JADX INFO: renamed from: p */
    public volatile String f484p;

    /* JADX INFO: renamed from: q */
    public volatile String f485q;

    /* JADX INFO: renamed from: r */
    public volatile int f486r;

    /* JADX INFO: renamed from: s */
    public int f487s;

    /* JADX INFO: renamed from: t */
    public String f488t;

    /* JADX INFO: renamed from: u */
    public final long f489u;

    /* JADX INFO: renamed from: v */
    public final long f490v;

    /* JADX INFO: renamed from: w */
    public final ViewOnTouchListenerC0167C1 f491w;

    public C0171D1(GestureDetectionService gestureDetectionService, C0112g c0112g) {
        AbstractC3284h.m5898e(c0112g, "actionExecutor");
        this.f469a = gestureDetectionService;
        this.f470b = c0112g;
        f468x = this;
        if (this.f476h == null) {
            try {
                C0378z1 c0378z1 = new C0378z1(0, this);
                DisplayManager displayManager = (DisplayManager) this.f475g.getValue();
                if (displayManager != null) {
                    displayManager.registerDisplayListener(c0378z1, this.f474f);
                }
                this.f476h = c0378z1;
            } catch (Exception e2) {
                AbstractC0025a.m53o("Failed to register DisplayListener: ", e2.getMessage(), this.f471c);
            }
        }
        String str = this.f471c;
        if (this.f477i == null) {
            try {
                C0159A1 c0159a1 = new C0159A1(this, this.f469a);
                this.f477i = c0159a1;
                if (c0159a1.canDetectOrientation()) {
                    C0159A1 c0159a2 = this.f477i;
                    if (c0159a2 != null) {
                        c0159a2.enable();
                    }
                    Log.d(str, "OrientationEventListener enabled successfully");
                }
            } catch (Exception e4) {
                AbstractC0025a.m53o("Failed to initialize OrientationEventListener: ", e4.getMessage(), str);
            }
        }
        this.f471c = "DroidLab.NotchTouch";
        this.f474f = new Handler(Looper.getMainLooper());
        this.f475g = AbstractC2686a.m5179I(new C0126n(7, this));
        this.f478j = -1;
        this.f479k = -1;
        this.f480l = "TOGGLE_FLASHLIGHT";
        this.f481m = "MEDIA_PREV";
        this.f482n = "MEDIA_NEXT";
        this.f483o = "NONE";
        this.f484p = "NONE";
        this.f485q = "NONE";
        this.f487s = 1;
        this.f489u = 350L;
        this.f490v = 450L;
        this.f491w = new ViewOnTouchListenerC0167C1(this);
    }

    /* JADX INFO: renamed from: e */
    public static float m448e(SharedPreferences sharedPreferences, String str, float f) {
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

    /* JADX INFO: renamed from: g */
    public static final String m449g(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, String str, String str2) {
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            string = sharedPreferences2.getString("flutter." + str, null);
            if (string == null) {
                return str2;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: j */
    public static final void m450j(boolean z4, C0171D1 c0171d1, View view) {
        if (!z4) {
            view.setBackgroundColor(Color.argb(1, 0, 0, 0));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(c0171d1.m452b(6));
        gradientDrawable.setColor(Color.parseColor("#33adc6ff"));
        gradientDrawable.setStroke(c0171d1.m452b(2), Color.parseColor("#ffadc6ff"));
        view.setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m451a() {
        boolean z4;
        SharedPreferences sharedPreferences = this.f469a.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = this.f469a.getSharedPreferences("FlutterSharedPreferences", 0);
        Iterator it = AbstractC2348k.m4531m0(new C2239f[]{new C2239f(this.f480l, "touch_action"), new C2239f(this.f483o, "double_tap_action"), new C2239f(this.f484p, "triple_tap_action"), new C2239f(this.f485q, "long_press_action"), new C2239f(this.f481m, "swipe_left_action"), new C2239f(this.f482n, "swipe_right_action")}).iterator();
        boolean z5 = false;
        while (true) {
            if (!it.hasNext()) {
                z4 = false;
                break;
            }
            C2239f c2239f = (C2239f) it.next();
            String str = (String) c2239f.f7683i;
            String str2 = (String) c2239f.f7684j;
            if (!AbstractC3284h.m5894a(str, "NONE")) {
                if (AbstractC3284h.m5894a(str, "STUDIO_ROUTINE")) {
                    String strM454d = m454d(str2);
                    if (strM454d != null && strM454d.length() != 0) {
                        C0112g c0112g = this.f470b;
                        GestureDetectionService gestureDetectionService = this.f469a;
                        c0112g.getClass();
                        if (C0112g.m251b(gestureDetectionService, strM454d)) {
                            z4 = true;
                            z5 = true;
                            break;
                        }
                    }
                    z5 = true;
                } else if (!AbstractC3284h.m5894a(str2, "swipe_left_action") || !AbstractC3284h.m5894a(str, "MEDIA_PREV") || sharedPreferences.contains("feature_config_notch_swipe_left_action") || sharedPreferences2.contains("flutter.feature_config_notch_swipe_left_action") || sharedPreferences2.contains("flutter.notch_swipe_left_action")) {
                    if (!AbstractC3284h.m5894a(str2, "swipe_right_action") || !AbstractC3284h.m5894a(str, "MEDIA_NEXT") || sharedPreferences.contains("feature_config_notch_swipe_right_action") || sharedPreferences2.contains("flutter.feature_config_notch_swipe_right_action") || sharedPreferences2.contains("flutter.notch_swipe_right_action")) {
                        z4 = true;
                        break;
                    }
                }
            }
        }
        return z5 && !z4;
    }

    /* JADX INFO: renamed from: b */
    public final int m452b(int i4) {
        return (int) TypedValue.applyDimension(1, i4, this.f469a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: c */
    public final void m453c() {
        DisplayManager displayManager = (DisplayManager) this.f475g.getValue();
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        int rotation = display != null ? display.getRotation() : 0;
        if (rotation == this.f486r && rotation == this.f478j && this.f473e != null) {
            return;
        }
        Log.d(this.f471c, "evaluateAndRefreshRotation: newRotation=" + rotation + " (current=" + this.f486r + ", lastApplied=" + this.f478j + ")");
        m457i();
    }

    /* JADX INFO: renamed from: d */
    public final String m454d(String str) {
        String strM48j;
        String strM46h;
        AbstractC3284h.m5898e(str, "configSuffix");
        GestureDetectionService gestureDetectionService = this.f469a;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences2 = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
        if (this.f487s > 1) {
            String str2 = str.equals("touch_action") ? "action" : str;
            strM48j = "feature_config_notch_profile_" + this.f487s + "_" + str2 + "_extra";
        } else {
            strM48j = AbstractC0025a.m48j("feature_config_notch_", str, "_extra");
        }
        String string = sharedPreferences.getString(strM48j, null);
        if (string != null) {
            return string;
        }
        String string2 = sharedPreferences2.getString("flutter." + strM48j, null);
        if (string2 != null) {
            return string2;
        }
        if (this.f487s <= 1) {
            String strM48j2 = AbstractC0025a.m48j("notch_", str, "_extra");
            String string3 = sharedPreferences.getString(strM48j2, null);
            if (string3 != null) {
                return string3;
            }
            return sharedPreferences2.getString("flutter." + strM48j2, null);
        }
        if (str.equals("touch_action")) {
            strM46h = AbstractC0025a.m46h(this.f487s, "notch_profile_", "_action_extra");
        } else {
            strM46h = "notch_profile_" + this.f487s + "_" + str + "_extra";
        }
        String string4 = sharedPreferences.getString(strM46h, null);
        if (string4 != null) {
            return string4;
        }
        return sharedPreferences2.getString("flutter." + strM46h, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m455f() {
        WindowManager windowManager;
        this.f474f.removeCallbacksAndMessages(null);
        try {
            View view = this.f473e;
            if (view != null && (windowManager = this.f472d) != null) {
                windowManager.removeView(view);
            }
        } catch (Exception unused) {
        }
        this.f473e = null;
        this.f478j = -1;
        this.f479k = -1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0137 A[EDGE_INSN: B:63:0x0137->B:64:0x0138 BREAK  A[LOOP:0: B:57:0x00c0->B:62:0x0134]] */
    /* JADX INFO: renamed from: h */
    public final void m456h() {
        String str;
        boolean z4;
        int i4;
        long j4;
        String strM5207v = AbstractC2686a.m5207v(this.f469a);
        if ((strM5207v != null && !AbstractC2686a.m5176F(strM5207v) && !strM5207v.equals(this.f469a.getPackageName())) || (str = this.f488t) == null) {
            str = strM5207v;
        }
        if (strM5207v != null && strM5207v.length() != 0 && !strM5207v.equals(this.f469a.getPackageName()) && !AbstractC2686a.m5176F(strM5207v)) {
            this.f488t = strM5207v;
        }
        GestureDetectionService gestureDetectionService = this.f469a;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
        SharedPreferences sharedPreferences2 = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false) || sharedPreferences2.getBoolean("droidlab_is_premium", false)) {
            z4 = true;
        } else {
            boolean z5 = sharedPreferences2.getBoolean("is_trial_expired", false);
            long j5 = sharedPreferences2.getLong("trial_start_time", 0L);
            try {
                j4 = gestureDetectionService.getPackageManager().getPackageInfo(gestureDetectionService.getPackageName(), 0).firstInstallTime;
            } catch (Exception unused) {
                j4 = 0;
            }
            if (j5 <= 0) {
                j5 = j4;
            }
            z4 = !(z5 || (j5 > 0 && System.currentTimeMillis() > j5 + 604800000));
        }
        if (!z4) {
            i4 = 1;
            break;
        }
        if (!(str == null || str.length() == 0)) {
            SharedPreferences sharedPreferences3 = this.f469a.getSharedPreferences("FlutterSharedPreferences", 0);
            SharedPreferences sharedPreferences4 = this.f469a.getSharedPreferences("droidlab_prefs", 0);
            i4 = 2;
            while (true) {
                if (i4 >= 6) {
                    i4 = 1;
                    break;
                }
                AbstractC3284h.m5895b(sharedPreferences3);
                Set setM5209x = AbstractC2686a.m5209x(sharedPreferences3, "flutter.notch_profile_" + i4 + "_packages");
                Set setM5209x2 = AbstractC2686a.m5209x(sharedPreferences3, "notch_profile_" + i4 + "_packages");
                AbstractC3284h.m5895b(sharedPreferences4);
                if (AbstractC2361x.m4628o(AbstractC2361x.m4628o(AbstractC2361x.m4628o(setM5209x, setM5209x2), AbstractC2686a.m5209x(sharedPreferences4, "notch_profile_" + i4 + "_packages")), AbstractC2686a.m5209x(sharedPreferences4, "feature_config_notch_profile_" + i4 + "_packages")).contains(str)) {
                    break;
                } else {
                    i4++;
                }
            }
        } else {
            i4 = 1;
            break;
        }
        this.f487s = i4;
        SharedPreferences sharedPreferences5 = this.f469a.getSharedPreferences("droidlab_prefs", 0);
        SharedPreferences sharedPreferences6 = this.f469a.getSharedPreferences("FlutterSharedPreferences", 0);
        int i5 = this.f487s;
        if (i5 > 1) {
            this.f480l = m449g(sharedPreferences5, sharedPreferences6, AbstractC0025a.m46h(i5, "feature_config_notch_profile_", "_action"), "TOGGLE_FLASHLIGHT");
            this.f481m = m449g(sharedPreferences5, sharedPreferences6, AbstractC0025a.m46h(i5, "feature_config_notch_profile_", "_swipe_left_action"), "MEDIA_PREV");
            this.f482n = m449g(sharedPreferences5, sharedPreferences6, AbstractC0025a.m46h(i5, "feature_config_notch_profile_", "_swipe_right_action"), "MEDIA_NEXT");
            this.f483o = m449g(sharedPreferences5, sharedPreferences6, AbstractC0025a.m46h(i5, "feature_config_notch_profile_", "_double_tap_action"), "NONE");
            this.f484p = m449g(sharedPreferences5, sharedPreferences6, AbstractC0025a.m46h(i5, "feature_config_notch_profile_", "_triple_tap_action"), "NONE");
            this.f485q = m449g(sharedPreferences5, sharedPreferences6, AbstractC0025a.m46h(i5, "feature_config_notch_profile_", "_long_press_action"), "NONE");
            return;
        }
        this.f480l = m449g(sharedPreferences5, sharedPreferences6, "feature_config_notch_touch_action", "TOGGLE_FLASHLIGHT");
        this.f481m = m449g(sharedPreferences5, sharedPreferences6, "feature_config_notch_swipe_left_action", "MEDIA_PREV");
        this.f482n = m449g(sharedPreferences5, sharedPreferences6, "feature_config_notch_swipe_right_action", "MEDIA_NEXT");
        this.f483o = m449g(sharedPreferences5, sharedPreferences6, "feature_config_notch_double_tap_action", "NONE");
        this.f484p = m449g(sharedPreferences5, sharedPreferences6, "feature_config_notch_triple_tap_action", "NONE");
        this.f485q = m449g(sharedPreferences5, sharedPreferences6, "feature_config_notch_long_press_action", "NONE");
    }

    /* JADX INFO: renamed from: i */
    public final void m457i() {
        GestureDetectionService gestureDetectionService = this.f469a;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        boolean z4 = sharedPreferences.getBoolean("service_active", false);
        boolean z5 = sharedPreferences.getBoolean("feature_notch_touch", false);
        boolean z6 = sharedPreferences.getBoolean("feature_config_notch_touch_visualize", false);
        String str = this.f471c;
        if (!z4 || (!z5 && !z6)) {
            Log.d(str, "showNotchTouch: notch_touch feature is disabled and not visualizing, or service is inactive. Hiding overlay.");
            m455f();
            return;
        }
        GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
        if (gestureDetectionService2 != null && gestureDetectionService2.m4105l(null)) {
            Log.d(str, "showNotchTouch: active app is blacklisted. Hiding notch touch overlay.");
            m455f();
            return;
        }
        if (sharedPreferences.getBoolean("feature_config_notch_touch_disable_during_calls", false) && AbstractC2686a.m5197l(gestureDetectionService, "android.permission.READ_PHONE_STATE") == 0) {
            Object systemService = gestureDetectionService.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if ((telephonyManager != null ? telephonyManager.getCallState() : 0) != 0) {
                Log.d(str, "showNotchTouch: Phone call is active and disableDuringCalls is true. Hiding overlay.");
                m455f();
                return;
            }
        }
        if (sharedPreferences.getBoolean("feature_config_notch_touch_disable_in_lockscreen", false) && !z6) {
            Object systemService2 = gestureDetectionService.getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
            if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                Log.d(str, "showNotchTouch: Device is locked and disableInLockscreen is true. Hiding overlay.");
                m455f();
                return;
            }
        }
        SharedPreferences sharedPreferences2 = gestureDetectionService.getSharedPreferences("FlutterSharedPreferences", 0);
        boolean z7 = gestureDetectionService.getResources().getConfiguration().orientation == 2;
        if ((sharedPreferences.getBoolean("feature_config_notch_touch_disable_in_landscape", false) || sharedPreferences2.getBoolean("flutter.feature_config_notch_touch_disable_in_landscape", false)) && z7 && !z6) {
            Log.d(str, "showNotchTouch: Device is in landscape and disableInLandscape is true. Hiding overlay.");
            m455f();
            return;
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null || Settings.canDrawOverlays(gestureDetectionService)) {
            this.f474f.post(new RunnableC0088N(sharedPreferences, this, tapAccessibilityService, sharedPreferences2, 2));
        } else {
            Log.w(str, "Overlay permission not granted and Accessibility Service not running. Skipping Notch Touch overlay.");
            m455f();
        }
    }
}
