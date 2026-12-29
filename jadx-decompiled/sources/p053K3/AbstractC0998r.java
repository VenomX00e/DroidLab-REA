package p053K3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p029F3.InterfaceC0597j0;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: K3.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0998r extends AbstractC0982b implements InterfaceC0597j0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3802d = AtomicIntegerFieldUpdater.newUpdater(AbstractC0998r.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f3803c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC0998r(long j4, AbstractC0998r abstractC0998r, int i4) {
        super(abstractC0998r);
        this.f3803c = j4;
        this.cleanedAndPointers$volatile = i4 << 16;
    }

    @Override // p053K3.AbstractC0982b
    /* JADX INFO: renamed from: c */
    public final boolean mo1794c() {
        return f3802d.get(this) == mo1563f() && m1793b() != null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1813e() {
        return f3802d.addAndGet(this, -65536) == mo1563f() && m1793b() != null;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo1563f();

    /* JADX INFO: renamed from: g */
    public abstract void mo1564g(int i4, InterfaceC2547h interfaceC2547h);

    /* JADX INFO: renamed from: h */
    public final void m1814h() {
        if (f3802d.incrementAndGet(this) == mo1563f()) {
            m1795d();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1815i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f3802d;
            i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 == mo1563f() && m1793b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 65536 + i4));
        return true;
    }
}
