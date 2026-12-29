package p018D2;

import android.content.SharedPreferences;
import com.lightsourcelabs.droidlab.ambient.EdgeLightingActivity;
import java.util.List;
import p035H.C0741q;
import p060M2.AbstractC1082f;
import p060M2.C1083g;
import p060M2.InterfaceC1078b;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p183p2.AbstractC2686a;
import p191r0.C2941a0;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: D2.i0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0301i0 implements InterfaceC3206e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1240i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ SharedPreferences f1241j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f1242k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2941a0 f1243l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Float f1244m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC1078b f1245n;

    public /* synthetic */ C0301i0(SharedPreferences sharedPreferences, String str, C2941a0 c2941a0, Float f, InterfaceC1078b interfaceC1078b, int i4) {
        this.f1240i = i4;
        this.f1241j = sharedPreferences;
        this.f1242k = str;
        this.f1243l = c2941a0;
        this.f1244m = f;
        this.f1245n = interfaceC1078b;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x010d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0114  */
    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        float fFloatValue;
        float fFloatValue2;
        int i4 = this.f1240i;
        C2246m c2246m = C2246m.f7694a;
        String str = "Neon Dream";
        int i5 = 1;
        Float f = this.f1244m;
        C2941a0 c2941a0 = this.f1243l;
        String str2 = this.f1242k;
        SharedPreferences sharedPreferences = this.f1241j;
        switch (i4) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i6 = EdgeLightingActivity.f6895E;
                if ((iIntValue & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    while (i5 < 5) {
                        if (AbstractC2349l.m4543O(AbstractC2686a.m5209x(sharedPreferences, "flutter.edge_lighting_profile_" + i5 + "_packages"), str2)) {
                            String string = sharedPreferences.getString("flutter.edge_lighting_profile_" + i5 + "_color", "Neon Dream");
                            if (string != null) {
                                str = string;
                            }
                            List listM5206u = AbstractC2686a.m5206u(str);
                            float f4 = c2941a0.getResources().getDisplayMetrics().density;
                            float f5 = 26.0f * f4;
                            if (f != null) {
                                fFloatValue = f.floatValue();
                            } else {
                                fFloatValue = 96.0f;
                            }
                            AbstractC1082f.m1961a(this.f1245n, new C1083g(listM5206u, f5, f4 * fFloatValue), null, 0.0f, 0.0f, 0.0f, true, c0741q, 1572864);
                        } else {
                            i5++;
                        }
                        break;
                    }
                    List listM5206u2 = AbstractC2686a.m5206u(str);
                    float f6 = c2941a0.getResources().getDisplayMetrics().density;
                    float f7 = 26.0f * f6;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 96.0f;
                    }
                    AbstractC1082f.m1961a(this.f1245n, new C1083g(listM5206u2, f7, f6 * fFloatValue), null, 0.0f, 0.0f, 0.0f, true, c0741q, 1572864);
                }
                break;
            default:
                C0741q c0741q2 = (C0741q) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c0741q2.m1429A()) {
                    c0741q2.m1442O();
                } else {
                    while (i5 < 5) {
                        if (AbstractC2349l.m4543O(AbstractC2686a.m5209x(sharedPreferences, "flutter.edge_lighting_profile_" + i5 + "_packages"), str2)) {
                            String string2 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i5 + "_color", "Neon Dream");
                            if (string2 != null) {
                                str = string2;
                            }
                            List listM5206u3 = AbstractC2686a.m5206u(str);
                            float f8 = c2941a0.getResources().getDisplayMetrics().density;
                            float f9 = 26.0f * f8;
                            if (f != null) {
                                fFloatValue2 = f.floatValue();
                            } else {
                                fFloatValue2 = 96.0f;
                            }
                            AbstractC1082f.m1961a(this.f1245n, new C1083g(listM5206u3, f9, fFloatValue2 * f8), null, 0.0f, 0.0f, 0.0f, true, c0741q2, 1572864);
                        } else {
                            i5++;
                        }
                        break;
                    }
                    List listM5206u4 = AbstractC2686a.m5206u(str);
                    float f10 = c2941a0.getResources().getDisplayMetrics().density;
                    float f11 = 26.0f * f10;
                    if (f != null) {
                        fFloatValue2 = f.floatValue();
                    } else {
                        fFloatValue2 = 96.0f;
                    }
                    AbstractC1082f.m1961a(this.f1245n, new C1083g(listM5206u4, f11, fFloatValue2 * f10), null, 0.0f, 0.0f, 0.0f, true, c0741q2, 1572864);
                }
                break;
        }
        return c2246m;
    }
}
