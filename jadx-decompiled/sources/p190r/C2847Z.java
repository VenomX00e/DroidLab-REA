package p190r;

import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C2847Z {

    /* JADX INFO: renamed from: a */
    public final C2871l0 f9717a;

    /* JADX INFO: renamed from: b */
    public final C0732l0 f9718b = C0713d.m1369G(null, C0702Z.f2914n);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2861g0 f9719c;

    public C2847Z(C2861g0 c2861g0, C2871l0 c2871l0, String str) {
        this.f9719c = c2861g0;
        this.f9717a = c2871l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final C2846Y m5465a(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2) {
        C0732l0 c0732l0 = this.f9718b;
        C2846Y c2846y = (C2846Y) c0732l0.getValue();
        C2861g0 c2861g0 = this.f9719c;
        if (c2846y == null) {
            Object objMo64h = interfaceC3204c2.mo64h(c2861g0.m5492b());
            Object objMo64h2 = interfaceC3204c2.mo64h(c2861g0.m5492b());
            C2871l0 c2871l0 = this.f9717a;
            AbstractC2882r abstractC2882r = (AbstractC2882r) c2871l0.f9829a.mo64h(objMo64h2);
            abstractC2882r.mo5514d();
            C2853c0 c2853c0 = new C2853c0(c2861g0, objMo64h, abstractC2882r, c2871l0);
            c2846y = new C2846Y(this, c2853c0, interfaceC3204c, interfaceC3204c2);
            c0732l0.setValue(c2846y);
            c2861g0.f9789i.add(c2853c0);
        }
        c2846y.f9715k = (AbstractC3285i) interfaceC3204c2;
        c2846y.f9714j = interfaceC3204c;
        c2846y.m5464b(c2861g0.m5495e());
        return c2846y;
    }
}
