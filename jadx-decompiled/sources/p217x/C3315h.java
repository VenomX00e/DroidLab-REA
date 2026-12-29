package p217x;

import p106Y2.AbstractC1489d;
import p110Z2.C1522a;

/* JADX INFO: renamed from: x.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3315h {

    /* JADX INFO: renamed from: a */
    public final int f11209a;

    /* JADX INFO: renamed from: b */
    public final int f11210b;

    /* JADX INFO: renamed from: c */
    public final C1522a f11211c;

    public C3315h(int i4, int i5, C1522a c1522a) {
        this.f11209a = i4;
        this.f11210b = i5;
        this.f11211c = c1522a;
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "startIndex should be >= 0, but was ").toString());
        }
        if (i5 <= 0) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i5, "size should be >0, but was ").toString());
        }
    }
}
