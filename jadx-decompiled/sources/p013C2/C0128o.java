package p013C2;

import android.content.SharedPreferences;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import java.util.Map;
import java.util.Set;
import p005B.AbstractC0025a;
import p018D2.C0279d3;
import p023E2.C0411d;
import p023E2.C0421n;
import p035H.C0728j0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p065N3.C1111b;
import p065N3.C1112c;
import p106Y2.AbstractC1489d;
import p107Z.C1509f;
import p112a0.AbstractC1570n;
import p123c0.InterfaceC1850d;
import p133e3.C2054N;
import p152i3.C2242i;
import p152i3.C2246m;
import p156j3.AbstractC2338a;
import p156j3.AbstractC2343f;
import p159k1.C2412i;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C2.o */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0128o implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f380i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f381j;

    public /* synthetic */ C0128o(int i4, Object obj) {
        this.f380i = i4;
        this.f381j = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Set] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        String str;
        int i4 = this.f380i;
        C2246m c2246m = C2246m.f7694a;
        ?? r4 = this.f381j;
        switch (i4) {
            case 0:
                GestureDetectionService gestureDetectionService = (GestureDetectionService) r4;
                String str2 = (String) obj;
                boolean z4 = GestureDetectionService.f6735O0;
                AbstractC3284h.m5898e(str2, "direction");
                if (gestureDetectionService.m4107n("wrist_twist_pocketguard") && gestureDetectionService.f6788i0) {
                    AbstractC0025a.m55q("WristTwist ", str2, " rejected: Device in pocket / proximity sensor covered", "GestureDetection");
                } else {
                    SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
                    String strM48j = AbstractC0025a.m48j("feature_config_wrist_twist_", str2, "_action");
                    String str3 = "NONE";
                    switch (str2.hashCode()) {
                        case -1183677151:
                            if (str2.equals("inward")) {
                                str3 = "TOGGLE_FLASHLIGHT";
                            }
                            break;
                        case -1105925430:
                            str = "outward";
                            str2.equals(str);
                            break;
                        case -838280297:
                            str = "upward";
                            str2.equals(str);
                            break;
                        case 1428133406:
                            if (str2.equals("downward")) {
                                str3 = "VOLUME_DOWN";
                            }
                            break;
                    }
                    String string = sharedPreferences.getString(strM48j, str3);
                    if (string != null) {
                        str3 = string;
                    }
                    String string2 = sharedPreferences.getString(strM48j + "_extra", null);
                    String strConcat = "wrist_twist_".concat(str2);
                    StringBuilder sbM52n = AbstractC0025a.m52n("WristTwist ", strConcat, " triggered - executing mapped action: ", str3, " (extra: ");
                    sbM52n.append(string2);
                    sbM52n.append(")");
                    Log.d("GestureDetection", sbM52n.toString());
                    gestureDetectionService.m4095E(strConcat, str3, string2);
                }
                return c2246m;
            case 1:
                MainActivity mainActivity = (MainActivity) r4;
                float[] fArr = (float[]) obj;
                AbstractC3284h.m5898e(fArr, "values");
                mainActivity.runOnUiThread(new RunnableC0095V(fArr, 1, mainActivity));
                return c2246m;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((C0421n) r4).mo64h(bool);
                return c2246m;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                String str4 = (String) obj;
                AbstractC3284h.m5895b(str4);
                return Boolean.valueOf(C0279d3.m629z(str4, r4));
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0411d c0411d = (C0411d) r4;
                c0411d.f1995B = ((Float) obj).floatValue();
                c0411d.invalidate();
                return c2246m;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) r4;
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                AbstractC3457a.m6054l(interfaceC1850d, AbstractC1489d.m2674x((float) Math.sin(((Number) interfaceC0706a1.getValue()).floatValue() * 0.31f), 0.18f, 0.3f, fM2739d), AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.23f) + 1.0f), 0.22f, 0.35f, fM2737b), fM2739d * 0.55f, AbstractC1570n.m2962b(4281193663L));
                AbstractC3457a.m6054l(interfaceC1850d, AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.27f) + 2.0f), 0.15f, 0.72f, fM2739d), AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.19f) + 4.0f), 0.2f, 0.3f, fM2737b), 0.5f * fM2739d, AbstractC1570n.m2962b(4287323382L));
                AbstractC3457a.m6054l(interfaceC1850d, AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.17f) + 3.0f), 0.2f, 0.55f, fM2739d), AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.29f) + 5.0f), 0.15f, 0.75f, fM2737b), fM2739d * 0.6f, AbstractC1570n.m2962b(4293675161L));
                AbstractC3457a.m6054l(interfaceC1850d, AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.21f) + 5.5f), 0.15f, 0.2f, fM2739d), AbstractC1489d.m2674x((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.33f) + 2.5f), 0.12f, 0.8f, fM2737b), fM2739d * 0.45f, AbstractC1570n.m2962b(4282090230L));
                return c2246m;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) r4;
                if (((Float) obj).floatValue() == 0.0f) {
                    interfaceC0717e0.setValue(Boolean.FALSE);
                }
                return c2246m;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Long) obj).longValue();
                ((C0728j0) r4).m1414g(System.currentTimeMillis());
                return c2246m;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                ((C1112c) r4).m2001e(null);
                return c2246m;
            case 9:
                ((InterfaceC3204c) r4).mo64h(new C2054N(((C2242i) obj).f7686i));
                return c2246m;
            case 10:
                return obj == ((AbstractC2338a) r4) ? "(this Collection)" : String.valueOf(obj);
            default:
                AbstractC2343f abstractC2343f = (AbstractC2343f) r4;
                Map.Entry entry = (Map.Entry) obj;
                AbstractC3284h.m5898e(entry, "it");
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == abstractC2343f ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != abstractC2343f ? String.valueOf(value) : "(this Map)");
                return sb.toString();
        }
    }

    public /* synthetic */ C0128o(C0279d3 c0279d3, Set set) {
        this.f380i = 3;
        this.f381j = set;
    }

    public /* synthetic */ C0128o(C1112c c1112c, C1111b c1111b) {
        this.f380i = 8;
        this.f381j = c1112c;
    }
}
