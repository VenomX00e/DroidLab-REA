package p018D2;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import p005B.AbstractC0025a;
import p023E2.C0411d;
import p033G2.C0647p;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;

/* JADX INFO: renamed from: D2.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0305j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1285c;

    public /* synthetic */ C0305j(Object obj, int i4, Object obj2) {
        this.f1283a = i4;
        this.f1284b = obj;
        this.f1285c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1283a) {
            case 0:
                C0340q c0340q = (C0340q) this.f1284b;
                C0335p c0335p = (C0335p) this.f1285c;
                AbstractC3284h.m5898e(valueAnimator, "it");
                WindowManager.LayoutParams layoutParams = c0340q.f1656g;
                if (layoutParams != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    AbstractC3284h.m5896c(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    layoutParams.x = ((Integer) animatedValue).intValue();
                    c0335p.m709F(layoutParams);
                    break;
                }
                break;
            case 1:
                ValueAnimator valueAnimator2 = (ValueAnimator) this.f1284b;
                C0195J1 c0195j1 = (C0195J1) this.f1285c;
                AbstractC3284h.m5898e(valueAnimator, "anim");
                if (!valueAnimator2.isPaused()) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    AbstractC3284h.m5896c(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                    c0195j1.f615y = ((Float) animatedValue2).floatValue();
                    c0195j1.invalidate();
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0411d c0411d = (C0411d) this.f1284b;
                C3292p c3292p = (C3292p) this.f1285c;
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                c0411d.f2001j.m24m(c0411d.m965c(fFloatValue - c3292p.f11161i));
                c3292p.f11161i = fFloatValue;
                break;
            default:
                C0647p c0647p = (C0647p) this.f1284b;
                C3291o c3291o = (C3291o) this.f1285c;
                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                c0647p.f2708o = fFloatValue2;
                if (fFloatValue2 >= 0.85f && !c3291o.f11160i) {
                    c3291o.f11160i = true;
                    InterfaceC3202a interfaceC3202a = c0647p.f2704k;
                    if (interfaceC3202a != null) {
                        interfaceC3202a.mo135a();
                    }
                }
                c0647p.invalidate();
                break;
        }
    }
}
