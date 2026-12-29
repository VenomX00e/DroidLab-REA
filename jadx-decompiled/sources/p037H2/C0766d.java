package p037H2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p033G2.AbstractC0632a;
import p106Y2.AbstractC1489d;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0766d extends AbstractC0632a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3114i;

    /* JADX INFO: renamed from: j */
    public final Paint f3115j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0766d(int i4) {
        super("digital_disintegration", "Digital Disintegration", "Sci-Fi");
        this.f3114i = i4;
        switch (i4) {
            case 1:
                super("hologram_shutdown", "Hologram Shutdown", "Sci-Fi");
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                this.f3115j = paint;
                AbstractC2517d.m4914g(333);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                super("ink_spread", "Ink Spread", "Cinematic");
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.FILL);
                this.f3115j = paint2;
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                super("light_leak", "Light Leak", "Cinematic");
                Paint paint3 = new Paint(1);
                paint3.setStyle(Paint.Style.FILL);
                this.f3115j = paint3;
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                super("minimal_scale", "Minimal Scale & Fade", "Geometric");
                Paint paint4 = new Paint(1);
                paint4.setStyle(Paint.Style.STROKE);
                paint4.setStrokeWidth(4.0f);
                this.f3115j = paint4;
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                super("thermal_burnout", "Thermal Burnout", "Cinematic");
                Paint paint5 = new Paint(1);
                paint5.setStyle(Paint.Style.FILL);
                this.f3115j = paint5;
                break;
            default:
                Paint paint6 = new Paint();
                paint6.setStyle(Paint.Style.FILL);
                this.f3115j = paint6;
                AbstractC2517d.m4914g(4567);
                break;
        }
    }

    @Override // p033G2.AbstractC0632a
    /* JADX INFO: renamed from: a */
    public final void mo1228a(Canvas canvas, float f, int i4, int i5) {
        char c2;
        char c4;
        int iRgb;
        Canvas canvas2 = canvas;
        switch (this.f3114i) {
            case 0:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (220 * f), 0, 255), 0, 15, 5));
                    int i6 = ((int) (i4 / 36.0f)) + 1;
                    int i7 = ((int) (i5 / 36.0f)) + 1;
                    float f4 = f * 1.3f;
                    int i8 = 0;
                    while (i8 < i7) {
                        int i9 = 0;
                        while (i9 < i6) {
                            float f5 = i9 * 36.0f;
                            float f6 = i8 * 36.0f;
                            float f7 = (((i8 * 31) + (i9 * 17)) % 100) / 100.0f;
                            Paint paint = this.f3115j;
                            if (f7 < f4) {
                                paint.setColor(-16777216);
                                canvas2.drawRect(f5, f6, f5 + 36.0f, f6 + 36.0f, paint);
                            } else if (f7 < 0.25f + f4) {
                                paint.setColor(Color.argb(230, 0, AbstractC3457a.m6059p(((int) (f7 * 70)) + 180, 0, 255), 120));
                                canvas.drawRect(f5 + 2.0f, f6 + 2.0f, (f5 + 36.0f) - 2.0f, (f6 + 36.0f) - 2.0f, paint);
                            }
                            i9++;
                            canvas2 = canvas;
                        }
                        i8++;
                        canvas2 = canvas;
                    }
                }
                break;
            case 1:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f8 = i4;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (255 * f), 0, 255), 0, 10, 20));
                    float f9 = 16.0f;
                    int i10 = ((int) (i5 / 16.0f)) + 1;
                    int iM6059p = AbstractC3457a.m6059p((int) ((1.0f - f) * 220), 0, 255);
                    int i11 = 0;
                    while (i11 < i10) {
                        float f10 = i11 * f9;
                        float fSin = (float) (Math.sin((((double) i11) * 2.0d) + (((double) f) * 18.0d)) * ((double) (40.0f * f)));
                        float f11 = iM6059p;
                        int iArgb = Color.argb((int) (0.7f * f11), 0, 240, 255);
                        Paint paint2 = this.f3115j;
                        paint2.setColor(iArgb);
                        canvas2.drawRect(fSin, f10, f8 + fSin, 3.0f + f10, paint2);
                        paint2.setColor(Color.argb((int) (f11 * 0.5f), 255, 30, 140));
                        canvas2 = canvas;
                        canvas2.drawRect((-fSin) * 0.8f, 4.0f + f10, f8 - (0.8f * fSin), f10 + 6.0f, paint2);
                        i11++;
                        i10 = i10;
                        f9 = 16.0f;
                    }
                    Paint paint3 = this.f2630f;
                    paint3.setStrokeWidth(3.0f);
                    paint3.setColor(Color.argb(iM6059p, 120, 230, 255));
                    float f12 = this.f2627c;
                    canvas.drawLine(0.0f, f12, f8, f12, paint3);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f13 = this.f2626b;
                    float f14 = this.f2627c;
                    float fHypot = ((float) Math.hypot(Math.max(f13, i4 - f13), Math.max(f14, i5 - f14))) * 1.3f * f;
                    int iM6059p2 = AbstractC3457a.m6059p((int) (f * 255), 0, 255);
                    int iArgb2 = Color.argb(iM6059p2, 30, 27, 75);
                    Paint paint4 = this.f3115j;
                    paint4.setColor(iArgb2);
                    canvas2.drawCircle(f13, f14, 1.15f * fHypot, paint4);
                    paint4.setColor(Color.argb(iM6059p2, 76, 29, 149));
                    canvas2.drawCircle(f13, f14, 0.95f * fHypot, paint4);
                    Paint paint5 = this.f2629e;
                    paint5.setColor(-16777216);
                    canvas2.drawCircle(f13, f14, 0.75f * fHypot, paint5);
                    float f15 = 0.35f * fHypot;
                    for (int i12 = 0; i12 < 10; i12++) {
                        double d3 = ((6.283185307179586d / ((double) 10)) * ((double) i12)) + ((double) (i12 * 0.2f));
                        double d4 = 0.85f * fHypot;
                        float fCos = ((float) (Math.cos(d3) * d4)) + f13;
                        float fSin2 = ((float) (Math.sin(d3) * d4)) + f14;
                        if (i12 % 2 == 0) {
                            iRgb = Color.rgb(2, 132, 199);
                            c2 = 149;
                            c4 = 29;
                        } else {
                            c2 = 149;
                            c4 = 29;
                            iRgb = Color.rgb(76, 29, 149);
                        }
                        paint4.setColor(iRgb);
                        canvas2.drawCircle(fCos, fSin2, f15, paint4);
                        canvas2.drawCircle(fCos, fSin2, 0.7f * f15, paint5);
                    }
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f16 = i4;
                    float f17 = i5;
                    Paint paint6 = this.f3115j;
                    if (f < 0.45f) {
                        float f18 = f / 0.45f;
                        int iM6059p3 = AbstractC3457a.m6059p((int) (240 * f18), 0, 255);
                        canvas2.drawColor(Color.argb(iM6059p3, 255, 183, 3));
                        float f19 = iM6059p3;
                        paint6.setColor(Color.argb((int) (0.8f * f19), 251, 133, 0));
                        canvas2.drawCircle(0.0f, 0.0f, f16 * 0.7f * f18, paint6);
                        paint6.setColor(Color.argb((int) (f19 * 0.7f), 230, 57, 70));
                        canvas2.drawCircle(f16, f17, 0.6f * f16 * f18, paint6);
                        paint6.setColor(Color.argb(iM6059p3, 255, 255, 240));
                        canvas2.drawRect(0.0f, 0.45f * f17, f16, 0.47f * f17, paint6);
                    } else {
                        float f20 = (f - 0.45f) / 0.55f;
                        AbstractC3457a.m6059p((int) (255 * f20), 0, 255);
                        canvas2.drawColor(-16777216);
                        float f21 = 1.0f - f20;
                        int iM6059p4 = AbstractC3457a.m6059p((int) (200 * f21), 0, 255);
                        if (iM6059p4 > 0) {
                            paint6.setColor(Color.argb(iM6059p4, 180, 20, 40));
                            canvas2.drawCircle(f16 * 0.5f, f17 * 0.5f, f16 * 0.4f * f21, paint6);
                        }
                    }
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f22 = i4;
                    float f23 = i5;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (255 * f), 0, 255), 0, 0, 0));
                    float f24 = 120.0f * f;
                    float f25 = f * 32.0f;
                    Path path = this.f2632h;
                    path.reset();
                    path.addRect(0.0f, 0.0f, f22, f23, Path.Direction.CW);
                    RectF rectF = this.f2631g;
                    rectF.set(f25, f25, f22 - f25, f23 - f25);
                    path.addRoundRect(rectF, f24, f24, Path.Direction.CCW);
                    Paint paint7 = this.f2629e;
                    paint7.setColor(-16777216);
                    canvas2.drawPath(path, paint7);
                    int iM6059p5 = AbstractC3457a.m6059p((int) ((1.0f - f) * 230), 0, 255);
                    int iArgb3 = Color.argb(iM6059p5, 99, 102, 241);
                    Paint paint8 = this.f3115j;
                    paint8.setColor(iArgb3);
                    canvas2.drawRoundRect(rectF, f24, f24, paint8);
                    paint8.setStrokeWidth(1.5f);
                    paint8.setColor(Color.argb((int) (iM6059p5 * 0.7f), 6, 182, 212));
                    canvas2.drawRoundRect(rectF, f24, f24, paint8);
                }
                break;
            default:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f26 = i4;
                    float f27 = this.f2626b;
                    float f28 = this.f2627c;
                    Paint paint9 = this.f3115j;
                    if (f < 0.35f) {
                        float f29 = f / 0.35f;
                        int iM6059p6 = AbstractC3457a.m6059p((int) (230 * f29), 0, 255);
                        canvas2.drawColor(Color.argb(iM6059p6, 255, 140, 0));
                        paint9.setColor(Color.argb((int) (iM6059p6 * 0.9f), 255, 255, 220));
                        canvas2.drawCircle(f27, f28, (1.0f - f29) * f26 * 0.4f, paint9);
                    } else if (f < 0.7f) {
                        float f30 = (f - 0.35f) / 0.35f;
                        float f31 = 1.0f - f30;
                        canvas2.drawColor(Color.argb(235, (int) AbstractC1489d.m2657g(f30, 0.5f, 1.0f, 255), (int) (40 * f31), (int) (200 * f30)));
                        paint9.setColor(Color.argb(160, 180, 0, 255));
                        canvas2.drawCircle(f27, f28, f26 * 0.5f * f31, paint9);
                    } else {
                        int iM6059p7 = AbstractC3457a.m6059p((int) ((1.0f - ((f - 0.7f) / 0.3f)) * 255), 0, 255);
                        canvas2.drawColor(-16777216);
                        if (iM6059p7 > 0) {
                            canvas2.drawColor(Color.argb(iM6059p7, 10, 25, 70));
                        }
                    }
                }
                break;
        }
    }
}
