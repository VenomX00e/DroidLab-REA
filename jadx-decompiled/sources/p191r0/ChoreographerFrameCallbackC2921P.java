package p191r0;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: r0.P */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC2921P implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2923Q f10007i;

    public ChoreographerFrameCallbackC2921P(C2923Q c2923q) {
        this.f10007i = c2923q;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        this.f10007i.f10016l.removeCallbacks(this);
        C2923Q.m5581p(this.f10007i);
        C2923Q c2923q = this.f10007i;
        synchronized (c2923q.f10017m) {
            if (c2923q.f10022r) {
                c2923q.f10022r = false;
                ArrayList arrayList = c2923q.f10019o;
                c2923q.f10019o = c2923q.f10020p;
                c2923q.f10020p = arrayList;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((Choreographer.FrameCallback) arrayList.get(i4)).doFrame(j4);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2923Q.m5581p(this.f10007i);
        C2923Q c2923q = this.f10007i;
        synchronized (c2923q.f10017m) {
            if (c2923q.f10019o.isEmpty()) {
                c2923q.f10015k.removeFrameCallback(this);
                c2923q.f10022r = false;
            }
        }
    }
}
