package p071P;

import java.util.ArrayList;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.C0753w;
import p152i3.InterfaceC2236c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: P.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1197g {

    /* JADX INFO: renamed from: a */
    public static final C1196f f4453a = new C1196f(0, new long[0], new Object[0]);

    /* JADX INFO: renamed from: a */
    public static final int m2142a(int i4, int i5) {
        return i4 << (((i5 % 10) * 3) + 1);
    }

    /* JADX INFO: renamed from: b */
    public static final C1192b m2143b(int i4, InterfaceC2236c interfaceC2236c, C0741q c0741q) {
        Object objM1438J = c0741q.m1438J();
        if (objM1438J == C0733m.f2959a) {
            objM1438J = new C1192b(i4, true, interfaceC2236c);
            c0741q.m1457b0(objM1438J);
        }
        C1192b c1192b = (C1192b) objM1438J;
        if (!c1192b.f4439k.equals(interfaceC2236c)) {
            c1192b.f4439k = interfaceC2236c;
            if (c1192b.f4438j) {
                C0752v0 c0752v0 = c1192b.f4440l;
                if (c0752v0 != null) {
                    C0753w c0753w = c0752v0.f3051b;
                    if (c0753w != null) {
                        c0753w.m1520p(c0752v0, null);
                    }
                    c1192b.f4440l = null;
                }
                ArrayList arrayList = c1192b.f4441m;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        C0752v0 c0752v1 = (C0752v0) arrayList.get(i5);
                        C0753w c0753w2 = c0752v1.f3051b;
                        if (c0753w2 != null) {
                            c0753w2.m1520p(c0752v1, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return c1192b;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2144c(C0752v0 c0752v0, C0752v0 c0752v1) {
        if (c0752v0 == null) {
            return true;
        }
        if (c0752v0 instanceof C0752v0) {
            return !c0752v0.m1501b() || c0752v0.equals(c0752v1) || AbstractC3284h.m5894a(c0752v0.f3052c, c0752v1.f3052c);
        }
        return false;
    }
}
