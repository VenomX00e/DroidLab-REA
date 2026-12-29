package com.google.android.gms.internal.play_billing;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.M0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1895M0 implements InterfaceC1904R0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1943h0 f6585a;

    /* JADX INFO: renamed from: b */
    public final C1979t0 f6586b;

    public C1895M0(C1979t0 c1979t0, AbstractC1943h0 abstractC1943h0) {
        C1979t0 c1979t1 = AbstractC1970q0.f6694a;
        this.f6586b = c1979t0;
        this.f6585a = abstractC1943h0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: a */
    public final void mo3849a(Object obj) {
        this.f6586b.getClass();
        C1912V0 c1912v0 = ((AbstractC1985v0) obj).zzc;
        if (c1912v0.f6625e) {
            c1912v0.f6625e = false;
        }
        C1979t0 c1979t0 = AbstractC1970q0.f6694a;
        throw AbstractC2864i.m5504b(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: b */
    public final void mo3850b(Object obj, Object obj2) {
        AbstractC1906S0.m3892p(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: c */
    public final void mo3851c(Object obj, C1879G0 c1879g0) {
        throw AbstractC2864i.m5504b(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: d */
    public final int mo3852d(AbstractC1985v0 abstractC1985v0) {
        return abstractC1985v0.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: e */
    public final AbstractC1985v0 mo3853e() {
        AbstractC1943h0 abstractC1943h0 = this.f6585a;
        return abstractC1943h0 instanceof AbstractC1985v0 ? (AbstractC1985v0) ((AbstractC1985v0) abstractC1943h0).mo3806d(4) : ((AbstractC1982u0) ((AbstractC1985v0) abstractC1943h0).mo3806d(5)).m4046b();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: f */
    public final int mo3854f(AbstractC1943h0 abstractC1943h0) {
        C1912V0 c1912v0 = ((AbstractC1985v0) abstractC1943h0).zzc;
        int i4 = c1912v0.f6624d;
        if (i4 != -1) {
            return i4;
        }
        int iM2659i = 0;
        for (int i5 = 0; i5 < c1912v0.f6621a; i5++) {
            int i6 = c1912v0.f6622b[i5] >>> 3;
            C1961n0 c1961n0 = (C1961n0) c1912v0.f6623c[i5];
            int iM4017W = C1964o0.m4017W(8);
            int iM4017W2 = C1964o0.m4017W(i6) + C1964o0.m4017W(16);
            int iM4017W3 = C1964o0.m4017W(24);
            int iMo4000d = c1961n0.mo4000d();
            iM2659i += iM4017W + iM4017W + iM4017W2 + AbstractC1489d.m2659i(iMo4000d, iMo4000d, iM4017W3);
        }
        c1912v0.f6624d = iM2659i;
        return iM2659i;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: g */
    public final void mo3855g(Object obj, byte[] bArr, int i4, int i5, C1952k0 c1952k0) {
        AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) obj;
        if (abstractC1985v0.zzc == C1912V0.f6620f) {
            abstractC1985v0.zzc = C1912V0.m3904b();
        }
        throw AbstractC2864i.m5504b(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: h */
    public final boolean mo3856h(Object obj) {
        throw AbstractC2864i.m5504b(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1904R0
    /* JADX INFO: renamed from: i */
    public final boolean mo3857i(AbstractC1985v0 abstractC1985v0, AbstractC1985v0 abstractC1985v1) {
        return abstractC1985v0.zzc.equals(abstractC1985v1.zzc);
    }
}
