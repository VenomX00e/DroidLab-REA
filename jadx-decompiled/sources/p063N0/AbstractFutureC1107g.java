package p063N0;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p005B.AbstractC0025a;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: N0.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFutureC1107g implements Future {

    /* JADX INFO: renamed from: l */
    public static final boolean f4107l = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: m */
    public static final Logger f4108m = Logger.getLogger(AbstractFutureC1107g.class.getName());

    /* JADX INFO: renamed from: n */
    public static final AbstractC2686a f4109n;

    /* JADX INFO: renamed from: o */
    public static final Object f4110o;

    /* JADX INFO: renamed from: i */
    public volatile Object f4111i;

    /* JADX INFO: renamed from: j */
    public volatile C1103c f4112j;

    /* JADX INFO: renamed from: k */
    public volatile C1106f f4113k;

    static {
        AbstractC2686a c1105e;
        try {
            c1105e = new C1104d(AtomicReferenceFieldUpdater.newUpdater(C1106f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1106f.class, C1106f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1107g.class, C1106f.class, "k"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1107g.class, C1103c.class, "j"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1107g.class, Object.class, "i"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1105e = new C1105e();
        }
        f4109n = c1105e;
        if (th != null) {
            f4108m.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f4110o = new Object();
    }

    /* JADX INFO: renamed from: c */
    public static void m1994c(AbstractFutureC1107g abstractFutureC1107g) {
        C1106f c1106f;
        C1103c c1103c;
        do {
            c1106f = abstractFutureC1107g.f4113k;
        } while (!f4109n.mo1993j(abstractFutureC1107g, c1106f, C1106f.f4104c));
        while (c1106f != null) {
            Thread thread = c1106f.f4105a;
            if (thread != null) {
                c1106f.f4105a = null;
                LockSupport.unpark(thread);
            }
            c1106f = c1106f.f4106b;
        }
        do {
            c1103c = abstractFutureC1107g.f4112j;
        } while (!f4109n.mo1991h(abstractFutureC1107g, c1103c));
        C1103c c1103c2 = null;
        while (c1103c != null) {
            C1103c c1103c3 = c1103c.f4098a;
            c1103c.f4098a = c1103c2;
            c1103c2 = c1103c;
            c1103c = c1103c3;
        }
        while (c1103c2 != null) {
            c1103c2 = c1103c2.f4098a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                f4108m.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m1995d(Object obj) throws ExecutionException {
        if (obj instanceof C1101a) {
            Throwable th = ((C1101a) obj).f4096a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof AbstractC1102b) {
            ((AbstractC1102b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f4110o) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public static Object m1996e(AbstractFutureC1107g abstractFutureC1107g) {
        Object obj;
        boolean z4 = false;
        while (true) {
            try {
                obj = abstractFutureC1107g.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m1997b(StringBuilder sb) {
        try {
            Object objM1996e = m1996e(this);
            sb.append("SUCCESS, result=[");
            sb.append(objM1996e == this ? "this future" : String.valueOf(objM1996e));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        C1101a c1101a;
        Object obj = this.f4111i;
        if (obj != null) {
            return false;
        }
        if (f4107l) {
            c1101a = new C1101a(new CancellationException("Future.cancel() was called."), z4);
        } else {
            c1101a = z4 ? C1101a.f4094b : C1101a.f4095c;
        }
        if (!f4109n.mo1992i(this, obj, c1101a)) {
            return false;
        }
        m1994c(this);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m1998f(C1106f c1106f) {
        c1106f.f4105a = null;
        while (true) {
            C1106f c1106f2 = this.f4113k;
            if (c1106f2 == C1106f.f4104c) {
                return;
            }
            C1106f c1106f3 = null;
            while (c1106f2 != null) {
                C1106f c1106f4 = c1106f2.f4106b;
                if (c1106f2.f4105a != null) {
                    c1106f3 = c1106f2;
                } else if (c1106f3 != null) {
                    c1106f3.f4106b = c1106f4;
                    if (c1106f3.f4105a == null) {
                    }
                } else if (!f4109n.mo1993j(this, c1106f2, c1106f4)) {
                }
                c1106f2 = c1106f4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C1106f c1106f = C1106f.f4104c;
        long nanos = timeUnit.toNanos(j4);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f4111i;
        if (obj != null) {
            return m1995d(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1106f c1106f2 = this.f4113k;
            if (c1106f2 != c1106f) {
                C1106f c1106f3 = new C1106f();
                while (true) {
                    AbstractC2686a abstractC2686a = f4109n;
                    abstractC2686a.mo1989J(c1106f3, c1106f2);
                    if (abstractC2686a.mo1993j(this, c1106f2, c1106f3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m1998f(c1106f3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f4111i;
                            if (obj2 != null) {
                                return m1995d(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m1998f(c1106f3);
                        break;
                    }
                    c1106f2 = this.f4113k;
                    if (c1106f2 == c1106f) {
                    }
                }
            }
            return m1995d(this.f4111i);
        }
        while (nanos > 0) {
            Object obj3 = this.f4111i;
            if (obj3 != null) {
                return m1995d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strM47i = "Waited " + j4 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strM47i2 = AbstractC0025a.m47i(strM47i, " (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z4 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strM47i3 = strM47i2 + jConvert + " " + lowerCase;
                if (z4) {
                    strM47i3 = AbstractC0025a.m47i(strM47i3, ",");
                }
                strM47i2 = AbstractC0025a.m47i(strM47i3, " ");
            }
            if (z4) {
                strM47i2 = strM47i2 + nanos2 + " nanoseconds ";
            }
            strM47i = AbstractC0025a.m47i(strM47i2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC0025a.m47i(strM47i, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC0025a.m59u(strM47i, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f4111i instanceof C1101a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f4111i != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f4111i instanceof C1101a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m1997b(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m1997b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C1106f c1106f = C1106f.f4104c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f4111i;
            if (obj2 != null) {
                return m1995d(obj2);
            }
            C1106f c1106f2 = this.f4113k;
            if (c1106f2 != c1106f) {
                C1106f c1106f3 = new C1106f();
                do {
                    AbstractC2686a abstractC2686a = f4109n;
                    abstractC2686a.mo1989J(c1106f3, c1106f2);
                    if (abstractC2686a.mo1993j(this, c1106f2, c1106f3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f4111i;
                            } else {
                                m1998f(c1106f3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m1995d(obj);
                    }
                    c1106f2 = this.f4113k;
                } while (c1106f2 != c1106f);
            }
            return m1995d(this.f4111i);
        }
        throw new InterruptedException();
    }
}
