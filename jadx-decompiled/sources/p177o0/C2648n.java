package p177o0;

import java.util.Map;
import p186q0.C2736A;
import p186q0.C2791p;
import p186q0.C2793q;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: o0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2648n implements InterfaceC2659y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f9027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f9028c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2649o f9029d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2654t f9030e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC3204c f9031f;

    public C2648n(int i4, int i5, Map map, C2649o c2649o, C2654t c2654t, InterfaceC3204c interfaceC3204c) {
        this.f9026a = i4;
        this.f9027b = i5;
        this.f9028c = map;
        this.f9029d = c2649o;
        this.f9030e = c2654t;
        this.f9031f = interfaceC3204c;
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: b */
    public final Map mo5112b() {
        return this.f9028c;
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: c */
    public final void mo5113c() {
        C2791p c2791p;
        C2736A c2736a = this.f9030e.f9045i;
        boolean zMo5109o = this.f9029d.mo5109o();
        InterfaceC3204c interfaceC3204c = this.f9031f;
        if (!zMo5109o || (c2791p = ((C2793q) c2736a.f9309C.f3043c).f9563Q) == null) {
            interfaceC3204c.mo64h(((C2793q) c2736a.f9309C.f3043c).f9429p);
        } else {
            interfaceC3204c.mo64h(c2791p.f9429p);
        }
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: d */
    public final InterfaceC3204c mo5114d() {
        return null;
    }

    @Override // p177o0.InterfaceC2659y
    public final int getHeight() {
        return this.f9027b;
    }

    @Override // p177o0.InterfaceC2659y
    public final int getWidth() {
        return this.f9026a;
    }
}
