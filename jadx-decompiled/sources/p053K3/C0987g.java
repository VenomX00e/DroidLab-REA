package p053K3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p013C2.RunnableC0131r;
import p029F3.AbstractC0553A;
import p029F3.AbstractC0612r;
import p029F3.C0590g;
import p029F3.InterfaceC0554B;
import p029F3.InterfaceC0559G;
import p029F3.RunnableC0611q0;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: K3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0987g extends AbstractC0612r implements InterfaceC0554B {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3779p = AtomicIntegerFieldUpdater.newUpdater(C0987g.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC0554B f3780k;

    /* JADX INFO: renamed from: l */
    public final AbstractC0612r f3781l;

    /* JADX INFO: renamed from: m */
    public final int f3782m;

    /* JADX INFO: renamed from: n */
    public final C0991k f3783n;

    /* JADX INFO: renamed from: o */
    public final Object f3784o;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public C0987g(AbstractC0612r abstractC0612r, int i4) {
        InterfaceC0554B interfaceC0554B = abstractC0612r instanceof InterfaceC0554B ? (InterfaceC0554B) abstractC0612r : null;
        this.f3780k = interfaceC0554B == null ? AbstractC0553A.f2512a : interfaceC0554B;
        this.f3781l = abstractC0612r;
        this.f3782m = i4;
        this.f3783n = new C0991k();
        this.f3784o = new Object();
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: d */
    public final InterfaceC0559G mo1082d(long j4, RunnableC0611q0 runnableC0611q0, InterfaceC2547h interfaceC2547h) {
        return this.f3780k.mo1082d(j4, runnableC0611q0, interfaceC2547h);
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: e */
    public final void mo1083e(long j4, C0590g c0590g) {
        this.f3780k.mo1083e(j4, c0590g);
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        boolean z4;
        Runnable runnableM1796p;
        this.f3783n.m1802a(runnable);
        if (f3779p.get(this) < this.f3782m) {
            synchronized (this.f3784o) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3779p;
                if (atomicIntegerFieldUpdater.get(this) >= this.f3782m) {
                    z4 = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z4 = true;
                }
            }
            if (!z4 || (runnableM1796p = m1796p()) == null) {
                return;
            }
            this.f3781l.mo1104h(this, new RunnableC0131r(6, this, runnableM1796p, false));
        }
    }

    /* JADX INFO: renamed from: p */
    public final Runnable m1796p() {
        while (true) {
            Runnable runnable = (Runnable) this.f3783n.m1805d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f3784o) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3779p;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f3783n.m1804c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        return this.f3781l + ".limitedParallelism(" + this.f3782m + ')';
    }
}
