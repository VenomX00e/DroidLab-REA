package p061M3;

import p029F3.AbstractC0624y;

/* JADX INFO: renamed from: M3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1095j extends AbstractRunnableC1094i {

    /* JADX INFO: renamed from: k */
    public final Runnable f4075k;

    public C1095j(Runnable runnable, long j4, boolean z4) {
        super(j4, z4);
        this.f4075k = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4075k.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f4075k;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0624y.m1208k(runnable));
        sb.append(", ");
        sb.append(this.f4073i);
        sb.append(", ");
        sb.append(this.f4074j ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
