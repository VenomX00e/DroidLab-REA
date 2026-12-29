package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1741E extends AbstractC1768h {
    final /* synthetic */ C1742F this$0;

    /* JADX INFO: renamed from: androidx.lifecycle.E$a */
    public static final class a extends AbstractC1768h {
        final /* synthetic */ C1742F this$0;

        public a(C1742F c1742f) {
            this.this$0 = c1742f;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            this.this$0.m3568b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            C1742F c1742f = this.this$0;
            int i4 = c1742f.f6065i + 1;
            c1742f.f6065i = i4;
            if (i4 == 1 && c1742f.f6068l) {
                c1742f.f6070n.m3602e(EnumC1774n.ON_START);
                c1742f.f6068l = false;
            }
        }
    }

    public C1741E(C1742F c1742f) {
        this.this$0 = c1742f;
    }

    @Override // androidx.lifecycle.AbstractC1768h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC3284h.m5898e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i4 = FragmentC1745I.f6073j;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC3284h.m5896c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((FragmentC1745I) fragmentFindFragmentByTag).f6074i = this.this$0.f6072p;
        }
    }

    @Override // androidx.lifecycle.AbstractC1768h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC3284h.m5898e(activity, "activity");
        C1742F c1742f = this.this$0;
        int i4 = c1742f.f6066j - 1;
        c1742f.f6066j = i4;
        if (i4 == 0) {
            Handler handler = c1742f.f6069m;
            AbstractC3284h.m5895b(handler);
            handler.postDelayed(c1742f.f6071o, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC3284h.m5898e(activity, "activity");
        AbstractC1740D.m3567a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC1768h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC3284h.m5898e(activity, "activity");
        C1742F c1742f = this.this$0;
        int i4 = c1742f.f6065i - 1;
        c1742f.f6065i = i4;
        if (i4 == 0 && c1742f.f6067k) {
            c1742f.f6070n.m3602e(EnumC1774n.ON_STOP);
            c1742f.f6068l = true;
        }
    }
}
