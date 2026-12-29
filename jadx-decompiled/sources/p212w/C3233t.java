package p212w;

import p010C.C0052h;
import p045J0.C0905a;
import p087T.AbstractC1363k;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p186q0.InterfaceC2797t;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: w.t */
/* JADX INFO: loaded from: classes.dex */
public final class C3233t extends AbstractC1363k implements InterfaceC2797t {

    /* JADX INFO: renamed from: v */
    public int f10977v;

    /* JADX INFO: renamed from: w */
    public float f10978w;

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        int iM1699j;
        int iM1697h;
        int iM1696g;
        int iM6059p;
        if (!C0905a.m1693d(j4) || this.f10977v == 1) {
            iM1699j = C0905a.m1699j(j4);
            iM1697h = C0905a.m1697h(j4);
        } else {
            iM1699j = AbstractC3457a.m6059p(Math.round(C0905a.m1697h(j4) * this.f10978w), C0905a.m1699j(j4), C0905a.m1697h(j4));
            iM1697h = iM1699j;
        }
        if (!C0905a.m1692c(j4) || this.f10977v == 2) {
            int iM1698i = C0905a.m1698i(j4);
            iM1696g = C0905a.m1696g(j4);
            iM6059p = iM1698i;
        } else {
            iM6059p = AbstractC3457a.m6059p(Math.round(C0905a.m1696g(j4) * this.f10978w), C0905a.m1698i(j4), C0905a.m1696g(j4));
            iM1696g = iM6059p;
        }
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(AbstractC1541a.m2822d(iM1699j, iM1697h, iM6059p, iM1696g));
        return abstractC2747L.mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, C2358u.f8137i, new C0052h(abstractC2624GMo5123d, 7));
    }
}
