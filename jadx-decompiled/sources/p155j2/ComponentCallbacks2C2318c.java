package p155j2;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p197s2.HandlerC3065d;

/* JADX INFO: renamed from: j2.c */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C2318c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: m */
    public static final ComponentCallbacks2C2318c f8055m = new ComponentCallbacks2C2318c();

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f8056i = new AtomicBoolean();

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f8057j = new AtomicBoolean();

    /* JADX INFO: renamed from: k */
    public final ArrayList f8058k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public boolean f8059l = false;

    /* JADX INFO: renamed from: a */
    public final void m4494a(boolean z4) {
        synchronized (f8055m) {
            try {
                ArrayList arrayList = this.f8058k;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    HandlerC3065d handlerC3065d = ((C2325j) obj).f8078a.f8076m;
                    handlerC3065d.sendMessage(handlerC3065d.obtainMessage(1, Boolean.valueOf(z4)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f8056i.compareAndSet(true, false);
        this.f8057j.set(true);
        if (zCompareAndSet) {
            m4494a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f8056i.compareAndSet(true, false);
        this.f8057j.set(true);
        if (zCompareAndSet) {
            m4494a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        if (i4 == 20 && this.f8056i.compareAndSet(false, true)) {
            this.f8057j.set(true);
            m4494a(true);
        }
    }
}
