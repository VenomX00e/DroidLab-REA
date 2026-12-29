package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.util.Log;
import p005B.AbstractC0025a;
import p013C2.AbstractC0100a;
import p013C2.C0112g;
import p146h2.C2148g;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.p3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0339p3 {

    /* JADX INFO: renamed from: d0 */
    public static final C2148g f1592d0 = new C2148g(12);

    /* JADX INFO: renamed from: e0 */
    public static volatile C0339p3 f1593e0;

    /* JADX INFO: renamed from: A */
    public boolean f1594A;

    /* JADX INFO: renamed from: B */
    public String f1595B;

    /* JADX INFO: renamed from: C */
    public String f1596C;

    /* JADX INFO: renamed from: D */
    public boolean f1597D;

    /* JADX INFO: renamed from: E */
    public String f1598E;

    /* JADX INFO: renamed from: F */
    public String f1599F;

    /* JADX INFO: renamed from: G */
    public boolean f1600G;

    /* JADX INFO: renamed from: H */
    public long f1601H;

    /* JADX INFO: renamed from: I */
    public long f1602I;

    /* JADX INFO: renamed from: J */
    public boolean f1603J;

    /* JADX INFO: renamed from: K */
    public boolean f1604K;

    /* JADX INFO: renamed from: L */
    public boolean f1605L;

    /* JADX INFO: renamed from: M */
    public long f1606M;

    /* JADX INFO: renamed from: N */
    public long f1607N;

    /* JADX INFO: renamed from: O */
    public int f1608O;

    /* JADX INFO: renamed from: P */
    public int f1609P;

    /* JADX INFO: renamed from: Q */
    public boolean f1610Q;

    /* JADX INFO: renamed from: R */
    public boolean f1611R;

    /* JADX INFO: renamed from: S */
    public boolean f1612S;

    /* JADX INFO: renamed from: T */
    public boolean f1613T;

    /* JADX INFO: renamed from: U */
    public boolean f1614U;

    /* JADX INFO: renamed from: V */
    public boolean f1615V;

    /* JADX INFO: renamed from: W */
    public boolean f1616W;

    /* JADX INFO: renamed from: X */
    public Runnable f1617X;

    /* JADX INFO: renamed from: Y */
    public Runnable f1618Y;

    /* JADX INFO: renamed from: Z */
    public Runnable f1619Z;

    /* JADX INFO: renamed from: a */
    public final Context f1620a;

    /* JADX INFO: renamed from: a0 */
    public Runnable f1621a0;

    /* JADX INFO: renamed from: b */
    public final Handler f1622b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b0 */
    public RunnableC0334o3 f1623b0;

    /* JADX INFO: renamed from: c */
    public final C0112g f1624c;

    /* JADX INFO: renamed from: c0 */
    public final long f1625c0;

    /* JADX INFO: renamed from: d */
    public final AudioManager f1626d;

    /* JADX INFO: renamed from: e */
    public final PowerManager f1627e;

    /* JADX INFO: renamed from: f */
    public boolean f1628f;

    /* JADX INFO: renamed from: g */
    public String f1629g;

    /* JADX INFO: renamed from: h */
    public String f1630h;

    /* JADX INFO: renamed from: i */
    public boolean f1631i;

    /* JADX INFO: renamed from: j */
    public String f1632j;

    /* JADX INFO: renamed from: k */
    public String f1633k;

    /* JADX INFO: renamed from: l */
    public boolean f1634l;

    /* JADX INFO: renamed from: m */
    public String f1635m;

    /* JADX INFO: renamed from: n */
    public String f1636n;

    /* JADX INFO: renamed from: o */
    public boolean f1637o;

    /* JADX INFO: renamed from: p */
    public String f1638p;

    /* JADX INFO: renamed from: q */
    public String f1639q;

    /* JADX INFO: renamed from: r */
    public boolean f1640r;

    /* JADX INFO: renamed from: s */
    public String f1641s;

    /* JADX INFO: renamed from: t */
    public String f1642t;

    /* JADX INFO: renamed from: u */
    public boolean f1643u;

    /* JADX INFO: renamed from: v */
    public String f1644v;

    /* JADX INFO: renamed from: w */
    public String f1645w;

    /* JADX INFO: renamed from: x */
    public boolean f1646x;

    /* JADX INFO: renamed from: y */
    public String f1647y;

    /* JADX INFO: renamed from: z */
    public String f1648z;

    public C0339p3(Context context) {
        this.f1620a = context;
        this.f1624c = new C0112g(context);
        Object systemService = context.getSystemService("audio");
        this.f1626d = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        Object systemService2 = context.getSystemService("power");
        this.f1627e = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
        this.f1629g = "DEFAULT_VOLUME";
        this.f1632j = "NONE";
        this.f1635m = "NONE";
        this.f1638p = "NONE";
        this.f1641s = "DEFAULT_VOLUME";
        this.f1644v = "NONE";
        this.f1647y = "NONE";
        this.f1595B = "NONE";
        this.f1598E = "NONE";
        this.f1601H = 500L;
        this.f1602I = 300L;
        this.f1603J = true;
        this.f1625c0 = 80L;
        m783e();
    }

    /* JADX INFO: renamed from: c */
    public static String m779c(SharedPreferences sharedPreferences, String str) {
        String strM49k = AbstractC0025a.m49k("vol_keys_", str, "_extra", sharedPreferences, null);
        if (strM49k != null) {
            if (strM49k.length() == 0) {
                strM49k = null;
            }
            if (strM49k != null) {
                return strM49k;
            }
        }
        String strM49k2 = AbstractC0025a.m49k("vol_keys_", str, "_action_extra", sharedPreferences, null);
        if (strM49k2 == null || strM49k2.length() == 0) {
            strM49k2 = null;
        }
        if (strM49k2 != null) {
            return strM49k2;
        }
        String strM49k3 = AbstractC0025a.m49k("feature_config_vol_keys_", str, "_extra", sharedPreferences, null);
        if (strM49k3 == null || strM49k3.length() == 0) {
            strM49k3 = null;
        }
        if (strM49k3 != null) {
            return strM49k3;
        }
        String strM49k4 = AbstractC0025a.m49k("feature_config_vol_keys_", str, "_action_extra", sharedPreferences, null);
        if (strM49k4 == null || strM49k4.length() == 0) {
            return null;
        }
        return strM49k4;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m780d(String str) {
        return (str == null || str.length() == 0 || str.equals("NONE") || str.equals("DEFAULT_VOLUME")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final void m781a(int i4) {
        int i5 = i4 == 24 ? 1 : -1;
        AudioManager audioManager = this.f1626d;
        if (audioManager != null) {
            try {
                audioManager.adjustSuggestedStreamVolume(i5, Integer.MIN_VALUE, 1);
            } catch (Exception unused) {
                try {
                    audioManager.adjustStreamVolume(3, i4 == 24 ? 1 : -1, 1);
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Error adjusting native volume: ", e2.getMessage(), "VolumeKeyManager");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m782b() {
        m786h();
        Runnable runnable = this.f1617X;
        Handler handler = this.f1622b;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        this.f1617X = null;
        Runnable runnable2 = this.f1618Y;
        if (runnable2 != null) {
            handler.removeCallbacks(runnable2);
        }
        this.f1618Y = null;
        Runnable runnable3 = this.f1619Z;
        if (runnable3 != null) {
            handler.removeCallbacks(runnable3);
        }
        this.f1619Z = null;
        Runnable runnable4 = this.f1621a0;
        if (runnable4 != null) {
            handler.removeCallbacks(runnable4);
        }
        this.f1621a0 = null;
        this.f1608O = 0;
        this.f1609P = 0;
        this.f1606M = 0L;
        this.f1607N = 0L;
        this.f1612S = false;
        this.f1613T = false;
        this.f1610Q = false;
        this.f1611R = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m783e() {
        String str = "NONE";
        try {
            SharedPreferences sharedPreferences = this.f1620a.getSharedPreferences("droidlab_prefs", 0);
            this.f1628f = sharedPreferences.getBoolean("feature_volume_keys", false);
            sharedPreferences.getBoolean("vol_keys_passthrough_enabled", false);
            boolean z4 = sharedPreferences.getBoolean("vol_keys_passthrough_enabled", false);
            String string = sharedPreferences.getString("vol_keys_up_single_action", "NONE");
            if (string == null) {
                string = "NONE";
            }
            this.f1629g = string;
            this.f1630h = m779c(sharedPreferences, "up_single");
            this.f1631i = sharedPreferences.contains("vol_keys_up_single_passthrough") ? sharedPreferences.getBoolean("vol_keys_up_single_passthrough", false) : z4;
            String string2 = sharedPreferences.getString("vol_keys_up_double_action", "NONE");
            if (string2 == null) {
                string2 = "NONE";
            }
            this.f1632j = string2;
            this.f1633k = m779c(sharedPreferences, "up_double");
            this.f1634l = sharedPreferences.getBoolean("vol_keys_up_double_passthrough", false);
            String string3 = sharedPreferences.getString("vol_keys_up_triple_action", "NONE");
            if (string3 == null) {
                string3 = "NONE";
            }
            this.f1635m = string3;
            this.f1636n = m779c(sharedPreferences, "up_triple");
            this.f1637o = sharedPreferences.getBoolean("vol_keys_up_triple_passthrough", false);
            String string4 = sharedPreferences.getString("vol_keys_up_long_action", "NONE");
            if (string4 == null) {
                string4 = "NONE";
            }
            this.f1638p = string4;
            this.f1639q = m779c(sharedPreferences, "up_long");
            this.f1640r = sharedPreferences.getBoolean("vol_keys_up_long_passthrough", false);
            String string5 = sharedPreferences.getString("vol_keys_down_single_action", "NONE");
            if (string5 == null) {
                string5 = "NONE";
            }
            this.f1641s = string5;
            this.f1642t = m779c(sharedPreferences, "down_single");
            if (sharedPreferences.contains("vol_keys_down_single_passthrough")) {
                z4 = sharedPreferences.getBoolean("vol_keys_down_single_passthrough", false);
            }
            this.f1643u = z4;
            String string6 = sharedPreferences.getString("vol_keys_down_double_action", "NONE");
            if (string6 == null) {
                string6 = "NONE";
            }
            this.f1644v = string6;
            this.f1645w = m779c(sharedPreferences, "down_double");
            this.f1646x = sharedPreferences.getBoolean("vol_keys_down_double_passthrough", false);
            String string7 = sharedPreferences.getString("vol_keys_down_triple_action", "NONE");
            if (string7 == null) {
                string7 = "NONE";
            }
            this.f1647y = string7;
            this.f1648z = m779c(sharedPreferences, "down_triple");
            this.f1594A = sharedPreferences.getBoolean("vol_keys_down_triple_passthrough", false);
            String string8 = sharedPreferences.getString("vol_keys_down_long_action", "NONE");
            if (string8 == null) {
                string8 = "NONE";
            }
            this.f1595B = string8;
            this.f1596C = m779c(sharedPreferences, "down_long");
            this.f1597D = sharedPreferences.getBoolean("vol_keys_down_long_passthrough", false);
            String string9 = sharedPreferences.getString("vol_keys_both_action", "NONE");
            if (string9 != null) {
                str = string9;
            }
            this.f1598E = str;
            this.f1599F = m779c(sharedPreferences, "both");
            this.f1600G = sharedPreferences.getBoolean("vol_keys_both_passthrough", false);
            this.f1601H = AbstractC3457a.m6060q(sharedPreferences.getLong("vol_keys_hold_duration_ms", 500L), 300L, 1000L);
            this.f1602I = AbstractC3457a.m6060q(sharedPreferences.getLong("vol_keys_double_tap_threshold_ms", 300L), 200L, 500L);
            this.f1603J = sharedPreferences.getBoolean("vol_keys_haptics_enabled", true);
            this.f1615V = sharedPreferences.getBoolean("vol_keys_disable_during_calls", false);
            boolean z5 = sharedPreferences.getBoolean("vol_keys_disable_during_media", false);
            this.f1616W = z5;
            Log.d("VolumeKeyManager", "VolumeKeyManager preferences loaded: enabled=" + this.f1628f + ", upTriple=" + this.f1635m + ", downTriple=" + this.f1647y + ", upLong=" + this.f1638p + ", downLong=" + this.f1595B + ", both=" + this.f1598E + ", disableDuringCalls=" + this.f1615V + ", disableDuringMedia=" + z5);
        } catch (Exception e2) {
            AbstractC0025a.m60v("Error loading VolumeKeyManager preferences: ", e2.getMessage(), "VolumeKeyManager");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m784f() {
        if (this.f1603J) {
            try {
                int i4 = Build.VERSION.SDK_INT;
                Context context = this.f1620a;
                Vibrator defaultVibrator = null;
                if (i4 >= 31) {
                    Object systemService = context.getSystemService("vibrator_manager");
                    VibratorManager vibratorManagerM187b = AbstractC0100a.m184C(systemService) ? AbstractC0100a.m187b(systemService) : null;
                    if (vibratorManagerM187b != null) {
                        defaultVibrator = vibratorManagerM187b.getDefaultVibrator();
                    }
                } else {
                    Object systemService2 = context.getSystemService("vibrator");
                    if (systemService2 instanceof Vibrator) {
                        defaultVibrator = (Vibrator) systemService2;
                    }
                }
                if (defaultVibrator == null || !defaultVibrator.hasVibrator()) {
                    return;
                }
                defaultVibrator.vibrate(VibrationEffect.createOneShot(35L, 120));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m785g(int i4) {
        m786h();
        m781a(i4);
        RunnableC0334o3 runnableC0334o3 = new RunnableC0334o3(i4, this);
        this.f1623b0 = runnableC0334o3;
        this.f1622b.postDelayed(runnableC0334o3, this.f1625c0);
    }

    /* JADX INFO: renamed from: h */
    public final void m786h() {
        RunnableC0334o3 runnableC0334o3 = this.f1623b0;
        if (runnableC0334o3 != null) {
            this.f1622b.removeCallbacks(runnableC0334o3);
        }
        this.f1623b0 = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m787i(String str, String str2, boolean z4, int i4) {
        if (!m780d(str)) {
            m781a(i4);
            return;
        }
        m784f();
        String str3 = null;
        if (str2 != null) {
            if (str2.length() == 0) {
                str2 = null;
            }
            str3 = str2;
        }
        C0112g.m254k(this.f1624c, str, str3, 4);
        if (z4) {
            m781a(i4);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m788j() {
        if (m780d(this.f1598E)) {
            m784f();
            String str = this.f1598E;
            String str2 = this.f1599F;
            String str3 = null;
            if (str2 != null) {
                if (str2.length() == 0) {
                    str2 = null;
                }
                str3 = str2;
            }
            C0112g.m254k(this.f1624c, str, str3, 4);
            if (this.f1600G) {
                m781a(24);
            }
        }
    }
}
