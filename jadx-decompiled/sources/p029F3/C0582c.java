package p029F3;

import java.util.concurrent.locks.LockSupport;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0582c extends AbstractC0578a {

    /* JADX INFO: renamed from: l */
    public final Thread f2545l;

    /* JADX INFO: renamed from: m */
    public final AbstractC0567O f2546m;

    public C0582c(InterfaceC2547h interfaceC2547h, Thread thread, AbstractC0567O abstractC0567O) {
        super(interfaceC2547h, true);
        this.f2545l = thread;
        this.f2546m = abstractC0567O;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: x */
    public final void mo1084x(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f2545l;
        if (AbstractC3284h.m5894a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
