package p037H2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import p005B.AbstractC0025a;
import p033G2.AbstractC0632a;
import p106Y2.AbstractC1489d;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0765c extends AbstractC0632a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3111i;

    /* JADX INFO: renamed from: j */
    public final Paint f3112j;

    /* JADX INFO: renamed from: k */
    public final Paint f3113k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0765c(int i4) {
        super("circular_iris", "Circular Iris", "Geometric");
        this.f3111i = i4;
        switch (i4) {
            case 1:
                super("crt_scanline", "CRT Scanline", "Retro");
                Paint paint = new Paint();
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                this.f3112j = paint;
                this.f3113k = AbstractC0025a.m42d(1, style);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                super("cyber_grid", "Cyber Grid", "Sci-Fi");
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(2.0f);
                this.f3112j = paint2;
                Paint paint3 = new Paint(1);
                paint3.setStyle(Paint.Style.FILL);
                this.f3113k = paint3;
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                super("diamond_collapse", "Diamond Collapse", "Geometric");
                Paint paint4 = new Paint(1);
                Paint.Style style2 = Paint.Style.STROKE;
                paint4.setStyle(style2);
                this.f3112j = paint4;
                this.f3113k = AbstractC0025a.m42d(1, style2);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                super("energy_core", "Energy Core", "Sci-Fi");
                Paint paint5 = new Paint(1);
                paint5.setStyle(Paint.Style.FILL);
                this.f3112j = paint5;
                Paint paint6 = new Paint(1);
                paint6.setStyle(Paint.Style.STROKE);
                paint6.setStrokeWidth(3.0f);
                this.f3113k = paint6;
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                super("four_way_collapse", "Four-Way Collapse", "Geometric");
                Paint paint7 = new Paint(1);
                Paint.Style style3 = Paint.Style.STROKE;
                paint7.setStyle(style3);
                this.f3112j = paint7;
                this.f3113k = AbstractC0025a.m42d(1, style3);
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                super("horizontal_blinds", "Horizontal Blinds", "Geometric");
                Paint paint8 = new Paint();
                Paint.Style style4 = Paint.Style.FILL;
                paint8.setStyle(style4);
                this.f3112j = paint8;
                this.f3113k = AbstractC0025a.m42d(1, style4);
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                super("liquid_drain", "Liquid Drain", "Cinematic");
                Paint paint9 = new Paint(1);
                Paint.Style style5 = Paint.Style.FILL;
                paint9.setStyle(style5);
                Paint paint10 = new Paint(1);
                paint10.setStyle(Paint.Style.STROKE);
                paint10.setStrokeWidth(3.0f);
                this.f3112j = paint10;
                this.f3113k = AbstractC0025a.m42d(1, style5);
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                super("quantum_collapse", "Quantum Collapse", "Sci-Fi");
                Paint paint11 = new Paint(1);
                Paint.Style style6 = Paint.Style.STROKE;
                paint11.setStyle(style6);
                this.f3112j = paint11;
                Paint paint12 = new Paint(1);
                paint12.setStyle(style6);
                paint12.setStrokeWidth(2.5f);
                this.f3113k = paint12;
                break;
            case 9:
                super("radial_shutter", "Radial Shutter", "Geometric");
                Paint paint13 = new Paint(1);
                paint13.setStyle(Paint.Style.FILL);
                this.f3112j = paint13;
                Paint paint14 = new Paint(1);
                paint14.setStyle(Paint.Style.STROKE);
                paint14.setStrokeWidth(3.5f);
                this.f3113k = paint14;
                break;
            case 10:
                super("scanner_sweep", "Scanner Sweep", "Sci-Fi");
                Paint paint15 = new Paint();
                Paint.Style style7 = Paint.Style.FILL;
                paint15.setStyle(style7);
                this.f3112j = paint15;
                Paint paint16 = new Paint();
                paint16.setStyle(style7);
                this.f3113k = paint16;
                break;
            case 11:
                super("teleport", "Teleport", "Sci-Fi");
                Paint paint17 = new Paint();
                Paint.Style style8 = Paint.Style.FILL;
                paint17.setStyle(style8);
                this.f3112j = paint17;
                this.f3113k = AbstractC0025a.m42d(1, style8);
                AbstractC2517d.m4914g(9999);
                break;
            case 12:
                super("vertical_blinds", "Vertical Blinds", "Geometric");
                Paint paint18 = new Paint();
                Paint.Style style9 = Paint.Style.FILL;
                paint18.setStyle(style9);
                this.f3112j = paint18;
                this.f3113k = AbstractC0025a.m42d(1, style9);
                break;
            default:
                Paint paint19 = new Paint(1);
                Paint.Style style10 = Paint.Style.STROKE;
                paint19.setStyle(style10);
                this.f3112j = paint19;
                this.f3113k = AbstractC0025a.m42d(1, style10);
                break;
        }
    }

    @Override // p033G2.AbstractC0632a
    /* JADX INFO: renamed from: a */
    public final void mo1228a(Canvas canvas, float f, int i4, int i5) {
        float f4;
        float f5;
        boolean z4;
        int i6;
        int iArgb;
        Canvas canvas2 = canvas;
        switch (this.f3111i) {
            case 0:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f6 = i4;
                    float f7 = i5;
                    float f8 = this.f2626b;
                    float f9 = this.f2627c;
                    float fMax = Math.max(0.0f, (1.0f - (f * f)) * ((float) Math.hypot(Math.max(f8, f6 - f8), Math.max(f9, f7 - f9))));
                    Path path = this.f2632h;
                    path.reset();
                    path.addRect(0.0f, 0.0f, f6, f7, Path.Direction.CW);
                    path.addCircle(f8, f9, fMax, Path.Direction.CCW);
                    int iRgb = Color.rgb(10, 12, 16);
                    Paint paint = this.f2629e;
                    paint.setColor(iRgb);
                    canvas2.drawPath(path, paint);
                    int iM6059p = AbstractC3457a.m6059p((int) ((1.0f - f) * 240), 0, 255);
                    Paint paint2 = this.f3112j;
                    paint2.setStrokeWidth(6.0f);
                    float f10 = iM6059p;
                    paint2.setColor(Color.argb((int) (0.4f * f10), 0, 180, 255));
                    canvas2.drawCircle(f8, f9, 2.0f + fMax, paint2);
                    paint2.setStrokeWidth(2.5f);
                    paint2.setColor(Color.argb(iM6059p, 0, 240, 255));
                    canvas2.drawCircle(f8, f9, fMax, paint2);
                    if (fMax > 20.0f) {
                        Paint paint3 = this.f3113k;
                        paint3.setStrokeWidth(1.5f);
                        paint3.setColor(Color.argb((int) (f10 * 0.35f), 255, 200, 80));
                        float f11 = fMax * 0.25f;
                        canvas2.drawCircle(f8 + f11, f9 - f11, 0.45f * fMax, paint3);
                        paint3.setColor(Color.argb((int) (f10 * 0.25f), 120, 220, 255));
                        float f12 = 0.35f * fMax;
                        canvas2.drawCircle(f8 - f12, f9 + f12, fMax * 0.65f, paint3);
                    }
                }
                break;
            case 1:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f13 = i4;
                    float f14 = i5;
                    float f15 = this.f2627c;
                    float f16 = (f14 / 2.0f) * (1.0f - (f * f));
                    Paint paint4 = this.f2629e;
                    paint4.setColor(-16777216);
                    float f17 = f15 - f16;
                    canvas2.drawRect(0.0f, 0.0f, f13, f17 < 0.0f ? 0.0f : f17, paint4);
                    float f18 = f16 + f15;
                    canvas.drawRect(0.0f, f18 > f14 ? f14 : f18, f13, f14, paint4);
                    float fMax2 = Math.max(0.0f, f17);
                    float fMin = Math.min(f14, f18);
                    int iM6059p2 = AbstractC3457a.m6059p((int) ((1.0f - (0.7f * f)) * 190), 0, 255);
                    float f19 = fMax2;
                    int i7 = 0;
                    while (f19 < fMin) {
                        int i8 = i7 % 3;
                        int iArgb2 = i8 != 0 ? i8 != 1 ? Color.argb((int) (iM6059p2 * 0.45f), 60, 140, 255) : Color.argb((int) (iM6059p2 * 0.5f), 50, 255, 100) : Color.argb((int) (iM6059p2 * 0.45f), 255, 50, 70);
                        Paint paint5 = this.f3112j;
                        paint5.setColor(iArgb2);
                        canvas.drawRect(0.0f, f19, f13, f19 + 2.5f, paint5);
                        f19 += 8.0f;
                        i7++;
                    }
                    int iM6059p3 = AbstractC3457a.m6059p((int) ((1.0f - f) * 255), 0, 255);
                    int iArgb3 = Color.argb((int) (iM6059p3 * 0.4f), 0, 240, 255);
                    Paint paint6 = this.f3113k;
                    paint6.setColor(iArgb3);
                    canvas.drawRect(0.0f, f15 - 12.0f, f13, f15 + 12.0f, paint6);
                    paint6.setColor(Color.argb(iM6059p3, 255, 255, 255));
                    canvas.drawRect(0.0f, f15 - 2.0f, f13, f15 + 2.0f, paint6);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f20 = i4;
                    float f21 = i5;
                    float f22 = this.f2626b;
                    float f23 = this.f2627c;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (255 * f), 0, 255), 0, 5, 15));
                    int iM6059p4 = AbstractC3457a.m6059p((int) ((1.0f - f) * 230), 0, 255);
                    int iArgb4 = Color.argb(iM6059p4, 0, 229, 255);
                    Paint paint7 = this.f3112j;
                    paint7.setColor(iArgb4);
                    int i9 = -6;
                    while (true) {
                        float f24 = 12;
                        float f25 = ((f20 / (0.6f * f24)) * i9) + f22;
                        canvas2.drawLine(f25, f21, f22, f23, paint7);
                        float f26 = f21;
                        canvas.drawLine(f25, 0.0f, f22, f23, paint7);
                        float f27 = f23;
                        if (i9 == 6) {
                            int i10 = 1;
                            while (true) {
                                float f28 = i10 / f24;
                                float f29 = f28 * f28;
                                float fM2672v = AbstractC1489d.m2672v(f26, f27, f29, f27);
                                float f30 = f20;
                                canvas.drawLine(0.0f, fM2672v, f30, fM2672v, paint7);
                                float f31 = f27 - (f27 * f29);
                                canvas.drawLine(0.0f, f31, f30, f31, paint7);
                                if (i10 == 12) {
                                    int iArgb5 = Color.argb(iM6059p4, 255, 0, 128);
                                    Paint paint8 = this.f3113k;
                                    paint8.setColor(iArgb5);
                                    canvas.drawRect(0.0f, f27 - 3.0f, f30, f27 + 3.0f, paint8);
                                    paint8.setColor(Color.argb((int) (iM6059p4 * 0.5f), 255, 60, 180));
                                    canvas.drawRect(0.0f, f27 - 10.0f, f30, f27 + 10.0f, paint8);
                                } else {
                                    i10++;
                                    f20 = f30;
                                }
                            }
                        } else {
                            i9++;
                            canvas2 = canvas;
                            f21 = f26;
                            f23 = f27;
                        }
                    }
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f32 = i4;
                    float f33 = i5;
                    float f34 = this.f2626b;
                    float f35 = this.f2627c;
                    float fMax3 = (1.0f - (f * f)) * Math.max(f32, f33) * 1.5f;
                    Path path2 = this.f2632h;
                    path2.reset();
                    path2.addRect(0.0f, 0.0f, f32, f33, Path.Direction.CW);
                    Path path3 = new Path();
                    float f36 = f35 - fMax3;
                    path3.moveTo(f34, f36);
                    float f37 = f34 + fMax3;
                    path3.lineTo(f37, f35);
                    float f38 = f35 + fMax3;
                    path3.lineTo(f34, f38);
                    float f39 = f34 - fMax3;
                    path3.lineTo(f39, f35);
                    path3.close();
                    path2.addPath(path3);
                    path2.setFillType(Path.FillType.EVEN_ODD);
                    int iRgb2 = Color.rgb(8, 4, 16);
                    Paint paint9 = this.f2629e;
                    paint9.setColor(iRgb2);
                    canvas2.drawPath(path2, paint9);
                    int iM6059p5 = AbstractC3457a.m6059p((int) ((1.0f - f) * 240), 0, 255);
                    Paint paint10 = this.f3113k;
                    paint10.setStrokeWidth(9.0f);
                    float f40 = iM6059p5;
                    paint10.setColor(Color.argb((int) (f40 * 0.4f), 255, 0, 110));
                    canvas2.drawPath(path3, paint10);
                    Paint paint11 = this.f3112j;
                    paint11.setStrokeWidth(3.5f);
                    paint11.setColor(Color.argb(iM6059p5, 58, 134, 255));
                    canvas2.drawPath(path3, paint11);
                    paint11.setStrokeWidth(1.5f);
                    paint11.setColor(Color.argb((int) (f40 * 0.6f), 255, 255, 255));
                    canvas2.drawLine(f34, f36, f34, 0.0f, paint11);
                    canvas.drawLine(f34, f38, f34, f33, paint11);
                    canvas.drawLine(f39, f35, 0.0f, f35, paint11);
                    canvas.drawLine(f37, f35, f32, f35, paint11);
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f41 = i4;
                    float f42 = i5;
                    float f43 = this.f2626b;
                    float f44 = this.f2627c;
                    float f45 = 1.0f - f;
                    float fMax4 = Math.max(f41, f42) * f45;
                    Path path4 = this.f2632h;
                    path4.reset();
                    path4.addRect(0.0f, 0.0f, f41, f42, Path.Direction.CW);
                    if (fMax4 < 0.0f) {
                        fMax4 = 0.0f;
                    }
                    path4.addCircle(f43, f44, fMax4, Path.Direction.CCW);
                    Paint paint12 = this.f2629e;
                    paint12.setColor(-16777216);
                    canvas2.drawPath(path4, paint12);
                    double d3 = f;
                    float fSin = ((float) Math.sin(25.0d * d3)) * 8.0f;
                    float fMax5 = Math.max(4.0f, (80.0f * f45) + fSin);
                    int iM6059p6 = AbstractC3457a.m6059p((int) (f45 * 255), 0, 255);
                    int iArgb6 = Color.argb((int) (iM6059p6 * 0.4f), 255, 100, 20);
                    Paint paint13 = this.f3112j;
                    paint13.setColor(iArgb6);
                    canvas2.drawCircle(f43, f44, 1.8f * fMax5, paint13);
                    paint13.setColor(Color.argb(iM6059p6, 255, 180, 30));
                    canvas2.drawCircle(f43, f44, fMax5, paint13);
                    paint13.setColor(Color.argb(iM6059p6, 255, 255, 255));
                    canvas2.drawCircle(f43, f44, 0.45f * fMax5, paint13);
                    int iArgb7 = Color.argb(iM6059p6, 255, 220, 80);
                    Paint paint14 = this.f3113k;
                    paint14.setColor(iArgb7);
                    for (int i11 = 0; i11 < 8; i11++) {
                        double d4 = (4.0d * d3) + ((6.283185307179586d / ((double) 8)) * ((double) i11));
                        double d5 = fMax5;
                        double d6 = 0.8f;
                        double d7 = (2.0f * fSin) + (1.6f * fMax5);
                        canvas.drawLine(((float) (Math.cos(d4) * d5 * d6)) + f43, f44 + ((float) (Math.sin(d4) * d5 * d6)), ((float) (Math.cos(d4) * d7)) + f43, f44 + ((float) (d7 * Math.sin(d4))), paint14);
                    }
                }
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f46 = i4;
                    float f47 = i5;
                    float f48 = this.f2626b;
                    float f49 = this.f2627c;
                    float f50 = 1.0f - f;
                    float f51 = (f46 / 2.0f) * f50;
                    float f52 = (f47 / 2.0f) * f50;
                    Paint paint15 = this.f2629e;
                    paint15.setColor(-16777216);
                    float f53 = f49 - f52;
                    canvas2.drawRect(0.0f, 0.0f, f46, f53 < 0.0f ? 0.0f : f53, paint15);
                    float f54 = f49 + f52;
                    canvas.drawRect(0.0f, f54 > f47 ? f47 : f54, f46, f47, paint15);
                    float f55 = f48 - f51;
                    canvas.drawRect(0.0f, f53, f55 < 0.0f ? 0.0f : f55, f54, paint15);
                    float f56 = f48 + f51;
                    if (f56 > f46) {
                        f5 = f46;
                        f4 = f5;
                    } else {
                        f4 = f46;
                        f5 = f56;
                    }
                    canvas.drawRect(f5, f53, f4, f54, paint15);
                    int iM6059p7 = AbstractC3457a.m6059p((int) (f50 * 255), 0, 255);
                    Paint paint16 = this.f3113k;
                    paint16.setStrokeWidth(8.0f);
                    paint16.setColor(Color.argb((int) (iM6059p7 * 0.4f), 255, 84, 0));
                    canvas.drawRect(f55, f53, f56, f54, paint16);
                    Paint paint17 = this.f3112j;
                    paint17.setStrokeWidth(3.0f);
                    paint17.setColor(Color.argb(iM6059p7, 255, 208, 0));
                    canvas.drawRect(f55, f53, f56, f54, paint17);
                    paint17.setStrokeWidth(2.0f);
                    paint17.setColor(Color.argb(iM6059p7, 255, 255, 255));
                    float f57 = f55 + 16.0f;
                    canvas.drawLine(f55, f53, f57, f53, paint17);
                    float f58 = f53 + 16.0f;
                    canvas.drawLine(f55, f53, f55, f58, paint17);
                    float f59 = f56 - 16.0f;
                    canvas.drawLine(f56, f53, f59, f53, paint17);
                    canvas.drawLine(f56, f53, f56, f58, paint17);
                    canvas.drawLine(f55, f54, f57, f54, paint17);
                    float f60 = f54 - 16.0f;
                    canvas.drawLine(f55, f54, f55, f60, paint17);
                    canvas.drawLine(f56, f54, f59, f54, paint17);
                    canvas.drawLine(f56, f54, f56, f60, paint17);
                }
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f61 = i4;
                    float f62 = i5;
                    float f63 = f62 / 14;
                    float f64 = 1.15f * f;
                    if (f64 > 1.0f) {
                        f64 = 1.0f;
                    }
                    float f65 = f63 * f64;
                    int iM6059p8 = AbstractC3457a.m6059p((int) ((1.0f - f) * 255), 0, 255);
                    for (int i12 = 0; i12 < 14; i12++) {
                        float f66 = i12 * f63;
                        int iRgb3 = Color.rgb(14, 18, 26);
                        Paint paint18 = this.f3112j;
                        paint18.setColor(iRgb3);
                        float f67 = f66 + f65;
                        canvas2.drawRect(0.0f, f66, f61, f67, paint18);
                        if (f65 > 2.0f) {
                            int iArgb8 = Color.argb(iM6059p8, 255, 180, 50);
                            Paint paint19 = this.f3113k;
                            paint19.setColor(iArgb8);
                            canvas.drawRect(0.0f, f67 - 2.5f, f61, f67, paint19);
                            paint18.setColor(Color.argb((int) (iM6059p8 * 0.5f), 0, 0, 0));
                            float f68 = 4.0f + f67;
                            if (f68 > f62) {
                                f68 = f62;
                            }
                            float f69 = f68;
                            canvas2 = canvas;
                            canvas2.drawRect(0.0f, f67, f61, f69, paint18);
                        } else {
                            canvas2 = canvas;
                        }
                    }
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f70 = i4;
                    float f71 = i5;
                    float f72 = this.f2626b;
                    float f73 = this.f2627c;
                    float f74 = f * f71;
                    Paint paint20 = this.f2629e;
                    paint20.setColor(-16777216);
                    canvas2.drawRect(0.0f, 0.0f, f70, f74, paint20);
                    float f75 = 1.0f - f;
                    int iM6059p9 = AbstractC3457a.m6059p((int) (240 * f75), 0, 255);
                    int iArgb9 = Color.argb(iM6059p9, 0, 245, 212);
                    Paint paint21 = this.f3112j;
                    paint21.setColor(iArgb9);
                    Path path5 = this.f2632h;
                    path5.reset();
                    float f76 = 0.0f;
                    path5.moveTo(0.0f, f74);
                    while (f76 <= f70) {
                        path5.lineTo(f76, ((float) (Math.sin((((double) f76) * 0.02d) + ((double) (10 * f))) * ((double) 8.0f))) + f74);
                        f76 += 20.0f;
                        f71 = f71;
                        f75 = f75;
                    }
                    float f77 = f75;
                    float f78 = f71;
                    canvas2.drawPath(path5, paint21);
                    int i13 = 0;
                    while (i13 < 4) {
                        double d8 = (((double) f) * 6.0d) + (((double) i13) * 1.5707963267948966d);
                        double d9 = 60.0f * f77;
                        float fCos = f72 + ((float) (Math.cos(d8) * d9));
                        float fSin2 = f73 + ((float) (Math.sin(d8) * d9));
                        paint21.setColor(Color.argb((int) (iM6059p9 * 0.7f), 0, 180, 255));
                        float f79 = f72;
                        float f80 = f73;
                        canvas2.drawLine(f79, f80, fCos, fSin2, paint21);
                        i13++;
                        f72 = f79;
                        iM6059p9 = iM6059p9;
                        f73 = f80;
                    }
                    int iArgb10 = Color.argb((int) (iM6059p9 * 0.6f), 180, 240, 255);
                    Paint paint22 = this.f3113k;
                    paint22.setColor(iArgb10);
                    for (int i14 = 0; i14 < 12; i14++) {
                        float f81 = (i14 * 73) % ((int) f70);
                        float f82 = 15.0f + f74 + ((i14 * 37) % 80);
                        if (f82 < f78) {
                            canvas2.drawCircle(f81, f82, (i14 % 3) + 3.0f, paint22);
                        }
                    }
                }
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f83 = i4;
                    float f84 = i5;
                    float f85 = this.f2626b;
                    float f86 = this.f2627c;
                    float f87 = 1.0f - f;
                    float fHypot = f87 * ((float) Math.hypot(Math.max(f85, f83 - f85), Math.max(f86, f84 - f86)));
                    Path path6 = this.f2632h;
                    path6.reset();
                    path6.addRect(0.0f, 0.0f, f83, f84, Path.Direction.CW);
                    path6.addCircle(f85, f86, fHypot >= 0.0f ? fHypot : 0.0f, Path.Direction.CCW);
                    Paint paint23 = this.f2629e;
                    paint23.setColor(-16777216);
                    canvas2.drawPath(path6, paint23);
                    int iM6059p10 = AbstractC3457a.m6059p((int) (f87 * 255), 0, 255);
                    int i15 = 1;
                    while (i15 < 5) {
                        float f88 = (i15 / 4.0f) * fHypot;
                        float f89 = i15 != 4 ? 2.0f : 4.0f;
                        Paint paint24 = this.f3112j;
                        paint24.setStrokeWidth(f89);
                        paint24.setColor(i15 % 2 == 0 ? Color.argb(iM6059p10, 0, 230, 255) : Color.argb((int) (iM6059p10 * 0.8f), 173, 198, 255));
                        canvas2.drawCircle(f85, f86, f88, paint24);
                        i15++;
                    }
                    int iArgb11 = Color.argb(iM6059p10, 200, 240, 255);
                    Paint paint25 = this.f3113k;
                    paint25.setColor(iArgb11);
                    for (int i16 = 0; i16 < 8; i16++) {
                        double d10 = i16;
                        double d11 = f;
                        double d12 = (3.0d * d11) + ((6.283185307179586d / ((double) 8)) * d10);
                        double dSin = Math.sin((d11 * 20.0d) + d10) * 15.0d;
                        double d13 = f85;
                        double d14 = 0.25f * fHypot;
                        float fCos2 = (float) ((Math.cos(d12) * d14) + d13);
                        double d15 = f86;
                        float fSin3 = (float) ((Math.sin(d12) * d14) + d15);
                        double d16 = d12 + 0.15d;
                        double d17 = 0.55f * fHypot;
                        float fCos3 = (float) ((Math.cos(d16) * d17) + d13 + dSin);
                        float fSin4 = (float) ((Math.sin(d16) * d17) + d15 + dSin);
                        double d18 = 0.85f * fHypot;
                        float fCos4 = (float) ((Math.cos(d12) * d18) + d13);
                        float fSin5 = (float) ((Math.sin(d12) * d18) + d15);
                        canvas.drawLine(fCos2, fSin3, fCos3, fSin4, paint25);
                        canvas.drawLine(fCos3, fSin4, fCos4, fSin5, paint25);
                    }
                }
                break;
            case 9:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f90 = i4;
                    float f91 = i5;
                    float f92 = this.f2626b;
                    float f93 = this.f2627c;
                    float fHypot2 = (float) Math.hypot(Math.max(f92, f90 - f92), Math.max(f93, f91 - f93));
                    int i17 = 8;
                    double d19 = 6.283185307179586d / ((double) 8);
                    float f94 = 1.8f * f;
                    int iRgb4 = Color.rgb(12, 8, 20);
                    Paint paint26 = this.f3112j;
                    paint26.setColor(iRgb4);
                    float f95 = (1.1f - (f * f)) * fHypot2;
                    Path path7 = this.f2632h;
                    path7.reset();
                    path7.addRect(0.0f, 0.0f, f90, f91, Path.Direction.CW);
                    path7.addCircle(f92, f93, f95 < 0.0f ? 0.0f : f95, Path.Direction.CCW);
                    canvas2.drawPath(path7, paint26);
                    int i18 = 255;
                    int iM6059p11 = AbstractC3457a.m6059p((int) ((1.0f - f) * 230), 0, 255);
                    int i19 = 0;
                    while (true) {
                        Paint paint27 = this.f3113k;
                        if (i19 >= i17) {
                            int i20 = i18;
                            paint27.setColor(Color.argb(iM6059p11, i20, i20, i20));
                            paint27.setStrokeWidth(2.0f);
                            float f96 = f95 * 0.3f;
                            canvas2.drawCircle(f92, f93, f96 >= 0.0f ? f96 : 0.0f, paint27);
                        } else {
                            double d20 = d19;
                            double d21 = (((double) i19) * d19) + ((double) f94);
                            double d22 = f95;
                            float fCos5 = ((float) (Math.cos(d21) * d22)) + f92;
                            float fSin6 = ((float) (Math.sin(d21) * d22)) + f93;
                            if (i19 % 2 == 0) {
                                iArgb = Color.argb(iM6059p11, 157, 78, 221);
                                z4 = false;
                                i6 = 255;
                            } else {
                                z4 = false;
                                i6 = 255;
                                iArgb = Color.argb(iM6059p11, 0, 220, 255);
                            }
                            paint27.setColor(iArgb);
                            canvas2.drawLine(f92, f93, fCos5, fSin6, paint27);
                            i19++;
                            f94 = f94;
                            f95 = f95;
                            i18 = i6;
                            d19 = d20;
                            i17 = 8;
                        }
                    }
                }
                break;
            case 10:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f97 = i4;
                    float f98 = (i5 + 40.0f) * f;
                    Paint paint28 = this.f2629e;
                    paint28.setColor(-16777216);
                    float f99 = f98 - 10.0f;
                    canvas2.drawRect(0.0f, 0.0f, f97, f99 < 0.0f ? 0.0f : f99, paint28);
                    int iM6059p12 = AbstractC3457a.m6059p((int) ((1.0f - (0.5f * f)) * 255), 0, 255);
                    float f100 = iM6059p12;
                    int iArgb12 = Color.argb((int) (0.45f * f100), 0, 230, 255);
                    Paint paint29 = this.f3113k;
                    paint29.setColor(iArgb12);
                    canvas.drawRect(0.0f, f98 - 24.0f, f97, f98 + 24.0f, paint29);
                    int iArgb13 = Color.argb(iM6059p12, 255, 255, 255);
                    Paint paint30 = this.f3112j;
                    paint30.setColor(iArgb13);
                    canvas.drawRect(0.0f, f98 - 3.0f, f97, f98 + 3.0f, paint30);
                    Paint paint31 = this.f2630f;
                    paint31.setStrokeWidth(3.0f);
                    paint31.setColor(Color.argb((int) (f100 * 0.8f), 0, 255, 180));
                    for (float f101 = 8.0f; f101 < f97; f101 += 32.0f) {
                        canvas.drawPoint(f101, 12.0f + f98, paint31);
                    }
                }
                break;
            case 11:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f102 = i4;
                    float f103 = i5;
                    canvas2.drawColor(Color.argb(AbstractC3457a.m6059p((int) (240 * f), 0, 255), 2, 4, 12));
                    int iM6059p13 = AbstractC3457a.m6059p((int) ((1.0f - f) * 220), 0, 255);
                    float f104 = f102 / 16;
                    for (int i21 = 0; i21 < 16; i21++) {
                        float f105 = i21 * f104;
                        int iArgb14 = i21 % 3 == 0 ? Color.argb((int) (iM6059p13 * 0.4f), 255, 215, 0) : Color.argb((int) (iM6059p13 * 0.35f), 100, 200, 255);
                        Paint paint32 = this.f3112j;
                        paint32.setColor(iArgb14);
                        canvas2.drawRect(f105, 0.0f, (0.6f * f104) + f105, f103, paint32);
                    }
                    int iArgb15 = Color.argb(iM6059p13, 240, 250, 255);
                    Paint paint33 = this.f3113k;
                    paint33.setColor(iArgb15);
                    for (int i22 = 0; i22 < 50; i22++) {
                        canvas2.drawCircle((i22 * 47) % ((int) f102), ((i22 * 83) + ((int) ((f * f103) * 1.5f))) % ((int) f103), (i22 % 4) + 2.0f, paint33);
                    }
                }
                break;
            default:
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f106 = i4;
                    float f107 = i5;
                    float f108 = f106 / 12;
                    float f109 = 1.15f * f;
                    if (f109 > 1.0f) {
                        f109 = 1.0f;
                    }
                    float f110 = f108 * f109;
                    int iM6059p14 = AbstractC3457a.m6059p((int) ((1.0f - f) * 255), 0, 255);
                    for (int i23 = 0; i23 < 12; i23++) {
                        float f111 = i23 * f108;
                        int iRgb5 = Color.rgb(10, 16, 24);
                        Paint paint34 = this.f3112j;
                        paint34.setColor(iRgb5);
                        float f112 = f111 + f110;
                        canvas2.drawRect(f111, 0.0f, f112, f107, paint34);
                        if (f110 > 2.0f) {
                            int iArgb16 = Color.argb(iM6059p14, 0, 245, 212);
                            Paint paint35 = this.f3113k;
                            paint35.setColor(iArgb16);
                            canvas.drawRect(f112 - 2.5f, 0.0f, f112, f107, paint35);
                            paint34.setColor(Color.argb((int) (iM6059p14 * 0.45f), 0, 0, 0));
                            float f113 = 5.0f + f112;
                            if (f113 > f106) {
                                f113 = f106;
                            }
                            float f114 = f113;
                            canvas2 = canvas;
                            canvas2.drawRect(f112, 0.0f, f114, f107, paint34);
                        } else {
                            canvas2 = canvas;
                        }
                    }
                }
                break;
        }
    }
}
