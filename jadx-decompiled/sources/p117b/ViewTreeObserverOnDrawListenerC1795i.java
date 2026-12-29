package p117b;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import p013C2.RunnableC0104c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.i */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC1795i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: i */
    public final long f6265i = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: j */
    public Runnable f6266j;

    /* JADX INFO: renamed from: k */
    public boolean f6267k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractActivityC1798l f6268l;

    public ViewTreeObserverOnDrawListenerC1795i(AbstractActivityC1798l abstractActivityC1798l) {
        this.f6268l = abstractActivityC1798l;
    }

    /* JADX INFO: renamed from: a */
    public final void m3673a(View view) {
        if (this.f6267k) {
            return;
        }
        this.f6267k = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC3284h.m5898e(runnable, "runnable");
        this.f6266j = runnable;
        View decorView = this.f6268l.getWindow().getDecorView();
        AbstractC3284h.m5897d(decorView, "window.decorView");
        if (!this.f6267k) {
            decorView.postOnAnimation(new RunnableC0104c(23, this));
        } else if (AbstractC3284h.m5894a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z4;
        Runnable runnable = this.f6266j;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f6265i) {
                this.f6267k = false;
                this.f6268l.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f6266j = null;
        C1799m c1799m = (C1799m) this.f6268l.f6286o.getValue();
        synchronized (c1799m.f6298a) {
            z4 = c1799m.f6299b;
        }
        if (z4) {
            this.f6267k = false;
            this.f6268l.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6268l.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
