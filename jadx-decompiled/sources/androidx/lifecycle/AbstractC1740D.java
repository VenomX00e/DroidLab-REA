package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1740D {
    /* JADX INFO: renamed from: a */
    public static final void m3567a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        AbstractC3284h.m5898e(activity, "activity");
        AbstractC3284h.m5898e(activityLifecycleCallbacks, "callback");
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
