package p018D2;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import p019D3.AbstractC0387h;
import p029F3.C0601l0;
import p113a1.C1587E;
import p157k.ViewOnKeyListenerC2368f;
import p157k.ViewOnKeyListenerC2380r;
import p159k1.C2412i;
import p191r0.AbstractC2940a;
import p191r0.C2893B;
import p191r0.C2933V0;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.x */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0368x implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1838i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1839j;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0368x(int i4, Object obj) {
        this.f1838i = i4;
        this.f1839j = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m863a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m864b(View view) {
    }

    /* JADX INFO: renamed from: c */
    private final void m865c(View view) {
    }

    /* JADX INFO: renamed from: d */
    private final void m866d(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f1838i) {
            case 0:
                AbstractC3284h.m5898e(view, "v");
                ((C0376z) this.f1839j).f1880j = true;
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C2893B c2893b = (C2893B) this.f1839j;
                AccessibilityManager accessibilityManager = c2893b.f9899g;
                accessibilityManager.addAccessibilityStateChangeListener(c2893b.f9901i);
                accessibilityManager.addTouchExplorationStateChangeListener(c2893b.f9902j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws IllegalAccessException, InvocationTargetException {
        boolean z4;
        switch (this.f1838i) {
            case 0:
                AbstractC3284h.m5898e(view, "v");
                ((C0376z) this.f1839j).f1880j = false;
                break;
            case 1:
                ViewOnKeyListenerC2368f viewOnKeyListenerC2368f = (ViewOnKeyListenerC2368f) this.f1839j;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC2368f.f8168F;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC2368f.f8168F = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC2368f.f8168F.removeGlobalOnLayoutListener(viewOnKeyListenerC2368f.f8178q);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ViewOnKeyListenerC2380r viewOnKeyListenerC2380r = (ViewOnKeyListenerC2380r) this.f1839j;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC2380r.f8271w;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC2380r.f8271w = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC2380r.f8271w.removeGlobalOnLayoutListener(viewOnKeyListenerC2380r.f8265q);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C2893B c2893b = (C2893B) this.f1839j;
                c2893b.f9904l.removeCallbacks(c2893b.f9893K);
                AccessibilityManager accessibilityManager = c2893b.f9899g;
                accessibilityManager.removeAccessibilityStateChangeListener(c2893b.f9901i);
                accessibilityManager.removeTouchExplorationStateChangeListener(c2893b.f9902j);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                AbstractC2940a abstractC2940a = (AbstractC2940a) this.f1839j;
                Iterator it = AbstractC0387h.m899c0(abstractC2940a.getParent(), C1587E.f5418q).iterator();
                while (true) {
                    z4 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            AbstractC3284h.m5898e(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z4 = true;
                            }
                        }
                    }
                }
                if (!z4) {
                    C2933V0 c2933v0 = abstractC2940a.f10060k;
                    if (c2933v0 != null) {
                        c2933v0.m5584e();
                    }
                    abstractC2940a.f10060k = null;
                    abstractC2940a.requestLayout();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((C0601l0) this.f1839j).mo1112a(null);
                break;
        }
    }
}
