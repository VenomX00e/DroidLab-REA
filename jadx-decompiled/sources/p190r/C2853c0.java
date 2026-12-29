package p190r;

import p035H.AbstractC0707b;
import p035H.C0684P0;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0728j0;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;
import p079R.AbstractC1298p;
import p079R.C1301s;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2853c0 implements InterfaceC0706a1 {

    /* JADX INFO: renamed from: i */
    public final C2871l0 f9741i;

    /* JADX INFO: renamed from: j */
    public final C0732l0 f9742j;

    /* JADX INFO: renamed from: k */
    public final C0732l0 f9743k;

    /* JADX INFO: renamed from: l */
    public final C0732l0 f9744l;

    /* JADX INFO: renamed from: m */
    public final C0732l0 f9745m;

    /* JADX INFO: renamed from: n */
    public final C0724h0 f9746n;

    /* JADX INFO: renamed from: o */
    public boolean f9747o;

    /* JADX INFO: renamed from: p */
    public final C0732l0 f9748p;

    /* JADX INFO: renamed from: q */
    public AbstractC2882r f9749q;

    /* JADX INFO: renamed from: r */
    public final C0728j0 f9750r;

    /* JADX INFO: renamed from: s */
    public boolean f9751s;

    /* JADX INFO: renamed from: t */
    public final C2838P f9752t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ C2861g0 f9753u;

    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, java.util.Map] */
    public C2853c0(C2861g0 c2861g0, Object obj, AbstractC2882r abstractC2882r, C2871l0 c2871l0) {
        this.f9753u = c2861g0;
        this.f9741i = c2871l0;
        C0702Z c0702z = C0702Z.f2914n;
        C0732l0 c0732l0M1369G = C0713d.m1369G(obj, c0702z);
        this.f9742j = c0732l0M1369G;
        Object objMo64h = null;
        C0732l0 c0732l0M1369G2 = C0713d.m1369G(AbstractC2854d.m5486m(7, null), c0702z);
        this.f9743k = c0732l0M1369G2;
        this.f9744l = C0713d.m1369G(new C2845X((InterfaceC2890z) c0732l0M1369G2.getValue(), c2871l0, obj, c0732l0M1369G.getValue(), abstractC2882r), c0702z);
        this.f9745m = C0713d.m1369G(Boolean.TRUE, c0702z);
        this.f9746n = C0713d.m1367E(-1.0f);
        this.f9748p = C0713d.m1369G(obj, c0702z);
        this.f9749q = abstractC2882r;
        long jMo5460c = m5470b().mo5460c();
        int i4 = AbstractC0707b.f2923b;
        this.f9750r = new C0728j0(jMo5460c);
        Float f = (Float) AbstractC2881q0.f9859a.get(c2871l0);
        if (f != null) {
            float fFloatValue = f.floatValue();
            AbstractC2882r abstractC2882r2 = (AbstractC2882r) c2871l0.f9829a.mo64h(obj);
            int iMo5512b = abstractC2882r2.mo5512b();
            for (int i5 = 0; i5 < iMo5512b; i5++) {
                abstractC2882r2.mo5515e(fFloatValue, i5);
            }
            objMo64h = this.f9741i.f9830b.mo64h(abstractC2882r2);
        }
        this.f9752t = AbstractC2854d.m5486m(3, objMo64h);
    }

    /* JADX INFO: renamed from: b */
    public final C2845X m5470b() {
        return (C2845X) this.f9744l.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m5471c() {
        if (this.f9746n.m1410g() == -1.0f) {
            this.f9751s = true;
            boolean zM5894a = AbstractC3284h.m5894a(m5470b().f9706c, m5470b().f9707d);
            C0732l0 c0732l0 = this.f9748p;
            if (zM5894a) {
                c0732l0.setValue(m5470b().f9706c);
            } else {
                c0732l0.setValue(m5470b().mo5459b(0L));
                this.f9749q = m5470b().mo5463f(0L);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5472d(Object obj, boolean z4) {
        C2861g0 c2861g0 = this.f9753u;
        C0732l0 c0732l0 = c2861g0.f9788h;
        C0732l0 c0732l1 = this.f9742j;
        boolean zM5894a = AbstractC3284h.m5894a(null, c0732l1.getValue());
        C0728j0 c0728j0 = this.f9750r;
        C0732l0 c0732l2 = this.f9744l;
        InterfaceC2890z interfaceC2890z = this.f9752t;
        if (zM5894a) {
            c0732l2.setValue(new C2845X(interfaceC2890z, this.f9741i, obj, obj, this.f9749q.mo5513c()));
            this.f9747o = true;
            c0728j0.m1414g(m5470b().mo5460c());
            return;
        }
        C0732l0 c0732l3 = this.f9743k;
        if (!z4 || this.f9751s || (((InterfaceC2890z) c0732l3.getValue()) instanceof C2838P)) {
            interfaceC2890z = (InterfaceC2890z) c0732l3.getValue();
        }
        c0732l2.setValue(new C2845X(c2861g0.m5494d() <= 0 ? interfaceC2890z : new C2839Q(interfaceC2890z, c2861g0.m5494d()), this.f9741i, obj, c0732l1.getValue(), this.f9749q));
        c0728j0.m1414g(m5470b().mo5460c());
        this.f9747o = false;
        c0732l0.setValue(Boolean.TRUE);
        if (c2861g0.m5496f()) {
            C1301s c1301s = c2861g0.f9789i;
            int size = c1301s.size();
            long jMax = 0;
            for (int i4 = 0; i4 < size; i4++) {
                C2853c0 c2853c0 = (C2853c0) c1301s.get(i4);
                C0728j0 c0728j1 = c2853c0.f9750r;
                jMax = Math.max(jMax, ((C0684P0) AbstractC1298p.m2321t(c0728j1.f2955j, c0728j1)).f2861c);
                c2853c0.m5471c();
            }
            c0732l0.setValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5473e(Object obj, Object obj2, InterfaceC2890z interfaceC2890z) {
        this.f9742j.setValue(obj2);
        this.f9743k.setValue(interfaceC2890z);
        if (AbstractC3284h.m5894a(m5470b().f9707d, obj) && AbstractC3284h.m5894a(m5470b().f9706c, obj2)) {
            return;
        }
        m5472d(obj, false);
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        return this.f9748p.getValue();
    }

    public final String toString() {
        return "current value: " + this.f9748p.getValue() + ", target: " + this.f9742j.getValue() + ", spec: " + ((InterfaceC2890z) this.f9743k.getValue());
    }
}
