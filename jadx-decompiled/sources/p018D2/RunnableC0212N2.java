package p018D2;

import android.content.Context;
import p146h2.C2148g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.N2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0212N2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f729i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0228S f730j;

    public /* synthetic */ RunnableC0212N2(C0228S c0228s, int i4) {
        this.f729i = i4;
        this.f730j = c0228s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f729i) {
            case 0:
                this.f730j.invalidate();
                break;
            default:
                C2148g c2148g = C0231S2.f852q;
                Context context = this.f730j.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                c2148g.m4366t(context).m575q();
                break;
        }
    }
}
