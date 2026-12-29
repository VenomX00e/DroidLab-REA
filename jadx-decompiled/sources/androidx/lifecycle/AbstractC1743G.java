package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.G */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1743G {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m3569a(Activity activity, EnumC1774n enumC1774n) {
        AbstractC3284h.m5898e(enumC1774n, "event");
        if (activity instanceof InterfaceC1783w) {
            AbstractC1776p lifecycle = ((InterfaceC1783w) activity).getLifecycle();
            if (lifecycle instanceof C1785y) {
                ((C1785y) lifecycle).m3602e(enumC1774n);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3570b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            FragmentC1745I.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new FragmentC1745I.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC1745I(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
