package p089T1;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p013C2.RunnableC0136w;
import p197s2.HandlerC3065d;

/* JADX INFO: renamed from: T1.p */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1392p implements Executor {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f4979i = 1;

    /* JADX INFO: renamed from: j */
    public final Object f4980j;

    public ExecutorC1392p() {
        HandlerC3065d handlerC3065d = new HandlerC3065d(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f4980j = handlerC3065d;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f4979i) {
            case 0:
                ((Executor) this.f4980j).execute(new RunnableC0136w(6, runnable));
                break;
            default:
                ((HandlerC3065d) this.f4980j).post(runnable);
                break;
        }
    }

    public ExecutorC1392p(ExecutorService executorService) {
        this.f4980j = executorService;
    }
}
