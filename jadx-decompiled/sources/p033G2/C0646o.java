package p033G2;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.Map;
import p005B.AbstractC0025a;
import p013C2.C0134u;
import p013C2.RunnableC0095V;
import p018D2.RunnableC0215O1;
import p146h2.C2148g;
import p152i3.C2239f;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: G2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0646o {

    /* JADX INFO: renamed from: m */
    public static final C2148g f2688m = new C2148g(16);

    /* JADX INFO: renamed from: n */
    public static volatile C0646o f2689n;

    /* JADX INFO: renamed from: a */
    public final Context f2690a;

    /* JADX INFO: renamed from: b */
    public final Handler f2691b;

    /* JADX INFO: renamed from: c */
    public final C0634c f2692c;

    /* JADX INFO: renamed from: d */
    public PowerManager.WakeLock f2693d;

    /* JADX INFO: renamed from: e */
    public C0647p f2694e;

    /* JADX INFO: renamed from: f */
    public boolean f2695f;

    /* JADX INFO: renamed from: g */
    public String f2696g;

    /* JADX INFO: renamed from: h */
    public C0134u f2697h;

    /* JADX INFO: renamed from: i */
    public Runnable f2698i;

    /* JADX INFO: renamed from: j */
    public RunnableC0642k f2699j;

    /* JADX INFO: renamed from: k */
    public WindowManager f2700k;

    /* JADX INFO: renamed from: l */
    public boolean f2701l;

    public C0646o(Context context) {
        this.f2690a = context;
        Object systemService = context.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f2691b = new Handler(Looper.getMainLooper());
        C2148g c2148g = C0634c.f2636d;
        C0634c c0634c = C0634c.f2637e;
        if (c0634c == null) {
            synchronized (c2148g) {
                c0634c = C0634c.f2637e;
                if (c0634c == null) {
                    Context applicationContext = context.getApplicationContext();
                    AbstractC3284h.m5897d(applicationContext, "getApplicationContext(...)");
                    c0634c = new C0634c(applicationContext);
                    C0634c.f2637e = c0634c;
                }
            }
        }
        this.f2692c = c0634c;
    }

    /* JADX INFO: renamed from: c */
    public static void m1243c() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null || Build.VERSION.SDK_INT < 28) {
            return;
        }
        tapAccessibilityService.performGlobalAction(8);
    }

    /* JADX INFO: renamed from: h */
    public static void m1244h(C0646o c0646o) {
        c0646o.f2691b.post(new RunnableC0215O1(c0646o, false, 3));
    }

    /* JADX INFO: renamed from: a */
    public final void m1245a() {
        RunnableC0642k runnableC0642k = new RunnableC0642k(this, 2);
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0642k.run();
        } else {
            this.f2691b.post(runnableC0642k);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1246b(String str, C0637f c0637f, boolean z4) {
        PowerManager.WakeLock wakeLockNewWakeLock;
        long j4 = c0637f.f2650a;
        try {
            if (this.f2694e != null) {
                m1245a();
            }
            this.f2695f = true;
            this.f2701l = z4;
            this.f2692c.m1236h(c0637f.f2652c, c0637f.f2654e, c0637f.f2653d);
            Context context = this.f2690a;
            if (z4) {
                m1250g();
                Object systemService = context.getSystemService("power");
                PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                if (powerManager != null) {
                    try {
                        wakeLockNewWakeLock = powerManager.newWakeLock(1, "DroidLab::ScreenOffFxWakeLock");
                    } catch (Exception e2) {
                        Log.w("ScreenOffFxManager", "Could not acquire animation wakelock: " + e2.getMessage());
                    }
                } else {
                    wakeLockNewWakeLock = null;
                }
                this.f2693d = wakeLockNewWakeLock;
                if (wakeLockNewWakeLock != null) {
                    long j5 = j4 + 2000;
                    if (j5 > 4000) {
                        j5 = 4000;
                    }
                    wakeLockNewWakeLock.acquire(j5);
                }
            }
            C2239f c2239fM1247d = m1247d();
            WindowManager windowManager = (WindowManager) c2239fM1247d.f7683i;
            int iIntValue = ((Number) c2239fM1247d.f7684j).intValue();
            this.f2700k = windowManager;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.type = iIntValue;
            layoutParams.flags = -2130704616;
            layoutParams.format = -3;
            layoutParams.gravity = 119;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 3;
            }
            C3291o c3291o = new C3291o();
            C0643l c0643l = new C0643l(c3291o, z4, this);
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            if (tapAccessibilityService != null) {
                context = tapAccessibilityService;
            }
            C0647p c0647p = new C0647p(context, str, c0637f, z4 ? c0643l : null, new C0644m(c0643l, this, c3291o, z4));
            this.f2694e = c0647p;
            windowManager.addView(c0647p, layoutParams);
            RunnableC0095V runnableC0095V = new RunnableC0095V(this, 21, c0647p);
            this.f2698i = runnableC0095V;
            this.f2691b.postDelayed(runnableC0095V, j4 + 2000);
        } catch (Exception e4) {
            Log.e("ScreenOffFxManager", "Failed to start Screen Off FX animation: " + e4.getMessage(), e4);
            m1245a();
            if (z4) {
                m1243c();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final C2239f m1247d() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            Object systemService = tapAccessibilityService.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return new C2239f((WindowManager) systemService, 2032);
        }
        Object systemService2 = this.f2690a.getSystemService("window");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        return new C2239f((WindowManager) systemService2, 2038);
    }

    /* JADX INFO: renamed from: e */
    public final void m1248e() {
        RunnableC0642k runnableC0642k = new RunnableC0642k(this, 4);
        if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0642k.run();
        } else {
            this.f2691b.post(runnableC0642k);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1249f(final String str, final long j4, final String str2, final String str3, final String str4, final Map map) {
        this.f2691b.post(new Runnable() { // from class: G2.n
            @Override // java.lang.Runnable
            public final void run() {
                float fFloatValue;
                C0646o c0646o = this.f2681i;
                if (!Settings.canDrawOverlays(c0646o.f2690a)) {
                    Log.w("ScreenOffFxManager", "Cannot trigger preview: overlay permission missing");
                    return;
                }
                SharedPreferences sharedPreferences = c0646o.f2690a.getSharedPreferences("droidlab_prefs", 0);
                Map map2 = map;
                Object obj = map2.get("sound_volume");
                Number number = obj instanceof Number ? (Number) obj : null;
                if (number != null) {
                    fFloatValue = number.floatValue();
                } else {
                    Object obj2 = map2.get("soundVolume");
                    Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
                    fFloatValue = number2 != null ? number2.floatValue() : sharedPreferences.getFloat("feature_config_screen_off_fx_sound_volume", 60.0f);
                }
                float fM6058o = AbstractC3457a.m6058o(fFloatValue / 100.0f, 0.0f, 1.0f);
                Object obj3 = map2.get("glow_intensity");
                Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
                float fFloatValue2 = number3 != null ? number3.floatValue() : 1.0f;
                Object obj4 = map2.get("beam_thickness");
                Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
                float fFloatValue3 = number4 != null ? number4.floatValue() : 1.0f;
                Object obj5 = map2.get("pixel_size");
                Number number5 = obj5 instanceof Number ? (Number) obj5 : null;
                float fFloatValue4 = number5 != null ? number5.floatValue() : 16.0f;
                Object obj6 = map2.get("gravity_strength");
                Number number6 = obj6 instanceof Number ? (Number) obj6 : null;
                float fFloatValue5 = number6 != null ? number6.floatValue() : 1.0f;
                Object obj7 = map2.get("density");
                Number number7 = obj7 instanceof Number ? (Number) obj7 : null;
                c0646o.m1246b(str, new C0637f(j4, str4, str2, fM6058o, str3, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, number7 != null ? number7.floatValue() : 1.0f, map2), false);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m1250g() {
        if (this.f2697h != null) {
            return;
        }
        C0134u c0134u = new C0134u(4, this);
        this.f2697h = c0134u;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        try {
            int i4 = Build.VERSION.SDK_INT;
            Context context = this.f2690a;
            if (i4 >= 33) {
                context.registerReceiver(c0134u, intentFilter, 2);
            } else {
                context.registerReceiver(c0134u, intentFilter);
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to register screenStateReceiver: ", e2.getMessage(), "ScreenOffFxManager");
        }
    }
}
