package p013C2;

import android.R;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.hardware.SensorManager;
import android.hardware.display.DisplayManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.LinkedHashSet;
import java.util.Locale;
import p018D2.AbstractC0363v2;
import p018D2.C0171D1;
import p018D2.C0214O0;
import p018D2.C0249X0;
import p018D2.C0279d3;
import p018D2.C0291g0;
import p018D2.C0355t2;
import p018D2.C0357u0;
import p018D2.C0376z;
import p024E3.AbstractC0437g;
import p042I2.SharedPreferencesOnSharedPreferenceChangeListenerC0851e;
import p146h2.C2148g;
import p152i3.C2246m;
import p156j3.AbstractC2361x;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0126n implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f372i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f373j;

    public /* synthetic */ C0126n(int i4, Object obj) {
        this.f372i = i4;
        this.f373j = obj;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        String lowerCase;
        String lowerCase2;
        int i4 = this.f372i;
        C2246m c2246m = C2246m.f7694a;
        Typeface typefaceCreateFromAsset = null;
        Object obj = this.f373j;
        switch (i4) {
            case 0:
                GestureDetectionService gestureDetectionService = (GestureDetectionService) obj;
                boolean z4 = GestureDetectionService.f6735O0;
                if (gestureDetectionService.m4107n("chop_chop_pocketguard") && gestureDetectionService.f6788i0) {
                    Log.d("GestureDetection", "ChopChop rejected: Device in pocket / proximity sensor covered");
                } else {
                    SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
                    String string = sharedPreferences.getString("feature_config_chop_chop_action", "TOGGLE_FLASHLIGHT");
                    String str = string != null ? string : "TOGGLE_FLASHLIGHT";
                    String string2 = sharedPreferences.getString("feature_config_chop_chop_action_extra", null);
                    Log.d("GestureDetection", "ChopChop gesture triggered - executing mapped action: " + str + " (extra: " + string2 + ")");
                    gestureDetectionService.m4095E("chop_chop", str, string2);
                }
                return c2246m;
            case 1:
                TapAccessibilityService tapAccessibilityService = (TapAccessibilityService) obj;
                TapAccessibilityService tapAccessibilityService2 = TapAccessibilityService.f6868F;
                try {
                    String string3 = tapAccessibilityService.getString(R.string.copy);
                    AbstractC3284h.m5897d(string3, "getString(...)");
                    String string4 = AbstractC0437g.m1008E0(string3).toString();
                    Locale locale = Locale.ROOT;
                    AbstractC3284h.m5897d(locale, "ROOT");
                    lowerCase = string4.toLowerCase(locale);
                    AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
                    break;
                } catch (Exception unused) {
                    lowerCase = "copy";
                }
                String str2 = lowerCase;
                try {
                    String string5 = tapAccessibilityService.getString(R.string.cut);
                    AbstractC3284h.m5897d(string5, "getString(...)");
                    String string6 = AbstractC0437g.m1008E0(string5).toString();
                    Locale locale2 = Locale.ROOT;
                    AbstractC3284h.m5897d(locale2, "ROOT");
                    lowerCase2 = string6.toLowerCase(locale2);
                    AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
                    break;
                } catch (Exception unused2) {
                    lowerCase2 = "cut";
                }
                return AbstractC2361x.m4629p("copy", "cut", str2, lowerCase2, "copiar", "cortar", "copier", "couper", "kopieren", "ausschneiden", "copia", "taglia", "копировать", "вырезать", "kopyala", "kes", "salin", "potong", "复制", "剪切", "複製", "コピー", "切り取り", "कॉपी", "काटें", "प्रतिलिपि");
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0376z c0376z = (C0376z) obj;
                try {
                    try {
                        return Typeface.createFromAsset(c0376z.f1871a.getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf");
                    } catch (Exception unused3) {
                        typefaceCreateFromAsset = Typeface.createFromAsset(c0376z.f1871a.getAssets(), "flutter_assets/MaterialIcons-Regular.otf");
                        return typefaceCreateFromAsset;
                    }
                } catch (Exception unused4) {
                    return typefaceCreateFromAsset;
                }
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0291g0 c0291g0 = (C0291g0) obj;
                Object obj2 = C0291g0.f1161p;
                c0291g0.f1174e.post(new RunnableC0095V(c0291g0, 3, C2148g.m4338E(c0291g0.f1170a)));
                return c2246m;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                try {
                    return Typeface.createFromAsset(((GestureDetectionService) ((C0357u0) obj).f1787i).getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf");
                } catch (Exception unused5) {
                    return null;
                }
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return Boolean.valueOf(((C0214O0) obj).f737d);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return Boolean.valueOf(((C0249X0) obj).f970d);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                Object systemService = ((C0171D1) obj).f469a.getSystemService("display");
                if (systemService instanceof DisplayManager) {
                    return (DisplayManager) systemService;
                }
                return null;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C0355t2 c0355t2 = (C0355t2) obj;
                LinkedHashSet linkedHashSet = AbstractC0363v2.f1823d;
                if (linkedHashSet.size() == AbstractC0363v2.f1822c.size()) {
                    linkedHashSet.clear();
                } else {
                    linkedHashSet.clear();
                    int size = AbstractC0363v2.f1822c.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        linkedHashSet.add(Integer.valueOf(i5));
                    }
                }
                c0355t2.invalidate();
                return c2246m;
            case 9:
                C0279d3 c0279d3 = (C0279d3) obj;
                try {
                    try {
                        return Typeface.createFromAsset(c0279d3.f1097a.getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf");
                    } catch (Throwable unused6) {
                        typefaceCreateFromAsset = Typeface.createFromAsset(c0279d3.f1097a.getAssets(), "flutter_assets/MaterialIcons-Regular.otf");
                        return typefaceCreateFromAsset;
                    }
                } catch (Throwable unused7) {
                    return typefaceCreateFromAsset;
                }
            case 10:
                return obj;
            default:
                return ((SensorManager) ((SharedPreferencesOnSharedPreferenceChangeListenerC0851e) obj).f3315k.getValue()).getDefaultSensor(11);
        }
    }
}
