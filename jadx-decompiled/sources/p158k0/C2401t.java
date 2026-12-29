package p158k0;

import p029F3.C0590g;
import p045J0.InterfaceC0906b;
import p156j3.AbstractC2350m;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.AbstractC2664a;

/* JADX INFO: renamed from: k0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2401t implements InterfaceC0906b, InterfaceC2542c {

    /* JADX INFO: renamed from: i */
    public final C0590g f8339i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2403v f8340j;

    /* JADX INFO: renamed from: k */
    public C0590g f8341k;

    /* JADX INFO: renamed from: l */
    public EnumC2389h f8342l = EnumC2389h.f8301j;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2403v f8343m;

    public C2401t(C2403v c2403v, C0590g c0590g) {
        this.f8343m = c2403v;
        this.f8339i = c0590g;
        this.f8340j = c2403v;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: E */
    public final float mo1701E(long j4) {
        return this.f8340j.mo1701E(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: K */
    public final int mo1702K(float f) {
        return this.f8340j.mo1702K(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: S */
    public final long mo1703S(long j4) {
        return this.f8340j.mo1703S(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: Z */
    public final float mo1704Z(long j4) {
        return this.f8340j.mo1704Z(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f8340j.mo1705a();
    }

    /* JADX INFO: renamed from: b */
    public final Object m4723b(EnumC2389h enumC2389h, AbstractC2664a abstractC2664a) {
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(abstractC2664a));
        c0590g.m1181r();
        this.f8342l = enumC2389h;
        this.f8341k = c0590g;
        return c0590g.m1180q();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: d0 */
    public final long mo1706d0(float f) {
        return this.f8340j.mo1706d0(f);
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return C2548i.f8781i;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f8340j.mo1707k();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k0 */
    public final float mo1708k0(int i4) {
        return this.f8340j.mo1708k0(i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: m0 */
    public final float mo1709m0(float f) {
        return f / this.f8340j.mo1705a();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: p */
    public final long mo1710p(float f) {
        return this.f8340j.mo1710p(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: r */
    public final float mo1711r(float f) {
        return this.f8340j.mo1705a() * f;
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        C2403v c2403v = this.f8343m;
        synchronized (c2403v.f8346A) {
            c2403v.f8346A.m1686n(this);
        }
        this.f8339i.resumeWith(obj);
    }
}
