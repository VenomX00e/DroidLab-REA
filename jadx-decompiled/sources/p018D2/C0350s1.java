package p018D2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0350s1 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final String f1765a;

    /* JADX INFO: renamed from: b */
    public final int f1766b;

    /* JADX INFO: renamed from: c */
    public final Paint f1767c;

    public C0350s1(int i4, String str) {
        this.f1765a = str;
        this.f1766b = i4;
        Paint paint = new Paint(1);
        paint.setColor(i4);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.f1767c = paint;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbstractC3284h.m5898e(canvas, "canvas");
        Rect bounds = getBounds();
        AbstractC3284h.m5897d(bounds, "getBounds(...)");
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        float fMin = Math.min(fWidth, fHeight);
        float f = fWidth / 2.0f;
        float f4 = fHeight / 2.0f;
        String str = this.f1765a;
        int iHashCode = str.hashCode();
        Paint paint = this.f1767c;
        switch (iHashCode) {
            case -1655636002:
                if (str.equals("select_all")) {
                    paint.setStyle(Paint.Style.STROKE);
                    float f5 = 0.08f * fMin;
                    paint.setStrokeWidth(f5);
                    float f6 = fMin * 0.22f;
                    float f7 = 0.05f * fMin;
                    canvas.drawRoundRect(new RectF(f - f6, f4 - f6, f + f6, f6 + f4), f7, f7, paint);
                    float f8 = f - (0.02f * fMin);
                    float f9 = f4 + f5;
                    canvas.drawLine(f - (0.1f * fMin), f4, f8, f9, paint);
                    canvas.drawLine(f8, f9, (fMin * 0.12f) + f, f4 - f5, paint);
                    break;
                }
                break;
            case -934825363:
                if (str.equals("refine")) {
                    paint.setStyle(Paint.Style.STROKE);
                    float f10 = 0.08f * fMin;
                    paint.setStrokeWidth(f10);
                    float f11 = fMin * 0.18f;
                    float f12 = f - f11;
                    float f13 = f4 - f11;
                    float f14 = f4 + f11;
                    canvas.drawLine(f12, f13, f12, f14, paint);
                    float f15 = f - f10;
                    canvas.drawLine(f12, f13, f15, f13, paint);
                    canvas.drawLine(f12, f14, f15, f14, paint);
                    float f16 = f + f11;
                    canvas.drawLine(f16, f13, f16, f14, paint);
                    float f17 = f + f10;
                    canvas.drawLine(f16, f13, f17, f13, paint);
                    canvas.drawLine(f16, f14, f17, f14, paint);
                    float f18 = 0.11f * fMin;
                    float f19 = f4 - f18;
                    float f20 = f4 + f18;
                    canvas.drawLine(f, f19, f, f20, paint);
                    float f21 = fMin * 0.05f;
                    float f22 = f - f21;
                    float f23 = f + f21;
                    canvas.drawLine(f22, f19, f23, f19, paint);
                    canvas.drawLine(f22, f20, f23, f20, paint);
                    break;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(0.08f * fMin);
                    float f24 = 0.05f * fMin;
                    canvas.drawCircle(f - f24, f4 - f24, 0.15f * fMin, paint);
                    float f25 = fMin * 0.22f;
                    canvas.drawLine(f + f24, f4 + f24, f + f25, f4 + f25, paint);
                    break;
                }
                break;
            case 3059573:
                if (str.equals("copy")) {
                    Paint.Style style = Paint.Style.STROKE;
                    paint.setStyle(style);
                    paint.setStrokeWidth(0.08f * fMin);
                    float f26 = 0.12f * fMin;
                    float f27 = fMin * 0.22f;
                    float f28 = fMin * 0.05f;
                    canvas.drawRoundRect(new RectF(f - f26, f4 - f27, f + f27, f4 + f26), f28, f28, paint);
                    RectF rectF = new RectF(f - f27, f4 - f26, f + f26, f27 + f4);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(Color.parseColor("#E624252C"));
                    canvas.drawRoundRect(rectF, f28, f28, paint);
                    paint.setStyle(style);
                    paint.setColor(this.f1766b);
                    canvas.drawRoundRect(rectF, f28, f28, paint);
                    break;
                }
                break;
            case 94756344:
                if (str.equals("close")) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(0.08f * fMin);
                    float f29 = fMin * 0.18f;
                    float f30 = f - f29;
                    float f31 = f4 - f29;
                    float f32 = f + f29;
                    float f33 = f4 + f29;
                    canvas.drawLine(f30, f31, f32, f33, paint);
                    canvas.drawLine(f32, f31, f30, f33, paint);
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(0.08f * fMin);
                    float f34 = fMin * 0.22f;
                    canvas.drawCircle(f, f4, f34, paint);
                    canvas.drawLine(f - f34, f4, f + f34, f4, paint);
                    canvas.drawLine(f, f4 - f34, f, f4 + f34, paint);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f1767c.setAlpha(i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1767c.setColorFilter(colorFilter);
    }
}
