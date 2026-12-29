package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import p106Y2.C1496k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.I */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC1745I extends Fragment {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f6073j = 0;

    /* JADX INFO: renamed from: i */
    public C1496k f6074i;

    /* JADX INFO: renamed from: androidx.lifecycle.I$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final C1744H Companion = new C1744H();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC3284h.m5898e(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC3284h.m5898e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC3284h.m5898e(activity, "activity");
            int i4 = FragmentC1745I.f6073j;
            AbstractC1743G.m3569a(activity, EnumC1774n.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            int i4 = FragmentC1745I.f6073j;
            AbstractC1743G.m3569a(activity, EnumC1774n.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            int i4 = FragmentC1745I.f6073j;
            AbstractC1743G.m3569a(activity, EnumC1774n.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            int i4 = FragmentC1745I.f6073j;
            AbstractC1743G.m3569a(activity, EnumC1774n.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            int i4 = FragmentC1745I.f6073j;
            AbstractC1743G.m3569a(activity, EnumC1774n.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
            int i4 = FragmentC1745I.f6073j;
            AbstractC1743G.m3569a(activity, EnumC1774n.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC3284h.m5898e(activity, "activity");
            AbstractC3284h.m5898e(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC3284h.m5898e(activity, "activity");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3571a(EnumC1774n enumC1774n) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            AbstractC3284h.m5897d(activity, "activity");
            AbstractC1743G.m3569a(activity, enumC1774n);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m3571a(EnumC1774n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m3571a(EnumC1774n.ON_DESTROY);
        this.f6074i = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m3571a(EnumC1774n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C1496k c1496k = this.f6074i;
        if (c1496k != null) {
            ((C1742F) c1496k.f5212j).m3568b();
        }
        m3571a(EnumC1774n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C1496k c1496k = this.f6074i;
        if (c1496k != null) {
            C1742F c1742f = (C1742F) c1496k.f5212j;
            int i4 = c1742f.f6065i + 1;
            c1742f.f6065i = i4;
            if (i4 == 1 && c1742f.f6068l) {
                c1742f.f6070n.m3602e(EnumC1774n.ON_START);
                c1742f.f6068l = false;
            }
        }
        m3571a(EnumC1774n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m3571a(EnumC1774n.ON_STOP);
    }
}
