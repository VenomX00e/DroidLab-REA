package p018D2;

import android.animation.ValueAnimator;
import android.provider.Settings;
import android.widget.FrameLayout;
import android.widget.TextView;
import p005B.AbstractC0025a;
import p159k1.C2412i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0348s implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1750a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1751b;

    public /* synthetic */ C0348s(int i4, Object obj) {
        this.f1750a = i4;
        this.f1751b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1750a) {
            case 0:
                ((C0360v) this.f1751b).m850e(((Float) AbstractC0025a.m44f(valueAnimator, "a", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                break;
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.f1751b;
                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "a", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                frameLayout.setScaleX(fFloatValue);
                frameLayout.setScaleY(fFloatValue);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0236U c0236u = (C0236U) this.f1751b;
                int iIntValue = ((Integer) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Int")).intValue();
                try {
                    if (Settings.System.canWrite(c0236u.f879a)) {
                        Settings.System.putInt(c0236u.f879a.getContentResolver(), "screen_brightness", iIntValue);
                    }
                    break;
                } catch (Exception unused) {
                }
                float fM6058o = AbstractC3457a.m6058o(iIntValue / 255, 0.0f, 1.0f);
                c0236u.f887i = fM6058o;
                C0228S c0228s = c0236u.f882d;
                if (c0228s != null) {
                    c0228s.f814j = AbstractC3457a.m6058o(fM6058o, 0.0f, 1.0f);
                    c0228s.invalidate();
                }
                C0221Q c0221q = c0236u.f883e;
                if (c0221q != null) {
                    c0221q.f789i = AbstractC3457a.m6058o(fM6058o, 0.0f, 1.0f);
                    c0221q.invalidate();
                }
                TextView textView = c0236u.f884f;
                if (textView != null) {
                    textView.setText(((int) (fM6058o * 100)) + "%");
                }
                break;
            default:
                C0228S c0228s2 = (C0228S) this.f1751b;
                c0228s2.f814j = ((Float) AbstractC0025a.m44f(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                c0228s2.invalidate();
                break;
        }
    }
}
