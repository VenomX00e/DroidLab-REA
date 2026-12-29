package p023E2;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import java.util.Locale;
import p002A1.C0017c;
import p106Y2.AbstractC1489d;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0415h extends View {

    /* JADX INFO: renamed from: i */
    public EnumC0427t f2023i;

    /* JADX INFO: renamed from: j */
    public String f2024j;

    /* JADX INFO: renamed from: k */
    public String f2025k;

    /* JADX INFO: renamed from: l */
    public String f2026l;

    /* JADX INFO: renamed from: m */
    public float f2027m;

    /* JADX INFO: renamed from: n */
    public final C0429v f2028n;

    /* JADX INFO: renamed from: o */
    public float f2029o;

    /* JADX INFO: renamed from: p */
    public final C0429v f2030p;

    /* JADX INFO: renamed from: q */
    public final Paint f2031q;

    /* JADX INFO: renamed from: r */
    public final Paint f2032r;

    /* JADX INFO: renamed from: s */
    public final Paint f2033s;

    /* JADX INFO: renamed from: t */
    public final Paint f2034t;

    /* JADX INFO: renamed from: u */
    public final Paint f2035u;

    /* JADX INFO: renamed from: v */
    public final Paint f2036v;

    /* JADX INFO: renamed from: w */
    public final Paint f2037w;

    /* JADX INFO: renamed from: x */
    public final Paint f2038x;

    /* JADX INFO: renamed from: y */
    public final RectF f2039y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0415h(Context context) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        this.f2023i = EnumC0427t.f2109j;
        this.f2024j = "";
        this.f2025k = "";
        this.f2026l = "";
        final int i4 = 0;
        this.f2028n = new C0429v(0.0f, 1500.0f, 1.0f, new InterfaceC3204c(this) { // from class: E2.g

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0415h f2022j;

            {
                this.f2022j = this;
            }

            @Override // p211v3.InterfaceC3204c
            /* JADX INFO: renamed from: h */
            public final Object mo64h(Object obj) {
                int i5 = i4;
                float fFloatValue = ((Float) obj).floatValue();
                switch (i5) {
                    case 0:
                        C0415h c0415h = this.f2022j;
                        c0415h.f2027m = fFloatValue;
                        c0415h.setAlpha(fFloatValue);
                        c0415h.setVisibility(fFloatValue < 0.01f ? 4 : 0);
                        c0415h.invalidate();
                        break;
                    default:
                        C0415h c0415h2 = this.f2022j;
                        c0415h2.f2029o = fFloatValue;
                        c0415h2.invalidate();
                        break;
                }
                return C2246m.f7694a;
            }
        });
        this.f2029o = 0.5f;
        final int i5 = 1;
        this.f2030p = new C0429v(0.5f, 1500.0f, 0.75f, new InterfaceC3204c(this) { // from class: E2.g

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0415h f2022j;

            {
                this.f2022j = this;
            }

            @Override // p211v3.InterfaceC3204c
            /* JADX INFO: renamed from: h */
            public final Object mo64h(Object obj) {
                int i6 = i5;
                float fFloatValue = ((Float) obj).floatValue();
                switch (i6) {
                    case 0:
                        C0415h c0415h = this.f2022j;
                        c0415h.f2027m = fFloatValue;
                        c0415h.setAlpha(fFloatValue);
                        c0415h.setVisibility(fFloatValue < 0.01f ? 4 : 0);
                        c0415h.invalidate();
                        break;
                    default:
                        C0415h c0415h2 = this.f2022j;
                        c0415h2.f2029o = fFloatValue;
                        c0415h2.invalidate();
                        break;
                }
                return C2246m.f7694a;
            }
        });
        this.f2031q = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.f2032r = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(1174405120);
        paint2.setMaskFilter(new BlurMaskFilter(14.0f, BlurMaskFilter.Blur.NORMAL));
        this.f2033s = paint2;
        this.f2034t = new Paint(1);
        Paint paint3 = new Paint(1);
        paint3.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.f2035u = paint3;
        this.f2036v = new Paint(1);
        Paint paint4 = new Paint(1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        this.f2037w = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStrokeCap(cap);
        this.f2038x = paint5;
        this.f2039y = new RectF();
        setLayerType(1, null);
        setVisibility(4);
        m969a();
    }

    /* JADX INFO: renamed from: a */
    public final void m969a() {
        int color;
        int color2;
        int color3;
        boolean z4 = (getResources().getConfiguration().uiMode & 48) == 32;
        if (Build.VERSION.SDK_INT >= 31) {
            Context context = getContext();
            int i4 = R.color.system_neutral1_50;
            color = context.getColor(z4 ? R.color.system_neutral1_800 : 17170463);
            Context context2 = getContext();
            if (!z4) {
                i4 = R.color.system_neutral1_900;
            }
            color2 = context2.getColor(i4);
            color3 = getContext().getColor(z4 ? R.color.system_accent1_200 : R.color.system_accent1_600);
        } else {
            color = z4 ? -266329303 : -252381705;
            color2 = z4 ? -1249550 : -14934492;
            color3 = z4 ? -6307329 : -12882986;
        }
        this.f2031q.setColor(Color.argb(232, Color.red(color), Color.green(color), Color.blue(color)));
        this.f2032r.setColor(Color.argb(40, Color.red(color2), Color.green(color2), Color.blue(color2)));
        int iArgb = Color.argb(160, Color.red(color2), Color.green(color2), Color.blue(color2));
        Paint paint = this.f2034t;
        paint.setColor(iArgb);
        Paint paint2 = this.f2035u;
        paint2.setColor(color2);
        int iArgb2 = Color.argb(150, Color.red(color2), Color.green(color2), Color.blue(color2));
        Paint paint3 = this.f2036v;
        paint3.setColor(iArgb2);
        this.f2037w.setColor(Color.argb(90, Color.red(color2), Color.green(color2), Color.blue(color2)));
        this.f2038x.setColor(color3);
        Context context3 = getContext();
        AbstractC3284h.m5897d(context3, "getContext(...)");
        paint.setTextSize(TypedValue.applyDimension(1, 11.0f, context3.getResources().getDisplayMetrics()));
        Context context4 = getContext();
        AbstractC3284h.m5897d(context4, "getContext(...)");
        paint2.setTextSize(TypedValue.applyDimension(1, 20.0f, context4.getResources().getDisplayMetrics()));
        Context context5 = getContext();
        AbstractC3284h.m5897d(context5, "getContext(...)");
        paint3.setTextSize(TypedValue.applyDimension(1, 10.0f, context5.getResources().getDisplayMetrics()));
    }

    public final EnumC0427t getScreenEdge() {
        return this.f2023i;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m969a();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fApplyDimension;
        AbstractC3284h.m5898e(canvas, "canvas");
        if (this.f2027m < 0.01f) {
            return;
        }
        Context context = getContext();
        AbstractC3284h.m5897d(context, "getContext(...)");
        float fM5200o = AbstractC2686a.m5200o(context, 8.0f);
        float f = 1.0f - this.f2027m;
        Context context2 = getContext();
        AbstractC3284h.m5897d(context2, "getContext(...)");
        float fM5200o2 = AbstractC2686a.m5200o(context2, 22.0f) * f;
        canvas.save();
        int iOrdinal = this.f2023i.ordinal();
        if (iOrdinal == 0) {
            canvas.translate(-fM5200o2, 0.0f);
        } else if (iOrdinal == 1) {
            canvas.translate(fM5200o2, 0.0f);
        } else if (iOrdinal == 2) {
            canvas.translate(0.0f, -fM5200o2);
        } else {
            if (iOrdinal != 3) {
                throw new C0017c();
            }
            canvas.translate(0.0f, fM5200o2);
        }
        float width = getWidth() - fM5200o;
        float height = getHeight() - fM5200o;
        RectF rectF = this.f2039y;
        rectF.set(fM5200o, fM5200o, width, height);
        Context context3 = getContext();
        AbstractC3284h.m5897d(context3, "getContext(...)");
        float fM5200o3 = AbstractC2686a.m5200o(context3, 16.0f);
        canvas.drawRoundRect(rectF, fM5200o3, fM5200o3, this.f2033s);
        canvas.drawRoundRect(rectF, fM5200o3, fM5200o3, this.f2031q);
        Context context4 = getContext();
        AbstractC3284h.m5897d(context4, "getContext(...)");
        float fM5200o4 = AbstractC2686a.m5200o(context4, 1.0f);
        Paint paint = this.f2032r;
        paint.setStrokeWidth(fM5200o4);
        canvas.drawRoundRect(rectF, fM5200o3, fM5200o3, paint);
        float f4 = rectF.left;
        Context context5 = getContext();
        AbstractC3284h.m5897d(context5, "getContext(...)");
        float fM5200o5 = AbstractC2686a.m5200o(context5, 14.0f) + f4;
        float f5 = rectF.top;
        Context context6 = getContext();
        AbstractC3284h.m5897d(context6, "getContext(...)");
        float fM5200o6 = AbstractC2686a.m5200o(context6, 22.0f) + f5;
        String upperCase = this.f2024j.toUpperCase(Locale.ROOT);
        AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
        canvas.drawText(upperCase, fM5200o5, fM5200o6, this.f2034t);
        Context context7 = getContext();
        AbstractC3284h.m5897d(context7, "getContext(...)");
        float fM5200o7 = AbstractC2686a.m5200o(context7, 24.0f) + fM5200o6;
        canvas.drawText(this.f2025k, fM5200o5, fM5200o7, this.f2035u);
        Context context8 = getContext();
        AbstractC3284h.m5897d(context8, "getContext(...)");
        float fM5200o8 = AbstractC2686a.m5200o(context8, 16.0f) + fM5200o7;
        canvas.drawText(this.f2026l, fM5200o5, fM5200o8, this.f2036v);
        Context context9 = getContext();
        AbstractC3284h.m5897d(context9, "getContext(...)");
        float fM5200o9 = AbstractC2686a.m5200o(context9, 12.0f) + fM5200o8;
        Context context10 = getContext();
        AbstractC3284h.m5897d(context10, "getContext(...)");
        float fM5200o10 = AbstractC2686a.m5200o(context10, 14.0f) + fM5200o9;
        float f6 = rectF.right;
        Context context11 = getContext();
        AbstractC3284h.m5897d(context11, "getContext(...)");
        float fM5200o11 = f6 - AbstractC2686a.m5200o(context11, 14.0f);
        Context context12 = getContext();
        AbstractC3284h.m5897d(context12, "getContext(...)");
        float fM5200o12 = AbstractC2686a.m5200o(context12, 1.2f);
        Paint paint2 = this.f2037w;
        paint2.setStrokeWidth(fM5200o12);
        for (int i4 = 0; i4 < 21; i4++) {
            float fM2672v = AbstractC1489d.m2672v(fM5200o11, fM5200o5, i4 / (21 - 1.0f), fM5200o5);
            if (i4 % 5 == 0) {
                fApplyDimension = fM5200o9;
            } else {
                Context context13 = getContext();
                AbstractC3284h.m5897d(context13, "getContext(...)");
                fApplyDimension = TypedValue.applyDimension(1, 4.0f, context13.getResources().getDisplayMetrics()) + fM5200o9;
            }
            canvas.drawLine(fM2672v, fApplyDimension, fM2672v, fM5200o10, paint2);
        }
        Context context14 = getContext();
        AbstractC3284h.m5897d(context14, "getContext(...)");
        float fApplyDimension2 = TypedValue.applyDimension(1, 2.4f, context14.getResources().getDisplayMetrics());
        Paint paint3 = this.f2038x;
        paint3.setStrokeWidth(fApplyDimension2);
        float fM6058o = (AbstractC3457a.m6058o(this.f2029o, 0.0f, 1.0f) * (fM5200o11 - fM5200o5)) + fM5200o5;
        Context context15 = getContext();
        AbstractC3284h.m5897d(context15, "getContext(...)");
        float fApplyDimension3 = fM5200o9 - TypedValue.applyDimension(1, 3.0f, context15.getResources().getDisplayMetrics());
        Context context16 = getContext();
        AbstractC3284h.m5897d(context16, "getContext(...)");
        canvas.drawLine(fM6058o, fApplyDimension3, fM6058o, fM5200o10 + TypedValue.applyDimension(1, 3.0f, context16.getResources().getDisplayMetrics()), paint3);
        canvas.restore();
    }

    public final void setScreenEdge(EnumC0427t enumC0427t) {
        AbstractC3284h.m5898e(enumC0427t, "value");
        this.f2023i = enumC0427t;
        invalidate();
    }
}
