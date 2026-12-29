package p029F3;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: F3.z */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0625z extends AbstractC0566N implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: r */
    public static final RunnableC0625z f2610r;

    /* JADX INFO: renamed from: s */
    public static final long f2611s;

    static {
        Long l4;
        RunnableC0625z runnableC0625z = new RunnableC0625z();
        f2610r = runnableC0625z;
        runnableC0625z.m1109v(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l4 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l4 = 1000L;
        }
        f2611s = timeUnit.toNanos(l4.longValue());
    }

    @Override // p029F3.AbstractC0566N
    /* JADX INFO: renamed from: A */
    public final void mo1099A(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo1099A(runnable);
    }

    /* JADX INFO: renamed from: F */
    public final synchronized void m1224F() {
        int i4 = debugStatus;
        if (i4 == 2 || i4 == 3) {
            debugStatus = 3;
            AbstractC0566N.f2526o.set(this, null);
            AbstractC0566N.f2527p.set(this, null);
            notifyAll();
        }
    }

    @Override // p029F3.AbstractC0566N, p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: d */
    public final InterfaceC0559G mo1082d(long j4, RunnableC0611q0 runnableC0611q0, InterfaceC2547h interfaceC2547h) {
        long j5 = 0;
        if (j4 > 0) {
            j5 = j4 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j4;
        }
        if (j5 >= 4611686018427387903L) {
            return C0595i0.f2570i;
        }
        long jNanoTime = System.nanoTime();
        C0563K c0563k = new C0563K(j5 + jNanoTime, runnableC0611q0);
        m1103E(jNanoTime, c0563k);
        return c0563k;
    }

    @Override // p029F3.AbstractC0567O
    /* JADX INFO: renamed from: r */
    public final Thread mo1108r() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f2610r.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0607o0.f2579a.set(this);
        try {
            synchronized (this) {
                int i4 = debugStatus;
                if (i4 == 2 || i4 == 3) {
                    _thread = null;
                    m1224F();
                    if (m1102D()) {
                        return;
                    }
                    mo1108r();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j4 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jMo1105x = mo1105x();
                    if (jMo1105x == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j4 == Long.MAX_VALUE) {
                            j4 = f2611s + jNanoTime;
                        }
                        long j5 = j4 - jNanoTime;
                        if (j5 <= 0) {
                            _thread = null;
                            m1224F();
                            if (m1102D()) {
                                return;
                            }
                            mo1108r();
                            return;
                        }
                        if (jMo1105x > j5) {
                            jMo1105x = j5;
                        }
                    } else {
                        j4 = Long.MAX_VALUE;
                    }
                    if (jMo1105x > 0) {
                        int i5 = debugStatus;
                        if (i5 == 2 || i5 == 3) {
                            _thread = null;
                            m1224F();
                            if (m1102D()) {
                                return;
                            }
                            mo1108r();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo1105x);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            m1224F();
            if (!m1102D()) {
                mo1108r();
            }
            throw th;
        }
    }

    @Override // p029F3.AbstractC0566N, p029F3.AbstractC0567O
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // p029F3.AbstractC0567O
    /* JADX INFO: renamed from: z */
    public final void mo1111z(long j4, AbstractRunnableC0564L abstractRunnableC0564L) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
