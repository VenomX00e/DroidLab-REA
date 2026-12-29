package p029F3;

import java.lang.reflect.InvocationTargetException;
import p053K3.C0997q;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0611q0 extends C0997q implements Runnable {

    /* JADX INFO: renamed from: m */
    public final long f2584m;

    /* JADX WARN: Illegal instructions before constructor call */
    public RunnableC0611q0(long j4, C0613r0 c0613r0) {
        InterfaceC2547h interfaceC2547h = c0613r0.f9069j;
        AbstractC3284h.m5895b(interfaceC2547h);
        super(c0613r0, interfaceC2547h);
        this.f2584m = j4;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: T */
    public final String mo1152T() {
        return super.mo1152T() + "(timeMillis=" + this.f2584m + ')';
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        AbstractC0624y.m1207j(this.f2541k);
        m1164z(new C0609p0("Timed out waiting for " + this.f2584m + " ms", this));
    }
}
