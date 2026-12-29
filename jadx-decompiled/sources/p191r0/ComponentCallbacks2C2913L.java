package p191r0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p205u0.C3173b;

/* JADX INFO: renamed from: r0.L */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C2913L implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C3173b f9987i;

    public ComponentCallbacks2C2913L(C3173b c3173b) {
        this.f9987i = c3173b;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C3173b c3173b = this.f9987i;
        synchronized (c3173b) {
            c3173b.f10862a.m5040a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C3173b c3173b = this.f9987i;
        synchronized (c3173b) {
            c3173b.f10862a.m5040a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        C3173b c3173b = this.f9987i;
        synchronized (c3173b) {
            c3173b.f10862a.m5040a();
        }
    }
}
