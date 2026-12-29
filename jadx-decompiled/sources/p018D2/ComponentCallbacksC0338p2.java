package p018D2;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import p013C2.RunnableC0104c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacksC0338p2 implements ComponentCallbacks {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0343q2 f1591i;

    public ComponentCallbacksC0338p2(C0343q2 c0343q2) {
        this.f1591i = c0343q2;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC3284h.m5898e(configuration, "newConfig");
        C0343q2 c0343q2 = this.f1591i;
        c0343q2.f1678l.post(new RunnableC0104c(11, c0343q2));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
