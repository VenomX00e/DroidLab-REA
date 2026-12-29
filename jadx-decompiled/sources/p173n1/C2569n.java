package p173n1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p005B.AbstractC0025a;
import p013C2.RunnableC0104c;
import p018D2.C0321m0;
import p019D3.AbstractC0388i;
import p068O1.C1125D;
import p102X0.AbstractC1452a;
import p102X0.C1456e;
import p155j2.C2316a;
import p156j3.AbstractC2362y;

/* JADX INFO: renamed from: n1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2569n implements InterfaceC2563h {

    /* JADX INFO: renamed from: a */
    public final Context f8820a;

    /* JADX INFO: renamed from: b */
    public final C0321m0 f8821b;

    /* JADX INFO: renamed from: c */
    public final C2316a f8822c;

    /* JADX INFO: renamed from: d */
    public final Object f8823d = new Object();

    /* JADX INFO: renamed from: e */
    public Handler f8824e;

    /* JADX INFO: renamed from: f */
    public ThreadPoolExecutor f8825f;

    /* JADX INFO: renamed from: g */
    public ThreadPoolExecutor f8826g;

    /* JADX INFO: renamed from: h */
    public AbstractC2362y f8827h;

    public C2569n(Context context, C0321m0 c0321m0) {
        AbstractC0388i.m947s(context, "Context cannot be null");
        this.f8820a = context.getApplicationContext();
        this.f8821b = c0321m0;
        this.f8822c = C2570o.f8828d;
    }

    @Override // p173n1.InterfaceC2563h
    /* JADX INFO: renamed from: a */
    public final void mo2455a(AbstractC2362y abstractC2362y) {
        synchronized (this.f8823d) {
            this.f8827h = abstractC2362y;
        }
        synchronized (this.f8823d) {
            try {
                if (this.f8827h == null) {
                    return;
                }
                if (this.f8825f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC2556a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f8826g = threadPoolExecutor;
                    this.f8825f = threadPoolExecutor;
                }
                this.f8825f.execute(new RunnableC0104c(25, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4968b() {
        synchronized (this.f8823d) {
            try {
                this.f8827h = null;
                Handler handler = this.f8824e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f8824e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f8826g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f8825f = null;
                this.f8826g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C1456e m4969c() {
        try {
            C2316a c2316a = this.f8822c;
            Context context = this.f8820a;
            C0321m0 c0321m0 = this.f8821b;
            c2316a.getClass();
            C1125D c1125dM2552a = AbstractC1452a.m2552a(context, c0321m0);
            int i4 = c1125dM2552a.f4148a;
            if (i4 != 0) {
                throw new RuntimeException(AbstractC0025a.m46h(i4, "fetchFonts failed (", ")"));
            }
            C1456e[] c1456eArr = (C1456e[]) c1125dM2552a.f4149b;
            if (c1456eArr == null || c1456eArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c1456eArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }
}
