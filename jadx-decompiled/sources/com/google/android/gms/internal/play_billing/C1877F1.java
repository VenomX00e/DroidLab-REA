package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p005B.AbstractC0025a;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.F1 */
/* JADX INFO: loaded from: classes.dex */
public class C1877F1 implements InterfaceFutureC1913W {

    /* JADX INFO: renamed from: l */
    public static final boolean f6533l = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: m */
    public static final Logger f6534m = Logger.getLogger(C1877F1.class.getName());

    /* JADX INFO: renamed from: n */
    public static final AbstractC2686a f6535n;

    /* JADX INFO: renamed from: o */
    public static final Object f6536o;

    /* JADX INFO: renamed from: i */
    public volatile Object f6537i;

    /* JADX INFO: renamed from: j */
    public volatile C1908T0 f6538j;

    /* JADX INFO: renamed from: k */
    public volatile C1874E1 f6539k;

    static {
        AbstractC2686a c1871d1;
        try {
            c1871d1 = new C1974r1(AtomicReferenceFieldUpdater.newUpdater(C1874E1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1874E1.class, C1874E1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C1877F1.class, C1874E1.class, "k"), AtomicReferenceFieldUpdater.newUpdater(C1877F1.class, C1908T0.class, "j"), AtomicReferenceFieldUpdater.newUpdater(C1877F1.class, Object.class, "i"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1871d1 = new C1871D1();
        }
        Throwable th2 = th;
        f6535n = c1871d1;
        if (th2 != null) {
            f6534m.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f6536o = new Object();
    }

    /* JADX INFO: renamed from: c */
    public static void m3821c(C1877F1 c1877f1) {
        C1874E1 c1874e1;
        AbstractC2686a abstractC2686a;
        C1908T0 c1908t0;
        C1908T0 c1908t1;
        C1908T0 c1908t2;
        do {
            c1874e1 = c1877f1.f6539k;
            abstractC2686a = f6535n;
        } while (!abstractC2686a.mo3820Z(c1877f1, c1874e1, C1874E1.f6528c));
        while (true) {
            c1908t0 = null;
            if (c1874e1 == null) {
                break;
            }
            Thread thread = c1874e1.f6529a;
            if (thread != null) {
                c1874e1.f6529a = null;
                LockSupport.unpark(thread);
            }
            c1874e1 = c1874e1.f6530b;
        }
        do {
            c1908t1 = c1877f1.f6538j;
        } while (!abstractC2686a.mo3818X(c1877f1, c1908t1, C1908T0.f6611d));
        while (true) {
            c1908t2 = c1908t0;
            c1908t0 = c1908t1;
            if (c1908t0 == null) {
                break;
            }
            c1908t1 = c1908t0.f6614c;
            c1908t0.f6614c = c1908t2;
        }
        while (c1908t2 != null) {
            Runnable runnable = c1908t2.f6612a;
            C1908T0 c1908t3 = c1908t2.f6614c;
            m3822e(runnable, c1908t2.f6613b);
            c1908t2 = c1908t3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3822e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f6534m.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final Object m3823g(Object obj) throws ExecutionException {
        if (obj instanceof C1955l0) {
            Throwable th = ((C1955l0) obj).f6674a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C1876F0) {
            throw new ExecutionException(((C1876F0) obj).f6532a);
        }
        if (obj == f6536o) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1913W
    /* JADX INFO: renamed from: a */
    public final void mo3824a(Runnable runnable, Executor executor) {
        executor.getClass();
        C1908T0 c1908t0 = this.f6538j;
        C1908T0 c1908t1 = C1908T0.f6611d;
        if (c1908t0 != c1908t1) {
            C1908T0 c1908t2 = new C1908T0(runnable, executor);
            do {
                c1908t2.f6614c = c1908t0;
                if (f6535n.mo3818X(this, c1908t0, c1908t2)) {
                    return;
                } else {
                    c1908t0 = this.f6538j;
                }
            } while (c1908t0 != c1908t1);
        }
        m3822e(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public String mo3825b() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        C1955l0 c1955l0;
        Object obj = this.f6537i;
        if (obj != null) {
            return false;
        }
        if (f6533l) {
            c1955l0 = new C1955l0(new CancellationException("Future.cancel() was called."));
        } else {
            c1955l0 = z4 ? C1955l0.f6672b : C1955l0.f6673c;
        }
        if (!f6535n.mo3819Y(this, obj, c1955l0)) {
            return false;
        }
        m3821c(this);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m3826d(StringBuilder sb) {
        Object obj;
        boolean z4 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z4 = true;
                } catch (Throwable th) {
                    if (z4) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e4) {
                sb.append("FAILURE, cause=[");
                sb.append(e4.getCause());
                sb.append("]");
                return;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    /* JADX INFO: renamed from: f */
    public final void m3827f(C1874E1 c1874e1) {
        c1874e1.f6529a = null;
        while (true) {
            C1874E1 c1874e2 = this.f6539k;
            if (c1874e2 != C1874E1.f6528c) {
                C1874E1 c1874e3 = null;
                while (c1874e2 != null) {
                    C1874E1 c1874e4 = c1874e2.f6530b;
                    if (c1874e2.f6529a != null) {
                        c1874e3 = c1874e2;
                    } else if (c1874e3 != null) {
                        c1874e3.f6530b = c1874e4;
                        if (c1874e3.f6529a == null) {
                        }
                    } else if (!f6535n.mo3820Z(this, c1874e2, c1874e4)) {
                    }
                    c1874e2 = c1874e4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f6537i;
        if (obj2 != null) {
            return m3823g(obj2);
        }
        C1874E1 c1874e1 = this.f6539k;
        C1874E1 c1874e2 = C1874E1.f6528c;
        if (c1874e1 != c1874e2) {
            C1874E1 c1874e3 = new C1874E1();
            do {
                AbstractC2686a abstractC2686a = f6535n;
                abstractC2686a.mo3816U(c1874e3, c1874e1);
                if (abstractC2686a.mo3820Z(this, c1874e1, c1874e3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m3827f(c1874e3);
                            throw new InterruptedException();
                        }
                        obj = this.f6537i;
                    } while (obj == null);
                    return m3823g(obj);
                }
                c1874e1 = this.f6539k;
            } while (c1874e1 != c1874e2);
        }
        return m3823g(this.f6537i);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6537i instanceof C1955l0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6537i != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f6537i instanceof C1955l0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m3826d(sb);
        } else {
            try {
                strConcat = mo3825b();
            } catch (RuntimeException e2) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                m3826d(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j4);
        if (!Thread.interrupted()) {
            Object obj = this.f6537i;
            if (obj != null) {
                return m3823g(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C1874E1 c1874e1 = this.f6539k;
                C1874E1 c1874e2 = C1874E1.f6528c;
                if (c1874e1 != c1874e2) {
                    C1874E1 c1874e3 = new C1874E1();
                    while (true) {
                        AbstractC2686a abstractC2686a = f6535n;
                        abstractC2686a.mo3816U(c1874e3, c1874e1);
                        if (abstractC2686a.mo3820Z(this, c1874e1, c1874e3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f6537i;
                                    if (obj2 != null) {
                                        return m3823g(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m3827f(c1874e3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m3827f(c1874e3);
                            break;
                        }
                        c1874e1 = this.f6539k;
                        if (c1874e1 == c1874e2) {
                        }
                    }
                }
                return m3823g(this.f6537i);
            }
            while (nanos > 0) {
                Object obj3 = this.f6537i;
                if (obj3 != null) {
                    return m3823g(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j4 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j5 = -nanos;
                long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
                long nanos2 = j5 - timeUnit.toNanos(jConvert);
                boolean z4 = true;
                if (jConvert != 0 && nanos2 <= 1000) {
                    z4 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z4) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z4) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC0025a.m59u(strConcat, " for ", string));
        }
        throw new InterruptedException();
    }
}
