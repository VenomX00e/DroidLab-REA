package p156j3;

import java.util.List;
import java.util.RandomAccess;
import p005B.AbstractC0025a;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: j3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2341d extends AbstractC2342e implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public final AbstractC2342e f8126i;

    /* JADX INFO: renamed from: j */
    public final int f8127j;

    /* JADX INFO: renamed from: k */
    public final int f8128k;

    public C2341d(AbstractC2342e abstractC2342e, int i4, int i5) {
        this.f8126i = abstractC2342e;
        this.f8127j = i4;
        AbstractC2686a.m5196k(i4, i5, abstractC2342e.mo1002b());
        this.f8128k = i5 - i4;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        return this.f8128k;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int i5 = this.f8128k;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return this.f8126i.get(this.f8127j + i4);
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final List subList(int i4, int i5) {
        AbstractC2686a.m5196k(i4, i5, this.f8128k);
        int i6 = this.f8127j;
        return new C2341d(this.f8126i, i4 + i6, i6 + i5);
    }
}
