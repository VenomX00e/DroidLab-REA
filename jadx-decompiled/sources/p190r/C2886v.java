package p190r;

import p023E2.C0417j;
import p052K2.C0979e;
import p158k0.C2396o;
import p185q.AbstractC2699K;
import p185q.AbstractC2711b;
import p185q.C2698J;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2886v implements InterfaceC2862h {

    /* JADX INFO: renamed from: a */
    public final C0417j f9867a;

    /* JADX INFO: renamed from: b */
    public final C2871l0 f9868b;

    /* JADX INFO: renamed from: c */
    public final Object f9869c;

    /* JADX INFO: renamed from: d */
    public final AbstractC2882r f9870d;

    /* JADX INFO: renamed from: e */
    public final AbstractC2882r f9871e;

    /* JADX INFO: renamed from: f */
    public final AbstractC2882r f9872f;

    /* JADX INFO: renamed from: g */
    public final Object f9873g;

    /* JADX INFO: renamed from: h */
    public final long f9874h;

    public C2886v(C2887w c2887w, C2871l0 c2871l0, Object obj, AbstractC2882r abstractC2882r) {
        C0417j c0417j = new C0417j(c2887w.f9875a);
        this.f9867a = c0417j;
        this.f9868b = c2871l0;
        this.f9869c = obj;
        AbstractC2882r abstractC2882r2 = (AbstractC2882r) c2871l0.f9829a.mo64h(obj);
        this.f9870d = abstractC2882r2;
        this.f9871e = AbstractC2854d.m5480g(abstractC2882r);
        this.f9873g = c2871l0.f9830b.mo64h(c0417j.m976h(abstractC2882r2, abstractC2882r));
        if (((AbstractC2882r) c0417j.f2045k) == null) {
            c0417j.f2045k = abstractC2882r2.mo5513c();
        }
        AbstractC2882r abstractC2882r3 = (AbstractC2882r) c0417j.f2045k;
        if (abstractC2882r3 == null) {
            AbstractC3284h.m5903j("velocityVector");
            throw null;
        }
        int iMo5512b = abstractC2882r3.mo5512b();
        long jMax = 0;
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            C2396o c2396o = (C2396o) c0417j.f2043i;
            abstractC2882r2.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((C0979e) c2396o.f8324j).m1776b(abstractC2882r.mo5511a(i4)) / (((double) AbstractC2699K.f9189a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f9874h = jMax;
        AbstractC2882r abstractC2882rM5480g = AbstractC2854d.m5480g(this.f9867a.m977i(jMax, this.f9870d, abstractC2882r));
        this.f9872f = abstractC2882rM5480g;
        int iMo5512b2 = abstractC2882rM5480g.mo5512b();
        for (int i5 = 0; i5 < iMo5512b2; i5++) {
            AbstractC2882r abstractC2882r4 = this.f9872f;
            float fMo5511a = abstractC2882r4.mo5511a(i5);
            this.f9867a.getClass();
            this.f9867a.getClass();
            abstractC2882r4.mo5515e(AbstractC3457a.m6058o(fMo5511a, -0.0f, 0.0f), i5);
        }
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: a */
    public final boolean mo5458a() {
        return false;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: b */
    public final Object mo5459b(long j4) {
        if (m5502g(j4)) {
            return this.f9873g;
        }
        InterfaceC3204c interfaceC3204c = this.f9868b.f9830b;
        C0417j c0417j = this.f9867a;
        AbstractC2882r abstractC2882r = (AbstractC2882r) c0417j.f2044j;
        AbstractC2882r abstractC2882r2 = this.f9870d;
        if (abstractC2882r == null) {
            c0417j.f2044j = abstractC2882r2.mo5513c();
        }
        AbstractC2882r abstractC2882r3 = (AbstractC2882r) c0417j.f2044j;
        if (abstractC2882r3 == null) {
            AbstractC3284h.m5903j("valueVector");
            throw null;
        }
        int iMo5512b = abstractC2882r3.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            AbstractC2882r abstractC2882r4 = (AbstractC2882r) c0417j.f2044j;
            if (abstractC2882r4 == null) {
                AbstractC3284h.m5903j("valueVector");
                throw null;
            }
            C2396o c2396o = (C2396o) c0417j.f2043i;
            float fMo5511a = abstractC2882r2.mo5511a(i4);
            long j5 = j4 / 1000000;
            C2698J c2698jM1775a = ((C0979e) c2396o.f8324j).m1775a(this.f9871e.mo5511a(i4));
            long j6 = c2698jM1775a.f9188c;
            abstractC2882r4.mo5515e((Math.signum(c2698jM1775a.f9186a) * c2698jM1775a.f9187b * AbstractC2711b.m5219a(j6 > 0 ? j5 / j6 : 1.0f).f9214a) + fMo5511a, i4);
        }
        AbstractC2882r abstractC2882r5 = (AbstractC2882r) c0417j.f2044j;
        if (abstractC2882r5 != null) {
            return interfaceC3204c.mo64h(abstractC2882r5);
        }
        AbstractC3284h.m5903j("valueVector");
        throw null;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: c */
    public final long mo5460c() {
        return this.f9874h;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: d */
    public final C2871l0 mo5461d() {
        return this.f9868b;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: e */
    public final Object mo5462e() {
        return this.f9873g;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: f */
    public final AbstractC2882r mo5463f(long j4) {
        if (m5502g(j4)) {
            return this.f9872f;
        }
        return this.f9867a.m977i(j4, this.f9870d, this.f9871e);
    }
}
