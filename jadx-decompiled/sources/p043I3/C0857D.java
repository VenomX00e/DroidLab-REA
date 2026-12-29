package p043I3;

import p029F3.C0590g;
import p029F3.InterfaceC0559G;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I3.D */
/* JADX INFO: loaded from: classes.dex */
public final class C0857D implements InterfaceC0559G {

    /* JADX INFO: renamed from: i */
    public final C0859F f3374i;

    /* JADX INFO: renamed from: j */
    public final long f3375j;

    /* JADX INFO: renamed from: k */
    public final Object f3376k;

    /* JADX INFO: renamed from: l */
    public final C0590g f3377l;

    public C0857D(C0859F c0859f, long j4, Object obj, C0590g c0590g) {
        this.f3374i = c0859f;
        this.f3375j = j4;
        this.f3376k = obj;
        this.f3377l = c0590g;
    }

    @Override // p029F3.InterfaceC0559G
    /* JADX INFO: renamed from: a */
    public final void mo1092a() {
        C0859F c0859f = this.f3374i;
        synchronized (c0859f) {
            if (this.f3375j < c0859f.m1651n()) {
                return;
            }
            Object[] objArr = c0859f.f3388p;
            AbstractC3284h.m5895b(objArr);
            long j4 = this.f3375j;
            if (objArr[((int) j4) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC0860G.m1661c(objArr, j4, AbstractC0860G.f3393a);
            c0859f.m1647g();
        }
    }
}
