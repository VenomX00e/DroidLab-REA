package p217x;

import java.util.LinkedHashSet;
import java.util.Map;
import p008B2.C0039g;
import p010C.C0051g;
import p035H.C0702Z;
import p035H.C0709b1;
import p035H.C0713d;
import p035H.C0721g;
import p035H.C0732l0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p071P.C1191a;
import p071P.C1192b;
import p075Q.AbstractC1256m;
import p075Q.C1255l;
import p075Q.InterfaceC1246c;
import p075Q.InterfaceC1254k;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: x.E */
/* JADX INFO: loaded from: classes.dex */
public final class C3303E implements InterfaceC1254k, InterfaceC1246c {

    /* JADX INFO: renamed from: a */
    public final C1255l f11178a;

    /* JADX INFO: renamed from: b */
    public final C0732l0 f11179b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f11180c;

    public C3303E(InterfaceC1254k interfaceC1254k, Map map) {
        C3301C c3301c = new C3301C(interfaceC1254k, 0);
        C0709b1 c0709b1 = AbstractC1256m.f4594a;
        this.f11178a = new C1255l(map, c3301c);
        this.f11179b = C0713d.m1369G(null, C0702Z.f2914n);
        this.f11180c = new LinkedHashSet();
    }

    @Override // p075Q.InterfaceC1254k
    /* JADX INFO: renamed from: a */
    public final boolean mo2249a(Object obj) {
        return this.f11178a.mo2249a(obj);
    }

    @Override // p075Q.InterfaceC1254k
    /* JADX INFO: renamed from: b */
    public final Object mo2250b(String str) {
        return this.f11178a.mo2250b(str);
    }

    @Override // p075Q.InterfaceC1246c
    /* JADX INFO: renamed from: c */
    public final void mo2247c(Object obj, C1192b c1192b, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-697180401);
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
            InterfaceC1246c interfaceC1246c = (InterfaceC1246c) this.f11179b.getValue();
            if (interfaceC1246c == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            interfaceC1246c.mo2247c(obj, c1192b, c0741q, i5 & 126);
            boolean zM1467i = c0741q.m1467i(this) | c0741q.m1467i(obj);
            Object objM1438J = c0741q.m1438J();
            if (zM1467i || objM1438J == C0733m.f2959a) {
                objM1438J = new C0721g(this, 26, obj);
                c0741q.m1457b0(objM1438J);
            }
            C0713d.m1383c(obj, (InterfaceC3204c) objM1438J, c0741q);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1191a(this, obj, c1192b, i4, 3);
        }
    }

    @Override // p075Q.InterfaceC1246c
    /* JADX INFO: renamed from: d */
    public final void mo2248d(Object obj) {
        InterfaceC1246c interfaceC1246c = (InterfaceC1246c) this.f11179b.getValue();
        if (interfaceC1246c == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        interfaceC1246c.mo2248d(obj);
    }

    @Override // p075Q.InterfaceC1254k
    /* JADX INFO: renamed from: e */
    public final C0039g mo2251e(String str, C0051g c0051g) {
        return this.f11178a.mo2251e(str, c0051g);
    }
}
