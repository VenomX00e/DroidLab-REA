package p053K3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0982b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3769a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0982b.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3770b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0982b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC0982b(AbstractC0998r abstractC0998r) {
        this._prev$volatile = abstractC0998r;
    }

    /* JADX INFO: renamed from: a */
    public final void m1792a() {
        f3770b.set(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0982b m1793b() {
        Object obj = f3769a.get(this);
        if (obj == AbstractC0981a.f3762a) {
            return null;
        }
        return (AbstractC0982b) obj;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1794c();

    /* JADX INFO: renamed from: d */
    public final void m1795d() {
        AbstractC0982b abstractC0982bM1793b;
        if (m1793b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3770b;
            AbstractC0982b abstractC0982b = (AbstractC0982b) atomicReferenceFieldUpdater.get(this);
            while (abstractC0982b != null && abstractC0982b.mo1794c()) {
                abstractC0982b = (AbstractC0982b) atomicReferenceFieldUpdater.get(abstractC0982b);
            }
            AbstractC0982b abstractC0982bM1793b2 = m1793b();
            AbstractC3284h.m5895b(abstractC0982bM1793b2);
            while (abstractC0982bM1793b2.mo1794c() && (abstractC0982bM1793b = abstractC0982bM1793b2.m1793b()) != null) {
                abstractC0982bM1793b2 = abstractC0982bM1793b;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC0982bM1793b2);
                AbstractC0982b abstractC0982b2 = ((AbstractC0982b) obj) == null ? null : abstractC0982b;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0982bM1793b2, obj, abstractC0982b2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(abstractC0982bM1793b2) != obj) {
                    }
                }
            }
            if (abstractC0982b != null) {
                f3769a.set(abstractC0982b, abstractC0982bM1793b2);
            }
            if (!abstractC0982bM1793b2.mo1794c() || abstractC0982bM1793b2.m1793b() == null) {
                if (abstractC0982b == null || !abstractC0982b.mo1794c()) {
                    return;
                }
            }
        }
    }
}
