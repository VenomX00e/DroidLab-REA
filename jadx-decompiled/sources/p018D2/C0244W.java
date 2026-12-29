package p018D2;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p003A2.C0020c;
import p011C0.C0072s;
import p023E2.C0417j;
import p023E2.C0419l;
import p023E2.C0420m;
import p023E2.C0424q;
import p023E2.EnumC0426s;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0601l0;
import p029F3.C0603m0;
import p043I3.C0882j;
import p053K3.AbstractC0994n;
import p053K3.C0983c;
import p061M3.C1090e;
import p146h2.C2148g;
import p163l0.AbstractC2517d;

/* JADX INFO: renamed from: D2.W */
/* JADX INFO: loaded from: classes.dex */
public final class C0244W {

    /* JADX INFO: renamed from: i */
    public static final C2148g f925i = new C2148g(7);

    /* JADX INFO: renamed from: j */
    public static volatile C0244W f926j;

    /* JADX INFO: renamed from: a */
    public final Context f927a;

    /* JADX INFO: renamed from: b */
    public final C0983c f928b;

    /* JADX INFO: renamed from: c */
    public C0419l f929c;

    /* JADX INFO: renamed from: d */
    public C0424q f930d;

    /* JADX INFO: renamed from: e */
    public final C0417j f931e;

    /* JADX INFO: renamed from: f */
    public C0072s f932f;

    /* JADX INFO: renamed from: g */
    public String f933g;

    /* JADX INFO: renamed from: h */
    public C0601l0 f934h;

    public C0244W(Context context) {
        this.f927a = context;
        C0603m0 c0603m0M1200c = AbstractC0624y.m1200c();
        C1090e c1090e = AbstractC0557E.f2515a;
        this.f928b = AbstractC0624y.m1199b(AbstractC2517d.m4923p(c0603m0M1200c, AbstractC0994n.f3799a.f2716n));
        this.f931e = new C0417j(0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m586a(String str, boolean z4) {
        Context context = this.f927a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        return sharedPreferences.contains("feature_config_".concat(str)) ? sharedPreferences.getBoolean("feature_config_".concat(str), z4) : context.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_".concat(str), z4);
    }

    /* JADX INFO: renamed from: b */
    public final float m587b(String str, float f) {
        Context context = this.f927a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_".concat(str))) {
            return sharedPreferences.getFloat("feature_config_".concat(str), f);
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            try {
                return sharedPreferences2.getFloat("flutter.feature_config_".concat(str), f);
            } catch (Exception unused) {
                return sharedPreferences2.getLong("flutter.feature_config_".concat(str), (long) f);
            }
        } catch (Exception unused2) {
            return f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX INFO: renamed from: c */
    public final C0420m m588c() {
        EnumC0426s enumC0426s;
        int i4;
        boolean zM586a = m586a("camera_toolkit", true);
        String strM589d = m589d("camera_toolkit_position", "Right Edge");
        int iHashCode = strM589d.hashCode();
        if (iHashCode != -960953880) {
            if (iHashCode != -608616906) {
                if (iHashCode == 999326354 && strM589d.equals("Bottom Edge")) {
                    enumC0426s = EnumC0426s.f2106l;
                } else {
                    enumC0426s = EnumC0426s.f2104j;
                }
            } else if (strM589d.equals("Left Edge")) {
                enumC0426s = EnumC0426s.f2103i;
            } else {
                enumC0426s = EnumC0426s.f2104j;
            }
        } else if (strM589d.equals("Top Edge")) {
            enumC0426s = EnumC0426s.f2105k;
        } else {
            enumC0426s = EnumC0426s.f2104j;
        }
        EnumC0426s enumC0426s2 = enumC0426s;
        float fM587b = m587b("camera_toolkit_edge_bias", 45.0f) / 100.0f;
        float fM587b2 = m587b("camera_toolkit_size_scale", 100.0f) / 100.0f;
        float fM587b3 = m587b("camera_toolkit_opacity", 82.0f) / 100.0f;
        boolean zM586a2 = m586a("camera_toolkit_blur", false);
        String strM589d2 = m589d("camera_toolkit_haptics", "Medium");
        int iHashCode2 = strM589d2.hashCode();
        if (iHashCode2 != -1808112969) {
            if (iHashCode2 != 79183) {
                if (iHashCode2 == 73417974 && strM589d2.equals("Light")) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
            } else if (strM589d2.equals("Off")) {
                i4 = 0;
            } else {
                i4 = 2;
            }
        } else if (strM589d2.equals("Strong")) {
            i4 = 3;
        } else {
            i4 = 2;
        }
        return new C0420m(zM586a, enumC0426s2, fM587b, fM587b2, fM587b3, zM586a2, i4, m587b("camera_toolkit_anim_speed", 100.0f) / 100.0f, (long) m587b("camera_toolkit_hud_timeout", 2000.0f), m586a("camera_toolkit_left_handed", false), m587b("camera_toolkit_sensitivity", 100.0f) / 100.0f, m586a("camera_toolkit_fling", true), m586a("camera_toolkit_debug_overlay", false), 114720);
    }

    /* JADX INFO: renamed from: d */
    public final String m589d(String str, String str2) {
        Context context = this.f927a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (sharedPreferences.contains("feature_config_".concat(str))) {
            String string = sharedPreferences.getString("feature_config_".concat(str), str2);
            if (string != null) {
                return string;
            }
        } else {
            String string2 = context.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.feature_config_".concat(str), str2);
            if (string2 != null) {
                return string2;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m590e() {
        try {
            C0601l0 c0601l0 = this.f934h;
            if (c0601l0 != null) {
                c0601l0.mo1112a(null);
            }
            this.f934h = null;
            C0419l c0419l = this.f929c;
            if (c0419l != null) {
                c0419l.m988e();
            }
            this.f929c = null;
            C0424q c0424q = this.f930d;
            if (c0424q != null) {
                c0424q.f2096j = 1.0f;
                c0424q.f2093g = 1.0f;
                c0424q.f2094h = 0.0f;
                c0424q.f2098l = 0.0f;
                c0424q.m994a();
            }
            this.f930d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m591f() {
        if (!this.f927a.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            m590e();
            return;
        }
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            Log.w("DroidLab.CamToolkit", "show: TapAccessibilityService.instance is null. Cannot show overlay.");
            return;
        }
        this.f933g = tapAccessibilityService.f6881n;
        C0420m c0420mM588c = m588c();
        if (!c0420mM588c.f2062a) {
            m590e();
            return;
        }
        if (this.f929c == null) {
            this.f932f = new C0072s(tapAccessibilityService);
            C0424q c0424q = new C0424q(new C0072s(this, 1, tapAccessibilityService));
            this.f930d = c0424q;
            C0419l c0419l = new C0419l(tapAccessibilityService, c0424q, new C0020c(tapAccessibilityService));
            this.f929c = c0419l;
            C0601l0 c0601l0 = this.f934h;
            if (c0601l0 != null) {
                c0601l0.mo1112a(null);
            }
            this.f934h = AbstractC0624y.m1215r(this.f928b, null, new C0882j(new C0072s(c0424q.f2092f, 9, new C0240V(c0419l, null)), null), 3);
        }
        C0419l c0419l2 = this.f929c;
        if (c0419l2 != null) {
            c0419l2.m992i(c0420mM588c);
        }
    }
}
