package p195s;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import p005B.AbstractC0025a;
import p112a0.C1574r;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: s.Y */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3030Y {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m5730a(int i4, String str) {
        if (i4 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC3284h.class.getName();
            int i5 = 0;
            while (!stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            while (stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            StackTraceElement stackTraceElement = stackTrace[i5];
            StringBuilder sbM52n = AbstractC0025a.m52n("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            sbM52n.append(str);
            NullPointerException nullPointerException = new NullPointerException(sbM52n.toString());
            AbstractC3284h.m5901h(nullPointerException, AbstractC3284h.class.getName());
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5731b(long j4, StringBuilder sb, String str) {
        sb.append((Object) C1574r.m2993i(j4));
        sb.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m5732c(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z4 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z4) {
                    executorService.shutdownNow();
                    z4 = true;
                }
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }
}
