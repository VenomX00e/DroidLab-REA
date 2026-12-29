package p042I2;

import android.app.ActivityManager;
import android.app.WallpaperColors;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import java.io.File;
import p013C2.C0126n;
import p013C2.C0134u;
import p013C2.RunnableC0104c;
import p013C2.RunnableC0131r;
import p024E3.AbstractC0437g;
import p152i3.C2243j;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I2.e */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC0851e extends WallpaperService.Engine implements SensorEventListener, SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: A */
    public volatile C0852f f3297A;

    /* JADX INFO: renamed from: B */
    public float f3298B;

    /* JADX INFO: renamed from: C */
    public float f3299C;

    /* JADX INFO: renamed from: D */
    public float f3300D;

    /* JADX INFO: renamed from: E */
    public float f3301E;

    /* JADX INFO: renamed from: F */
    public float f3302F;

    /* JADX INFO: renamed from: G */
    public long f3303G;

    /* JADX INFO: renamed from: H */
    public long f3304H;

    /* JADX INFO: renamed from: I */
    public boolean f3305I;

    /* JADX INFO: renamed from: J */
    public final float[] f3306J;

    /* JADX INFO: renamed from: K */
    public final float[] f3307K;

    /* JADX INFO: renamed from: L */
    public volatile boolean f3308L;

    /* JADX INFO: renamed from: M */
    public final RunnableC0849c f3309M;

    /* JADX INFO: renamed from: N */
    public final RunnableC0131r f3310N;

    /* JADX INFO: renamed from: O */
    public final C0134u f3311O;

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ KineticGlassWallpaperService f3312P;

    /* JADX INFO: renamed from: i */
    public final HandlerThread f3313i;

    /* JADX INFO: renamed from: j */
    public final Handler f3314j;

    /* JADX INFO: renamed from: k */
    public final C2243j f3315k;

    /* JADX INFO: renamed from: l */
    public final C2243j f3316l;

    /* JADX INFO: renamed from: m */
    public final C2243j f3317m;

    /* JADX INFO: renamed from: n */
    public final C2243j f3318n;

    /* JADX INFO: renamed from: o */
    public final C2243j f3319o;

    /* JADX INFO: renamed from: p */
    public final C2243j f3320p;

    /* JADX INFO: renamed from: q */
    public C0853g f3321q;

    /* JADX INFO: renamed from: r */
    public Bitmap f3322r;

    /* JADX INFO: renamed from: s */
    public Bitmap f3323s;

    /* JADX INFO: renamed from: t */
    public int f3324t;

    /* JADX INFO: renamed from: u */
    public int f3325u;

    /* JADX INFO: renamed from: v */
    public boolean f3326v;

    /* JADX INFO: renamed from: w */
    public boolean f3327w;

    /* JADX INFO: renamed from: x */
    public boolean f3328x;

    /* JADX INFO: renamed from: y */
    public boolean f3329y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f3330z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesOnSharedPreferenceChangeListenerC0851e(final KineticGlassWallpaperService kineticGlassWallpaperService) {
        super(kineticGlassWallpaperService);
        this.f3312P = kineticGlassWallpaperService;
        HandlerThread handlerThread = new HandlerThread("KineticGlassGL", -4);
        handlerThread.start();
        this.f3313i = handlerThread;
        this.f3314j = new Handler(handlerThread.getLooper());
        final int i4 = 1;
        this.f3315k = AbstractC2686a.m5179I(new InterfaceC3202a() { // from class: I2.b
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i4) {
                    case 0:
                        return kineticGlassWallpaperService.getSharedPreferences("droidlab_prefs", 0);
                    case 1:
                        Object systemService = kineticGlassWallpaperService.getSystemService("sensor");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                        return (SensorManager) systemService;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        Object systemService2 = kineticGlassWallpaperService.getSystemService("power");
                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                        return (PowerManager) systemService2;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        Object systemService3 = kineticGlassWallpaperService.getSystemService("activity");
                        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
                        return (ActivityManager) systemService3;
                    default:
                        return kineticGlassWallpaperService.getSharedPreferences("FlutterSharedPreferences", 0);
                }
            }
        });
        this.f3316l = AbstractC2686a.m5179I(new C0126n(11, this));
        final int i5 = 2;
        this.f3317m = AbstractC2686a.m5179I(new InterfaceC3202a() { // from class: I2.b
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i5) {
                    case 0:
                        return kineticGlassWallpaperService.getSharedPreferences("droidlab_prefs", 0);
                    case 1:
                        Object systemService = kineticGlassWallpaperService.getSystemService("sensor");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                        return (SensorManager) systemService;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        Object systemService2 = kineticGlassWallpaperService.getSystemService("power");
                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                        return (PowerManager) systemService2;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        Object systemService3 = kineticGlassWallpaperService.getSystemService("activity");
                        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
                        return (ActivityManager) systemService3;
                    default:
                        return kineticGlassWallpaperService.getSharedPreferences("FlutterSharedPreferences", 0);
                }
            }
        });
        final int i6 = 3;
        this.f3318n = AbstractC2686a.m5179I(new InterfaceC3202a() { // from class: I2.b
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i6) {
                    case 0:
                        return kineticGlassWallpaperService.getSharedPreferences("droidlab_prefs", 0);
                    case 1:
                        Object systemService = kineticGlassWallpaperService.getSystemService("sensor");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                        return (SensorManager) systemService;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        Object systemService2 = kineticGlassWallpaperService.getSystemService("power");
                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                        return (PowerManager) systemService2;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        Object systemService3 = kineticGlassWallpaperService.getSystemService("activity");
                        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
                        return (ActivityManager) systemService3;
                    default:
                        return kineticGlassWallpaperService.getSharedPreferences("FlutterSharedPreferences", 0);
                }
            }
        });
        final int i7 = 4;
        this.f3319o = AbstractC2686a.m5179I(new InterfaceC3202a() { // from class: I2.b
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i7) {
                    case 0:
                        return kineticGlassWallpaperService.getSharedPreferences("droidlab_prefs", 0);
                    case 1:
                        Object systemService = kineticGlassWallpaperService.getSystemService("sensor");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                        return (SensorManager) systemService;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        Object systemService2 = kineticGlassWallpaperService.getSystemService("power");
                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                        return (PowerManager) systemService2;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        Object systemService3 = kineticGlassWallpaperService.getSystemService("activity");
                        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
                        return (ActivityManager) systemService3;
                    default:
                        return kineticGlassWallpaperService.getSharedPreferences("FlutterSharedPreferences", 0);
                }
            }
        });
        final int i8 = 0;
        this.f3320p = AbstractC2686a.m5179I(new InterfaceC3202a() { // from class: I2.b
            @Override // p211v3.InterfaceC3202a
            /* JADX INFO: renamed from: a */
            public final Object mo135a() {
                switch (i8) {
                    case 0:
                        return kineticGlassWallpaperService.getSharedPreferences("droidlab_prefs", 0);
                    case 1:
                        Object systemService = kineticGlassWallpaperService.getSystemService("sensor");
                        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                        return (SensorManager) systemService;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        Object systemService2 = kineticGlassWallpaperService.getSystemService("power");
                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                        return (PowerManager) systemService2;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        Object systemService3 = kineticGlassWallpaperService.getSystemService("activity");
                        AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
                        return (ActivityManager) systemService3;
                    default:
                        return kineticGlassWallpaperService.getSharedPreferences("FlutterSharedPreferences", 0);
                }
            }
        });
        this.f3328x = true;
        this.f3329y = true;
        this.f3330z = true;
        this.f3302F = 0.5f;
        this.f3306J = new float[9];
        this.f3307K = new float[3];
        this.f3309M = new RunnableC0849c(this, i8);
        this.f3310N = new RunnableC0131r(kineticGlassWallpaperService, 5, this);
        this.f3311O = new C0134u(5, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x022a  */
    /* JADX WARN: Code duplicated, block: B:107:0x022d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0256  */
    /* JADX WARN: Code duplicated, block: B:20:0x0085  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public final C0852f m1628a() {
        boolean z4;
        int i4;
        float f;
        int iMin;
        boolean z5;
        long j4;
        C0852f c0852f = this.f3297A;
        if (c0852f != null) {
            if (this.f3330z) {
                c0852f = null;
            }
            if (c0852f != null) {
                return c0852f;
            }
        }
        boolean zM1631d = m1631d("kinetic_glass_dock_enabled");
        float fM1632e = m1632e("kinetic_glass_dock_width", 93.0f) / 100.0f;
        float fM1632e2 = m1632e("kinetic_glass_dock_height", 11.0f) / 100.0f;
        float fM1632e3 = m1632e("kinetic_glass_dock_bottom", 24.0f);
        KineticGlassWallpaperService kineticGlassWallpaperService = this.f3312P;
        float f4 = fM1632e3 * kineticGlassWallpaperService.getResources().getDisplayMetrics().density;
        int i5 = this.f3325u;
        if (i5 < 1) {
            i5 = 1;
        }
        float fM6058o = AbstractC3457a.m6058o(f4 / i5, 0.0f, 0.4f);
        float fM1632e4 = m1632e("kinetic_glass_dock_radius", 100.0f) / 100.0f;
        if (m1633f("kinetic_glass_dock_surface", "glass").equals("image")) {
            File file = new File(kineticGlassWallpaperService.getFilesDir(), "kinetic_glass_dock.jpg");
            if (!file.isFile() || file.length() <= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
        } else {
            z4 = false;
        }
        float fM1632e5 = m1632e("kinetic_glass_dock_image_position_x", 0.0f);
        float fM1632e6 = m1632e("kinetic_glass_dock_image_position_y", 0.0f);
        float fM1632e7 = m1632e("kinetic_glass_dock_image_zoom", 1.0f);
        float fM1632e8 = m1632e("kinetic_glass_dock_image_scrim", 18.0f) / 100.0f;
        int i6 = 3;
        switch (m1633f("kinetic_glass_dock_image_effect", "clean")) {
            case "eclipse":
                i4 = 11;
                break;
            case "atmosphere":
                i4 = 1;
                break;
            case "pixelate":
                i4 = 5;
                break;
            case "halftone":
                i4 = 4;
                break;
            case "blur":
                i4 = 7;
                break;
            case "noir":
                i4 = 8;
                break;
            case "glass":
                i4 = 2;
                break;
            case "vivid":
                i4 = 9;
                break;
            case "dot_matrix":
                i4 = 3;
                break;
            case "mono_dither":
                i4 = 6;
                break;
            case "duotone":
                i4 = 10;
                break;
            default:
                i4 = 0;
                break;
        }
        float fM1632e9 = m1632e("kinetic_glass_dock_image_effect_intensity", 100.0f) / 100.0f;
        float fM1632e10 = m1632e("kinetic_glass_blur", 0.0f) / 100.0f;
        float fM1632e11 = m1632e("kinetic_glass_refraction", 25.0f) / 100.0f;
        float fM1632e12 = m1632e("kinetic_glass_grain", 0.0f) / 100.0f;
        float fM1632e13 = (m1632e("kinetic_glass_saturation", 40.0f) / 100.0f) + 0.6f;
        float fM1632e14 = m1632e("kinetic_glass_rim", 100.0f) / 100.0f;
        float fM1632e15 = m1632e("kinetic_glass_highlight", 50.0f) / 100.0f;
        String strM1633f = m1633f("kinetic_glass_home_effect", "none");
        switch (strM1633f.hashCode()) {
            case -713192629:
                if (!strM1633f.equals("liquid_clock")) {
                    i6 = 0;
                }
                break;
            case 3027047:
                if (!strM1633f.equals("blur")) {
                    i6 = 0;
                } else {
                    i6 = 4;
                }
                break;
            case 98436988:
                if (!strM1633f.equals("glass")) {
                    i6 = 0;
                } else {
                    i6 = 4;
                }
                break;
            case 156351833:
                if (!strM1633f.equals("brushed")) {
                    i6 = 0;
                } else {
                    i6 = 2;
                }
                break;
            case 1362591849:
                if (!strM1633f.equals("liquid_grid")) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                break;
            case 1465197045:
                if (!strM1633f.equals("optic_slats")) {
                    i6 = 0;
                }
                break;
            default:
                i6 = 0;
                break;
        }
        float fM1632e16 = m1632e("kinetic_glass_home_intensity", 100.0f) / 100.0f;
        if (!m1631d("kinetic_glass_respect_battery_saver") || !((PowerManager) this.f3317m.getValue()).isPowerSaveMode()) {
            f = fM1632e16;
            if (!m1633f("kinetic_glass_quality", "balanced").equals("saver")) {
                iMin = m1633f("kinetic_glass_quality", "balanced").equals("high") ? 2 : 1;
            }
            if (iMin == 0) {
                z5 = zM1631d;
                j4 = ((long) this.f3325u) * ((long) this.f3324t);
                if (!((ActivityManager) this.f3318n.getValue()).isLowRamDevice() && j4 < 3700000) {
                    if (j4 >= 2700000) {
                        iMin = Math.min(iMin, 1);
                    }
                }
                C0852f c0852f2 = new C0852f(z5, fM1632e, fM1632e2, fM6058o, fM1632e4, z4, fM1632e5, fM1632e6, fM1632e7, fM1632e8, i4, fM1632e9, fM1632e10, fM1632e11, fM1632e12, fM1632e13, fM1632e14, fM1632e15, i6, f, iMin, m1632e("kinetic_glass_motion", 0.0f) / 100.0f, m1631d("kinetic_glass_ambient_motion"));
                this.f3297A = c0852f2;
                this.f3330z = false;
                return c0852f2;
            }
            z5 = zM1631d;
            iMin = 0;
            C0852f c0852f3 = new C0852f(z5, fM1632e, fM1632e2, fM6058o, fM1632e4, z4, fM1632e5, fM1632e6, fM1632e7, fM1632e8, i4, fM1632e9, fM1632e10, fM1632e11, fM1632e12, fM1632e13, fM1632e14, fM1632e15, i6, f, iMin, m1632e("kinetic_glass_motion", 0.0f) / 100.0f, m1631d("kinetic_glass_ambient_motion"));
            this.f3297A = c0852f3;
            this.f3330z = false;
            return c0852f3;
        }
        f = fM1632e16;
        iMin = 0;
        if (iMin == 0) {
            z5 = zM1631d;
            j4 = ((long) this.f3325u) * ((long) this.f3324t);
            if (!((ActivityManager) this.f3318n.getValue()).isLowRamDevice()) {
                if (j4 >= 2700000) {
                    iMin = Math.min(iMin, 1);
                }
            }
            C0852f c0852f4 = new C0852f(z5, fM1632e, fM1632e2, fM6058o, fM1632e4, z4, fM1632e5, fM1632e6, fM1632e7, fM1632e8, i4, fM1632e9, fM1632e10, fM1632e11, fM1632e12, fM1632e13, fM1632e14, fM1632e15, i6, f, iMin, m1632e("kinetic_glass_motion", 0.0f) / 100.0f, m1631d("kinetic_glass_ambient_motion"));
            this.f3297A = c0852f4;
            this.f3330z = false;
            return c0852f4;
        }
        z5 = zM1631d;
        iMin = 0;
        C0852f c0852f5 = new C0852f(z5, fM1632e, fM1632e2, fM6058o, fM1632e4, z4, fM1632e5, fM1632e6, fM1632e7, fM1632e8, i4, fM1632e9, fM1632e10, fM1632e11, fM1632e12, fM1632e13, fM1632e14, fM1632e15, i6, f, iMin, m1632e("kinetic_glass_motion", 0.0f) / 100.0f, m1631d("kinetic_glass_ambient_motion"));
        this.f3297A = c0852f5;
        this.f3330z = false;
        return c0852f5;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1629b() {
        if (C0847a.m1625a(this.f3312P) || C0847a.m1626b(this.f3312P)) {
            return true;
        }
        if (this.f3305I) {
            return false;
        }
        this.f3305I = true;
        this.f3326v = false;
        this.f3314j.removeCallbacks(this.f3309M);
        this.f3308L = false;
        m1637j();
        new Handler(Looper.getMainLooper()).post(new RunnableC0104c(16, this.f3312P));
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final SharedPreferences m1630c() {
        return (SharedPreferences) this.f3320p.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1631d(String str) {
        return m1630c().contains("feature_config_".concat(str)) ? m1630c().getBoolean("feature_config_".concat(str), true) : ((SharedPreferences) this.f3319o.getValue()).getBoolean("flutter.feature_config_".concat(str), true);
    }

    /* JADX INFO: renamed from: e */
    public final float m1632e(String str, float f) {
        Object obj = m1630c().getAll().get("feature_config_".concat(str));
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        Object obj2 = ((SharedPreferences) this.f3319o.getValue()).getAll().get("flutter.feature_config_".concat(str));
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        return number != null ? number.floatValue() : f;
    }

    /* JADX INFO: renamed from: f */
    public final String m1633f(String str, String str2) {
        String string = m1630c().getString("feature_config_".concat(str), null);
        if (string != null) {
            return string;
        }
        String string2 = ((SharedPreferences) this.f3319o.getValue()).getString("flutter.feature_config_".concat(str), null);
        return string2 == null ? str2 : string2;
    }

    /* JADX INFO: renamed from: g */
    public final void m1634g() {
        if (this.f3327w) {
            return;
        }
        C2243j c2243j = this.f3316l;
        if (((Sensor) c2243j.getValue()) == null || m1628a().f3352v <= 0.0f) {
            return;
        }
        this.f3327w = ((SensorManager) this.f3315k.getValue()).registerListener(this, (Sensor) c2243j.getValue(), 100000);
    }

    /* JADX INFO: renamed from: h */
    public final void m1635h() {
        C0853g c0853g = this.f3321q;
        if (c0853g != null) {
            EGLContext eGLContext = c0853g.f3357d;
            EGLSurface eGLSurface = c0853g.f3358e;
            if (!AbstractC3284h.m5894a(c0853g.f3356c, EGL14.EGL_NO_DISPLAY)) {
                c0853g.m1639b();
                int i4 = c0853g.f3360g;
                if (i4 != 0) {
                    GLES20.glDeleteTextures(1, new int[]{i4}, 0);
                }
                int i5 = c0853g.f3361h;
                if (i5 != 0) {
                    GLES20.glDeleteTextures(1, new int[]{i5}, 0);
                }
                int i6 = c0853g.f3359f;
                if (i6 != 0) {
                    GLES20.glDeleteProgram(i6);
                }
                EGLDisplay eGLDisplay = c0853g.f3356c;
                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                if (!AbstractC3284h.m5894a(eGLSurface, EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(c0853g.f3356c, eGLSurface);
                }
                if (!AbstractC3284h.m5894a(eGLContext, EGL14.EGL_NO_CONTEXT)) {
                    EGL14.eglDestroyContext(c0853g.f3356c, eGLContext);
                }
                EGL14.eglTerminate(c0853g.f3356c);
                EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
                AbstractC3284h.m5897d(eGLDisplay2, "EGL_NO_DISPLAY");
                c0853g.f3356c = eGLDisplay2;
            }
        }
        this.f3321q = null;
        Bitmap bitmap = this.f3322r;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f3322r = null;
        Bitmap bitmap2 = this.f3323s;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f3323s = null;
        this.f3328x = true;
        this.f3329y = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m1636i(boolean z4) {
        long j4;
        if (!this.f3326v || this.f3324t <= 0 || this.f3325u <= 0) {
            return;
        }
        if (z4 || !this.f3308L) {
            if (z4 && this.f3308L) {
                this.f3314j.removeCallbacks(this.f3309M);
            }
            this.f3308L = true;
            Handler handler = this.f3314j;
            RunnableC0849c runnableC0849c = this.f3309M;
            if (z4) {
                j4 = 0;
            } else {
                int i4 = m1628a().f3351u;
                if (i4 != 0) {
                    j4 = i4 != 2 ? 42L : 16L;
                } else {
                    j4 = 66;
                }
            }
            handler.postDelayed(runnableC0849c, j4);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1637j() {
        if (this.f3327w) {
            ((SensorManager) this.f3315k.getValue()).unregisterListener(this);
            this.f3327w = false;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final WallpaperColors onComputeColors() {
        Bitmap bitmap = this.f3322r;
        if (bitmap != null && Build.VERSION.SDK_INT >= 27) {
            return WallpaperColors.fromBitmap(bitmap);
        }
        return super.onComputeColors();
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onCreate(SurfaceHolder surfaceHolder) {
        AbstractC3284h.m5898e(surfaceHolder, "surfaceHolder");
        super.onCreate(surfaceHolder);
        setTouchEventsEnabled(false);
        if (!m1630c().getBoolean("kinetic_glass_performance_defaults_v2", false)) {
            m1630c().edit().putFloat("feature_config_kinetic_glass_motion", 0.0f).putBoolean("feature_config_kinetic_glass_ambient_motion", true).putBoolean("kinetic_glass_performance_defaults_v2", true).apply();
        }
        ((SharedPreferences) this.f3319o.getValue()).registerOnSharedPreferenceChangeListener(this);
        m1630c().registerOnSharedPreferenceChangeListener(this);
        IntentFilter intentFilter = new IntentFilter("com.lightsourcelabs.droidlab.KINETIC_GLASS_REACTION");
        int i4 = Build.VERSION.SDK_INT;
        C0134u c0134u = this.f3311O;
        KineticGlassWallpaperService kineticGlassWallpaperService = this.f3312P;
        if (i4 >= 33) {
            kineticGlassWallpaperService.registerReceiver(c0134u, intentFilter, 4);
        } else {
            kineticGlassWallpaperService.registerReceiver(c0134u, intentFilter);
        }
        this.f3314j.post(this.f3310N);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onDestroy() {
        this.f3326v = false;
        this.f3314j.removeCallbacks(this.f3309M);
        this.f3314j.removeCallbacks(this.f3310N);
        this.f3308L = false;
        m1637j();
        ((SharedPreferences) this.f3319o.getValue()).unregisterOnSharedPreferenceChangeListener(this);
        m1630c().unregisterOnSharedPreferenceChangeListener(this);
        try {
            this.f3312P.unregisterReceiver(this.f3311O);
        } catch (Exception unused) {
        }
        this.f3314j.post(new RunnableC0849c(this, 1));
        super.onDestroy();
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onOffsetsChanged(float f, float f4, float f5, float f6, int i4, int i5) {
        this.f3302F = f;
        m1636i(false);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        if (!this.f3326v || sensorEvent == null || (sensor = sensorEvent.sensor) == null || sensor.getType() != 11) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f3306J;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        float[] fArr3 = this.f3307K;
        SensorManager.getOrientation(fArr2, fArr3);
        float f = m1628a().f3352v;
        float fM6058o = AbstractC3457a.m6058o(fArr3[2] / 0.65f, -1.0f, 1.0f) * f;
        float fM6058o2 = AbstractC3457a.m6058o(fArr3[1] / 0.65f, -1.0f, 1.0f) * f;
        if (Math.abs(fM6058o2 - this.f3299C) + Math.abs(fM6058o - this.f3298B) < 0.006f) {
            return;
        }
        this.f3298B = fM6058o;
        this.f3299C = fM6058o2;
        m1636i(false);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ((str != null && AbstractC0437g.m1009h0(str, "droidlab_is_premium", false)) || ((str != null && AbstractC0437g.m1009h0(str, "trial_start_time", false)) || AbstractC3284h.m5894a(str, "is_trial_expired"))) {
            this.f3314j.removeCallbacks(this.f3310N);
            this.f3314j.post(this.f3310N);
            return;
        }
        if (str == null || !AbstractC0437g.m1009h0(str, "kinetic_glass", false)) {
            return;
        }
        this.f3330z = true;
        if (AbstractC0437g.m1009h0(str, "image_revision", false)) {
            this.f3328x = true;
        }
        if (AbstractC0437g.m1009h0(str, "dock_image", false) || AbstractC0437g.m1009h0(str, "dock_surface", false)) {
            this.f3329y = true;
        }
        if (AbstractC0437g.m1009h0(str, "motion", false)) {
            this.f3314j.post(new RunnableC0849c(this, 3));
        }
        m1636i(true);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceChanged(final SurfaceHolder surfaceHolder, int i4, final int i5, final int i6) {
        AbstractC3284h.m5898e(surfaceHolder, "holder");
        this.f3324t = i5;
        this.f3325u = i6;
        this.f3328x = true;
        this.f3330z = true;
        this.f3314j.post(new Runnable() { // from class: I2.d
            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferencesOnSharedPreferenceChangeListenerC0851e sharedPreferencesOnSharedPreferenceChangeListenerC0851e = this.f3293i;
                sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1635h();
                SurfaceHolder surfaceHolder2 = surfaceHolder;
                if (surfaceHolder2.getSurface().isValid()) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC0851e.f3321q = new C0853g(surfaceHolder2, i5, i6);
                }
                sharedPreferencesOnSharedPreferenceChangeListenerC0851e.m1636i(true);
            }
        });
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        AbstractC3284h.m5898e(surfaceHolder, "holder");
        this.f3326v = false;
        this.f3314j.removeCallbacks(this.f3309M);
        this.f3308L = false;
        this.f3314j.post(new RunnableC0849c(this, 2));
        super.onSurfaceDestroyed(surfaceHolder);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onVisibilityChanged(boolean z4) {
        this.f3326v = z4;
        if (!z4) {
            this.f3314j.removeCallbacks(this.f3309M);
            this.f3308L = false;
            m1637j();
        } else if (m1629b()) {
            m1634g();
            m1636i(true);
        }
    }
}
