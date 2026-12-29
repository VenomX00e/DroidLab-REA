package p018D2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.c3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0274c3 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f1075a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0279d3 f1076b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f1077c;

    public C0274c3(C0279d3 c0279d3, String str) {
        this.f1076b = c0279d3;
        this.f1077c = str;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#ADC6FF"));
        paint.setStrokeWidth(c0279d3.m645c(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        this.f1075a = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        AbstractC3284h.m5898e(canvas2, "canvas");
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        float f = fWidth / 2.0f;
        float f4 = fHeight / 2.0f;
        String str = this.f1077c;
        int iHashCode = str.hashCode();
        Paint paint2 = this.f1075a;
        C0279d3 c0279d3 = this.f1076b;
        if (iHashCode != -1658244879) {
            if (iHashCode != -721900657) {
                if (iHashCode == 227102750 && str.equals("TAKE_SCREENSHOT")) {
                    float fM645c = c0279d3.m645c(2.5f);
                    canvas2.drawRoundRect(new RectF(fM645c, fM645c, fWidth - fM645c, fHeight - fM645c), c0279d3.m645c(3.0f), c0279d3.m645c(3.0f), paint2);
                    canvas2.drawCircle(f, f4, c0279d3.m645c(2.2f), paint2);
                    return;
                }
            } else if (str.equals("TRIGGER_CLIPBOARD")) {
                canvas2.drawRoundRect(new RectF(f - c0279d3.m645c(5.0f), f4 - c0279d3.m645c(6.0f), c0279d3.m645c(5.0f) + f, c0279d3.m645c(6.0f) + f4), c0279d3.m645c(2.0f), c0279d3.m645c(2.0f), paint2);
                canvas2.drawLine(f - c0279d3.m645c(2.5f), f4 - c0279d3.m645c(6.0f), c0279d3.m645c(2.5f) + f, f4 - c0279d3.m645c(6.0f), paint2);
                return;
            }
            paint = paint2;
        } else {
            paint = paint2;
            if (str.equals("TOGGLE_FLASHLIGHT")) {
                canvas.drawRect(f - c0279d3.m645c(2.5f), f4 - c0279d3.m645c(1.0f), f + c0279d3.m645c(2.5f), f4 + c0279d3.m645c(6.0f), paint);
                canvas.drawLine(f - c0279d3.m645c(4.5f), f4 - c0279d3.m645c(5.0f), f - c0279d3.m645c(2.5f), f4 - c0279d3.m645c(1.0f), paint);
                canvas.drawLine(f + c0279d3.m645c(4.5f), f4 - c0279d3.m645c(5.0f), f + c0279d3.m645c(2.5f), f4 - c0279d3.m645c(1.0f), paint);
                canvas.drawLine(f - c0279d3.m645c(4.5f), f4 - c0279d3.m645c(5.0f), f + c0279d3.m645c(4.5f), f4 - c0279d3.m645c(5.0f), paint);
                return;
            }
            canvas2 = canvas;
        }
        paint.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        path.moveTo(f, f4 - c0279d3.m645c(6.0f));
        path.lineTo(f - c0279d3.m645c(4.0f), f4);
        path.lineTo(c0279d3.m645c(1.0f) + f, f4);
        path.lineTo(f - c0279d3.m645c(1.0f), c0279d3.m645c(6.0f) + f4);
        path.lineTo(c0279d3.m645c(4.0f) + f, f4 - c0279d3.m645c(1.0f));
        path.lineTo(f, f4 - c0279d3.m645c(1.0f));
        path.close();
        canvas2.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f1075a.setAlpha(i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1075a.setColorFilter(colorFilter);
    }
}
