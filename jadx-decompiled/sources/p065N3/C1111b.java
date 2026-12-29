package p065N3;

import p028F2.C0510e0;
import p029F3.C0590g;
import p029F3.InterfaceC0588f;
import p029F3.InterfaceC0621v0;
import p053K3.AbstractC0998r;
import p053K3.C1000t;
import p152i3.C2246m;
import p171m3.InterfaceC2547h;
import p211v3.InterfaceC3207f;

/* JADX INFO: renamed from: N3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1111b implements InterfaceC0588f, InterfaceC0621v0 {

    /* JADX INFO: renamed from: i */
    public final C0590g f4115i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1112c f4116j;

    public C1111b(C1112c c1112c, C0590g c0590g) {
        this.f4116j = c1112c;
        this.f4115i = c0590g;
    }

    @Override // p029F3.InterfaceC0621v0
    /* JADX INFO: renamed from: a */
    public final void mo1173a(AbstractC0998r abstractC0998r, int i4) {
        this.f4115i.mo1173a(abstractC0998r, i4);
    }

    @Override // p029F3.InterfaceC0588f
    /* JADX INFO: renamed from: e */
    public final C1000t mo1165e(Object obj, InterfaceC3207f interfaceC3207f) {
        C1112c c1112c = this.f4116j;
        C0510e0 c0510e0 = new C0510e0(c1112c, this);
        C1000t c1000tMo1165e = this.f4115i.mo1165e((C2246m) obj, c0510e0);
        if (c1000tMo1165e != null) {
            C1112c.f4117g.set(c1112c, null);
        }
        return c1000tMo1165e;
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return this.f4115i.f2565m;
    }

    @Override // p029F3.InterfaceC0588f
    /* JADX INFO: renamed from: l */
    public final boolean mo1166l(Throwable th) {
        return this.f4115i.mo1166l(th);
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        this.f4115i.resumeWith(obj);
    }

    @Override // p029F3.InterfaceC0588f
    /* JADX INFO: renamed from: v */
    public final void mo1167v(Object obj) {
        this.f4115i.mo1167v(obj);
    }
}
