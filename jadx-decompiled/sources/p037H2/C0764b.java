package p037H2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import p005B.AbstractC0025a;
import p033G2.AbstractC0632a;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0764b extends AbstractC0632a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3107i;

    /* JADX INFO: renamed from: j */
    public final Paint f3108j;

    /* JADX INFO: renamed from: k */
    public final Paint f3109k;

    /* JADX INFO: renamed from: l */
    public final Object f3110l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0764b(int i4) {
        super("black_hole", "Black Hole", "Sci-Fi");
        this.f3107i = i4;
        switch (i4) {
            case 1:
                super("curtain_close", "Curtain Close", "Cinematic");
                Paint paint = new Paint();
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                this.f3108j = paint;
                Paint paint2 = new Paint();
                paint2.setStyle(style);
                this.f3109k = paint2;
                Paint paint3 = new Paint(1);
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(4.0f);
                this.f3110l = paint3;
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                super("old_computer", "Old Computer", "Retro");
                Paint paint4 = new Paint(1);
                Paint.Style style2 = Paint.Style.FILL;
                paint4.setStyle(style2);
                this.f3108j = paint4;
                this.f3109k = AbstractC0025a.m42d(1, style2);
                this.f3110l = AbstractC0025a.m42d(1, style2);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                super("page_fold", "Page Fold", "Cinematic");
                Paint paint5 = new Paint(1);
                Paint.Style style3 = Paint.Style.FILL;
                paint5.setStyle(style3);
                this.f3108j = paint5;
                this.f3109k = AbstractC0025a.m42d(1, style3);
                Paint paint6 = new Paint(1);
                paint6.setStyle(Paint.Style.STROKE);
                paint6.setStrokeWidth(3.0f);
                this.f3110l = paint6;
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                super("starfield_collapse", "Starfield Collapse", "Cinematic");
                Paint paint7 = new Paint(1);
                Paint.Style style4 = Paint.Style.FILL;
                paint7.setStyle(style4);
                this.f3108j = paint7;
                Paint paint8 = new Paint(1);
                paint8.setStyle(Paint.Style.STROKE);
                paint8.setStrokeWidth(2.5f);
                this.f3109k = paint8;
                this.f3110l = AbstractC0025a.m42d(1, style4);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                super("glass_shatter", "Glass Shatter", "Cinematic");
                Paint paint9 = new Paint(1);
                paint9.setStyle(Paint.Style.FILL);
                this.f3108j = paint9;
                Paint paint10 = new Paint(1);
                paint10.setStyle(Paint.Style.STROKE);
                paint10.setStrokeWidth(2.5f);
                this.f3109k = paint10;
                AbstractC2517d.m4914g(777);
                this.f3110l = new int[]{Color.rgb(0, 245, 255), Color.rgb(255, 110, 199), Color.rgb(255, 220, 100), Color.rgb(180, 255, 220)};
                break;
            default:
                Paint paint11 = new Paint(1);
                Paint.Style style5 = Paint.Style.STROKE;
                paint11.setStyle(style5);
                this.f3108j = paint11;
                Paint paint12 = new Paint(1);
                paint12.setStyle(Paint.Style.FILL);
                paint12.setColor(-16777216);
                this.f3109k = paint12;
                this.f3110l = AbstractC0025a.m42d(1, style5);
                break;
        }
    }

    @Override // p033G2.AbstractC0632a
    /* JADX INFO: renamed from: a */
    public final void mo1228a(Canvas canvas, float f, int i4, int i5) {
        char c2;
        Canvas canvas2 = canvas;
        switch (this.f3107i) {
            case 0:
                Paint paint = (Paint) this.f3110l;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f4 = this.f2626b;
                    float f5 = this.f2627c;
                    float f6 = 0.5f;
                    float f7 = 0.0f;
                    float fM6058o = AbstractC3457a.m6058o((((f - 1.0f) * 0.5f) + 1.0f) * f * f, 0.0f, 1.0f) * ((float) Math.hypot(Math.max(f4, i4 - f4), Math.max(f5, i5 - f5))) * AbstractC3457a.m6058o(this.f2628d.f2658i, 0.5f, 2.5f);
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (220 * f), 0, 255), 10, 0, 20));
                    float f8 = 1.0f - f;
                    int i6 = 180;
                    int iM6059p = AbstractC3457a.m6059p((int) (180 * f8), 0, 255);
                    paint.setStrokeWidth(3.0f);
                    paint.setColor(Color.argb(iM6059p, 255, 140, 20));
                    int i7 = 0;
                    while (i7 < 12) {
                        float f9 = f6;
                        float f10 = (float) ((((double) f) * 4.0d) + ((6.283185307179586d / ((double) 12)) * ((double) i7)));
                        float f11 = 10.0f + fM6058o;
                        float f12 = ((1.0f - (f * f9)) * 80.0f) + f11;
                        double d3 = f10;
                        double d4 = f10 + f9;
                        canvas2.drawLine((((float) Math.cos(d3)) * f11) + f4, (((float) Math.sin(d3)) * f11) + f5, (((float) Math.cos(d4)) * f12) + f4, (((float) Math.sin(d4)) * f12) + f5, paint);
                        i7++;
                        f6 = f9;
                        i6 = 180;
                        fM6058o = fM6058o;
                        f7 = f7;
                    }
                    float f13 = f7;
                    float f14 = fM6058o;
                    int i8 = i6;
                    canvas2.drawCircle(f4, f5, f14 < f13 ? f13 : f14, this.f3109k);
                    int iM6059p2 = AbstractC3457a.m6059p((int) ((1.0f - (f * 0.6f)) * 255), 0, 255);
                    float fMax = Math.max(4.0f, f8 * 14.0f);
                    Paint paint2 = this.f3108j;
                    paint2.setStrokeWidth(fMax);
                    paint2.setColor(Color.argb(iM6059p2, 255, 160, 40));
                    canvas2.drawCircle(f4, f5, f14, paint2);
                    paint2.setStrokeWidth(6.0f);
                    paint2.setColor(Color.argb((int) (iM6059p2 * 0.6f), i8, 80, 255));
                    canvas2.drawCircle(f4, f5, f14 + 14.0f, paint2);
                }
                break;
            case 1:
                Paint paint3 = (Paint) this.f3110l;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f15 = i4;
                    float f16 = i5;
                    float f17 = 0.5f * f15;
                    float f18 = 1.1f * f;
                    if (f18 > 1.0f) {
                        f18 = 1.0f;
                    }
                    float f19 = f17 * f18;
                    int iRgb = Color.rgb(74, 0, 20);
                    Paint paint4 = this.f3108j;
                    paint4.setColor(iRgb);
                    canvas2.drawRect(0.0f, 0.0f, f19, f16, paint4);
                    float f20 = f15 - f19;
                    canvas.drawRect(f20, 0.0f, f15, f16, paint4);
                    float f21 = f19 / 6;
                    float f22 = f21 < 1.0f ? 1.0f : f21;
                    for (int i9 = 0; i9 < 6; i9++) {
                        boolean z4 = i9 % 2 == 0;
                        int i10 = z4 ? 90 : 40;
                        int iRgb2 = z4 ? Color.rgb(160, 20, 50) : Color.rgb(30, 0, 10);
                        int iArgb = Color.argb(i10, Color.red(iRgb2), Color.green(iRgb2), Color.blue(iRgb2));
                        Paint paint5 = this.f3109k;
                        paint5.setColor(iArgb);
                        float f23 = i9 * f22;
                        canvas.drawRect(f23, 0.0f, f23 + f22, f16, paint5);
                        float f24 = f23 + f20;
                        canvas.drawRect(f24, 0.0f, f24 + f22, f16, paint5);
                    }
                    int iM6059p3 = AbstractC3457a.m6059p((int) ((1.0f - f) * 255), 0, 255);
                    paint3.setColor(Color.argb(iM6059p3, 255, 215, 0));
                    canvas.drawLine(f19, 0.0f, f19, f16, paint3);
                    canvas.drawLine(f20, 0.0f, f20, f16, paint3);
                    paint3.setStrokeWidth(1.5f);
                    paint3.setColor(Color.argb((int) (iM6059p3 * 0.6f), 255, 240, 150));
                    float f25 = f19 - 3.0f;
                    canvas.drawLine(f25, 0.0f, f25, f16, paint3);
                    float f26 = f20 + 3.0f;
                    canvas.drawLine(f26, 0.0f, f26, f16, paint3);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Paint paint6 = (Paint) this.f3110l;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                    break;
                } else {
                    float f27 = i4;
                    float f28 = i5;
                    float f29 = this.f2626b;
                    float f30 = this.f2627c;
                    float f31 = 1.0f - f;
                    float f32 = (f28 / 2.0f) * f31;
                    Paint paint7 = this.f2629e;
                    paint7.setColor(-16777216);
                    float f33 = f30 - f32;
                    canvas2.drawRect(0.0f, 0.0f, f27, f33 < 0.0f ? 0.0f : f33, paint7);
                    float f34 = f32 + f30;
                    canvas.drawRect(0.0f, f34 > f28 ? f28 : f34, f27, f28, paint7);
                    int iM6059p4 = AbstractC3457a.m6059p((int) (255 * f31), 0, 255);
                    float f35 = iM6059p4;
                    int iArgb2 = Color.argb((int) (0.35f * f35), 0, 200, 50);
                    Paint paint8 = this.f3108j;
                    paint8.setColor(iArgb2);
                    canvas.drawRect(0.0f, f30 - 22.0f, f27, 22.0f + f30, paint8);
                    paint8.setColor(Color.argb(iM6059p4, 51, 255, 51));
                    canvas.drawRect(0.0f, f30 - 3.5f, f27, f30 + 3.5f, paint8);
                    float fMax2 = Math.max(0.0f, f33);
                    float fMin = Math.min(f28, f34);
                    int iArgb3 = Color.argb((int) (f35 * 0.25f), 255, 176, 0);
                    Paint paint9 = this.f3109k;
                    paint9.setColor(iArgb3);
                    for (float f36 = fMax2; f36 < fMin; f36 += 12.0f) {
                        canvas.drawRect(0.0f, f36, f27, f36 + 1.5f, paint9);
                    }
                    if (((int) (10.0f * f)) % 2 == 0 && f31 > 0.15f) {
                        paint6.setColor(Color.argb(iM6059p4, 51, 255, 51));
                        canvas.drawRect(f29 - 14.0f, f30 - 18.0f, f29 + 14.0f, f30 + 18.0f, paint6);
                        break;
                    }
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                Paint paint10 = (Paint) this.f3110l;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f37 = (i4 + i5) * f;
                    Path path = this.f2632h;
                    path.reset();
                    path.moveTo(0.0f, f37);
                    path.lineTo(f37, 0.0f);
                    path.lineTo(0.0f, 0.0f);
                    path.close();
                    Paint paint11 = this.f2629e;
                    paint11.setColor(-16777216);
                    canvas2.drawPath(path, paint11);
                    Path path2 = new Path();
                    path2.moveTo(0.0f, f37);
                    float f38 = 0.55f * f37;
                    path2.lineTo(f38, f38);
                    path2.lineTo(f37, 0.0f);
                    path2.close();
                    int iRgb3 = Color.rgb(30, 41, 59);
                    Paint paint12 = this.f3108j;
                    paint12.setColor(iRgb3);
                    canvas2.drawPath(path2, paint12);
                    int iM6059p5 = AbstractC3457a.m6059p((int) ((1.0f - f) * 160), 0, 255);
                    int iArgb4 = Color.argb(iM6059p5, 99, 102, 241);
                    Paint paint13 = this.f3109k;
                    paint13.setColor(iArgb4);
                    canvas2.drawLine(0.0f, f37, f38, f38, paint13);
                    paint10.setColor(Color.argb(iM6059p5, 255, 255, 255));
                    canvas.drawLine(0.0f, f37, f37, 0.0f, paint10);
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                Paint paint14 = (Paint) this.f3110l;
                float f39 = 1.0f;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f40 = i5;
                    float f41 = this.f2626b;
                    float f42 = this.f2627c;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (240 * f), 0, 255), 4, 3, 10));
                    float f43 = 1.0f - f;
                    int iM6059p6 = AbstractC3457a.m6059p((int) (255 * f43), 0, 255);
                    float f44 = iM6059p6;
                    paint14.setColor(Color.argb((int) (0.35f * f44), 124, 58, 237));
                    canvas2.drawCircle(f41, f42, i4 * 0.4f * f43, paint14);
                    int i11 = 0;
                    while (i11 < 56) {
                        double d5 = (((double) (i11 * 2)) * 3.141592653589793d) / ((double) 56);
                        float f45 = (((i11 % 6) + 1) / 6.0f) * 0.65f * f40 * f43;
                        float f46 = f39;
                        float f47 = f40;
                        double d6 = f45;
                        int i12 = iM6059p6;
                        float fCos = ((float) (Math.cos(d5) * d6)) + f41;
                        float fSin = ((float) (Math.sin(d5) * d6)) + f42;
                        double d7 = f45 + ((f46 - f43) * 20.0f);
                        float fCos2 = ((float) (Math.cos(d5) * d7)) + f41;
                        float fSin2 = ((float) (Math.sin(d5) * d7)) + f42;
                        int iRgb4 = i11 % 3 == 0 ? Color.rgb(125, 211, 252) : Color.rgb(255, 255, 255);
                        int iArgb5 = Color.argb((int) (0.8f * f44), Color.red(iRgb4), Color.green(iRgb4), Color.blue(iRgb4));
                        Paint paint15 = this.f3109k;
                        paint15.setColor(iArgb5);
                        canvas2.drawLine(fCos, fSin, fCos2, fSin2, paint15);
                        int iArgb6 = Color.argb(i12, Color.red(iRgb4), Color.green(iRgb4), Color.blue(iRgb4));
                        Paint paint16 = this.f3108j;
                        paint16.setColor(iArgb6);
                        canvas2.drawCircle(fCos, fSin, 2.5f * f43, paint16);
                        i11++;
                        iM6059p6 = i12;
                        f39 = f46;
                        f40 = f47;
                    }
                }
                break;
            default:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f48 = this.f2626b;
                    float f49 = this.f2627c;
                    int i13 = 0;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (245 * f), 0, 255), 4, 6, 12));
                    float fHypot = (float) Math.hypot(i4, i5);
                    double d8 = 6.283185307179586d / ((double) 16);
                    int iM6059p7 = AbstractC3457a.m6059p((int) ((1.0f - f) * 240), 0, 255);
                    for (int i14 = 16; i13 < i14; i14 = 16) {
                        double d9 = ((double) i13) * d8;
                        float f50 = fHypot * f * 1.6f;
                        double d10 = d8;
                        double d11 = f50;
                        float fCos3 = f48 + ((float) (Math.cos(d9) * d11));
                        float fSin3 = ((float) (d11 * Math.sin(d9))) + f49;
                        int[] iArr = (int[]) this.f3110l;
                        int i15 = iArr[i13 % iArr.length];
                        int iArgb7 = Color.argb(iM6059p7, Color.red(i15), Color.green(i15), Color.blue(i15));
                        float f51 = f48;
                        float f52 = f49;
                        Paint paint17 = this.f3109k;
                        paint17.setColor(iArgb7);
                        canvas2.drawLine(f51, f52, fCos3, fSin3, paint17);
                        double d12 = f50 * 0.5f;
                        float fCos4 = f51 + ((float) (Math.cos(d9) * d12));
                        float fSin4 = ((float) (Math.sin(d9) * d12)) + f52;
                        int i16 = i13 + 1;
                        double d13 = ((double) i16) * d10;
                        float fCos5 = f51 + ((float) (Math.cos(d13) * d12));
                        float fSin5 = ((float) (Math.sin(d13) * d12)) + f52;
                        float f53 = iM6059p7;
                        paint17.setColor(Color.argb((int) (0.8f * f53), 255, 255, 255));
                        canvas2 = canvas;
                        canvas2.drawLine(fCos4, fSin4, fCos5, fSin5, paint17);
                        if (f <= 0.2f || i13 % 2 != 0) {
                            c2 = 255;
                        } else {
                            float f54 = (f - 0.2f) * 40.0f;
                            c2 = 255;
                            int iArgb8 = Color.argb((int) (f53 * 0.35f), 200, 235, 255);
                            Paint paint18 = this.f3108j;
                            paint18.setColor(iArgb8);
                            Path path3 = this.f2632h;
                            path3.reset();
                            path3.moveTo(fCos4, fSin4 + f54);
                            path3.lineTo(fCos5, fSin5 + f54);
                            path3.lineTo(((fCos4 + fCos5) * 0.5f) + 10.0f, ((fSin4 + fSin5) * 0.5f) + f54 + 20.0f);
                            path3.close();
                            canvas2.drawPath(path3, paint18);
                        }
                        i13 = i16;
                        f49 = f52;
                        f48 = f51;
                        d8 = d10;
                    }
                }
                break;
        }
    }
}
