package p191r0;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p116ui.focus.C1660a;
import p018D2.RunnableC0270c;
import p103Y.AbstractC1461c;
import p103Y.C1459a;
import p107Z.C1507d;
import p112a0.AbstractC1570n;
import p149i0.C2158a;
import p149i0.C2159b;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2970p extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10169j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2974r f10170k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2970p(C2974r c2974r, int i4) {
        super(1);
        this.f10169j = i4;
        this.f10170k = c2974r;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C1459a c1459a;
        boolean zRequestFocus;
        switch (this.f10169j) {
            case 0:
                KeyEvent keyEvent = ((C2159b) obj).f7445a;
                long jM6042f = AbstractC3457a.m6042f(keyEvent.getKeyCode());
                if (C2158a.m4374a(jM6042f, C2158a.f7437h)) {
                    c1459a = new C1459a(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (C2158a.m4374a(jM6042f, C2158a.f7435f)) {
                    c1459a = new C1459a(4);
                } else if (C2158a.m4374a(jM6042f, C2158a.f7434e)) {
                    c1459a = new C1459a(3);
                } else {
                    if (C2158a.m4374a(jM6042f, C2158a.f7432c) ? true : C2158a.m4374a(jM6042f, C2158a.f7440k)) {
                        c1459a = new C1459a(5);
                    } else {
                        if (C2158a.m4374a(jM6042f, C2158a.f7433d) ? true : C2158a.m4374a(jM6042f, C2158a.f7441l)) {
                            c1459a = new C1459a(6);
                        } else {
                            if (C2158a.m4374a(jM6042f, C2158a.f7436g) ? true : C2158a.m4374a(jM6042f, C2158a.f7438i) ? true : C2158a.m4374a(jM6042f, C2158a.f7442m)) {
                                c1459a = new C1459a(7);
                            } else {
                                c1459a = C2158a.m4374a(jM6042f, C2158a.f7431b) ? true : C2158a.m4374a(jM6042f, C2158a.f7439j) ? new C1459a(8) : null;
                            }
                        }
                    }
                }
                if (c1459a != null) {
                    int i4 = c1459a.f5112a;
                    if (AbstractC2686a.m5210y(keyEvent) == 2) {
                        C2974r c2974r = this.f10170k;
                        C1507d c1507dM5677w = c2974r.m5677w();
                        Boolean boolM3296c = ((C1660a) c2974r.getFocusOwner()).m3296c(i4, c1507dM5677w, new C2964m(c1459a, 5));
                        if (boolM3296c != null ? boolM3296c.booleanValue() : true) {
                            return Boolean.TRUE;
                        }
                        if (!(i4 == 1 || i4 == 2)) {
                            return Boolean.FALSE;
                        }
                        Integer numM2563H = AbstractC1461c.m2563H(i4);
                        if (numM2563H == null) {
                            throw new IllegalStateException("Invalid focus direction");
                        }
                        int iIntValue = numM2563H.intValue();
                        Rect rectM2976q = c1507dM5677w != null ? AbstractC1570n.m2976q(c1507dM5677w) : null;
                        if (rectM2976q == null) {
                            throw new IllegalStateException("Invalid rect");
                        }
                        View viewFindNextFocus = c2974r;
                        while (true) {
                            if (viewFindNextFocus != null) {
                                FocusFinder focusFinder = FocusFinder.getInstance();
                                View rootView = c2974r.getRootView();
                                AbstractC3284h.m5896c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                                if (viewFindNextFocus != null) {
                                    if (!viewFindNextFocus.equals(c2974r)) {
                                        ViewParent parent = viewFindNextFocus.getParent();
                                        while (true) {
                                            if (parent != null) {
                                                if (parent != c2974r) {
                                                    parent = parent.getParent();
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                viewFindNextFocus = null;
                            }
                        }
                        if (AbstractC3284h.m5894a(viewFindNextFocus, c2974r)) {
                            viewFindNextFocus = null;
                        }
                        if (viewFindNextFocus != null) {
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            if (viewFindNextFocus instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) viewFindNextFocus;
                                if (viewGroup.isFocused()) {
                                    zRequestFocus = true;
                                } else if ((viewGroup.isFocusable() && !viewFindNextFocus.hasFocus()) || (viewFindNextFocus instanceof C2974r)) {
                                    zRequestFocus = viewFindNextFocus.requestFocus(numValueOf.intValue(), rectM2976q);
                                } else if (rectM2976q != null) {
                                    View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rectM2976q, numValueOf.intValue());
                                    zRequestFocus = viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(numValueOf.intValue(), rectM2976q) : viewFindNextFocus.requestFocus(numValueOf.intValue(), rectM2976q);
                                } else {
                                    View viewFindNextFocus2 = FocusFinder.getInstance().findNextFocus(viewGroup, viewFindNextFocus.hasFocus() ? viewFindNextFocus.findFocus() : null, numValueOf.intValue());
                                    zRequestFocus = viewFindNextFocus2 != null ? viewFindNextFocus2.requestFocus(numValueOf.intValue()) : viewFindNextFocus.requestFocus(numValueOf.intValue());
                                }
                            } else {
                                zRequestFocus = viewFindNextFocus.requestFocus(numValueOf.intValue(), rectM2976q);
                            }
                            if (zRequestFocus) {
                                return Boolean.TRUE;
                            }
                        }
                        if (!((C1660a) c2974r.getFocusOwner()).m3294a(i4, false, false)) {
                            return Boolean.TRUE;
                        }
                        Boolean boolM3296c2 = ((C1660a) c2974r.getFocusOwner()).m3296c(i4, null, new C2964m(c1459a, 4));
                        return Boolean.valueOf(boolM3296c2 != null ? boolM3296c2.booleanValue() : true);
                    }
                }
                return Boolean.FALSE;
            default:
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) obj;
                C2974r c2974r2 = this.f10170k;
                Handler handler = c2974r2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC3202a.mo135a();
                } else {
                    Handler handler2 = c2974r2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0270c(2, interfaceC3202a));
                    }
                }
                return C2246m.f7694a;
        }
    }
}
