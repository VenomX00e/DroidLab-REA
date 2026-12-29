package p079R;

import p035H.C0713d;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: R.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1282E extends AbstractC1290h {

    /* JADX INFO: renamed from: e */
    public final AbstractC1290h f4653e;

    /* JADX INFO: renamed from: f */
    public final boolean f4654f;

    /* JADX INFO: renamed from: g */
    public InterfaceC3204c f4655g;

    /* JADX INFO: renamed from: h */
    public final long f4656h;

    public C1282E(AbstractC1290h abstractC1290h, InterfaceC3204c interfaceC3204c, boolean z4) {
        InterfaceC3204c interfaceC3204cMo2270f;
        super(0, C1295m.f4694m);
        this.f4653e = abstractC1290h;
        this.f4654f = z4;
        this.f4655g = AbstractC1298p.m2313l(interfaceC3204c, (abstractC1290h == null || (interfaceC3204cMo2270f = abstractC1290h.mo2270f()) == null) ? ((C1285c) AbstractC1298p.f4712i.get()).f4663e : interfaceC3204cMo2270f, false);
        this.f4656h = C0713d.m1404x();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: c */
    public final void mo2267c() {
        AbstractC1290h abstractC1290h;
        this.f4680c = true;
        if (!this.f4654f || (abstractC1290h = this.f4653e) == null) {
            return;
        }
        abstractC1290h.mo2267c();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: d */
    public final int mo2268d() {
        return m2285u().mo2268d();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: e */
    public final C1295m mo2269e() {
        return m2285u().mo2269e();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: f */
    public final InterfaceC3204c mo2270f() {
        return this.f4655g;
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: g */
    public final boolean mo2271g() {
        return m2285u().mo2271g();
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
        m2285u().mo2276m();
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: n */
    public final void mo2277n(InterfaceC1307y interfaceC1307y) {
        m2285u().mo2277n(interfaceC1307y);
    }

    @Override // p079R.AbstractC1290h
    /* JADX INFO: renamed from: t */
    public final AbstractC1290h mo2281t(InterfaceC3204c interfaceC3204c) {
        return AbstractC1298p.m2309h(m2285u().mo2281t(null), AbstractC1298p.m2313l(interfaceC3204c, this.f4655g, true), true);
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC1290h m2285u() {
        AbstractC1290h abstractC1290h = this.f4653e;
        return abstractC1290h == null ? (AbstractC1290h) AbstractC1298p.f4712i.get() : abstractC1290h;
    }
}
