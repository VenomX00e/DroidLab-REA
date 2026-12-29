package p000A;

import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p107Z.C1507d;
import p107Z.C1508e;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1545D;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.InterfaceC1552K;
import p190r.AbstractC2864i;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: A.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0003d implements InterfaceC1552K {

    /* JADX INFO: renamed from: i */
    public final InterfaceC0000a f2i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC0000a f3j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC0000a f4k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC0000a f5l;

    public C0003d(InterfaceC0000a interfaceC0000a, InterfaceC0000a interfaceC0000a2, InterfaceC0000a interfaceC0000a3, InterfaceC0000a interfaceC0000a4) {
        this.f2i = interfaceC0000a;
        this.f3j = interfaceC0000a2;
        this.f4k = interfaceC0000a3;
        this.f5l = interfaceC0000a4;
    }

    @Override // p112a0.InterfaceC1552K
    /* JADX INFO: renamed from: d */
    public final AbstractC1545D mo1d(long j4, EnumC0914j enumC0914j, InterfaceC0906b interfaceC0906b) {
        float fMo0a = this.f2i.mo0a(j4, interfaceC0906b);
        float fMo0a2 = this.f3j.mo0a(j4, interfaceC0906b);
        float fMo0a3 = this.f4k.mo0a(j4, interfaceC0906b);
        float fMo0a4 = this.f5l.mo0a(j4, interfaceC0906b);
        float fM2738c = C1509f.m2738c(j4);
        float f = fMo0a + fMo0a4;
        if (f > fM2738c) {
            float f4 = fM2738c / f;
            fMo0a *= f4;
            fMo0a4 *= f4;
        }
        float f5 = fMo0a2 + fMo0a3;
        if (f5 > fM2738c) {
            float f6 = fM2738c / f5;
            fMo0a2 *= f6;
            fMo0a3 *= f6;
        }
        if (fMo0a < 0.0f || fMo0a2 < 0.0f || fMo0a3 < 0.0f || fMo0a4 < 0.0f) {
            StringBuilder sbM5505c = AbstractC2864i.m5505c("Corner size in Px can't be negative(topStart = ", fMo0a, ", topEnd = ", fMo0a2, ", bottomEnd = ");
            sbM5505c.append(fMo0a3);
            sbM5505c.append(", bottomStart = ");
            sbM5505c.append(fMo0a4);
            sbM5505c.append(")!");
            throw new IllegalArgumentException(sbM5505c.toString().toString());
        }
        if (fMo0a + fMo0a2 + fMo0a3 + fMo0a4 == 0.0f) {
            return new C1543B(AbstractC3457a.m6046h(0L, j4));
        }
        C1507d c1507dM6046h = AbstractC3457a.m6046h(0L, j4);
        EnumC0914j enumC0914j2 = EnumC0914j.f3546i;
        float f7 = enumC0914j == enumC0914j2 ? fMo0a : fMo0a2;
        long jM2825f = AbstractC1541a.m2825f(f7, f7);
        if (enumC0914j == enumC0914j2) {
            fMo0a = fMo0a2;
        }
        long jM2825f2 = AbstractC1541a.m2825f(fMo0a, fMo0a);
        float f8 = enumC0914j == enumC0914j2 ? fMo0a3 : fMo0a4;
        long jM2825f3 = AbstractC1541a.m2825f(f8, f8);
        if (enumC0914j != enumC0914j2) {
            fMo0a4 = fMo0a3;
        }
        return new C1544C(new C1508e(c1507dM6046h.f5256a, c1507dM6046h.f5257b, c1507dM6046h.f5258c, c1507dM6046h.f5259d, jM2825f, jM2825f2, jM2825f3, AbstractC1541a.m2825f(fMo0a4, fMo0a4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0003d)) {
            return false;
        }
        C0003d c0003d = (C0003d) obj;
        return AbstractC3284h.m5894a(this.f2i, c0003d.f2i) && AbstractC3284h.m5894a(this.f3j, c0003d.f3j) && AbstractC3284h.m5894a(this.f4k, c0003d.f4k) && AbstractC3284h.m5894a(this.f5l, c0003d.f5l);
    }

    public final int hashCode() {
        return this.f5l.hashCode() + ((this.f4k.hashCode() + ((this.f3j.hashCode() + (this.f2i.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f2i + ", topEnd = " + this.f3j + ", bottomEnd = " + this.f4k + ", bottomStart = " + this.f5l + ')';
    }
}
