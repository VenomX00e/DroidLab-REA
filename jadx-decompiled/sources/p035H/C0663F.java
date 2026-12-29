package p035H;

import android.view.Choreographer;
import p011C0.C0058e;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p053K3.AbstractC0994n;
import p061M3.C1090e;
import p156j3.AbstractC2350m;
import p163l0.AbstractC2517d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: H.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0663F implements InterfaceC0705a0 {

    /* JADX INFO: renamed from: i */
    public static final C0663F f2775i = new C0663F();

    /* JADX INFO: renamed from: j */
    public static final Choreographer f2776j;

    static {
        C1090e c1090e = AbstractC0557E.f2515a;
        f2776j = (Choreographer) AbstractC0624y.m1218u(AbstractC0994n.f3799a.f2716n, new C0659D(2, null));
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4921n(this, interfaceC2546g);
    }

    @Override // p035H.InterfaceC0705a0
    /* JADX INFO: renamed from: g */
    public final Object mo1285g(InterfaceC3204c interfaceC3204c, InterfaceC2542c interfaceC2542c) {
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(interfaceC2542c));
        c0590g.m1181r();
        ChoreographerFrameCallbackC0661E choreographerFrameCallbackC0661E = new ChoreographerFrameCallbackC0661E(c0590g, interfaceC3204c);
        f2776j.postFrameCallback(choreographerFrameCallbackC0661E);
        c0590g.m1183t(new C0058e(2, choreographerFrameCallbackC0661E));
        return c0590g.m1180q();
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        return interfaceC3206e.mo63f(obj, this);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        return AbstractC2517d.m4923p(this, interfaceC2547h);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4919l(this, interfaceC2546g);
    }
}
