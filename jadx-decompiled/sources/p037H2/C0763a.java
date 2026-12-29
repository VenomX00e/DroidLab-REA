package p037H2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import p005B.AbstractC0025a;
import p033G2.AbstractC0632a;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p226y3.AbstractC3457a;
import p231z3.C3501e;

/* JADX INFO: renamed from: H2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0763a extends AbstractC0632a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3102i;

    /* JADX INFO: renamed from: j */
    public final Paint f3103j;

    /* JADX INFO: renamed from: k */
    public final Paint f3104k;

    /* JADX INFO: renamed from: l */
    public final Object f3105l;

    /* JADX INFO: renamed from: m */
    public final Object f3106m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0763a(int i4) {
        super("analog_static", "Analog Static", "Retro");
        this.f3102i = i4;
        switch (i4) {
            case 1:
                super("classic_crt", "Classic CRT", "Retro");
                Paint paint = new Paint(1);
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                this.f3103j = paint;
                this.f3104k = AbstractC0025a.m42d(1, style);
                this.f3105l = AbstractC0025a.m42d(1, style);
                this.f3106m = AbstractC0025a.m42d(1, style);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                super("vhs_shutdown", "VHS Shutdown", "Retro");
                Paint paint2 = new Paint();
                Paint.Style style2 = Paint.Style.FILL;
                paint2.setStyle(style2);
                this.f3103j = paint2;
                Paint paint3 = new Paint();
                paint3.setStyle(style2);
                this.f3104k = paint3;
                this.f3106m = AbstractC0025a.m42d(1, style2);
                this.f3105l = AbstractC2517d.m4914g(80);
                break;
            default:
                Paint paint4 = new Paint();
                paint4.setStyle(Paint.Style.FILL);
                this.f3103j = paint4;
                Paint paint5 = new Paint(1);
                paint5.setStyle(Paint.Style.STROKE);
                paint5.setStrokeWidth(2.0f);
                this.f3104k = paint5;
                this.f3105l = AbstractC2517d.m4914g(42);
                this.f3106m = new int[]{Color.rgb(0, 255, 255), Color.rgb(255, 0, 128), Color.rgb(255, 230, 0), Color.rgb(50, 255, 120), Color.rgb(255, 255, 255), Color.rgb(200, 220, 255)};
                break;
        }
    }

    @Override // p033G2.AbstractC0632a
    /* JADX INFO: renamed from: a */
    public final void mo1228a(Canvas canvas, float f, int i4, int i5) {
        Canvas canvas2 = canvas;
        switch (this.f3102i) {
            case 0:
                C3501e c3501e = (C3501e) this.f3105l;
                float f4 = 1.0f;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f5 = i4;
                    float f6 = i5;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (240 * f), 0, 255), 8, 8, 16));
                    float f7 = 1.0f - f;
                    int iM6059p = AbstractC3457a.m6059p((int) (230 * f7), 0, 255);
                    int i6 = (int) (140 * f7);
                    int i7 = 0;
                    while (true) {
                        Paint paint = this.f3103j;
                        if (i7 >= i6) {
                            float f8 = ((2.8f * f) % f4) * f6;
                            float f9 = f7 * 36.0f;
                            float f10 = iM6059p;
                            paint.setColor(Color.argb((int) (0.45f * f10), 255, 0, 80));
                            canvas.drawRect(0.0f, f8 - f9, f5, f8, paint);
                            paint.setColor(Color.argb((int) (f10 * 0.55f), 0, 255, 230));
                            canvas.drawRect(0.0f, f8, f5, f8 + f9, paint);
                            if (c3501e.mo6123c() < 0.7f) {
                                float fMo6123c = c3501e.mo6123c() * f6;
                                float fMo6123c2 = f5 * 0.6f * c3501e.mo6123c();
                                int iArgb = Color.argb(iM6059p, 255, 255, 255);
                                Paint paint2 = this.f3104k;
                                paint2.setColor(iArgb);
                                canvas.drawLine(fMo6123c2, fMo6123c, (c3501e.mo6123c() * 60.0f) + fMo6123c2, fMo6123c + 4.0f, paint2);
                            }
                        } else {
                            int[] iArr = (int[]) this.f3106m;
                            int i8 = iArr[c3501e.mo37f(0, iArr.length)];
                            float f11 = f4;
                            paint.setColor(Color.argb(iM6059p, Color.red(i8), Color.green(i8), Color.blue(i8)));
                            float fMo6123c3 = c3501e.mo6123c() * f5;
                            float fMo6123c4 = c3501e.mo6123c() * f6;
                            float fMo6123c5 = (c3501e.mo6123c() * 6.0f) + 14.0f;
                            canvas2.drawRect(fMo6123c3, fMo6123c4, fMo6123c3 + fMo6123c5, fMo6123c5 + fMo6123c4, paint);
                            i7++;
                            canvas2 = canvas;
                            f4 = f11;
                            i6 = i6;
                        }
                    }
                }
                break;
            case 1:
                Paint paint3 = (Paint) this.f3105l;
                Paint paint4 = (Paint) this.f3106m;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f12 = i4;
                    float f13 = i5;
                    float f14 = this.f2626b;
                    float f15 = this.f2627c;
                    float fM6058o = AbstractC3457a.m6058o(this.f2628d.f2655f, 0.2f, 2.5f);
                    float fM6058o2 = AbstractC3457a.m6058o(this.f2628d.f2656g, 0.2f, 3.0f);
                    Paint paint5 = this.f3103j;
                    Paint paint6 = this.f3104k;
                    if (f < 0.55f) {
                        float f16 = f / 0.55f;
                        float f17 = (f13 / 2.0f) * (1.0f - ((3.0f - (f16 * 2.0f)) * (f16 * f16)));
                        Paint paint7 = this.f2629e;
                        paint7.setColor(-16777216);
                        float f18 = f15 - f17;
                        canvas2.drawRect(0.0f, 0.0f, f12, f18 >= 0.0f ? f18 : 0.0f, paint7);
                        float f19 = f15 + f17;
                        canvas.drawRect(0.0f, f19 > f13 ? f13 : f19, f12, f13, paint7);
                        float fMax = Math.max(fM6058o2 * 2.5f, 0.18f * f17);
                        int iM6059p2 = AbstractC3457a.m6059p((int) ((1.0f - (f16 * 0.25f)) * 255 * fM6058o), 0, 255);
                        float f20 = iM6059p2;
                        paint6.setColor(Color.argb(AbstractC3457a.m6059p((int) (0.45f * f20), 0, 255), 140, 100, 255));
                        float f21 = 3.5f * fMax * fM6058o;
                        canvas.drawRect(0.0f, f15 - f21, f12, f15 + f21, paint6);
                        paint6.setColor(Color.argb(AbstractC3457a.m6059p((int) (f20 * 0.6f), 0, 255), 0, 235, 255));
                        float f22 = 1.8f * fMax * fM6058o;
                        canvas.drawRect(0.0f, f15 - f22, f12, f15 + f22, paint6);
                        int i9 = (int) (0.8f * f20);
                        paint4.setColor(Color.argb(AbstractC3457a.m6059p(i9, 0, 255), 255, 30, 80));
                        float f23 = f15 - fMax;
                        canvas.drawRect(0.0f, f23 - 3.0f, f12, f23, paint4);
                        paint4.setColor(Color.argb(AbstractC3457a.m6059p(i9, 0, 255), 30, 120, 255));
                        float f24 = f15 + fMax;
                        canvas.drawRect(0.0f, f24, f12, f24 + 3.0f, paint4);
                        paint5.setColor(Color.argb(iM6059p2, 255, 255, 255));
                        canvas.drawRect(0.0f, f23, f12, f24, paint5);
                    } else if (f < 0.9f) {
                        canvas2.drawColor(-16777216);
                        float f25 = (f - 0.55f) / 0.35f;
                        float f26 = (f12 / 2.0f) * (1.0f - (f25 * f25));
                        float fMax2 = Math.max(fM6058o2 * 2.5f, (1.0f - f25) * 6.0f);
                        int iM6059p3 = AbstractC3457a.m6059p((int) ((1.0f - (f25 * 0.2f)) * 255 * fM6058o), 0, 255);
                        float f27 = iM6059p3;
                        paint6.setColor(Color.argb(AbstractC3457a.m6059p((int) (0.5f * f27), 0, 255), 255, 0, 150));
                        float f28 = f14 - f26;
                        float f29 = fMax2 * 3.0f;
                        float f30 = f14 + f26;
                        canvas2.drawRect(f28 - 16.0f, f15 - f29, f30 + 16.0f, f15 + f29, paint6);
                        paint6.setColor(Color.argb(AbstractC3457a.m6059p((int) (f27 * 0.6f), 0, 255), 0, 240, 255));
                        float f31 = 1.6f * fMax2;
                        canvas.drawRect(f28 - 6.0f, f15 - f31, f30 + 6.0f, f15 + f31, paint6);
                        paint5.setColor(Color.argb(iM6059p3, 255, 255, 255));
                        canvas.drawRect(f28, f15 - fMax2, f30, f15 + fMax2, paint5);
                    } else {
                        canvas2.drawColor(-16777216);
                        float f32 = 1.0f - ((f - 0.9f) / 0.1f);
                        int iM6059p4 = AbstractC3457a.m6059p((int) (255 * f32 * fM6058o), 0, 255);
                        float fMax3 = Math.max(1.5f, f32 * 5.0f * fM6058o2);
                        float f33 = iM6059p4;
                        paint6.setColor(Color.argb(AbstractC3457a.m6059p((int) (0.4f * f33), 0, 255), 180, 50, 255));
                        canvas2.drawCircle(f14, f15, fMax3 * 6.0f, paint6);
                        paint6.setColor(Color.argb(AbstractC3457a.m6059p((int) (f33 * 0.7f), 0, 255), 0, 255, 240));
                        canvas2.drawCircle(f14, f15, fMax3 * 3.0f, paint6);
                        paint3.setColor(Color.argb(iM6059p4, 255, 255, 255));
                        canvas2.drawCircle(f14, f15, fMax3, paint3);
                    }
                }
                break;
            default:
                Paint paint8 = (Paint) this.f3106m;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f34 = i4;
                    float f35 = i5;
                    float f36 = this.f2627c;
                    float f37 = (f35 / 2.0f) * (1.0f - (f * f));
                    Paint paint9 = this.f2629e;
                    paint9.setColor(-16777216);
                    float f38 = f36 - f37;
                    canvas2.drawRect(0.0f, 0.0f, f34, f38 < 0.0f ? 0.0f : f38, paint9);
                    float f39 = f36 + f37;
                    canvas.drawRect(0.0f, f39 > f35 ? f35 : f39, f34, f35, paint9);
                    int iM6059p5 = AbstractC3457a.m6059p((int) ((1.0f - f) * 220), 0, 255);
                    float f40 = f * 36.0f;
                    int iArgb2 = Color.argb(iM6059p5, 0, 255, 255);
                    Paint paint10 = this.f3103j;
                    paint10.setColor(iArgb2);
                    int iArgb3 = Color.argb(iM6059p5, 255, 0, 90);
                    Paint paint11 = this.f3104k;
                    paint11.setColor(iArgb3);
                    if (f38 < 0.0f) {
                        f38 = 0.0f;
                    }
                    if (f39 > f35) {
                        f39 = f35;
                    }
                    float f41 = f38;
                    canvas.drawRect(0.0f, f41, f34, f38 + 5.0f, paint10);
                    canvas.drawRect(f40, f41 - 3.0f, f34 + f40, f41 + 2.0f, paint11);
                    canvas.drawRect(0.0f, f39 - 5.0f, f34, f39, paint10);
                    canvas.drawRect(-f40, f39 - 2.0f, f34 - f40, f39 + 3.0f, paint11);
                    float f42 = ((4.2f * f) % 1.0f) * f35;
                    if (f41 <= f42 && f42 <= f39) {
                        paint8.setColor(Color.argb((int) (iM6059p5 * 0.8f), 0, 255, 100));
                        canvas.drawRect(0.0f, f42, f34, f42 + 8.0f, paint8);
                        paint8.setColor(Color.argb(iM6059p5, 255, 255, 255));
                        canvas.drawRect(0.0f, f42 + 2.0f, f34, f42 + 5.0f, paint8);
                    }
                    for (int i10 = 0; i10 < 4; i10++) {
                        float f43 = (((i10 + 1.0f) / (4 + 1.0f)) * (f39 - f41)) + f41;
                        float fMo6123c6 = (((C3501e) this.f3105l).mo6123c() - 0.5f) * 24.0f * f;
                        paint10.setColor(Color.argb((int) (iM6059p5 * 0.4f), 0, 240, 255));
                        canvas.drawRect(fMo6123c6, f43, f34 + fMo6123c6, f43 + 3.0f, paint10);
                    }
                }
                break;
        }
    }
}
