package p212w;

import java.util.List;
import p045J0.C0905a;
import p156j3.C2358u;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;

/* JADX INFO: renamed from: w.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3224k implements InterfaceC2658x {

    /* JADX INFO: renamed from: b */
    public static final C3224k f10950b = new C3224k(0);

    /* JADX INFO: renamed from: c */
    public static final C3224k f10951c = new C3224k(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10952a;

    public /* synthetic */ C3224k(int i4) {
        this.f10952a = i4;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        switch (this.f10952a) {
            case 0:
                return interfaceC2660z.mo5110p0(C0905a.m1699j(j4), C0905a.m1698i(j4), C2358u.f8137i, C3223j.f10946k);
            default:
                return interfaceC2660z.mo5110p0(C0905a.m1695f(j4) ? C0905a.m1697h(j4) : 0, C0905a.m1694e(j4) ? C0905a.m1696g(j4) : 0, C2358u.f8137i, C3223j.f10948m);
        }
    }
}
