package p029F3;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: F3.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0558F implements InterfaceC0559G {

    /* JADX INFO: renamed from: i */
    public final ScheduledFuture f2516i;

    public C0558F(ScheduledFuture scheduledFuture) {
        this.f2516i = scheduledFuture;
    }

    @Override // p029F3.InterfaceC0559G
    /* JADX INFO: renamed from: a */
    public final void mo1092a() {
        this.f2516i.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f2516i + ']';
    }
}
