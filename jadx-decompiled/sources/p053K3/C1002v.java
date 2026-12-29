package p053K3;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p029F3.AbstractRunnableC0564L;
import p029F3.C0565M;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K3.v */
/* JADX INFO: loaded from: classes.dex */
public class C1002v {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3808b = AtomicIntegerFieldUpdater.newUpdater(C1002v.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public AbstractRunnableC0564L[] f3809a;

    /* JADX INFO: renamed from: a */
    public final void m1818a(AbstractRunnableC0564L abstractRunnableC0564L) {
        abstractRunnableC0564L.m1098d((C0565M) this);
        AbstractRunnableC0564L[] abstractRunnableC0564LArr = this.f3809a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3808b;
        if (abstractRunnableC0564LArr == null) {
            abstractRunnableC0564LArr = new AbstractRunnableC0564L[4];
            this.f3809a = abstractRunnableC0564LArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC0564LArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractRunnableC0564LArr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(...)");
            abstractRunnableC0564LArr = (AbstractRunnableC0564L[]) objArrCopyOf;
            this.f3809a = abstractRunnableC0564LArr;
        }
        int i4 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i4 + 1);
        abstractRunnableC0564LArr[i4] = abstractRunnableC0564L;
        abstractRunnableC0564L.f2524j = i4;
        m1820c(i4);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC0564L m1819b(int i4) {
        int i5;
        int i6;
        Object[] objArr;
        int i7;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f3809a;
        AbstractC3284h.m5895b(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3808b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i4 < atomicIntegerFieldUpdater.get(this)) {
            m1821d(i4, atomicIntegerFieldUpdater.get(this));
            int i8 = (i4 - 1) / 2;
            if (i4 > 0) {
                AbstractRunnableC0564L abstractRunnableC0564L = objArr2[i4];
                AbstractC3284h.m5895b(abstractRunnableC0564L);
                Object obj2 = objArr2[i8];
                AbstractC3284h.m5895b(obj2);
                if (abstractRunnableC0564L.compareTo(obj2) < 0) {
                    m1821d(i4, i8);
                    m1820c(i8);
                } else {
                    while (true) {
                        i5 = i4 * 2;
                        i6 = i5 + 1;
                        if (i6 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f3809a;
                        AbstractC3284h.m5895b(objArr);
                        i7 = i5 + 2;
                        if (i7 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i7];
                            AbstractC3284h.m5895b(comparable3);
                            obj = objArr[i6];
                            AbstractC3284h.m5895b(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i7 = i6;
                            }
                        } else {
                            i7 = i6;
                        }
                        comparable = objArr[i4];
                        AbstractC3284h.m5895b(comparable);
                        comparable2 = objArr[i7];
                        AbstractC3284h.m5895b(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        m1821d(i4, i7);
                        i4 = i7;
                    }
                }
            } else {
                while (true) {
                    i5 = i4 * 2;
                    i6 = i5 + 1;
                    if (i6 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f3809a;
                    AbstractC3284h.m5895b(objArr);
                    i7 = i5 + 2;
                    if (i7 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i7];
                        AbstractC3284h.m5895b(comparable3);
                        obj = objArr[i6];
                        AbstractC3284h.m5895b(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i7 = i6;
                        }
                    } else {
                        i7 = i6;
                    }
                    comparable = objArr[i4];
                    AbstractC3284h.m5895b(comparable);
                    comparable2 = objArr[i7];
                    AbstractC3284h.m5895b(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    m1821d(i4, i7);
                    i4 = i7;
                }
            }
        }
        AbstractRunnableC0564L abstractRunnableC0564L2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        AbstractC3284h.m5895b(abstractRunnableC0564L2);
        abstractRunnableC0564L2.m1098d(null);
        abstractRunnableC0564L2.f2524j = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return abstractRunnableC0564L2;
    }

    /* JADX INFO: renamed from: c */
    public final void m1820c(int i4) {
        while (i4 > 0) {
            AbstractRunnableC0564L[] abstractRunnableC0564LArr = this.f3809a;
            AbstractC3284h.m5895b(abstractRunnableC0564LArr);
            int i5 = (i4 - 1) / 2;
            AbstractRunnableC0564L abstractRunnableC0564L = abstractRunnableC0564LArr[i5];
            AbstractC3284h.m5895b(abstractRunnableC0564L);
            AbstractRunnableC0564L abstractRunnableC0564L2 = abstractRunnableC0564LArr[i4];
            AbstractC3284h.m5895b(abstractRunnableC0564L2);
            if (abstractRunnableC0564L.compareTo(abstractRunnableC0564L2) <= 0) {
                return;
            }
            m1821d(i4, i5);
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1821d(int i4, int i5) {
        AbstractRunnableC0564L[] abstractRunnableC0564LArr = this.f3809a;
        AbstractC3284h.m5895b(abstractRunnableC0564LArr);
        AbstractRunnableC0564L abstractRunnableC0564L = abstractRunnableC0564LArr[i5];
        AbstractC3284h.m5895b(abstractRunnableC0564L);
        AbstractRunnableC0564L abstractRunnableC0564L2 = abstractRunnableC0564LArr[i4];
        AbstractC3284h.m5895b(abstractRunnableC0564L2);
        abstractRunnableC0564LArr[i4] = abstractRunnableC0564L;
        abstractRunnableC0564LArr[i5] = abstractRunnableC0564L2;
        abstractRunnableC0564L.f2524j = i4;
        abstractRunnableC0564L2.f2524j = i5;
    }
}
