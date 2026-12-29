package p177o0;

import java.util.List;
import p045J0.C0905a;
import p186q0.AbstractC2802y;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: o0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2651q extends AbstractC2802y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2654t f9041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3206e f9042b;

    public C2651q(C2654t c2654t, InterfaceC3206e interfaceC3206e) {
        this.f9041a = c2654t;
        this.f9042b = interfaceC3206e;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        C2654t c2654t = this.f9041a;
        C2649o c2649o = c2654t.f9052p;
        c2649o.f9032i = interfaceC2660z.getLayoutDirection();
        c2649o.f9033j = interfaceC2660z.mo1705a();
        c2649o.f9034k = interfaceC2660z.mo1707k();
        boolean zMo5109o = interfaceC2660z.mo5109o();
        InterfaceC3206e interfaceC3206e = this.f9042b;
        if (zMo5109o || c2654t.f9045i.f9322k == null) {
            c2654t.f9048l = 0;
            InterfaceC2659y interfaceC2659y = (InterfaceC2659y) interfaceC3206e.mo63f(c2649o, new C0905a(j4));
            return new C2650p(interfaceC2659y, c2654t, c2654t.f9048l, interfaceC2659y, 1);
        }
        c2654t.f9049m = 0;
        InterfaceC2659y interfaceC2659y2 = (InterfaceC2659y) interfaceC3206e.mo63f(c2654t.f9053q, new C0905a(j4));
        return new C2650p(interfaceC2659y2, c2654t, c2654t.f9049m, interfaceC2659y2, 0);
    }
}
