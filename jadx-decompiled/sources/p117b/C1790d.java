package p117b;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC1774n;
import androidx.lifecycle.InterfaceC1781u;
import androidx.lifecycle.InterfaceC1783w;
import p216w3.AbstractC3284h;
import p229z1.C3493e;

/* JADX INFO: renamed from: b.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1790d implements InterfaceC1781u {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f6258i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f6259j;

    public /* synthetic */ C1790d(int i4, Object obj) {
        this.f6258i = i4;
        this.f6259j = obj;
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        Window window;
        View viewPeekDecorView;
        switch (this.f6258i) {
            case 0:
                AbstractActivityC1798l abstractActivityC1798l = (AbstractActivityC1798l) this.f6259j;
                if (enumC1774n == EnumC1774n.ON_STOP && (window = abstractActivityC1798l.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                AbstractActivityC1798l abstractActivityC1798l2 = (AbstractActivityC1798l) this.f6259j;
                if (enumC1774n == EnumC1774n.ON_DESTROY) {
                    abstractActivityC1798l2.f6281j.f6909b = null;
                    if (!abstractActivityC1798l2.isChangingConfigurations()) {
                        abstractActivityC1798l2.getViewModelStore().m3590a();
                    }
                    ViewTreeObserverOnDrawListenerC1795i viewTreeObserverOnDrawListenerC1795i = abstractActivityC1798l2.f6285n;
                    AbstractActivityC1798l abstractActivityC1798l3 = viewTreeObserverOnDrawListenerC1795i.f6268l;
                    abstractActivityC1798l3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC1795i);
                    abstractActivityC1798l3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC1795i);
                }
                break;
            default:
                C3493e c3493e = (C3493e) this.f6259j;
                AbstractC3284h.m5898e(c3493e, "this$0");
                if (enumC1774n == EnumC1774n.ON_START) {
                    c3493e.f11816f = true;
                } else if (enumC1774n == EnumC1774n.ON_STOP) {
                    c3493e.f11816f = false;
                }
                break;
        }
    }
}
