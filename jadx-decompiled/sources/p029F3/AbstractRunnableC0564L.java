package p029F3;

import p053K3.C1000t;
import p053K3.C1002v;

/* JADX INFO: renamed from: F3.L */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC0564L implements Runnable, Comparable, InterfaceC0559G {
    private volatile Object _heap;

    /* JADX INFO: renamed from: i */
    public long f2523i;

    /* JADX INFO: renamed from: j */
    public int f2524j = -1;

    public AbstractRunnableC0564L(long j4) {
        this.f2523i = j4;
    }

    @Override // p029F3.InterfaceC0559G
    /* JADX INFO: renamed from: a */
    public final void mo1092a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C1000t c1000t = AbstractC0624y.f2601b;
                if (obj == c1000t) {
                    return;
                }
                C0565M c0565m = obj instanceof C0565M ? (C0565M) obj : null;
                if (c0565m != null) {
                    synchronized (c0565m) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof C1002v ? (C1002v) obj2 : null) != null) {
                            c0565m.m1819b(this.f2524j);
                        }
                    }
                }
                this._heap = c1000t;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m1097b(long j4, C0565M c0565m, AbstractC0566N abstractC0566N) {
        synchronized (this) {
            if (this._heap == AbstractC0624y.f2601b) {
                return 2;
            }
            synchronized (c0565m) {
                try {
                    AbstractRunnableC0564L[] abstractRunnableC0564LArr = c0565m.f3809a;
                    AbstractRunnableC0564L abstractRunnableC0564L = abstractRunnableC0564LArr != null ? abstractRunnableC0564LArr[0] : null;
                    if (AbstractC0566N.f2528q.get(abstractC0566N) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC0564L == null) {
                        c0565m.f2525c = j4;
                    } else {
                        long j5 = abstractRunnableC0564L.f2523i;
                        if (j5 - j4 < 0) {
                            j4 = j5;
                        }
                        if (j4 - c0565m.f2525c > 0) {
                            c0565m.f2525c = j4;
                        }
                    }
                    long j6 = this.f2523i;
                    long j7 = c0565m.f2525c;
                    if (j6 - j7 < 0) {
                        this.f2523i = j7;
                    }
                    c0565m.m1818a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j4 = this.f2523i - ((AbstractRunnableC0564L) obj).f2523i;
        if (j4 > 0) {
            return 1;
        }
        return j4 < 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m1098d(C0565M c0565m) {
        if (this._heap == AbstractC0624y.f2601b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c0565m;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f2523i + ']';
    }
}
