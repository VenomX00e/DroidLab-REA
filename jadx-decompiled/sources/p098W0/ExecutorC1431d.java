package p098W0;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: W0.d */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1431d implements Executor {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5054i;

    /* JADX INFO: renamed from: j */
    public final Handler f5055j;

    public /* synthetic */ ExecutorC1431d(Handler handler, int i4) {
        this.f5054i = i4;
        this.f5055j = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5054i) {
            case 0:
                runnable.getClass();
                Handler handler = this.f5055j;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                this.f5055j.post(runnable);
                return;
        }
    }
}
