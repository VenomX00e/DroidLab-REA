package p058M0;

import android.window.OnBackInvokedCallback;
import p069O2.AbstractActivityC1166c;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: M0.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1066q implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3961a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3962b;

    public /* synthetic */ C1066q(int i4, Object obj) {
        this.f3961a = i4;
        this.f3962b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f3961a) {
            case 0:
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) this.f3962b;
                if (interfaceC3202a != null) {
                    interfaceC3202a.mo135a();
                }
                break;
            case 1:
                InterfaceC3202a interfaceC3202a2 = (InterfaceC3202a) this.f3962b;
                AbstractC3284h.m5898e(interfaceC3202a2, "$onBackInvoked");
                interfaceC3202a2.mo135a();
                break;
            default:
                ((AbstractActivityC1166c) this.f3962b).onBackPressed();
                break;
        }
    }
}
