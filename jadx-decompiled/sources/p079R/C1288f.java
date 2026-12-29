package p079R;

import p008B2.C0039g;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: R.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1288f extends AbstractC1290h {

    /* JADX INFO: renamed from: e */
    public final InterfaceC3204c f4674e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1290h f4675f;

    public C1288f(int i4, C1295m c1295m, InterfaceC3204c interfaceC3204c, AbstractC1290h abstractC1290h) {
        super(i4, c1295m);
        this.f4674e = interfaceC3204c;
        this.f4675f = abstractC1290h;
        abstractC1290h.mo2274k();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: c */
    public final void mo2267c() {
        AbstractC1290h abstractC1290h = this.f4675f;
        if (this.f4680c) {
            return;
        }
        if (this.f4679b != abstractC1290h.mo2268d()) {
            m2292a();
        }
        abstractC1290h.mo2275l();
        this.f4680c = true;
        synchronized (AbstractC1298p.f4705b) {
            int i4 = this.f4681d;
            if (i4 >= 0) {
                AbstractC1298p.m2322u(i4);
                this.f4681d = -1;
            }
        }
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: f */
    public final InterfaceC3204c mo2270f() {
        return this.f4674e;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: g */
    public final boolean mo2271g() {
        return true;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: i */
    public final InterfaceC3204c mo2273i() {
        return null;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: k */
    public final void mo2274k() {
        AbstractC1302t.m2334g();
        throw null;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: l */
    public final void mo2275l() {
        AbstractC1302t.m2334g();
        throw null;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: m */
    public final void mo2276m() {
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: n */
    public final void mo2277n(InterfaceC1307y interfaceC1307y) {
        C0039g c0039g = AbstractC1298p.f4704a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: t */
    public final AbstractC1290h mo2281t(InterfaceC3204c interfaceC3204c) {
        return new C1288f(this.f4679b, this.f4678a, AbstractC1298p.m2313l(interfaceC3204c, this.f4674e, true), this.f4675f);
    }
}
