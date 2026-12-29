package p212w;

import p010C.C0052h;
import p045J0.C0905a;
import p045J0.C0909e;
import p087T.AbstractC1363k;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p186q0.InterfaceC2797t;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: w.D */
/* JADX INFO: loaded from: classes.dex */
public final class C3213D extends AbstractC1363k implements InterfaceC2797t {

    /* JADX INFO: renamed from: v */
    public float f10928v;

    /* JADX INFO: renamed from: w */
    public float f10929w;

    /* JADX INFO: renamed from: x */
    public float f10930x;

    /* JADX INFO: renamed from: y */
    public float f10931y;

    /* JADX INFO: renamed from: z */
    public boolean f10932z;

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        int iMo1702K;
        int iMo1702K2;
        int iMo1702K3;
        int iM1699j;
        int iM1697h;
        int iM1698i;
        int iM1696g;
        long jM2822d;
        int i4 = 0;
        if (C0909e.m1712a(this.f10930x, Float.NaN)) {
            iMo1702K = Integer.MAX_VALUE;
        } else {
            iMo1702K = abstractC2747L.mo1702K(this.f10930x);
            if (iMo1702K < 0) {
                iMo1702K = 0;
            }
        }
        if (C0909e.m1712a(this.f10931y, Float.NaN)) {
            iMo1702K2 = Integer.MAX_VALUE;
        } else {
            iMo1702K2 = abstractC2747L.mo1702K(this.f10931y);
            if (iMo1702K2 < 0) {
                iMo1702K2 = 0;
            }
        }
        if (C0909e.m1712a(this.f10928v, Float.NaN)) {
            iMo1702K3 = 0;
        } else {
            iMo1702K3 = abstractC2747L.mo1702K(this.f10928v);
            if (iMo1702K3 > iMo1702K) {
                iMo1702K3 = iMo1702K;
            }
            if (iMo1702K3 < 0) {
                iMo1702K3 = 0;
            }
            if (iMo1702K3 == Integer.MAX_VALUE) {
                iMo1702K3 = 0;
            }
        }
        if (!C0909e.m1712a(this.f10929w, Float.NaN)) {
            int iMo1702K4 = abstractC2747L.mo1702K(this.f10929w);
            if (iMo1702K4 > iMo1702K2) {
                iMo1702K4 = iMo1702K2;
            }
            if (iMo1702K4 < 0) {
                iMo1702K4 = 0;
            }
            if (iMo1702K4 != Integer.MAX_VALUE) {
                i4 = iMo1702K4;
            }
        }
        long jM2822d2 = AbstractC1541a.m2822d(iMo1702K3, iMo1702K, i4, iMo1702K2);
        if (this.f10932z) {
            jM2822d = AbstractC1541a.m2822d(AbstractC3457a.m6059p(C0905a.m1699j(jM2822d2), C0905a.m1699j(j4), C0905a.m1697h(j4)), AbstractC3457a.m6059p(C0905a.m1697h(jM2822d2), C0905a.m1699j(j4), C0905a.m1697h(j4)), AbstractC3457a.m6059p(C0905a.m1698i(jM2822d2), C0905a.m1698i(j4), C0905a.m1696g(j4)), AbstractC3457a.m6059p(C0905a.m1696g(jM2822d2), C0905a.m1698i(j4), C0905a.m1696g(j4)));
        } else {
            if (C0909e.m1712a(this.f10928v, Float.NaN)) {
                iM1699j = C0905a.m1699j(j4);
                int iM1697h2 = C0905a.m1697h(jM2822d2);
                if (iM1699j > iM1697h2) {
                    iM1699j = iM1697h2;
                }
            } else {
                iM1699j = C0905a.m1699j(jM2822d2);
            }
            if (C0909e.m1712a(this.f10930x, Float.NaN)) {
                iM1697h = C0905a.m1697h(j4);
                int iM1699j2 = C0905a.m1699j(jM2822d2);
                if (iM1697h < iM1699j2) {
                    iM1697h = iM1699j2;
                }
            } else {
                iM1697h = C0905a.m1697h(jM2822d2);
            }
            if (C0909e.m1712a(this.f10929w, Float.NaN)) {
                iM1698i = C0905a.m1698i(j4);
                int iM1696g2 = C0905a.m1696g(jM2822d2);
                if (iM1698i > iM1696g2) {
                    iM1698i = iM1696g2;
                }
            } else {
                iM1698i = C0905a.m1698i(jM2822d2);
            }
            if (C0909e.m1712a(this.f10931y, Float.NaN)) {
                iM1696g = C0905a.m1696g(j4);
                int iM1698i2 = C0905a.m1698i(jM2822d2);
                if (iM1696g < iM1698i2) {
                    iM1696g = iM1698i2;
                }
            } else {
                iM1696g = C0905a.m1696g(jM2822d2);
            }
            jM2822d = AbstractC1541a.m2822d(iM1699j, iM1697h, iM1698i, iM1696g);
        }
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(jM2822d);
        return abstractC2747L.mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, C2358u.f8137i, new C0052h(abstractC2624GMo5123d, 8));
    }
}
