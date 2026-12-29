package p190r;

import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: r.X */
/* JADX INFO: loaded from: classes.dex */
public final class C2845X implements InterfaceC2862h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2875n0 f9704a;

    /* JADX INFO: renamed from: b */
    public final C2871l0 f9705b;

    /* JADX INFO: renamed from: c */
    public final Object f9706c;

    /* JADX INFO: renamed from: d */
    public final Object f9707d;

    /* JADX INFO: renamed from: e */
    public final AbstractC2882r f9708e;

    /* JADX INFO: renamed from: f */
    public final AbstractC2882r f9709f;

    /* JADX INFO: renamed from: g */
    public final AbstractC2882r f9710g;

    /* JADX INFO: renamed from: h */
    public long f9711h;

    /* JADX INFO: renamed from: i */
    public AbstractC2882r f9712i;

    public C2845X(InterfaceC2870l interfaceC2870l, C2871l0 c2871l0, Object obj, Object obj2, AbstractC2882r abstractC2882r) {
        this.f9704a = interfaceC2870l.mo5451a(c2871l0);
        this.f9705b = c2871l0;
        this.f9706c = obj2;
        this.f9707d = obj;
        this.f9708e = (AbstractC2882r) c2871l0.f9829a.mo64h(obj);
        InterfaceC3204c interfaceC3204c = c2871l0.f9829a;
        this.f9709f = (AbstractC2882r) interfaceC3204c.mo64h(obj2);
        this.f9710g = abstractC2882r != null ? AbstractC2854d.m5480g(abstractC2882r) : ((AbstractC2882r) interfaceC3204c.mo64h(obj)).mo5513c();
        this.f9711h = -1L;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: a */
    public final boolean mo5458a() {
        return this.f9704a.mo4714a();
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: b */
    public final Object mo5459b(long j4) {
        if (m5502g(j4)) {
            return this.f9706c;
        }
        AbstractC2882r abstractC2882rMo972c = this.f9704a.mo972c(j4, this.f9708e, this.f9709f, this.f9710g);
        int iMo5512b = abstractC2882rMo972c.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            if (Float.isNaN(abstractC2882rMo972c.mo5511a(i4))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + abstractC2882rMo972c + ". Animation: " + this + ", playTimeNanos: " + j4);
            }
        }
        return this.f9705b.f9830b.mo64h(abstractC2882rMo972c);
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: c */
    public final long mo5460c() {
        if (this.f9711h < 0) {
            this.f9711h = this.f9704a.mo975g(this.f9708e, this.f9709f, this.f9710g);
        }
        return this.f9711h;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: d */
    public final C2871l0 mo5461d() {
        return this.f9705b;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: e */
    public final Object mo5462e() {
        return this.f9706c;
    }

    @Override // p190r.InterfaceC2862h
    /* JADX INFO: renamed from: f */
    public final AbstractC2882r mo5463f(long j4) {
        if (!m5502g(j4)) {
            return this.f9704a.mo974e(j4, this.f9708e, this.f9709f, this.f9710g);
        }
        AbstractC2882r abstractC2882r = this.f9712i;
        if (abstractC2882r != null) {
            return abstractC2882r;
        }
        AbstractC2882r abstractC2882rMo978j = this.f9704a.mo978j(this.f9708e, this.f9709f, this.f9710g);
        this.f9712i = abstractC2882rMo978j;
        return abstractC2882rMo978j;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f9707d + " -> " + this.f9706c + ",initial velocity: " + this.f9710g + ", duration: " + (mo5460c() / 1000000) + " ms,animationSpec: " + this.f9704a;
    }
}
