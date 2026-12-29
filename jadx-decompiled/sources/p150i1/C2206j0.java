package p150i1;

import p163l0.AbstractC2517d;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: i1.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2206j0 implements InterfaceC2545f {

    /* JADX INFO: renamed from: i */
    public final C2206j0 f7604i;

    /* JADX INFO: renamed from: j */
    public final C2173L f7605j;

    public C2206j0(C2206j0 c2206j0, C2173L c2173l) {
        this.f7604i = c2206j0;
        this.f7605j = c2173l;
    }

    /* JADX INFO: renamed from: d */
    public final void m4395d(C2173L c2173l) {
        if (this.f7605j == c2173l) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C2206j0 c2206j0 = this.f7604i;
        if (c2206j0 != null) {
            c2206j0.m4395d(c2173l);
        }
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        return AbstractC2517d.m4921n(this, interfaceC2546g);
    }

    @Override // p171m3.InterfaceC2545f
    public final InterfaceC2546g getKey() {
        return C2204i0.f7595i;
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
