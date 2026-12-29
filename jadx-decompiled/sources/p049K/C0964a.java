package p049K;

import java.util.List;
import p054L.AbstractC1006c;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2342e;

/* JADX INFO: renamed from: K.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0964a extends AbstractC2342e {

    /* JADX INFO: renamed from: i */
    public final AbstractC1006c f3711i;

    /* JADX INFO: renamed from: j */
    public final int f3712j;

    /* JADX INFO: renamed from: k */
    public final int f3713k;

    public C0964a(AbstractC1006c abstractC1006c, int i4, int i5) {
        this.f3711i = abstractC1006c;
        this.f3712j = i4;
        AbstractC1312d.m2381i(i4, i5, abstractC1006c.mo1002b());
        this.f3713k = i5 - i4;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        return this.f3713k;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC1312d.m2379g(i4, this.f3713k);
        return this.f3711i.get(this.f3712j + i4);
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final List subList(int i4, int i5) {
        AbstractC1312d.m2381i(i4, i5, this.f3713k);
        int i6 = this.f3712j;
        return new C0964a(this.f3711i, i4 + i6, i6 + i5);
    }
}
