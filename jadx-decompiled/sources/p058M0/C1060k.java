package p058M0;

import java.util.List;
import p045J0.EnumC0914j;
import p156j3.C2358u;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;

/* JADX INFO: renamed from: M0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1060k implements InterfaceC2658x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1071v f3946a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC0914j f3947b;

    public C1060k(C1071v c1071v, EnumC0914j enumC0914j) {
        this.f3946a = c1071v;
        this.f3947b = enumC0914j;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        this.f3946a.setParentLayoutDirection(this.f3947b);
        return interfaceC2660z.mo5110p0(0, 0, C2358u.f8137i, C1057h.f3936l);
    }
}
