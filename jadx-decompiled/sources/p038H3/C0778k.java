package p038H3;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p029F3.InterfaceC0621v0;
import p053K3.AbstractC0998r;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0778k extends AbstractC0998r {

    /* JADX INFO: renamed from: e */
    public final C0770c f3161e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f3162f;

    public C0778k(long j4, C0778k c0778k, C0770c c0770c, int i4) {
        super(j4, c0778k, i4);
        this.f3161e = c0770c;
        this.f3162f = new AtomicReferenceArray(AbstractC0772e.f3138b * 2);
    }

    @Override // p053K3.AbstractC0998r
    /* JADX INFO: renamed from: f */
    public final int mo1563f() {
        return AbstractC0772e.f3138b;
    }

    @Override // p053K3.AbstractC0998r
    /* JADX INFO: renamed from: g */
    public final void mo1564g(int i4, InterfaceC2547h interfaceC2547h) {
        C0770c c0770c;
        int i5 = AbstractC0772e.f3138b;
        boolean z4 = i4 >= i5;
        if (z4) {
            i4 -= i5;
        }
        this.f3162f.get(i4 * 2);
        while (true) {
            Object objM1566k = m1566k(i4);
            boolean z5 = objM1566k instanceof InterfaceC0621v0;
            c0770c = this.f3161e;
            if (z5 || (objM1566k instanceof C0788u)) {
                if (m1565j(objM1566k, i4, z4 ? AbstractC0772e.f3146j : AbstractC0772e.f3147k)) {
                    m1568m(i4, null);
                    m1567l(i4, !z4);
                    if (z4) {
                        AbstractC3284h.m5895b(c0770c);
                        return;
                    }
                    return;
                }
            } else {
                if (objM1566k == AbstractC0772e.f3146j || objM1566k == AbstractC0772e.f3147k) {
                    break;
                }
                if (objM1566k != AbstractC0772e.f3143g && objM1566k != AbstractC0772e.f3142f) {
                    if (objM1566k == AbstractC0772e.f3145i || objM1566k == AbstractC0772e.f3140d || objM1566k == AbstractC0772e.f3148l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM1566k).toString());
                }
            }
        }
        m1568m(i4, null);
        if (z4) {
            AbstractC3284h.m5895b(c0770c);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1565j(Object obj, int i4, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i5 = (i4 * 2) + 1;
        do {
            atomicReferenceArray = this.f3162f;
            if (atomicReferenceArray.compareAndSet(i5, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i5) == obj);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final Object m1566k(int i4) {
        return this.f3162f.get((i4 * 2) + 1);
    }

    /* JADX INFO: renamed from: l */
    public final void m1567l(int i4, boolean z4) {
        if (z4) {
            C0770c c0770c = this.f3161e;
            AbstractC3284h.m5895b(c0770c);
            c0770c.m1538E((this.f3803c * ((long) AbstractC0772e.f3138b)) + ((long) i4));
        }
        m1814h();
    }

    /* JADX INFO: renamed from: m */
    public final void m1568m(int i4, Object obj) {
        this.f3162f.set(i4 * 2, obj);
    }

    /* JADX INFO: renamed from: n */
    public final void m1569n(int i4, Object obj) {
        this.f3162f.set((i4 * 2) + 1, obj);
    }
}
