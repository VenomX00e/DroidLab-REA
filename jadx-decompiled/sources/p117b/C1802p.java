package p117b;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p058M0.C1066q;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1802p {

    /* JADX INFO: renamed from: a */
    public static final C1802p f6305a = new C1802p();

    /* JADX INFO: renamed from: a */
    public final OnBackInvokedCallback m3682a(InterfaceC3202a interfaceC3202a) {
        AbstractC3284h.m5898e(interfaceC3202a, "onBackInvoked");
        return new C1066q(1, interfaceC3202a);
    }

    /* JADX INFO: renamed from: b */
    public final void m3683b(Object obj, int i4, Object obj2) {
        AbstractC3284h.m5898e(obj, "dispatcher");
        AbstractC3284h.m5898e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i4, (OnBackInvokedCallback) obj2);
    }

    /* JADX INFO: renamed from: c */
    public final void m3684c(Object obj, Object obj2) {
        AbstractC3284h.m5898e(obj, "dispatcher");
        AbstractC3284h.m5898e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
