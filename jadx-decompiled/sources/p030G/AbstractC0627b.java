package p030G;

import p011C0.AbstractC0070q;
import p011C0.C0063j;
import p011C0.C0064k;
import p011C0.C0065l;
import p021E0.C0405b;
import p025F.AbstractC0445a;
import p040I0.AbstractC0823d;
import p040I0.C0820a;
import p040I0.C0822c;
import p040I0.C0824e;
import p040I0.C0826g;
import p040I0.C0828i;
import p040I0.C0830k;
import p040I0.C0831l;
import p040I0.C0832m;
import p040I0.InterfaceC0829j;
import p112a0.C1551J;
import p112a0.C1574r;
import p123c0.AbstractC1849c;
import p223y0.C3382A;
import p223y0.C3397m;
import p223y0.C3400p;
import p223y0.C3405u;

/* JADX INFO: renamed from: G.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0627b {

    /* JADX INFO: renamed from: a */
    public static final C3382A f2615a;

    static {
        InterfaceC0829j c0822c;
        C0824e c0824e = new C0824e(AbstractC0823d.f3233a, 0);
        C3382A c3382a = C3382A.f11442d;
        long jMo1615b = c3382a.f11443a.f11567a.mo1615b();
        C3405u c3405u = c3382a.f11443a;
        long j4 = c3405u.f11568b;
        C0065l c0065l = c3405u.f11569c;
        C0063j c0063j = c3405u.f11570d;
        C0064k c0064k = c3405u.f11571e;
        AbstractC0070q abstractC0070q = c3405u.f11572f;
        String str = c3405u.f11573g;
        long j5 = c3405u.f11574h;
        C0820a c0820a = c3405u.f11575i;
        C0830k c0830k = c3405u.f11576j;
        C0405b c0405b = c3405u.f11577k;
        long j6 = c3405u.f11578l;
        C0826g c0826g = c3405u.f11579m;
        C1551J c1551j = c3405u.f11580n;
        AbstractC1849c abstractC1849c = c3405u.f11581o;
        C3397m c3397m = c3382a.f11444b;
        int i4 = c3397m.f11487a;
        int i5 = c3397m.f11488b;
        long j7 = c3397m.f11489c;
        C0831l c0831l = c3397m.f11490d;
        int i6 = c3397m.f11493g;
        int i7 = c3397m.f11494h;
        C0832m c0832m = c3397m.f11495i;
        if (C1574r.m2987c(jMo1615b, c3405u.f11567a.mo1615b())) {
            c0822c = c3405u.f11567a;
        } else {
            c0822c = jMo1615b != 16 ? new C0822c(jMo1615b) : C0828i.f3244a;
        }
        C3405u c3405u2 = new C3405u(c0822c, j4, c0065l, c0063j, c0064k, abstractC0070q, str, j5, c0820a, c0830k, c0405b, j6, c0826g, c1551j, abstractC1849c);
        C3400p c3400p = AbstractC0445a.f2139a;
        f2615a = new C3382A(c3405u2, new C3397m(i4, i5, j7, c0831l, c3400p.f11498a, c0824e, i6, i7, c0832m), c3400p);
    }
}
