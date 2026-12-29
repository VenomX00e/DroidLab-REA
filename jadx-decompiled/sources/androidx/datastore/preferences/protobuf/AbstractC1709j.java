package androidx.datastore.preferences.protobuf;

import p039I.C0792D;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1709j {

    /* JADX INFO: renamed from: a */
    public int f5999a;

    /* JADX INFO: renamed from: b */
    public C0792D f6000b;

    /* JADX INFO: renamed from: a */
    public abstract void mo3439a(int i4);

    /* JADX INFO: renamed from: b */
    public abstract int mo3440b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo3441c();

    /* JADX INFO: renamed from: d */
    public abstract void mo3442d(int i4);

    /* JADX INFO: renamed from: e */
    public abstract int mo3443e(int i4);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo3444f();

    /* JADX INFO: renamed from: g */
    public abstract C1703g mo3445g();

    /* JADX INFO: renamed from: h */
    public abstract double mo3446h();

    /* JADX INFO: renamed from: i */
    public abstract int mo3447i();

    /* JADX INFO: renamed from: j */
    public abstract int mo3448j();

    /* JADX INFO: renamed from: k */
    public abstract long mo3449k();

    /* JADX INFO: renamed from: l */
    public abstract float mo3450l();

    /* JADX INFO: renamed from: m */
    public abstract int mo3451m();

    /* JADX INFO: renamed from: n */
    public abstract long mo3452n();

    /* JADX INFO: renamed from: o */
    public abstract int mo3453o();

    /* JADX INFO: renamed from: p */
    public abstract long mo3454p();

    /* JADX INFO: renamed from: q */
    public abstract int mo3455q();

    /* JADX INFO: renamed from: r */
    public abstract long mo3456r();

    /* JADX INFO: renamed from: s */
    public abstract String mo3457s();

    /* JADX INFO: renamed from: t */
    public abstract String mo3458t();

    /* JADX INFO: renamed from: u */
    public abstract int mo3459u();

    /* JADX INFO: renamed from: v */
    public abstract int mo3460v();

    /* JADX INFO: renamed from: w */
    public abstract long mo3461w();

    /* JADX INFO: renamed from: x */
    public abstract boolean mo3462x(int i4);

    /* JADX INFO: renamed from: y */
    public final void m3485y() {
        boolean zMo3462x;
        do {
            int iMo3459u = mo3459u();
            if (iMo3459u == 0) {
                return;
            }
            int i4 = this.f5999a;
            if (i4 >= 100) {
                throw new C1736z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f5999a = i4 + 1;
            zMo3462x = mo3462x(iMo3459u);
            this.f5999a--;
        } while (zMo3462x);
    }
}
