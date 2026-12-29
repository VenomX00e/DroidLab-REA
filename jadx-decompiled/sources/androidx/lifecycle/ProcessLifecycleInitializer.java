package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import p002A1.C0015a;
import p002A1.InterfaceC0016b;
import p156j3.C2357t;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC0016b {
    @Override // p002A1.InterfaceC0016b
    /* JADX INFO: renamed from: a */
    public final List mo9a() {
        return C2357t.f8136i;
    }

    @Override // p002A1.InterfaceC0016b
    /* JADX INFO: renamed from: b */
    public final Object mo10b(Context context) {
        AbstractC3284h.m5898e(context, "context");
        C0015a c0015aM6c = C0015a.m6c(context);
        AbstractC3284h.m5897d(c0015aM6c, "getInstance(context)");
        if (!c0015aM6c.f38b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC1780t.f6134a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC3284h.m5896c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C1779s());
        }
        C1742F c1742f = C1742F.f6064q;
        c1742f.getClass();
        c1742f.f6069m = new Handler();
        c1742f.f6070n.m3602e(EnumC1774n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC3284h.m5896c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C1741E(c1742f));
        return c1742f;
    }
}
