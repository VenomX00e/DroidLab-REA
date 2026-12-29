package p029F3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: F3.V */
/* JADX INFO: loaded from: classes.dex */
public final class C0573V extends AbstractC0579a0 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2536n = AtomicIntegerFieldUpdater.newUpdater(C0573V.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: m */
    public final C0577Z f2537m;

    public C0573V(C0577Z c0577z) {
        this.f2537m = c0577z;
    }

    @Override // p029F3.AbstractC0579a0
    /* JADX INFO: renamed from: k */
    public final boolean mo1093k() {
        return true;
    }

    @Override // p029F3.AbstractC0579a0
    /* JADX INFO: renamed from: l */
    public final void mo1094l(Throwable th) {
        if (f2536n.compareAndSet(this, 0, 1)) {
            this.f2537m.mo64h(th);
        }
    }
}
