package p079R;

import p011C0.C0058e;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: R.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1285c extends C1286d {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C1285c(int i4, C1295m c1295m) {
        InterfaceC3204c c0058e;
        synchronized (AbstractC1298p.f4705b) {
            ?? r4 = AbstractC1298p.f4711h;
            AbstractC3284h.m5898e(r4, "<this>");
            c0058e = (InterfaceC3204c) (r4.size() == 1 ? r4.get(0) : null);
            c0058e = c0058e == null ? new C0058e(7, r4) : c0058e;
        }
        super(i4, c1295m, null, c0058e);
    }

    @Override // p079R.C1286d
    /* JADX INFO: renamed from: B */
    public final C1286d mo2265B(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2) {
        return (C1286d) ((AbstractC1290h) AbstractC1298p.m2307f(new C1297o(new C1283a(interfaceC3204c, interfaceC3204c2, 0), 0)));
    }

    @Override // p079R.C1286d, p079R.AbstractC1290h
    /* JADX INFO: renamed from: c */
    public final void mo2267c() {
        synchronized (AbstractC1298p.f4705b) {
            int i4 = this.f4681d;
            if (i4 >= 0) {
                AbstractC1298p.m2322u(i4);
                this.f4681d = -1;
            }
        }
    }

    @Override // p079R.C1286d, p079R.AbstractC1290h
    /* JADX INFO: renamed from: k */
    public final void mo2274k() {
        AbstractC1302t.m2334g();
        throw null;
    }

    @Override // p079R.C1286d, p079R.AbstractC1290h
    /* JADX INFO: renamed from: l */
    public final void mo2275l() {
        AbstractC1302t.m2334g();
        throw null;
    }

    @Override // p079R.C1286d, p079R.AbstractC1290h
    /* JADX INFO: renamed from: m */
    public final void mo2276m() {
        AbstractC1298p.m2302a();
    }

    @Override // p079R.C1286d, p079R.AbstractC1290h
    /* JADX INFO: renamed from: t */
    public final AbstractC1290h mo2281t(InterfaceC3204c interfaceC3204c) {
        return (AbstractC1290h) AbstractC1298p.m2307f(new C1297o(new C1284b(interfaceC3204c, 0), 0));
    }

    @Override // p079R.C1286d
    /* JADX INFO: renamed from: v */
    public final AbstractC1302t mo2282v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
