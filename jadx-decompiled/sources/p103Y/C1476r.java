package p103Y;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1775o;
import java.util.ArrayDeque;
import p044J.C0902d;
import p090T2.C1395b;
import p117b.C1790d;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p176o.AbstractC2588G;
import p176o.C2582A;
import p211v3.InterfaceC3202a;
import p220x2.C3339d;
import p229z1.C3490b;
import p229z1.C3493e;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: Y.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1476r {

    /* JADX INFO: renamed from: a */
    public boolean f5151a;

    /* JADX INFO: renamed from: b */
    public final Object f5152b;

    /* JADX INFO: renamed from: c */
    public Object f5153c;

    public C1476r(InterfaceC3494f interfaceC3494f) {
        this.f5152b = interfaceC3494f;
        this.f5153c = new C3493e();
    }

    /* JADX INFO: renamed from: a */
    public static final void m2605a(C1476r c1476r) {
        ((C2582A) c1476r.f5152b).m4976a();
        int i4 = 0;
        c1476r.f5151a = false;
        C0902d c0902d = (C0902d) c1476r.f5153c;
        int i5 = c0902d.f3519k;
        if (i5 > 0) {
            Object[] objArr = c0902d.f3517i;
            do {
                ((InterfaceC3202a) objArr[i4]).mo135a();
                i4++;
            } while (i4 < i5);
        }
        c0902d.m1680h();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m2606b(C1476r c1476r) {
        C2582A c2582a = (C2582A) c1476r.f5152b;
        Object[] objArr = c2582a.f8858b;
        long[] jArr = c2582a.f8857a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            C1475q c1475q = (C1475q) objArr[(i4 << 3) + i6];
                            c1475q.getClass();
                            EnumC1474p enumC1474p = (EnumC1474p) ((C2582A) AbstractC1461c.m2559D(c1475q).f5152b).m4980e(c1475q);
                            if (enumC1474p == null) {
                                AbstractC2350m.m4567E("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            c1475q.f5150x = enumC1474p;
                        }
                        j4 >>= 8;
                    }
                    if (i5 == 8) {
                        if (i4 != length) {
                            i4++;
                        }
                    }
                } else if (i4 != length) {
                    i4++;
                }
            }
        }
        c2582a.m4976a();
        c1476r.f5151a = false;
        ((C0902d) c1476r.f5153c).m1680h();
    }

    /* JADX INFO: renamed from: c */
    public void m2607c(double d3, double d4) {
        double[] dArr = (double[]) this.f5152b;
        double d5 = 1.0d;
        if (!this.f5151a) {
            d5 = 1.0d / (((dArr[7] * d4) + (dArr[3] * d3)) + dArr[15]);
        }
        double d6 = ((dArr[4] * d4) + (dArr[0] * d3) + dArr[12]) * d5;
        double d7 = ((dArr[5] * d4) + (dArr[1] * d3) + dArr[13]) * d5;
        double[] dArr2 = (double[]) this.f5153c;
        if (d6 < dArr2[0]) {
            dArr2[0] = d6;
        } else if (d6 > dArr2[1]) {
            dArr2[1] = d6;
        }
        if (d7 < dArr2[2]) {
            dArr2[2] = d7;
        } else if (d7 > dArr2[3]) {
            dArr2[3] = d7;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.w, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public void m2608d() {
        ?? r4 = this.f5152b;
        AbstractC1776p lifecycle = r4.getLifecycle();
        if (((C1785y) lifecycle).f6139d != EnumC1775o.f6124j) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.mo3597a(new C3490b(0, r4));
        C3493e c3493e = (C3493e) this.f5153c;
        c3493e.getClass();
        if (c3493e.f11812b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.mo3597a(new C1790d(2, c3493e));
        c3493e.f11812b = true;
        this.f5151a = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.w, java.lang.Object] */
    /* JADX INFO: renamed from: e */
    public void m2609e(Bundle bundle) {
        if (!this.f5151a) {
            m2608d();
        }
        C1785y c1785y = (C1785y) this.f5152b.getLifecycle();
        if (c1785y.f6139d.compareTo(EnumC1775o.f6126l) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c1785y.f6139d).toString());
        }
        C3493e c3493e = (C3493e) this.f5153c;
        if (!c3493e.f11812b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (c3493e.f11814d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        c3493e.f11813c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        c3493e.f11814d = true;
    }

    /* JADX INFO: renamed from: f */
    public void m2610f(C3339d c3339d) {
        synchronized (this.f5152b) {
            try {
                if (((ArrayDeque) this.f5153c) == null) {
                    this.f5153c = new ArrayDeque();
                }
                ((ArrayDeque) this.f5153c).add(c3339d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m2611g(C1395b c1395b) {
        C3339d c3339d;
        synchronized (this.f5152b) {
            if (((ArrayDeque) this.f5153c) != null && !this.f5151a) {
                this.f5151a = true;
                while (true) {
                    synchronized (this.f5152b) {
                        try {
                            c3339d = (C3339d) ((ArrayDeque) this.f5153c).poll();
                            if (c3339d == null) {
                                this.f5151a = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c3339d.m5930a(c1395b);
                }
            }
        }
    }

    public C1476r(int i4) {
        switch (i4) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f5152b = new Object();
                break;
            default:
                long[] jArr = AbstractC2588G.f8884a;
                this.f5152b = new C2582A();
                this.f5153c = new C0902d(new InterfaceC3202a[16]);
                break;
        }
    }

    public C1476r(boolean z4, double[] dArr, double[] dArr2) {
        this.f5151a = z4;
        this.f5152b = dArr;
        this.f5153c = dArr2;
    }
}
