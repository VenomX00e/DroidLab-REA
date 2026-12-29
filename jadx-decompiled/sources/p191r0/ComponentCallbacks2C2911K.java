package p191r0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p205u0.C3172a;

/* JADX INFO: renamed from: r0.K */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C2911K implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Configuration f9982i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3172a f9983j;

    public ComponentCallbacks2C2911K(Configuration configuration, C3172a c3172a) {
        this.f9982i = configuration;
        this.f9983j = c3172a;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f9982i;
        configuration2.updateFrom(configuration);
        Iterator it = this.f9983j.f10861a.entrySet().iterator();
        while (it.hasNext()) {
            if (((WeakReference) ((Map.Entry) it.next()).getValue()).get() != null) {
                throw new ClassCastException();
            }
            it.remove();
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f9983j.f10861a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        this.f9983j.f10861a.clear();
    }
}
