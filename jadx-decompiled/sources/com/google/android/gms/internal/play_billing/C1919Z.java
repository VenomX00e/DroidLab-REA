package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import p005B.AbstractC0025a;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C1919Z extends AbstractC1896N implements InterfaceC1884I {

    /* JADX INFO: renamed from: p */
    public InterfaceFutureC1913W f6627p;

    /* JADX INFO: renamed from: q */
    public ScheduledFuture f6628q;

    /* JADX INFO: renamed from: d */
    public static Object m3916d(Object obj) throws ExecutionException {
        if (obj instanceof C1869D) {
            Throwable th = ((C1869D) obj).f6513b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof C1878G)) {
            if (obj == AbstractC1896N.f6587l) {
                return null;
            }
            return obj;
        }
        Throwable th2 = ((C1878G) obj).f6542a;
        if (th2 != null) {
            throw new ExecutionException(th2);
        }
        AbstractC1896N.f6588m.m3903a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(C1878G.f6541c.f6542a);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3917f(Object obj) {
        return !(obj instanceof RunnableC1872E);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static Object m3918g(InterfaceFutureC1913W interfaceFutureC1913W) {
        Object obj;
        Throwable thMo3921b;
        if (interfaceFutureC1913W instanceof InterfaceC1884I) {
            Object c1869d = ((C1919Z) interfaceFutureC1913W).f6591i;
            if (c1869d instanceof C1869D) {
                C1869D c1869d2 = (C1869D) c1869d;
                if (c1869d2.f6512a) {
                    Throwable th = c1869d2.f6513b;
                    c1869d = th != null ? new C1869D(th, false) : C1869D.f6511d;
                }
            }
            Objects.requireNonNull(c1869d);
            return c1869d;
        }
        if ((interfaceFutureC1913W instanceof AbstractC1922a0) && (thMo3921b = ((AbstractC1922a0) interfaceFutureC1913W).mo3921b()) != null) {
            return new C1878G(thMo3921b);
        }
        boolean zIsCancelled = interfaceFutureC1913W.isCancelled();
        boolean z4 = true;
        if ((!AbstractC1896N.f6589n) && zIsCancelled) {
            C1869D c1869d3 = C1869D.f6511d;
            Objects.requireNonNull(c1869d3);
            return c1869d3;
        }
        boolean z5 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = interfaceFutureC1913W.get();
                        break;
                    } catch (Error e2) {
                        e = e2;
                        return new C1878G(e);
                    }
                } catch (InterruptedException unused) {
                    z5 = z4;
                } catch (Throwable th2) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e4) {
                e = e4;
                return new C1878G(e);
            } catch (CancellationException e5) {
                return !zIsCancelled ? new C1878G(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC1913W)), e5)) : new C1869D(e5, false);
            } catch (ExecutionException e6) {
                return zIsCancelled ? new C1869D(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC1913W)), e6), false) : new C1878G(e6.getCause());
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new C1869D(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC1913W))), false);
        }
        return obj == null ? AbstractC1896N.f6587l : obj;
    }

    /* JADX INFO: renamed from: i */
    public static void m3919i(C1919Z c1919z) {
        C1881H c1881h = null;
        while (true) {
            c1919z.getClass();
            for (C1894M c1894mMo2846a0 = AbstractC1896N.f6590o.mo2846a0(c1919z); c1894mMo2846a0 != null; c1894mMo2846a0 = c1894mMo2846a0.f6584b) {
                Thread thread = c1894mMo2846a0.f6583a;
                if (thread != null) {
                    c1894mMo2846a0.f6583a = null;
                    LockSupport.unpark(thread);
                }
            }
            InterfaceFutureC1913W interfaceFutureC1913W = c1919z.f6627p;
            if ((c1919z.f6591i instanceof C1869D) & (interfaceFutureC1913W != null)) {
                Object obj = c1919z.f6591i;
                interfaceFutureC1913W.cancel((obj instanceof C1869D) && ((C1869D) obj).f6512a);
            }
            ScheduledFuture scheduledFuture = c1919z.f6628q;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            c1919z.f6627p = null;
            c1919z.f6628q = null;
            C1881H c1881h2 = c1881h;
            C1881H c1881hMo2845X = AbstractC1896N.f6590o.mo2845X(c1919z);
            C1881H c1881h3 = c1881h2;
            while (c1881hMo2845X != null) {
                C1881H c1881h4 = c1881hMo2845X.f6552c;
                c1881hMo2845X.f6552c = c1881h3;
                c1881h3 = c1881hMo2845X;
                c1881hMo2845X = c1881h4;
            }
            while (c1881h3 != null) {
                Runnable runnable = c1881h3.f6550a;
                C1881H c1881h5 = c1881h3.f6552c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC1872E) {
                    RunnableC1872E runnableC1872E = (RunnableC1872E) runnable;
                    c1919z = runnableC1872E.f6525i;
                    if (c1919z.f6591i != runnableC1872E) {
                        continue;
                    } else if (AbstractC1896N.f6590o.mo2850h0(c1919z, runnableC1872E, m3918g(runnableC1872E.f6526j))) {
                        c1881h = c1881h5;
                    }
                } else {
                    Executor executor = c1881h3.f6551b;
                    Objects.requireNonNull(executor);
                    m3920j(runnable, executor);
                }
                c1881h3 = c1881h5;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m3920j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            AbstractC1896N.f6588m.m3903a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1913W
    /* JADX INFO: renamed from: a */
    public final void mo3824a(Runnable runnable, Executor executor) {
        C1881H c1881h;
        C1881H c1881h2 = C1881H.f6549d;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (c1881h = this.f6592j) != c1881h2) {
            C1881H c1881h3 = new C1881H(runnable, executor);
            do {
                c1881h3.f6552c = c1881h;
                if (AbstractC1896N.f6590o.mo2849f0(this, c1881h, c1881h3)) {
                    return;
                } else {
                    c1881h = this.f6592j;
                }
            } while (c1881h != c1881h2);
        }
        m3920j(runnable, executor);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1922a0
    /* JADX INFO: renamed from: b */
    public final Throwable mo3921b() {
        if (!(this instanceof InterfaceC1884I)) {
            return null;
        }
        Object obj = this.f6591i;
        if (obj instanceof C1878G) {
            return ((C1878G) obj).f6542a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        C1869D c1869d;
        Object obj = this.f6591i;
        if (!(obj instanceof RunnableC1872E) && !(obj == null)) {
            return false;
        }
        if (AbstractC1896N.f6589n) {
            c1869d = new C1869D(new CancellationException("Future.cancel() was called."), z4);
        } else {
            c1869d = z4 ? C1869D.f6510c : C1869D.f6511d;
            Objects.requireNonNull(c1869d);
        }
        C1919Z c1919z = this;
        boolean z5 = false;
        while (true) {
            if (AbstractC1896N.f6590o.mo2850h0(c1919z, obj, c1869d)) {
                m3919i(c1919z);
                if (obj instanceof RunnableC1872E) {
                    InterfaceFutureC1913W interfaceFutureC1913W = ((RunnableC1872E) obj).f6526j;
                    if (interfaceFutureC1913W instanceof InterfaceC1884I) {
                        c1919z = (C1919Z) interfaceFutureC1913W;
                        obj = c1919z.f6591i;
                        if ((obj == null) | (obj instanceof RunnableC1872E)) {
                            z5 = true;
                        }
                    } else {
                        interfaceFutureC1913W.cancel(z4);
                    }
                }
                return true;
            }
            obj = c1919z.f6591i;
            if (m3917f(obj)) {
                return z5;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m3922e() {
        InterfaceFutureC1913W interfaceFutureC1913W = this.f6627p;
        ScheduledFuture scheduledFuture = this.f6628q;
        if (interfaceFutureC1913W == null) {
            return null;
        }
        String strM48j = AbstractC0025a.m48j("inputFuture=[", interfaceFutureC1913W.toString(), "]");
        if (scheduledFuture == null) {
            return strM48j;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strM48j;
        }
        return strM48j + ", remaining delay=[" + delay + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C1894M c1894m = C1894M.f6582c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f6591i;
        if ((obj2 != null) && m3917f(obj2)) {
            return m3916d(obj2);
        }
        C1894M c1894m2 = this.f6593k;
        if (c1894m2 != c1894m) {
            C1894M c1894m3 = new C1894M();
            do {
                AbstractC1541a abstractC1541a = AbstractC1896N.f6590o;
                abstractC1541a.mo2847c0(c1894m3, c1894m2);
                if (abstractC1541a.mo2851i0(this, c1894m2, c1894m3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m3870c(c1894m3);
                            throw new InterruptedException();
                        }
                        obj = this.f6591i;
                    } while (!((obj != null) & m3917f(obj)));
                    return m3916d(obj);
                }
                c1894m2 = this.f6593k;
            } while (c1894m2 != c1894m);
        }
        Object obj3 = this.f6591i;
        Objects.requireNonNull(obj3);
        return m3916d(obj3);
    }

    /* JADX INFO: renamed from: h */
    public final void m3923h(StringBuilder sb) {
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
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            } catch (Exception e4) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e4.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6591i instanceof C1869D;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f6591i;
        return (obj != null) & m3917f(obj);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.f6591i instanceof C1869D) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m3923h(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f6591i;
            if (obj instanceof RunnableC1872E) {
                sb.append(", setFuture=[");
                InterfaceFutureC1913W interfaceFutureC1913W = ((RunnableC1872E) obj).f6526j;
                try {
                    if (interfaceFutureC1913W == this) {
                        sb.append("this future");
                    } else {
                        sb.append(interfaceFutureC1913W);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = m3922e();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m3923h(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j5;
        C1894M c1894m = C1894M.f6582c;
        long nanos = timeUnit.toNanos(j4);
        if (!Thread.interrupted()) {
            Object obj = this.f6591i;
            if ((obj != null) & m3917f(obj)) {
                return m3916d(obj);
            }
            long j6 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C1894M c1894m2 = this.f6593k;
                if (c1894m2 != c1894m) {
                    C1894M c1894m3 = new C1894M();
                    while (true) {
                        AbstractC1541a abstractC1541a = AbstractC1896N.f6590o;
                        abstractC1541a.mo2847c0(c1894m3, c1894m2);
                        if (abstractC1541a.mo2851i0(this, c1894m2, c1894m3)) {
                            j5 = j6;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f6591i;
                                    if ((obj2 != null) & m3917f(obj2)) {
                                        return m3916d(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m3870c(c1894m3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m3870c(c1894m3);
                            break;
                        }
                        long j7 = j6;
                        c1894m2 = this.f6593k;
                        if (c1894m2 != c1894m) {
                            j6 = j7;
                        }
                    }
                }
                Object obj3 = this.f6591i;
                Objects.requireNonNull(obj3);
                return m3916d(obj3);
            }
            j5 = 0;
            while (nanos > j5) {
                Object obj4 = this.f6591i;
                if ((obj4 != null) & m3917f(obj4)) {
                    return m3916d(obj4);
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
            if (nanos + 1000 < j5) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j8 = -nanos;
                long jConvert = timeUnit.convert(j8, TimeUnit.NANOSECONDS);
                long nanos2 = j8 - timeUnit.toNanos(jConvert);
                boolean z4 = jConvert == j5 || nanos2 > 1000;
                if (jConvert > j5) {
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
