package p029F3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p053K3.AbstractC0981a;
import p053K3.C0986f;
import p053K3.C1000t;
import p152i3.C2246m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0594i extends AbstractC0579a0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f2568m;

    /* JADX INFO: renamed from: n */
    public final C0590g f2569n;

    public /* synthetic */ C0594i(C0590g c0590g, int i4) {
        this.f2568m = i4;
        this.f2569n = c0590g;
    }

    @Override // p029F3.AbstractC0579a0
    /* JADX INFO: renamed from: k */
    public final boolean mo1093k() {
        switch (this.f2568m) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p029F3.AbstractC0579a0
    /* JADX INFO: renamed from: l */
    public final void mo1094l(Throwable th) {
        switch (this.f2568m) {
            case 0:
                C0587e0 c0587e0M1128j = m1128j();
                C0590g c0590g = this.f2569n;
                Throwable thMo1129p = c0590g.mo1129p(c0587e0M1128j);
                if (c0590g.m1185w()) {
                    C0986f c0986f = (C0986f) c0590g.f2564l;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0986f.f3774p;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(c0986f);
                        C1000t c1000t = AbstractC0981a.f3764c;
                        if (AbstractC3284h.m5894a(obj, c1000t)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c0986f, c1000t, thMo1129p)) {
                                if (atomicReferenceFieldUpdater.get(c0986f) != c1000t) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(c0986f, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(c0986f) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                c0590g.mo1166l(thMo1129p);
                if (!c0590g.m1185w()) {
                    c0590g.m1178n();
                }
                break;
            default:
                this.f2569n.resumeWith(C2246m.f7694a);
                break;
        }
    }
}
