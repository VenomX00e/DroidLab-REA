package p075Q;

import java.util.LinkedHashMap;
import java.util.Map;
import p011C0.C0072s;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p071P.C1191a;
import p071P.C1192b;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: Q.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1252i implements InterfaceC1246c {

    /* JADX INFO: renamed from: d */
    public static final C0072s f4584d;

    /* JADX INFO: renamed from: a */
    public final Map f4585a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f4586b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public InterfaceC1254k f4587c;

    static {
        C1247d c1247d = C1247d.f4567k;
        C1248e c1248e = C1248e.f4570k;
        C0072s c0072s = AbstractC1258o.f4595a;
        f4584d = new C0072s(c1247d, 19, c1248e);
    }

    public C1252i(Map map) {
        this.f4585a = map;
    }

    @Override // p075Q.InterfaceC1246c
    /* JADX INFO: renamed from: c */
    public final void mo2247c(Object obj, C1192b c1192b, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-1198538093);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1467i(obj) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(c1192b) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= c0741q.m1467i(this) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            c0741q.m1448U(obj);
            Object objM1438J = c0741q.m1438J();
            Object obj2 = C0733m.f2959a;
            if (objM1438J == obj2) {
                InterfaceC1254k interfaceC1254k = this.f4587c;
                if (!(interfaceC1254k != null ? interfaceC1254k.mo2249a(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objM1438J = new C1249f(this, obj);
                c0741q.m1457b0(objM1438J);
            }
            C1249f c1249f = (C1249f) objM1438J;
            C0713d.m1381a(AbstractC1256m.f4594a.mo1258a(c1249f.f4575c), c1192b, c0741q, (i5 & 112) | 8);
            boolean zM1467i = c0741q.m1467i(this) | c0741q.m1467i(obj) | c0741q.m1467i(c1249f);
            Object objM1438J2 = c0741q.m1438J();
            if (zM1467i || objM1438J2 == obj2) {
                objM1438J2 = new C1251h(this, obj, c1249f, 0);
                c0741q.m1457b0(objM1438J2);
            }
            C0713d.m1383c(C2246m.f7694a, (InterfaceC3204c) objM1438J2, c0741q);
            c0741q.m1479u();
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1191a(this, obj, c1192b, i4, 1);
        }
    }

    @Override // p075Q.InterfaceC1246c
    /* JADX INFO: renamed from: d */
    public final void mo2248d(Object obj) {
        C1249f c1249f = (C1249f) this.f4586b.get(obj);
        if (c1249f != null) {
            c1249f.f4574b = false;
        } else {
            this.f4585a.remove(obj);
        }
    }
}
