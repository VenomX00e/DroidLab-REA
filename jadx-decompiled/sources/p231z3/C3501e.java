package p231z3;

import java.io.Serializable;

/* JADX INFO: renamed from: z3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3501e extends AbstractC3500d implements Serializable {

    /* JADX INFO: renamed from: j */
    public int f11822j;

    /* JADX INFO: renamed from: k */
    public int f11823k;

    /* JADX INFO: renamed from: l */
    public int f11824l;

    /* JADX INFO: renamed from: m */
    public int f11825m;

    /* JADX INFO: renamed from: n */
    public int f11826n;

    /* JADX INFO: renamed from: o */
    public int f11827o;

    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: a */
    public final int mo6121a(int i4) {
        return ((-i4) >> 31) & (mo6124d() >>> (32 - i4));
    }

    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: d */
    public final int mo6124d() {
        int i4 = this.f11822j;
        int i5 = i4 ^ (i4 >>> 2);
        this.f11822j = this.f11823k;
        this.f11823k = this.f11824l;
        this.f11824l = this.f11825m;
        int i6 = this.f11826n;
        this.f11825m = i6;
        int i7 = ((i5 ^ (i5 << 1)) ^ i6) ^ (i6 << 4);
        this.f11826n = i7;
        int i8 = this.f11827o + 362437;
        this.f11827o = i8;
        return i7 + i8;
    }
}
