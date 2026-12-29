package p173n1;

import android.util.SparseArray;

/* JADX INFO: renamed from: n1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2571p {

    /* JADX INFO: renamed from: a */
    public final SparseArray f8832a;

    /* JADX INFO: renamed from: b */
    public C2572q f8833b;

    public C2571p(int i4) {
        this.f8832a = new SparseArray(i4);
    }

    /* JADX INFO: renamed from: a */
    public final void m4970a(C2572q c2572q, int i4, int i5) {
        int iM4971a = c2572q.m4971a(i4);
        SparseArray sparseArray = this.f8832a;
        C2571p c2571p = sparseArray == null ? null : (C2571p) sparseArray.get(iM4971a);
        if (c2571p == null) {
            c2571p = new C2571p(1);
            sparseArray.put(c2572q.m4971a(i4), c2571p);
        }
        if (i5 > i4) {
            c2571p.m4970a(c2572q, i4 + 1, i5);
        } else {
            c2571p.f8833b = c2572q;
        }
    }
}
