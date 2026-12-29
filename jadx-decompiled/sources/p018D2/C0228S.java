package p018D2;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.view.View;
import java.util.NoSuchElementException;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.S */
/* JADX INFO: loaded from: classes.dex */
public final class C0228S extends View {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f813i;

    /* JADX INFO: renamed from: j */
    public float f814j;

    /* JADX INFO: renamed from: k */
    public final Paint f815k;

    /* JADX INFO: renamed from: l */
    public final Paint f816l;

    /* JADX INFO: renamed from: m */
    public Object f817m;

    /* JADX INFO: renamed from: n */
    public Object f818n;

    /* JADX INFO: renamed from: o */
    public final Object f819o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0228S(Context context, int i4) {
        super(context);
        this.f813i = i4;
        switch (i4) {
            case 1:
                AbstractC3284h.m5898e(context, "context");
                super(context);
                this.f815k = new Paint(1);
                this.f819o = new Path();
                Paint paint = new Paint(1);
                paint.setColor(-1);
                paint.setTextSize(getResources().getDisplayMetrics().scaledDensity * 10.0f);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                paint.setShadowLayer(3.0f, 0.0f, 0.0f, -16777216);
                this.f816l = paint;
                setLayerType(1, null);
                setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0172D2(this, 1));
                break;
            default:
                this.f814j = 0.5f;
                Paint paint2 = new Paint(1);
                paint2.setColor(Color.parseColor("#14151C"));
                Paint.Style style = Paint.Style.FILL;
                paint2.setStyle(style);
                this.f815k = paint2;
                Paint paint3 = new Paint(1);
                paint3.setColor(-1);
                paint3.setStyle(style);
                this.f816l = paint3;
                Paint paint4 = new Paint(1);
                paint4.setColor(Color.parseColor("#33ADC6FF"));
                paint4.setStyle(style);
                this.f817m = paint4;
                this.f818n = new RectF();
                this.f819o = new RectF();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m542a(float f, int i4, int i5) {
        return Color.rgb((int) (((Color.red(i5) - Color.red(i4)) * f) + Color.red(i4)), (int) (((Color.green(i5) - Color.green(i4)) * f) + Color.green(i4)), (int) (((Color.blue(i5) - Color.blue(i4)) * f) + Color.blue(i4)));
    }

    /* JADX INFO: renamed from: c */
    public static final Paint m543c(SweepGradient sweepGradient, float f) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShader(sweepGradient);
        return paint;
    }

    /* JADX INFO: renamed from: e */
    public static int m544e(int i4) {
        float[] fArr = new float[3];
        Color.colorToHSV(i4, fArr);
        float f = fArr[1];
        if (f < 0.48f) {
            f = 0.48f;
        }
        fArr[1] = f;
        float f4 = fArr[2];
        if (f4 < 0.82f) {
            f4 = 0.82f;
        }
        fArr[2] = f4;
        return Color.HSVToColor(fArr);
    }

    /* JADX INFO: renamed from: b */
    public float m545b(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:157:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00d7  */
    /* JADX INFO: renamed from: d */
    public void m546d(Canvas canvas, String str, float f, float f4, float f5, float f6, int i4, boolean z4, String str2, float f7) {
        int[] iArr;
        float f8;
        int[] iArr2;
        Paint paint;
        Paint paint2;
        float f9;
        Paint paint3;
        float f10;
        float f11;
        Paint paint4;
        float f12;
        float f13;
        Path path = (Path) this.f819o;
        Paint paint5 = this.f815k;
        paint5.reset();
        paint5.setAntiAlias(true);
        switch (str2) {
            case "acid_lime":
                iArr = new int[]{Color.rgb(217, 255, 67), Color.rgb(85, 255, 184), Color.rgb(0, 194, 168)};
                break;
            case "solar_flare":
                iArr = new int[]{Color.rgb(255, 90, 95), Color.rgb(255, 179, 71), Color.rgb(255, 230, 109)};
                break;
            case "bubblegum":
                iArr = new int[]{Color.rgb(255, 79, 216), Color.rgb(155, 92, 255), Color.rgb(85, 245, 255)};
                break;
            case "velvet_night":
                iArr = new int[]{Color.rgb(255, 111, 216), Color.rgb(138, 92, 255), Color.rgb(59, 46, 255)};
                break;
            case "arctic_chrome":
                iArr = new int[]{Color.rgb(234, 246, 255), Color.rgb(139, 211, 255), Color.rgb(124, 156, 255)};
                break;
            default:
                iArr = new int[]{Color.rgb(102, 217, 255), Color.rgb(114, 241, 184), Color.rgb(183, 156, 255)};
                break;
        }
        int[] iArr3 = iArr;
        if (str.equals("spectrum")) {
            iArr2 = new int[]{Color.rgb(255, 94, 168), Color.rgb(255, 209, 102), Color.rgb(114, 241, 184), Color.rgb(102, 217, 255), Color.rgb(183, 156, 255)};
            f8 = 0.16f;
        } else if (z4) {
            f8 = 0.16f;
            iArr2 = new int[]{m542a(0.24f, i4, -1), i4, m542a(0.16f, i4, -16777216)};
        } else {
            f8 = 0.16f;
            iArr2 = iArr3;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        float f14 = f8;
        int[] iArr4 = iArr2;
        paint5.setShader(new LinearGradient(f, 0.0f, f4, 0.0f, iArr4, (float[]) null, tileMode));
        float f15 = 0.55f;
        float f16 = 4.0f;
        Shader shader = null;
        float f17 = 1.0f;
        switch (str.hashCode()) {
            case -1490325185:
                f15 = 0.55f;
                paint = paint5;
                shader = null;
                f4 = f4;
                if (str.equals("comet_tail")) {
                    path.reset();
                    float f18 = (f6 / 2.0f) + f5;
                    path.moveTo(f, f18);
                    path.lineTo(f4, f5);
                    path.quadTo((0.35f * f6) + f4, f18, f4, f5 + f6);
                    path.close();
                    canvas.drawPath(path, paint);
                    return;
                }
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case -880571574:
                f4 = f4;
                paint = paint5;
                shader = null;
                if (str.equals("pixel_march")) {
                    float fM545b = m545b(5.0f);
                    float fM545b2 = m545b(3.0f);
                    float f19 = f;
                    while (f19 < f4) {
                        float fMin = Math.min(f4, f19 + fM545b);
                        canvas.drawRoundRect(f19, f5, fMin, f5 + f6, m545b(1.0f), m545b(1.0f), paint);
                        f19 = fMin + fM545b2;
                    }
                    return;
                }
                f15 = 0.55f;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case -709511495:
                paint = paint5;
                shader = null;
                if (str.equals("liquid_glass")) {
                    canvas.drawRoundRect(f, f5, f4, f5 + f6, f6, f6, paint);
                    paint.setShader(null);
                    paint.setColor(Color.argb(155, 255, 255, 255));
                    canvas.drawRoundRect(m545b(3.0f) + f, m545b(1.0f) + f5, Math.max(m545b(3.0f) + f, f4 - m545b(4.0f)), (f6 * 0.32f) + f5, f6, f6, paint);
                    return;
                }
                f4 = f4;
                f15 = 0.55f;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case -455298889:
                paint = paint5;
                shader = null;
                if (str.equals("twin_stream")) {
                    canvas.drawRoundRect(f, f5, f4, (0.42f * f6) + f5, f6, f6, paint);
                    float f20 = f7 - f4;
                    float f21 = f7 - f;
                    if (iArr4.length == 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    int i5 = iArr4[iArr4.length - 1];
                    if (iArr4.length == 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    paint.setShader(new LinearGradient(f20, 0.0f, f21, 0.0f, new int[]{i5, iArr4[0]}, (float[]) null, tileMode));
                    canvas.drawRoundRect(f20, (0.58f * f6) + f5, f21, f5 + f6, f6, f6, paint);
                    return;
                }
                f4 = f4;
                f15 = 0.55f;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case -361032660:
                Canvas canvas2 = canvas;
                paint2 = paint5;
                float f22 = 4.0f;
                if (str.equals("segmented_pulse")) {
                    float fM545b3 = m545b(13.0f);
                    float fM545b4 = m545b(3.0f);
                    float[] fArr = {0.58f, 1.0f, 0.72f, 0.88f};
                    float f23 = ((f4 - f) * this.f814j) + f;
                    float f24 = f;
                    int i6 = 0;
                    while (f24 < f4) {
                        float fMin2 = Math.min(f4, f24 + fM545b3);
                        float f25 = f6 * fArr[i6 % 4];
                        float f26 = (f24 + fMin2) / 2.0f;
                        float f27 = (f6 / 2.0f) + f5;
                        float f28 = f27 - (f25 / 2.0f);
                        boolean z5 = Math.abs(f26 - f23) < (fM545b3 + fM545b4) * 0.7f;
                        canvas2.save();
                        canvas2.rotate(i6 % 2 == 0 ? -8.0f : 8.0f, f26, f27);
                        if (z5) {
                            Paint paint6 = new Paint(paint2);
                            paint6.setAlpha(150);
                            paint6.setMaskFilter(new BlurMaskFilter(m545b(f22), BlurMaskFilter.Blur.NORMAL));
                            f9 = f26;
                            canvas2.drawRoundRect(f24 - m545b(1.0f), f28 - m545b(1.0f), m545b(1.0f) + fMin2, m545b(1.0f) + f28 + f25, f25, f25, paint6);
                        } else {
                            f9 = f26;
                        }
                        canvas2 = canvas;
                        Paint paint7 = paint2;
                        canvas2.drawRoundRect(f24, f28, fMin2, f28 + f25, f25, f25, paint7);
                        if (z5) {
                            Paint paint8 = new Paint(1);
                            paint8.setColor(-1);
                            canvas2.drawCircle(f9, f27, Math.max(m545b(1.2f), f25 * f14), paint8);
                        }
                        canvas2.restore();
                        f24 = fMin2 + fM545b4;
                        i6++;
                        fM545b3 = fM545b3;
                        paint2 = paint7;
                        f22 = 4.0f;
                    }
                    return;
                }
                paint = paint2;
                f15 = 0.55f;
                f4 = f4;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case -342419152:
                paint2 = paint5;
                if (str.equals("pulse_dots")) {
                    float f29 = f6 / 2.0f;
                    float f30 = f + f29;
                    while (f30 < f4) {
                        canvas.drawCircle(f30, f5 + f29, 0.38f * f6 * ((((float) Math.sin((((double) this.f814j) * 3.141592653589793d * ((double) 2)) + ((double) (f30 / Math.max(f6, 1.0f))))) * 0.24f) + 0.72f), paint2);
                        f30 += 1.3f * f6;
                    }
                    return;
                }
                paint = paint2;
                f15 = 0.55f;
                f4 = f4;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case -245783854:
                float f31 = f4;
                char c2 = 52429;
                Paint paint9 = paint5;
                if (!str.equals("digital_boxes")) {
                    paint = paint9;
                    f15 = 0.55f;
                    f4 = f31;
                    shader = null;
                    f12 = f6 / 2.0f;
                    f13 = f4;
                    canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                    if (str.equals("aurora_beam")) {
                        paint.setShader(shader);
                        paint.setColor(-1);
                        paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                        canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                        return;
                    }
                    return;
                }
                float fM545b5 = m545b(1.0f);
                int[] iArr5 = {7, 6, 3, 5, 7, 3};
                int i7 = 3;
                float f32 = (f6 - (2 * fM545b5)) / 3;
                float f33 = f32 + fM545b5;
                float f34 = f;
                int i8 = 0;
                while (f34 < f31) {
                    float fMin3 = Math.min(f31, f34 + f32);
                    float f35 = f34 + f33;
                    if (f35 >= f31) {
                        Paint paint10 = new Paint(paint9);
                        paint10.setAlpha(190);
                        paint10.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                        paint3 = paint9;
                        canvas.drawRoundRect(f34 - m545b(f17), f5 - m545b(f17), m545b(f17) + fMin3, m545b(f17) + f5 + f6, m545b(f17), m545b(f17), paint10);
                    } else {
                        paint3 = paint9;
                    }
                    int i9 = 0;
                    while (i9 < i7) {
                        if ((iArr5[i8 % 6] & (1 << i9)) == 0) {
                            f10 = f34;
                            f11 = fMin3;
                        } else {
                            float f36 = (i9 * f33) + f5;
                            float fSin = (((float) Math.sin((((double) this.f814j) * 3.141592653589793d * ((double) 2)) + (((double) i9) * 0.8d) + (((double) i8) * 1.1d))) * 0.25f) + 0.65f;
                            Paint paint11 = new Paint(paint3);
                            paint11.setAlpha(AbstractC3457a.m6059p((int) (fSin * 255), 0, 255));
                            float f37 = f34;
                            float f38 = fMin3;
                            canvas.drawRoundRect(f37, f36, f38, f36 + f32, m545b(0.7f), m545b(0.7f), paint11);
                            f10 = f37;
                            f11 = f38;
                            Paint paint12 = new Paint(1);
                            paint12.setColor(Color.argb(122, 255, 255, 255));
                            paint12.setStrokeWidth(m545b(0.55f));
                            canvas.drawLine(m545b(0.6f) + f10, m545b(0.6f) + f36, Math.max(m545b(0.6f) + f10, f11 - m545b(0.6f)), m545b(0.6f) + f36, paint12);
                        }
                        i9++;
                        f34 = f10;
                        fMin3 = f11;
                        i7 = 3;
                    }
                    i8++;
                    f32 = f32;
                    f31 = f4;
                    paint9 = paint3;
                    f34 = f35;
                    c2 = 52429;
                    i7 = 3;
                    f17 = 1.0f;
                }
                return;
            case 104083810:
                float f39 = f6;
                if (str.equals("morse")) {
                    float f40 = (f39 / 2.0f) + f5;
                    Paint paint13 = new Paint(1);
                    paint13.setColor(Color.argb(46, 255, 255, 255));
                    paint13.setStrokeWidth(m545b(1.0f));
                    canvas.drawLine(f, f40, f4, f40, paint13);
                    float[] fArr2 = {0.25f, 0.82f, 0.25f, 0.25f, 0.82f, 0.25f, 0.82f};
                    float fM545b6 = m545b(10.0f);
                    float fM545b7 = m545b(3.0f);
                    float f41 = f;
                    int i10 = 0;
                    while (f41 < f4) {
                        float f42 = fArr2[i10 % 7];
                        float fMin4 = Math.min(f4, (fM545b6 * f42) + f41);
                        float f43 = (i10 % 2 == 0 ? (-f39) * 0.13f : f39 * 0.13f) + f40;
                        if (f42 < 0.5f) {
                            canvas.drawCircle((f41 + fMin4) / 2.0f, f43, 0.23f * f39, paint5);
                            paint4 = paint5;
                        } else {
                            float f44 = 0.19f * f39;
                            Paint paint14 = paint5;
                            canvas.drawRoundRect(f41, f43 - f44, fMin4, f43 + f44, f6, f6, paint14);
                            paint4 = paint14;
                        }
                        i10++;
                        f39 = f6;
                        f16 = f16;
                        paint5 = paint4;
                        f41 = fMin4 + fM545b7;
                    }
                    float fMin5 = Math.min(((((float) Math.sin(((double) this.f814j) * 3.141592653589793d * ((double) 2))) * 0.04f) + 0.32f) * f6, (f4 - f) / 2.0f);
                    float fMax = Math.max(f + fMin5, f4 - fMin5);
                    path.reset();
                    path.moveTo(fMax, f40 - fMin5);
                    path.lineTo(fMax + fMin5, f40);
                    path.lineTo(fMax, f40 + fMin5);
                    path.lineTo(fMax - fMin5, f40);
                    path.close();
                    Paint paint15 = new Paint(1);
                    paint15.setColor(Color.argb(180, 255, 255, 255));
                    paint15.setMaskFilter(new BlurMaskFilter(m545b(f16), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawPath(path, paint15);
                    paint15.setMaskFilter(null);
                    paint15.setColor(-1);
                    canvas.drawPath(path, paint15);
                    return;
                }
                paint = paint5;
                shader = null;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case 1008648150:
                float fM545b8 = f;
                if (str.equals("plasma_wave")) {
                    path.reset();
                    float f45 = (f6 / 2.0f) + f5;
                    path.moveTo(fM545b8, f45);
                    while (fM545b8 <= f4) {
                        Path path2 = path;
                        path2.lineTo(fM545b8, AbstractC0025a.m39a((float) Math.sin((((double) this.f814j) * 3.141592653589793d * ((double) 2)) + ((double) (fM545b8 / m545b(7.0f)))), f6, 0.3f, f45));
                        fM545b8 += m545b(2.0f);
                        path = path2;
                    }
                    paint5.setStyle(Paint.Style.STROKE);
                    paint5.setStrokeWidth(0.46f * f6);
                    paint5.setStrokeCap(Paint.Cap.ROUND);
                    canvas.drawPath(path, paint5);
                    return;
                }
                paint = paint5;
                shader = null;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case 1064537505:
                paint = paint5;
                if (str.equals("minimal")) {
                    paint.setShader(null);
                    int iM542a = m542a(0.72f, iArr3[1], -1);
                    if (z4) {
                        iM542a = m542a(0.18f, iM542a, i4);
                    }
                    paint.setColor(iM542a);
                    float f46 = (f6 / 2.0f) + f5;
                    canvas.drawRoundRect(f, f46 - m545b(1.0f), f4, m545b(1.0f) + f46, m545b(2.0f), m545b(2.0f), paint);
                    return;
                }
                f4 = f4;
                f15 = 0.55f;
                shader = null;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
            case 1647784027:
                if (str.equals("neon_rail")) {
                    int iM542a2 = iArr3[1];
                    if (z4) {
                        iM542a2 = m542a(0.18f, iM542a2, i4);
                    }
                    int i11 = iM542a2;
                    paint5.setShader(null);
                    paint5.setColor(Color.argb(90, Color.red(i11), Color.green(i11), Color.blue(i11)));
                    paint5.setMaskFilter(new BlurMaskFilter(m545b(4.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawRoundRect(f, f5, f4, f5 + f6, f6, f6, paint5);
                    paint5.setMaskFilter(null);
                    paint5.setColor(m542a(0.72f, i11, -1));
                    canvas.drawRoundRect(f, (f6 * 0.3f) + f5, f4, (f6 * 0.7f) + f5, f6, f6, paint5);
                    return;
                }
            default:
                paint = paint5;
                shader = null;
                f12 = f6 / 2.0f;
                f13 = f4;
                canvas.drawRoundRect(f, f5, f13, f5 + f6, f12, f12, paint);
                if (str.equals("aurora_beam")) {
                    paint.setShader(shader);
                    paint.setColor(-1);
                    paint.setMaskFilter(new BlurMaskFilter(m545b(3.0f), BlurMaskFilter.Blur.NORMAL));
                    canvas.drawCircle(f13, f5 + f12, f6 * f15, paint);
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        switch (this.f813i) {
            case 1:
                super.onConfigurationChanged(configuration);
                post(new RunnableC0212N2(this, 1));
                break;
            default:
                super.onConfigurationChanged(configuration);
                break;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r50) {
        /*
            Method dump skipped, instruction units count: 3460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018D2.C0228S.onDraw(android.graphics.Canvas):void");
    }
}
