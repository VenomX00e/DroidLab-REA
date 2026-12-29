package p117b;

import android.window.OnBackInvokedCallback;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1804r {

    /* JADX INFO: renamed from: a */
    public static final C1804r f6310a = new C1804r();

    /* JADX INFO: renamed from: a */
    public final OnBackInvokedCallback m3685a(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2, InterfaceC3202a interfaceC3202a, InterfaceC3202a interfaceC3202a2) {
        AbstractC3284h.m5898e(interfaceC3204c, "onBackStarted");
        AbstractC3284h.m5898e(interfaceC3204c2, "onBackProgressed");
        AbstractC3284h.m5898e(interfaceC3202a, "onBackInvoked");
        AbstractC3284h.m5898e(interfaceC3202a2, "onBackCancelled");
        return new C1803q(interfaceC3204c, interfaceC3204c2, interfaceC3202a, interfaceC3202a2);
    }
}
