package p191r0;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import p029F3.AbstractC0612r;
import p035H.C0736n0;
import p152i3.C2243j;
import p156j3.C2347j;
import p171m3.InterfaceC2547h;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: r0.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C2923Q extends AbstractC0612r {

    /* JADX INFO: renamed from: u */
    public static final C2243j f10013u = AbstractC2686a.m5179I(C2907I.f9965q);

    /* JADX INFO: renamed from: v */
    public static final C2919O f10014v = new C2919O(0);

    /* JADX INFO: renamed from: k */
    public final Choreographer f10015k;

    /* JADX INFO: renamed from: l */
    public final Handler f10016l;

    /* JADX INFO: renamed from: q */
    public boolean f10021q;

    /* JADX INFO: renamed from: r */
    public boolean f10022r;

    /* JADX INFO: renamed from: t */
    public final C0736n0 f10024t;

    /* JADX INFO: renamed from: m */
    public final Object f10017m = new Object();

    /* JADX INFO: renamed from: n */
    public final C2347j f10018n = new C2347j();

    /* JADX INFO: renamed from: o */
    public ArrayList f10019o = new ArrayList();

    /* JADX INFO: renamed from: p */
    public ArrayList f10020p = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final ChoreographerFrameCallbackC2921P f10023s = new ChoreographerFrameCallbackC2921P(this);

    public C2923Q(Choreographer choreographer, Handler handler) {
        this.f10015k = choreographer;
        this.f10016l = handler;
        this.f10024t = new C0736n0(choreographer, this);
    }

    /* JADX INFO: renamed from: p */
    public static final void m5581p(C2923Q c2923q) {
        Runnable runnable;
        boolean z4;
        do {
            synchronized (c2923q.f10017m) {
                C2347j c2347j = c2923q.f10018n;
                runnable = (Runnable) (c2347j.isEmpty() ? null : c2347j.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c2923q.f10017m) {
                    C2347j c2347j2 = c2923q.f10018n;
                    runnable = (Runnable) (c2347j2.isEmpty() ? null : c2347j2.removeFirst());
                }
            }
            synchronized (c2923q.f10017m) {
                if (c2923q.f10018n.isEmpty()) {
                    z4 = false;
                    c2923q.f10021q = false;
                } else {
                    z4 = true;
                }
            }
        } while (z4);
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        synchronized (this.f10017m) {
            this.f10018n.addLast(runnable);
            if (!this.f10021q) {
                this.f10021q = true;
                this.f10016l.post(this.f10023s);
                if (!this.f10022r) {
                    this.f10022r = true;
                    this.f10015k.postFrameCallback(this.f10023s);
                }
            }
        }
    }
}
