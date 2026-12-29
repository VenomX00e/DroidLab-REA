package p018D2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.Locale;
import p005B.AbstractC0025a;
import p024E3.AbstractC0444n;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0331o0 extends View {

    /* JADX INFO: renamed from: i */
    public final String f1470i;

    /* JADX INFO: renamed from: j */
    public final String f1471j;

    /* JADX INFO: renamed from: k */
    public final float f1472k;

    /* JADX INFO: renamed from: l */
    public final Paint f1473l;

    /* JADX INFO: renamed from: m */
    public final Paint f1474m;

    /* JADX INFO: renamed from: n */
    public final Paint f1475n;

    /* JADX INFO: renamed from: o */
    public float f1476o;

    /* JADX INFO: renamed from: p */
    public ValueAnimator f1477p;

    /* JADX INFO: renamed from: q */
    public float f1478q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0331o0(Context context, String str, String str2, float f) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        this.f1470i = str;
        this.f1471j = str2;
        this.f1472k = f;
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        this.f1473l = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        this.f1474m = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        this.f1475n = paint3;
        setLayerType(1, null);
    }

    /* JADX INFO: renamed from: a */
    public static int m699a(float f, int i4) {
        return Color.argb(AbstractC3457a.m6059p(Math.round(Color.alpha(i4) * f), 0, 255), Color.red(i4), Color.green(i4), Color.blue(i4));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r0.equals("gemini_wave") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r0.equals("side_bleed") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
    
        r0 = android.animation.ValueAnimator.ofFloat(0.15f, 1.0f);
        r0.setDuration(2400L);
        r0.setRepeatCount(-1);
        r0.setRepeatMode(2);
        r0.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());
        r2 = 1;
        r0.addUpdateListener(new p018D2.C0326n0(r6, r2));
        r0.start();
        r6.f1477p = r0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m700b() {
        String strM1035c0;
        String str = this.f1471j;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            strM1035c0 = AbstractC0444n.m1035c0(lowerCase, " ", "_");
        } else {
            strM1035c0 = "pulse";
        }
        final int i4 = 2;
        switch (strM1035c0.hashCode()) {
            case -1483849134:
                break;
            case -892381166:
                if (strM1035c0.equals("steady")) {
                    this.f1476o = 1.0f;
                    this.f1478q = 0.0f;
                    invalidate();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.15f, 1.0f);
                valueAnimatorOfFloat.setDuration(1800L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setRepeatMode(2);
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: D2.n0

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C0331o0 f1442b;

                    {
                        this.f1442b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        switch (i4) {
                            case 0:
                                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o0 = this.f1442b;
                                c0331o0.f1478q = fFloatValue;
                                c0331o0.invalidate();
                                break;
                            case 1:
                                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o1 = this.f1442b;
                                c0331o1.f1476o = fFloatValue2;
                                c0331o1.f1478q += 2.5f;
                                c0331o1.invalidate();
                                break;
                            default:
                                float fFloatValue3 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o2 = this.f1442b;
                                c0331o2.f1476o = fFloatValue3;
                                c0331o2.f1478q += 2.0f;
                                c0331o2.invalidate();
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat.start();
                this.f1477p = valueAnimatorOfFloat;
                break;
            case 109850348:
                if (strM1035c0.equals("sweep")) {
                    this.f1476o = 1.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 360.0f);
                    valueAnimatorOfFloat2.setDuration(3000L);
                    valueAnimatorOfFloat2.setRepeatCount(-1);
                    valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                    final int i5 = 0;
                    valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: D2.n0

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C0331o0 f1442b;

                        {
                            this.f1442b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            switch (i5) {
                                case 0:
                                    float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                    C0331o0 c0331o0 = this.f1442b;
                                    c0331o0.f1478q = fFloatValue;
                                    c0331o0.invalidate();
                                    break;
                                case 1:
                                    float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                    C0331o0 c0331o1 = this.f1442b;
                                    c0331o1.f1476o = fFloatValue2;
                                    c0331o1.f1478q += 2.5f;
                                    c0331o1.invalidate();
                                    break;
                                default:
                                    float fFloatValue3 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                    C0331o0 c0331o2 = this.f1442b;
                                    c0331o2.f1476o = fFloatValue3;
                                    c0331o2.f1478q += 2.0f;
                                    c0331o2.invalidate();
                                    break;
                            }
                        }
                    });
                    valueAnimatorOfFloat2.start();
                    this.f1477p = valueAnimatorOfFloat2;
                }
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.15f, 1.0f);
                valueAnimatorOfFloat3.setDuration(1800L);
                valueAnimatorOfFloat3.setRepeatCount(-1);
                valueAnimatorOfFloat3.setRepeatMode(2);
                valueAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: D2.n0

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C0331o0 f1442b;

                    {
                        this.f1442b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        switch (i4) {
                            case 0:
                                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o0 = this.f1442b;
                                c0331o0.f1478q = fFloatValue;
                                c0331o0.invalidate();
                                break;
                            case 1:
                                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o1 = this.f1442b;
                                c0331o1.f1476o = fFloatValue2;
                                c0331o1.f1478q += 2.5f;
                                c0331o1.invalidate();
                                break;
                            default:
                                float fFloatValue3 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o2 = this.f1442b;
                                c0331o2.f1476o = fFloatValue3;
                                c0331o2.f1478q += 2.0f;
                                c0331o2.invalidate();
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat3.start();
                this.f1477p = valueAnimatorOfFloat3;
                break;
            case 2030621379:
                break;
            default:
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.15f, 1.0f);
                valueAnimatorOfFloat4.setDuration(1800L);
                valueAnimatorOfFloat4.setRepeatCount(-1);
                valueAnimatorOfFloat4.setRepeatMode(2);
                valueAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: D2.n0

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C0331o0 f1442b;

                    {
                        this.f1442b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        switch (i4) {
                            case 0:
                                float fFloatValue = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o0 = this.f1442b;
                                c0331o0.f1478q = fFloatValue;
                                c0331o0.invalidate();
                                break;
                            case 1:
                                float fFloatValue2 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o1 = this.f1442b;
                                c0331o1.f1476o = fFloatValue2;
                                c0331o1.f1478q += 2.5f;
                                c0331o1.invalidate();
                                break;
                            default:
                                float fFloatValue3 = ((Float) AbstractC0025a.m44f(valueAnimator, "anim", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                                C0331o0 c0331o2 = this.f1442b;
                                c0331o2.f1476o = fFloatValue3;
                                c0331o2.f1478q += 2.0f;
                                c0331o2.invalidate();
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat4.start();
                this.f1477p = valueAnimatorOfFloat4;
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f1477p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f6 A[PHI: r16
      0x00f6: PHI (r16v8 char) = (r16v5 char), (r16v9 char) binds: [B:33:0x00f3, B:22:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0117 A[PHI: r16
      0x0117: PHI (r16v1 char) = (r16v0 char), (r16v5 char), (r16v6 char), (r16v7 char), (r16v9 char), (r16v10 char) binds: [B:16:0x0053, B:33:0x00f3, B:29:0x00c7, B:25:0x0099, B:22:0x008d, B:18:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String strM1035c0;
        char c2;
        int[] iArr;
        String strM1035c1;
        AbstractC3284h.m5898e(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width == 0.0f || height == 0.0f) {
            return;
        }
        float f = getContext().getResources().getDisplayMetrics().density;
        String str = this.f1470i;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase, "toLowerCase(...)");
            strM1035c0 = AbstractC0444n.m1035c0(lowerCase, " ", "_");
        } else {
            strM1035c0 = null;
        }
        if (strM1035c0 != null) {
            switch (strM1035c0.hashCode()) {
                case -1406381216:
                    c2 = 1;
                    if (!strM1035c0.equals("aurora")) {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#FF007F");
                        iArr[c2] = Color.parseColor("#7F00FF");
                        iArr[2] = Color.parseColor("#00F0FF");
                        iArr[3] = Color.parseColor("#FF007F");
                    } else {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#00F2FE");
                        iArr[c2] = Color.parseColor("#4FACFE");
                        iArr[2] = Color.parseColor("#00FF87");
                        iArr[3] = Color.parseColor("#00F2FE");
                    }
                    break;
                case -1264076821:
                    c2 = 1;
                    if (!strM1035c0.equals("deep_ocean")) {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#FF007F");
                        iArr[c2] = Color.parseColor("#7F00FF");
                        iArr[2] = Color.parseColor("#00F0FF");
                        iArr[3] = Color.parseColor("#FF007F");
                    } else {
                        iArr = new int[]{Color.parseColor("#0052D4"), Color.parseColor("#4364F7"), Color.parseColor("#6FB1FC"), Color.parseColor("#0052D4")};
                    }
                    break;
                case -298327088:
                    c2 = 1;
                    if (!strM1035c0.equals("solar_flare")) {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#FF007F");
                        iArr[c2] = Color.parseColor("#7F00FF");
                        iArr[2] = Color.parseColor("#00F0FF");
                        iArr[3] = Color.parseColor("#FF007F");
                    } else {
                        iArr = new int[]{Color.parseColor("#FF416C"), Color.parseColor("#FF4B2B"), Color.parseColor("#FF8C00"), Color.parseColor("#FF416C")};
                    }
                    break;
                case 842858452:
                    c2 = 1;
                    if (!strM1035c0.equals("aurora_borealis")) {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#FF007F");
                        iArr[c2] = Color.parseColor("#7F00FF");
                        iArr[2] = Color.parseColor("#00F0FF");
                        iArr[3] = Color.parseColor("#FF007F");
                    } else {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#00F2FE");
                        iArr[c2] = Color.parseColor("#4FACFE");
                        iArr[2] = Color.parseColor("#00FF87");
                        iArr[3] = Color.parseColor("#00F2FE");
                    }
                    break;
                case 1657903487:
                    c2 = 1;
                    if (!strM1035c0.equals("electric_forest")) {
                        iArr = new int[4];
                        iArr[0] = Color.parseColor("#FF007F");
                        iArr[c2] = Color.parseColor("#7F00FF");
                        iArr[2] = Color.parseColor("#00F0FF");
                        iArr[3] = Color.parseColor("#FF007F");
                    } else {
                        iArr = new int[]{Color.parseColor("#11998E"), Color.parseColor("#38EF7D"), Color.parseColor("#A8FF78"), Color.parseColor("#11998E")};
                    }
                    break;
                default:
                    c2 = 1;
                    iArr = new int[4];
                    iArr[0] = Color.parseColor("#FF007F");
                    iArr[c2] = Color.parseColor("#7F00FF");
                    iArr[2] = Color.parseColor("#00F0FF");
                    iArr[3] = Color.parseColor("#FF007F");
                    break;
            }
        } else {
            c2 = 1;
            iArr = new int[4];
            iArr[0] = Color.parseColor("#FF007F");
            iArr[c2] = Color.parseColor("#7F00FF");
            iArr[2] = Color.parseColor("#00F0FF");
            iArr[3] = Color.parseColor("#FF007F");
        }
        String str2 = this.f1471j;
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            AbstractC3284h.m5897d(lowerCase2, "toLowerCase(...)");
            strM1035c1 = AbstractC0444n.m1035c0(lowerCase2, " ", "_");
        } else {
            strM1035c1 = "pulse";
        }
        if (!strM1035c1.equals("side_bleed") && !strM1035c1.equals("gemini_wave")) {
            float f4 = 20.0f * f;
            float f5 = f * 5.0f;
            float f6 = this.f1472k * f;
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, width, height, iArr, new float[]{0.0f, 0.33f, 0.66f, 1.0f}, Shader.TileMode.CLAMP);
            if (this.f1478q != 0.0f) {
                Matrix matrix = new Matrix();
                matrix.postRotate(this.f1478q, width / 2.0f, height / 2.0f);
                linearGradient.setLocalMatrix(matrix);
            }
            Paint paint = this.f1473l;
            paint.setShader(linearGradient);
            paint.setStrokeWidth(f4);
            float f7 = 255;
            paint.setAlpha((int) (this.f1476o * 0.45f * f7));
            paint.setMaskFilter(new BlurMaskFilter(f * 10.0f, BlurMaskFilter.Blur.NORMAL));
            Paint paint2 = this.f1474m;
            paint2.setShader(linearGradient);
            paint2.setStrokeWidth(f5);
            paint2.setAlpha((int) (this.f1476o * f7));
            paint2.setMaskFilter(null);
            canvas.drawRoundRect(rectF, f6, f6, paint);
            canvas.drawRoundRect(rectF, f6, f6, paint2);
            return;
        }
        int[] iArr2 = iArr;
        float f8 = this.f1476o;
        float fM2674x = AbstractC1489d.m2674x(f8, 40.0f, 70.0f, f);
        int iM699a = m699a(f8 * 0.75f, iArr2[0]);
        int i4 = iArr2[c2];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, fM2674x, 0.0f, new int[]{iM699a, m699a(this.f1476o * 0.35f, i4), 0}, new float[]{0.0f, 0.4f, 1.0f}, tileMode);
        float f9 = width - fM2674x;
        LinearGradient linearGradient3 = new LinearGradient(width, 0.0f, f9, 0.0f, new int[]{m699a(this.f1476o * 0.75f, iArr2[iArr2.length - 1]), m699a(this.f1476o * 0.35f, iArr2[iArr2.length - 2]), 0}, new float[]{0.0f, 0.4f, 1.0f}, tileMode);
        Paint paint3 = this.f1475n;
        paint3.setShader(linearGradient2);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(15.0f * f, blur));
        canvas.drawRect(0.0f, 0.0f, fM2674x, height, paint3);
        paint3.setShader(linearGradient3);
        canvas.drawRect(f9, 0.0f, width, height, paint3);
        double radians = Math.toRadians(this.f1478q);
        float f10 = height / 2.0f;
        double d3 = height;
        double d4 = 0.25f;
        float fSin = f10 + ((float) (Math.sin(radians) * d3 * d4));
        float fCos = ((float) (Math.cos(radians) * d3 * d4)) + f10;
        float fM2674x2 = AbstractC1489d.m2674x(this.f1476o, 30.0f, 160.0f, f);
        paint3.setShader(new RadialGradient(0.0f, fSin, fM2674x2, new int[]{m699a(this.f1476o * 0.8f, iArr2[c2]), 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint3.setMaskFilter(new BlurMaskFilter(f * 25.0f, blur));
        canvas.drawCircle(0.0f, fSin, fM2674x2, paint3);
        paint3.setShader(new RadialGradient(width, fCos, fM2674x2, new int[]{m699a(this.f1476o * 0.8f, iArr2[iArr2.length - 2]), 0}, new float[]{0.0f, 1.0f}, tileMode));
        canvas.drawCircle(width, fCos, fM2674x2, paint3);
    }
}
