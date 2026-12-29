package p029F3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p053K3.AbstractC0981a;
import p053K3.C0997q;
import p156j3.AbstractC2350m;

/* JADX INFO: renamed from: F3.C */
/* JADX INFO: loaded from: classes.dex */
public final class C0555C extends C0997q {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2513m = AtomicIntegerFieldUpdater.newUpdater(C0555C.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p053K3.C0997q, p029F3.C0587e0
    /* JADX INFO: renamed from: x */
    public final void mo1084x(Object obj) {
        mo1085y(obj);
    }

    @Override // p053K3.C0997q, p029F3.C0587e0
    /* JADX INFO: renamed from: y */
    public final void mo1085y(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f2513m;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC0981a.m1787h(AbstractC0624y.m1216s(obj), AbstractC2350m.m4589r(this.f3801l));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
