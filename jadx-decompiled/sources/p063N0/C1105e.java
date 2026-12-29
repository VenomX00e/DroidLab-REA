package p063N0;

import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: N0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1105e extends AbstractC2686a {
    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: J */
    public final void mo1989J(C1106f c1106f, C1106f c1106f2) {
        c1106f.f4106b = c1106f2;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: K */
    public final void mo1990K(C1106f c1106f, Thread thread) {
        c1106f.f4105a = thread;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: h */
    public final boolean mo1991h(AbstractFutureC1107g abstractFutureC1107g, C1103c c1103c) {
        C1103c c1103c2 = C1103c.f4097b;
        synchronized (abstractFutureC1107g) {
            try {
                if (abstractFutureC1107g.f4112j != c1103c) {
                    return false;
                }
                abstractFutureC1107g.f4112j = c1103c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: i */
    public final boolean mo1992i(AbstractFutureC1107g abstractFutureC1107g, Object obj, Object obj2) {
        synchronized (abstractFutureC1107g) {
            try {
                if (abstractFutureC1107g.f4111i != obj) {
                    return false;
                }
                abstractFutureC1107g.f4111i = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: j */
    public final boolean mo1993j(AbstractFutureC1107g abstractFutureC1107g, C1106f c1106f, C1106f c1106f2) {
        synchronized (abstractFutureC1107g) {
            try {
                if (abstractFutureC1107g.f4113k != c1106f) {
                    return false;
                }
                abstractFutureC1107g.f4113k = c1106f2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
