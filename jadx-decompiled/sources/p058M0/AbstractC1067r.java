package p058M0;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: M0.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1067r {
    /* JADX INFO: renamed from: a */
    public static final OnBackInvokedCallback m1935a(InterfaceC3202a interfaceC3202a) {
        return new C1066q(0, interfaceC3202a);
    }

    /* JADX INFO: renamed from: b */
    public static final void m1936b(View view, Object obj) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
    }

    /* JADX INFO: renamed from: c */
    public static final void m1937c(View view, Object obj) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj);
    }
}
