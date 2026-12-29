package p029F3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p013C2.RunnableC0131r;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: F3.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C0569Q extends AbstractC0568P implements InterfaceC0554B {

    /* JADX INFO: renamed from: k */
    public final Executor f2533k;

    public C0569Q(Executor executor) {
        this.f2533k = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f2533k;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: d */
    public final InterfaceC0559G mo1082d(long j4, RunnableC0611q0 runnableC0611q0, InterfaceC2547h interfaceC2547h) {
        Executor executor = this.f2533k;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnableC0611q0, j4, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e2);
                InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
                if (interfaceC0574W != null) {
                    interfaceC0574W.mo1112a(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new C0558F(scheduledFutureSchedule) : RunnableC0625z.f2610r.mo1082d(j4, runnableC0611q0, interfaceC2547h);
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: e */
    public final void mo1083e(long j4, C0590g c0590g) {
        Executor executor = this.f2533k;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            RunnableC0131r runnableC0131r = new RunnableC0131r(this, 3, c0590g);
            InterfaceC2547h interfaceC2547h = c0590g.f2565m;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnableC0131r, j4, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e2);
                InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
                if (interfaceC0574W != null) {
                    interfaceC0574W.mo1112a(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            c0590g.m1184u(new C0586e(0, scheduledFutureSchedule));
        } else {
            RunnableC0625z.f2610r.mo1083e(j4, c0590g);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0569Q) && ((C0569Q) obj).f2533k == this.f2533k;
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        try {
            this.f2533k.execute(runnable);
        } catch (RejectedExecutionException e2) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e2);
            InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
            if (interfaceC0574W != null) {
                interfaceC0574W.mo1112a(cancellationException);
            }
            C1090e c1090e = AbstractC0557E.f2515a;
            ExecutorC1089d.f4068k.mo1104h(interfaceC2547h, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2533k);
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        return this.f2533k.toString();
    }
}
