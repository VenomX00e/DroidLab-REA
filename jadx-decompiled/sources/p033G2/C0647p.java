package p033G2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;
import java.util.Iterator;
import java.util.List;
import p002A1.C0017c;
import p018D2.C0305j;
import p018D2.C0320m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: G2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0647p extends View {

    /* JADX INFO: renamed from: i */
    public final String f2702i;

    /* JADX INFO: renamed from: j */
    public final C0637f f2703j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC3202a f2704k;

    /* JADX INFO: renamed from: l */
    public final C0644m f2705l;

    /* JADX INFO: renamed from: m */
    public final C0641j f2706m;

    /* JADX INFO: renamed from: n */
    public ValueAnimator f2707n;

    /* JADX INFO: renamed from: o */
    public float f2708o;

    /* JADX INFO: renamed from: p */
    public DisplayCutout f2709p;

    /* JADX INFO: renamed from: q */
    public boolean f2710q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0647p(Context context, String str, C0637f c0637f, C0643l c0643l, C0644m c0644m) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        AbstractC3284h.m5898e(str, "effectId");
        this.f2702i = str;
        this.f2703j = c0637f;
        this.f2704k = c0643l;
        this.f2705l = c0644m;
        this.f2706m = new C0641j();
        setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m1251a() {
        ValueAnimator valueAnimator = this.f2707n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        this.f2707n = null;
        C0641j c0641j = this.f2706m;
        AbstractC0632a abstractC0632a = (AbstractC0632a) c0641j.f2672j;
        if (abstractC0632a != null) {
            abstractC0632a.f2632h.reset();
        }
        c0641j.f2672j = null;
        c0641j.f2671i = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m1252b(int i4, int i5) {
        Object next;
        PointF pointF;
        DisplayCutout displayCutout = this.f2709p;
        C0641j c0641j = this.f2706m;
        c0641j.getClass();
        String str = this.f2702i;
        AbstractC3284h.m5898e(str, "effectId");
        C0637f c0637f = this.f2703j;
        AbstractC3284h.m5898e(c0637f, "params");
        AbstractC0632a abstractC0632a = (AbstractC0632a) c0641j.f2672j;
        if (abstractC0632a != null) {
            abstractC0632a.f2632h.reset();
        }
        AbstractC0632a abstractC0632aM1237a = AbstractC0640i.m1237a(str);
        String str2 = c0637f.f2651b;
        AbstractC3284h.m5898e(str2, "focusPointId");
        float f = i4;
        float f4 = i5;
        EnumC0636e.f2645j.getClass();
        Iterator it = EnumC0636e.f2648m.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((EnumC0636e) next).f2649i.equalsIgnoreCase(str2));
        EnumC0636e enumC0636e = (EnumC0636e) next;
        if (enumC0636e == null) {
            enumC0636e = EnumC0636e.f2646k;
        }
        switch (enumC0636e.ordinal()) {
            case 0:
                pointF = new PointF(f * 0.5f, f4 * 0.5f);
                break;
            case 1:
                if (Build.VERSION.SDK_INT >= 28 && displayCutout != null) {
                    List boundingRects = displayCutout.getBoundingRects();
                    AbstractC3284h.m5897d(boundingRects, "getBoundingRects(...)");
                    if (!boundingRects.isEmpty()) {
                        Rect rect = (Rect) boundingRects.get(0);
                        pointF = new PointF(rect.exactCenterX(), rect.exactCenterY());
                    } else {
                        float f5 = f * 0.5f;
                        float safeInsetTop = displayCutout.getSafeInsetTop() / 2.0f;
                        if (safeInsetTop < 48.0f) {
                            safeInsetTop = 48.0f;
                        }
                        pointF = new PointF(f5, safeInsetTop);
                    }
                } else {
                    pointF = new PointF(f * 0.5f, 64.0f);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                pointF = new PointF(f * 0.5f, 0.0f);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                pointF = new PointF(f * 0.5f, f4);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                pointF = new PointF(0.0f, 0.0f);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                pointF = new PointF(f, 0.0f);
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                pointF = new PointF(0.0f, f4);
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                pointF = new PointF(f, f4);
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                pointF = new PointF(AbstractC3457a.m6058o(0.5f, 0.0f, 1.0f) * f, AbstractC3457a.m6058o(0.5f, 0.0f, 1.0f) * f4);
                break;
            default:
                throw new C0017c();
        }
        float f6 = pointF.x;
        float f7 = pointF.y;
        abstractC0632aM1237a.getClass();
        abstractC0632aM1237a.f2626b = f6;
        abstractC0632aM1237a.f2627c = f7;
        abstractC0632aM1237a.f2628d = c0637f;
        c0641j.f2672j = abstractC0632aM1237a;
        c0641j.f2671i = true;
        C3291o c3291o = new C3291o();
        ValueAnimator valueAnimator = this.f2707n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(AbstractC3457a.m6060q(c0637f.f2650a, 150L, 1000L));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C0305j(this, 3, c3291o));
        valueAnimatorOfFloat.addListener(new C0320m(this, 7, c3291o));
        valueAnimatorOfFloat.start();
        this.f2707n = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        AbstractC3284h.m5898e(windowInsets, "insets");
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2709p = windowInsets.getDisplayCutout();
        }
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        AbstractC3284h.m5897d(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getWidth() <= 0 || getHeight() <= 0 || this.f2710q) {
            return;
        }
        this.f2710q = true;
        m1252b(getWidth(), getHeight());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1251a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC0632a abstractC0632a;
        AbstractC3284h.m5898e(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.f2708o;
        if (f >= 1.0f) {
            canvas.drawColor(-16777216);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        C0641j c0641j = this.f2706m;
        c0641j.getClass();
        if (c0641j.f2671i && (abstractC0632a = (AbstractC0632a) c0641j.f2672j) != null) {
            abstractC0632a.mo1228a(canvas, AbstractC3457a.m6058o(f, 0.0f, 1.0f), width, height);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        if (i4 <= 0 || i5 <= 0 || this.f2710q) {
            return;
        }
        this.f2710q = true;
        m1252b(i4, i5);
    }
}
