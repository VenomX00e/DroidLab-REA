package p020E;

import p045J0.C0905a;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2660z;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: E.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0396e extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public static final C0396e f1925j = new C0396e(3);

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        InterfaceC2660z interfaceC2660z = (InterfaceC2660z) obj;
        long j4 = ((C0905a) obj3).f3531a;
        int iMo1702K = interfaceC2660z.mo1702K(AbstractC0401j.f1942a);
        int i4 = iMo1702K * 2;
        AbstractC2624G abstractC2624GMo5123d = ((InterfaceC2657w) obj2).mo5123d(AbstractC1541a.m2809O(j4, 0, i4));
        int i5 = abstractC2624GMo5123d.f8986j - i4;
        return interfaceC2660z.mo5110p0(abstractC2624GMo5123d.f8985i, i5, C2358u.f8137i, new C0395d(abstractC2624GMo5123d, iMo1702K));
    }
}
