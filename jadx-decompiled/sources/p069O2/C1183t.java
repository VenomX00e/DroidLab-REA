package p069O2;

import p146h2.C2144c;
import p158k0.C2396o;

/* JADX INFO: renamed from: O2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1183t {

    /* JADX INFO: renamed from: a */
    public boolean f4421a;

    /* JADX INFO: renamed from: b */
    public int f4422b;

    /* JADX INFO: renamed from: c */
    public Object f4423c;

    /* JADX INFO: renamed from: d */
    public Object f4424d;

    /* JADX INFO: renamed from: a */
    public C1183t m2131a() {
        if (!(((C2396o) this.f4423c) != null)) {
            throw new IllegalArgumentException("execute parameter required");
        }
        C2144c[] c2144cArr = (C2144c[]) this.f4424d;
        boolean z4 = this.f4421a;
        int i4 = this.f4422b;
        C1183t c1183t = new C1183t();
        c1183t.f4424d = this;
        c1183t.f4423c = c2144cArr;
        boolean z5 = false;
        if (c2144cArr != null && z4) {
            z5 = true;
        }
        c1183t.f4421a = z5;
        c1183t.f4422b = i4;
        return c1183t;
    }
}
