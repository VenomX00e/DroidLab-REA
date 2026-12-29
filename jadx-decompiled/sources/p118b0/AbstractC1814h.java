package p118b0;

import p176o.AbstractC2601j;
import p176o.C2610s;

/* JADX INFO: renamed from: b0.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1814h {

    /* JADX INFO: renamed from: a */
    public static final C2610s f6355a;

    static {
        C1823q c1823q = C1810d.f6329c;
        int i4 = c1823q.f6326c;
        C1811e c1811e = new C1811e(c1823q, c1823q, 1);
        int i5 = c1823q.f6326c;
        C1818l c1818l = C1810d.f6346t;
        int i6 = (c1818l.f6326c << 6) | i5;
        C1813g c1813g = new C1813g(c1823q, c1818l, 0);
        int i7 = (i5 << 6) | c1818l.f6326c;
        C1813g c1813g2 = new C1813g(c1818l, c1823q, 0);
        C2610s c2610s = AbstractC2601j.f8912a;
        C2610s c2610s2 = new C2610s();
        c2610s2.m5047h(i4 | (i4 << 6), c1811e);
        c2610s2.m5047h(i6, c1813g);
        c2610s2.m5047h(i7, c1813g2);
        f6355a = c2610s2;
    }
}
