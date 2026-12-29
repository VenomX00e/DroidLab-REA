package p035H;

import android.view.Choreographer;
import p029F3.C0590g;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.E */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0661E implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2749i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0590g f2750j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3204c f2751k;

    public ChoreographerFrameCallbackC0661E(C0590g c0590g, C0736n0 c0736n0, InterfaceC3204c interfaceC3204c) {
        this.f2750j = c0590g;
        this.f2751k = interfaceC3204c;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        Object objM6062s;
        Object objM6062s2;
        int i4 = this.f2749i;
        InterfaceC3204c interfaceC3204c = this.f2751k;
        C0590g c0590g = this.f2750j;
        switch (i4) {
            case 0:
                C0663F c0663f = C0663F.f2775i;
                try {
                    objM6062s2 = interfaceC3204c.mo64h(Long.valueOf(j4));
                } catch (Throwable th) {
                    objM6062s2 = AbstractC3457a.m6062s(th);
                }
                c0590g.resumeWith(objM6062s2);
                break;
            default:
                try {
                    objM6062s = interfaceC3204c.mo64h(Long.valueOf(j4));
                } catch (Throwable th2) {
                    objM6062s = AbstractC3457a.m6062s(th2);
                }
                c0590g.resumeWith(objM6062s);
                break;
        }
    }

    public ChoreographerFrameCallbackC0661E(C0590g c0590g, InterfaceC3204c interfaceC3204c) {
        this.f2750j = c0590g;
        this.f2751k = interfaceC3204c;
    }
}
