package p217x;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import p035H.InterfaceC0664F0;
import p044J.C0902d;

/* JADX INFO: renamed from: x.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3309b implements InterfaceC3305G, InterfaceC0664F0, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: o */
    public static long f11194o;

    /* JADX INFO: renamed from: i */
    public final View f11195i;

    /* JADX INFO: renamed from: k */
    public boolean f11197k;

    /* JADX INFO: renamed from: m */
    public boolean f11199m;

    /* JADX INFO: renamed from: n */
    public long f11200n;

    /* JADX INFO: renamed from: j */
    public final C0902d f11196j = new C0902d(new C3304F[16]);

    /* JADX INFO: renamed from: l */
    public final Choreographer f11198l = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public RunnableC3309b(View view) {
        float refreshRate;
        this.f11195i = view;
        if (f11194o == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f11194o = (long) (1000000000 / refreshRate);
        }
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: a */
    public final void mo1255a() {
        this.f11199m = true;
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: b */
    public final void mo1256b() {
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: c */
    public final void mo1257c() {
        this.f11199m = false;
        this.f11195i.removeCallbacks(this);
        this.f11198l.removeFrameCallback(this);
    }

    @Override // p217x.InterfaceC3305G
    /* JADX INFO: renamed from: d */
    public final void mo5919d(C3304F c3304f) {
        this.f11196j.m1675c(c3304f);
        if (this.f11197k) {
            return;
        }
        this.f11197k = true;
        this.f11195i.post(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        if (this.f11199m) {
            this.f11200n = j4;
            this.f11195i.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0902d c0902d = this.f11196j;
        if (c0902d.m1684l() || !this.f11197k || !this.f11199m || this.f11195i.getWindowVisibility() != 0) {
            this.f11197k = false;
            return;
        }
        C3308a c3308a = new C3308a(this.f11200n + f11194o);
        boolean z4 = false;
        while (c0902d.m1685m() && !z4) {
            if (c3308a.m5920a() <= 0 || ((C3304F) c0902d.f3517i[0]).m5915b(c3308a)) {
                z4 = true;
            } else {
                c0902d.m1687o(0);
            }
        }
        if (z4) {
            this.f11198l.postFrameCallback(this);
        } else {
            this.f11197k = false;
        }
    }
}
