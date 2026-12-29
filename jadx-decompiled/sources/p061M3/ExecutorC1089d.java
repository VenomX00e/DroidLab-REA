package p061M3;

import java.util.concurrent.Executor;
import p029F3.AbstractC0568P;
import p029F3.AbstractC0612r;
import p053K3.AbstractC0981a;
import p053K3.AbstractC1001u;
import p171m3.C2548i;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: M3.d */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1089d extends AbstractC0568P implements Executor {

    /* JADX INFO: renamed from: k */
    public static final ExecutorC1089d f4068k = new ExecutorC1089d();

    /* JADX INFO: renamed from: l */
    public static final AbstractC0612r f4069l;

    static {
        C1097l c1097l = C1097l.f4082k;
        int i4 = AbstractC1001u.f3807a;
        if (64 >= i4) {
            i4 = 64;
        }
        f4069l = c1097l.mo1193l(AbstractC0981a.m1789j(i4, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo1104h(C2548i.f8781i, runnable);
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        f4069l.mo1104h(interfaceC2547h, runnable);
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        return "Dispatchers.IO";
    }
}
