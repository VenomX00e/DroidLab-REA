package p034G3;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p005B.AbstractC0025a;
import p013C2.RunnableC0131r;
import p028F2.C0533q;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0612r;
import p029F3.C0590g;
import p029F3.C0595i0;
import p029F3.C0614s;
import p029F3.InterfaceC0554B;
import p029F3.InterfaceC0559G;
import p029F3.InterfaceC0574W;
import p029F3.RunnableC0611q0;
import p053K3.AbstractC0994n;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: G3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0651d extends AbstractC0612r implements InterfaceC0554B {

    /* JADX INFO: renamed from: k */
    public final Handler f2713k;

    /* JADX INFO: renamed from: l */
    public final String f2714l;

    /* JADX INFO: renamed from: m */
    public final boolean f2715m;

    /* JADX INFO: renamed from: n */
    public final C0651d f2716n;

    public C0651d(Handler handler, String str, boolean z4) {
        this.f2713k = handler;
        this.f2714l = str;
        this.f2715m = z4;
        this.f2716n = z4 ? this : new C0651d(handler, str, true);
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: d */
    public final InterfaceC0559G mo1082d(long j4, final RunnableC0611q0 runnableC0611q0, InterfaceC2547h interfaceC2547h) {
        if (j4 > 4611686018427387903L) {
            j4 = 4611686018427387903L;
        }
        if (this.f2713k.postDelayed(runnableC0611q0, j4)) {
            return new InterfaceC0559G() { // from class: G3.c
                @Override // p029F3.InterfaceC0559G
                /* JADX INFO: renamed from: a */
                public final void mo1092a() {
                    this.f2711i.f2713k.removeCallbacks(runnableC0611q0);
                }
            };
        }
        m1253p(interfaceC2547h, runnableC0611q0);
        return C0595i0.f2570i;
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: e */
    public final void mo1083e(long j4, C0590g c0590g) {
        RunnableC0131r runnableC0131r = new RunnableC0131r(c0590g, 4, this);
        if (j4 > 4611686018427387903L) {
            j4 = 4611686018427387903L;
        }
        if (this.f2713k.postDelayed(runnableC0131r, j4)) {
            c0590g.m1183t(new C0533q(this, 3, runnableC0131r));
        } else {
            m1253p(c0590g.f2565m, runnableC0131r);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0651d)) {
            return false;
        }
        C0651d c0651d = (C0651d) obj;
        return c0651d.f2713k == this.f2713k && c0651d.f2715m == this.f2715m;
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        if (this.f2713k.post(runnable)) {
            return;
        }
        m1253p(interfaceC2547h, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2713k) ^ (this.f2715m ? 1231 : 1237);
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: k */
    public final boolean mo1192k(InterfaceC2547h interfaceC2547h) {
        return (this.f2715m && AbstractC3284h.m5894a(Looper.myLooper(), this.f2713k.getLooper())) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public final void m1253p(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null) {
            interfaceC0574W.mo1112a(cancellationException);
        }
        C1090e c1090e = AbstractC0557E.f2515a;
        ExecutorC1089d.f4068k.mo1104h(interfaceC2547h, runnable);
    }

    @Override // p029F3.AbstractC0612r
    public final String toString() {
        C0651d c0651d;
        String str;
        C1090e c1090e = AbstractC0557E.f2515a;
        C0651d c0651d2 = AbstractC0994n.f3799a;
        if (this == c0651d2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c0651d = c0651d2.f2716n;
            } catch (UnsupportedOperationException unused) {
                c0651d = null;
            }
            str = this == c0651d ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f2714l;
        if (string == null) {
            string = this.f2713k.toString();
        }
        return this.f2715m ? AbstractC0025a.m47i(string, ".immediate") : string;
    }

    public C0651d(Handler handler) {
        this(handler, null, false);
    }
}
