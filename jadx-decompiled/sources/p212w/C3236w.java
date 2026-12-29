package p212w;

import p075Q.C1251h;
import p087T.AbstractC1363k;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p186q0.InterfaceC2797t;

/* JADX INFO: renamed from: w.w */
/* JADX INFO: loaded from: classes.dex */
public final class C3236w extends AbstractC1363k implements InterfaceC2797t {

    /* JADX INFO: renamed from: v */
    public float f10983v;

    /* JADX INFO: renamed from: w */
    public float f10984w;

    /* JADX INFO: renamed from: x */
    public float f10985x;

    /* JADX INFO: renamed from: y */
    public float f10986y;

    /* JADX INFO: renamed from: z */
    public boolean f10987z;

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        int iMo1702K = abstractC2747L.mo1702K(this.f10985x) + abstractC2747L.mo1702K(this.f10983v);
        int iMo1702K2 = abstractC2747L.mo1702K(this.f10986y) + abstractC2747L.mo1702K(this.f10984w);
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(AbstractC1541a.m2809O(j4, -iMo1702K, -iMo1702K2));
        return abstractC2747L.mo5110p0(AbstractC1541a.m2841x(j4, abstractC2624GMo5123d.f8985i + iMo1702K), AbstractC1541a.m2840w(j4, abstractC2624GMo5123d.f8986j + iMo1702K2), C2358u.f8137i, new C1251h(this, abstractC2624GMo5123d, abstractC2747L, 10));
    }
}
