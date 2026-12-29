package p191r0;

import android.view.View;
import android.view.ViewGroup;
import com.lightsourcelabs.droidlab.R;
import p011C0.C0058e;
import p029F3.AbstractC0624y;
import p035H.AbstractC0747t;
import p035H.C0753w;
import p038H3.AbstractC0777j;
import p038H3.C0770c;
import p071P.C1192b;
import p079R.AbstractC1298p;
import p156j3.AbstractC2349l;
import p162l.C2488j0;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.X0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2937X0 {

    /* JADX INFO: renamed from: a */
    public static final ViewGroup.LayoutParams f10052a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX INFO: renamed from: a */
    public static final C2933V0 m5587a(AbstractC2940a abstractC2940a, AbstractC0747t abstractC0747t, C1192b c1192b) {
        C2974r c2974r;
        C0753w c0753w;
        C2933V0 c2933v0;
        if (AbstractC2957i0.f10114a.compareAndSet(false, true)) {
            C0770c c0770cM1561a = AbstractC0777j.m1561a(1, 6, null);
            AbstractC0624y.m1215r(AbstractC0624y.m1199b((InterfaceC2547h) C2923Q.f10013u.getValue()), null, new C2955h0(c0770cM1561a, null), 3);
            C0058e c0058e = new C0058e(21, c0770cM1561a);
            synchronized (AbstractC1298p.f4705b) {
                AbstractC1298p.f4711h = AbstractC2349l.m4555a0(AbstractC1298p.f4711h, c0058e);
            }
            AbstractC1298p.m2302a();
        }
        if (abstractC2940a.getChildCount() > 0) {
            View childAt = abstractC2940a.getChildAt(0);
            if (childAt instanceof C2974r) {
                c2974r = (C2974r) childAt;
            }
            if (c2974r == null) {
                c2974r = new C2974r(abstractC2940a.getContext(), abstractC0747t.mo1273h());
                abstractC2940a.addView(c2974r.getView(), f10052a);
            }
            c0753w = new C0753w(abstractC0747t, new C2488j0(c2974r.getRoot()));
            Object tag = c2974r.getView().getTag(R.id.wrapped_composition_tag);
            c2933v0 = tag instanceof C2933V0 ? (C2933V0) tag : null;
            if (c2933v0 == null) {
                c2933v0 = new C2933V0(c2974r, c0753w);
                c2974r.getView().setTag(R.id.wrapped_composition_tag, c2933v0);
            }
            c2933v0.m5585f(c1192b);
            if (!AbstractC3284h.m5894a(c2974r.getCoroutineContext(), abstractC0747t.mo1273h())) {
                c2974r.setCoroutineContext(abstractC0747t.mo1273h());
            }
            return c2933v0;
        }
        abstractC2940a.removeAllViews();
        c2974r = null;
        if (c2974r == null) {
            c2974r = new C2974r(abstractC2940a.getContext(), abstractC0747t.mo1273h());
            abstractC2940a.addView(c2974r.getView(), f10052a);
        }
        c0753w = new C0753w(abstractC0747t, new C2488j0(c2974r.getRoot()));
        Object tag2 = c2974r.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof C2933V0) {
        }
        if (c2933v0 == null) {
            c2933v0 = new C2933V0(c2974r, c0753w);
            c2974r.getView().setTag(R.id.wrapped_composition_tag, c2933v0);
        }
        c2933v0.m5585f(c1192b);
        if (!AbstractC3284h.m5894a(c2974r.getCoroutineContext(), abstractC0747t.mo1273h())) {
            c2974r.setCoroutineContext(abstractC0747t.mo1273h());
        }
        return c2933v0;
    }
}
