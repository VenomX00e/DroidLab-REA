package p117b;

import android.app.Activity;
import android.window.OnBackInvokedDispatcher;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1793g {

    /* JADX INFO: renamed from: a */
    public static final C1793g f6263a = new C1793g();

    /* JADX INFO: renamed from: a */
    public final OnBackInvokedDispatcher m3672a(Activity activity) {
        AbstractC3284h.m5898e(activity, "activity");
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        AbstractC3284h.m5897d(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
        return onBackInvokedDispatcher;
    }
}
