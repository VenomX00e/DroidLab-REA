package p037H2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import p033G2.AbstractC0632a;
import p106Y2.AbstractC1489d;
import p163l0.AbstractC2517d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0767e extends AbstractC0632a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3116i;

    /* JADX INFO: renamed from: j */
    public final Paint f3117j;

    /* JADX INFO: renamed from: k */
    public final int[] f3118k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0767e(int i4) {
        super("pixel_crt", "Pixel CRT", "Retro");
        this.f3116i = i4;
        switch (i4) {
            case 1:
                super("pixel_dissolve", "Pixel Dissolve", "Geometric");
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                this.f3117j = paint;
                AbstractC2517d.m4914g(555);
                this.f3118k = new int[]{Color.rgb(114, 9, 183), Color.rgb(76, 201, 240), Color.rgb(247, 37, 133), Color.rgb(67, 97, 238)};
                break;
            default:
                Paint paint2 = new Paint();
                paint2.setStyle(Paint.Style.FILL);
                this.f3117j = paint2;
                AbstractC2517d.m4914g(128);
                this.f3118k = new int[]{Color.rgb(0, 229, 255), Color.rgb(255, 0, 127), Color.rgb(255, 204, 0), Color.rgb(0, 255, 136), Color.rgb(157, 78, 221)};
                break;
        }
    }

    @Override // p033G2.AbstractC0632a
    /* JADX INFO: renamed from: a */
    public final void mo1228a(Canvas canvas, float f, int i4, int i5) {
        int i6;
        byte b4;
        float f4;
        float f5;
        Canvas canvas2 = canvas;
        switch (this.f3116i) {
            case 0:
                float f6 = 1.0f;
                byte b5 = -16777216;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    float f7 = i4;
                    float f8 = i5;
                    float f9 = this.f2626b;
                    float f10 = this.f2627c;
                    float fM2674x = AbstractC1489d.m2674x(f, 2.2f, 1.0f, AbstractC3457a.m6058o(this.f2628d.f2657h, 24.0f, 64.0f));
                    int i7 = ((int) (f7 / fM2674x)) + 1;
                    int i8 = ((int) (f8 / fM2674x)) + 1;
                    float fHypot = (float) Math.hypot(Math.max(f9, f7 - f9), Math.max(f10, f8 - f10));
                    int i9 = 0;
                    while (i9 < i8) {
                        int i10 = 0;
                        while (i10 < i7) {
                            float f11 = i10 * fM2674x;
                            float f12 = i9 * fM2674x;
                            float f13 = f9;
                            float fM6058o = AbstractC3457a.m6058o((1.5f * f) - (AbstractC3457a.m6058o(((float) Math.hypot(f11 - f9, f12 - f10)) / fHypot, 0.0f, f6) * 0.5f), 0.0f, f6);
                            int i11 = i9;
                            Paint paint = this.f3117j;
                            if (fM6058o > 0.8f) {
                                paint.setColor(-16777216);
                                b4 = -16777216;
                                i6 = i10;
                                canvas.drawRect(f11, f12, f11 + fM2674x, f12 + fM2674x, paint);
                            } else {
                                i6 = i10;
                                b4 = -16777216;
                                if (fM6058o > 0.3f) {
                                    int[] iArr = this.f3118k;
                                    f4 = f6;
                                    int i12 = iArr[((i11 * 13) + (i6 * 7)) % iArr.length];
                                    paint.setColor(Color.argb(AbstractC3457a.m6059p((int) ((f4 - ((fM6058o - 0.3f) / 0.5f)) * 255), 0, 255), Color.red(i12), Color.green(i12), Color.blue(i12)));
                                    canvas.drawRect(f11 + f4, f12 + f4, (f11 + fM2674x) - f4, (f12 + fM2674x) - f4, paint);
                                }
                                i10 = i6 + 1;
                                f9 = f13;
                                i9 = i11;
                                b5 = b4;
                                f6 = f4;
                            }
                            f4 = f6;
                            i10 = i6 + 1;
                            f9 = f13;
                            i9 = i11;
                            b5 = b4;
                            f6 = f4;
                        }
                        i9++;
                        f9 = f9;
                        b5 = b5;
                    }
                }
                break;
            default:
                float f14 = 1.0f;
                if (f >= 1.0f) {
                    canvas2.drawColor(-16777216);
                } else {
                    int i13 = ((int) (i4 / 36.0f)) + 1;
                    int i14 = ((int) (i5 / 36.0f)) + 1;
                    for (int i15 = 0; i15 < i14; i15++) {
                        int i16 = 0;
                        while (i16 < i13) {
                            float f15 = (((i16 * i15) + ((i16 * 23) + (i15 * 37))) % 1000) / 1000.0f;
                            if (f15 < f) {
                                float f16 = i16 * 36.0f;
                                float f17 = i15 * 36.0f;
                                float f18 = (f - f15) / 0.35f;
                                Paint paint2 = this.f3117j;
                                if (f18 >= f14) {
                                    paint2.setColor(-16777216);
                                    canvas2.drawRect(f16, f17, f16 + 36.0f, f17 + 36.0f, paint2);
                                    canvas2 = canvas;
                                    f5 = f14;
                                } else {
                                    int[] iArr2 = this.f3118k;
                                    f5 = f14;
                                    int i17 = iArr2[(i16 + i15) % iArr2.length];
                                    paint2.setColor(Color.argb(AbstractC3457a.m6059p((int) ((f5 - f18) * 255), 0, 255), Color.red(i17), Color.green(i17), Color.blue(i17)));
                                    canvas2 = canvas;
                                    canvas2.drawRect(f16 + f5, f17 + f5, (f16 + 36.0f) - f5, (f17 + 36.0f) - f5, paint2);
                                }
                            } else {
                                f5 = f14;
                            }
                            i16++;
                            f14 = f5;
                        }
                    }
                }
                break;
        }
    }
}
