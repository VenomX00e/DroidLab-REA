package p117b;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.InterfaceC1781u;
import androidx.lifecycle.InterfaceC1783w;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1792f implements InterfaceC1781u {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C1805s f6261i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractActivityC1798l f6262j;

    public /* synthetic */ C1792f(C1805s c1805s, AbstractActivityC1798l abstractActivityC1798l) {
        this.f6261i = c1805s;
        this.f6262j = abstractActivityC1798l;
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        if (enumC1774n == EnumC1774n.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM3672a = C1793g.f6263a.m3672a(this.f6262j);
            AbstractC3284h.m5898e(onBackInvokedDispatcherM3672a, "invoker");
            C1805s c1805s = this.f6261i;
            c1805s.f6315e = onBackInvokedDispatcherM3672a;
            OnBackInvokedDispatcher onBackInvokedDispatcher = c1805s.f6315e;
            OnBackInvokedCallback onBackInvokedCallback = c1805s.f6314d;
            if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
                return;
            }
            C1802p c1802p = C1802p.f6305a;
            if (c1805s.f6316f) {
                c1802p.m3684c(onBackInvokedDispatcher, onBackInvokedCallback);
                c1805s.f6316f = false;
            }
        }
    }
}
