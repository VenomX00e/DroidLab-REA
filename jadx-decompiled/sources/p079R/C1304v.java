package p079R;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p008B2.C0039g;
import p011C0.C0058e;
import p013C2.C0090P;
import p035H.C0654A0;
import p035H.C0713d;
import p044J.C0902d;
import p156j3.AbstractC2349l;
import p176o.C2582A;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: R.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1304v {

    /* JADX INFO: renamed from: a */
    public final AbstractC3285i f4732a;

    /* JADX INFO: renamed from: c */
    public boolean f4734c;

    /* JADX INFO: renamed from: g */
    public C0090P f4738g;

    /* JADX INFO: renamed from: h */
    public C1303u f4739h;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f4733b = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    public final C0654A0 f4735d = new C0654A0(4, this);

    /* JADX INFO: renamed from: e */
    public final C0058e f4736e = new C0058e(8, this);

    /* JADX INFO: renamed from: f */
    public final C0902d f4737f = new C0902d(new C1303u[16]);

    /* JADX INFO: renamed from: i */
    public long f4740i = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public C1304v(InterfaceC3204c interfaceC3204c) {
        this.f4732a = (AbstractC3285i) interfaceC3204c;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m2340a(C1304v c1304v) {
        boolean z4;
        Set set;
        Set set2;
        synchronized (c1304v.f4737f) {
            z4 = c1304v.f4734c;
        }
        if (z4) {
            return false;
        }
        boolean z5 = false;
        while (true) {
            AtomicReference atomicReference = c1304v.f4733b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                objSubList = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C0713d.m1402v("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set2 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z5;
            }
            synchronized (c1304v.f4737f) {
                C0902d c0902d = c1304v.f4737f;
                int i4 = c0902d.f3519k;
                if (i4 > 0) {
                    Object[] objArr = c0902d.f3517i;
                    int i5 = 0;
                    do {
                        z5 = ((C1303u) objArr[i5]).m2336b(set) || z5;
                        i5++;
                    } while (i5 < i4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2341b() {
        synchronized (this.f4737f) {
            C0902d c0902d = this.f4737f;
            int i4 = c0902d.f3519k;
            if (i4 > 0) {
                Object[] objArr = c0902d.f3517i;
                int i5 = 0;
                do {
                    C1303u c1303u = (C1303u) objArr[i5];
                    ((C2582A) c1303u.f4724e.f43j).m4976a();
                    c1303u.f4725f.m4976a();
                    ((C2582A) c1303u.f4730k.f43j).m4976a();
                    c1303u.f4731l.clear();
                    i5++;
                } while (i5 < i4);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2342c(Object obj, InterfaceC3204c interfaceC3204c, InterfaceC3202a interfaceC3202a) {
        Object obj2;
        C1303u c1303u;
        synchronized (this.f4737f) {
            C0902d c0902d = this.f4737f;
            int i4 = c0902d.f3519k;
            if (i4 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = c0902d.f3517i;
            int i5 = 0;
            while (true) {
                obj2 = objArr[i5];
                if (((C1303u) obj2).f4720a == interfaceC3204c) {
                    break;
                }
                i5++;
                if (i5 >= i4) {
                    obj2 = null;
                    break;
                }
            }
            c1303u = (C1303u) obj2;
            if (c1303u == null) {
                AbstractC3284h.m5896c(interfaceC3204c, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                AbstractC3298v.m5910d(1, interfaceC3204c);
                c1303u = new C1303u(interfaceC3204c);
                c0902d.m1675c(c1303u);
            }
        }
        C1303u c1303u2 = this.f4739h;
        long j4 = this.f4740i;
        if (j4 == -1 || j4 == C0713d.m1404x()) {
            try {
                this.f4739h = c1303u;
                this.f4740i = C0713d.m1404x();
                c1303u.m2335a(obj, this.f4736e, interfaceC3202a);
                return;
            } finally {
                this.f4739h = c1303u2;
                this.f4740i = j4;
            }
        }
        C0713d.m1377O("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j4 + "), currentThread={id=" + C0713d.m1404x() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX INFO: renamed from: d */
    public final void m2343d() {
        C0654A0 c0654a0 = this.f4735d;
        C0039g c0039g = AbstractC1298p.f4704a;
        AbstractC1298p.m2307f(C1296n.f4700l);
        synchronized (AbstractC1298p.f4705b) {
            AbstractC1298p.f4710g = AbstractC2349l.m4555a0(AbstractC1298p.f4710g, c0654a0);
        }
        this.f4738g = new C0090P(3, c0654a0);
    }
}
