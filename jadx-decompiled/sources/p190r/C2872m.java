package p190r;

import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;

/* JADX INFO: renamed from: r.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2872m implements InterfaceC0706a1 {

    /* JADX INFO: renamed from: i */
    public final C2871l0 f9831i;

    /* JADX INFO: renamed from: j */
    public final C0732l0 f9832j;

    /* JADX INFO: renamed from: k */
    public AbstractC2882r f9833k;

    /* JADX INFO: renamed from: l */
    public long f9834l;

    /* JADX INFO: renamed from: m */
    public long f9835m;

    /* JADX INFO: renamed from: n */
    public boolean f9836n;

    public /* synthetic */ C2872m(C2871l0 c2871l0, Object obj, AbstractC2882r abstractC2882r, int i4) {
        this(c2871l0, obj, (i4 & 4) != 0 ? null : abstractC2882r, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public final Object m5510b() {
        return this.f9831i.f9830b.mo64h(this.f9833k);
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        return this.f9832j.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f9832j.getValue() + ", velocity=" + m5510b() + ", isRunning=" + this.f9836n + ", lastFrameTimeNanos=" + this.f9834l + ", finishedTimeNanos=" + this.f9835m + ')';
    }

    public C2872m(C2871l0 c2871l0, Object obj, AbstractC2882r abstractC2882r, long j4, long j5, boolean z4) {
        AbstractC2882r abstractC2882rM5480g;
        this.f9831i = c2871l0;
        this.f9832j = C0713d.m1369G(obj, C0702Z.f2914n);
        if (abstractC2882r != null) {
            abstractC2882rM5480g = AbstractC2854d.m5480g(abstractC2882r);
        } else {
            abstractC2882rM5480g = (AbstractC2882r) c2871l0.f9829a.mo64h(obj);
            abstractC2882rM5480g.mo5514d();
        }
        this.f9833k = abstractC2882rM5480g;
        this.f9834l = j4;
        this.f9835m = j5;
        this.f9836n = z4;
    }
}
