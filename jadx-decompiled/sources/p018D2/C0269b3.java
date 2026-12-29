package p018D2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0269b3 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f1061a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0279d3 f1062b;

    public C0269b3(C0279d3 c0279d3) {
        this.f1062b = c0279d3;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#ADC6FF"));
        paint.setStrokeWidth(c0279d3.m645c(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        this.f1061a = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbstractC3284h.m5898e(canvas, "canvas");
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        C0279d3 c0279d3 = this.f1062b;
        float fM645c = c0279d3.m645c(2.5f);
        float fM2657g = AbstractC1489d.m2657g(fM645c, 2, fWidth, 0.42f);
        float fM645c2 = c0279d3.m645c(3.0f) + fM645c;
        Path path = new Path();
        path.moveTo(fM645c, fM645c2);
        path.lineTo(fM645c, c0279d3.m645c(1.5f) + fM645c);
        path.quadTo(fM645c, fM645c, c0279d3.m645c(1.5f) + fM645c, fM645c);
        float f = fM2657g + fM645c;
        path.lineTo(f - c0279d3.m645c(1.5f), fM645c);
        path.quadTo(f, fM645c, c0279d3.m645c(2.0f) + f, fM645c2);
        float f4 = fWidth - fM645c;
        path.lineTo(f4 - c0279d3.m645c(2.0f), fM645c2);
        path.quadTo(f4, fM645c2, f4, c0279d3.m645c(2.0f) + fM645c2);
        float f5 = fHeight - fM645c;
        path.lineTo(f4, f5 - c0279d3.m645c(2.0f));
        path.quadTo(f4, f5, f4 - c0279d3.m645c(2.0f), f5);
        path.lineTo(c0279d3.m645c(2.0f) + fM645c, f5);
        path.quadTo(fM645c, f5, fM645c, f5 - c0279d3.m645c(2.0f));
        path.close();
        canvas.drawPath(path, this.f1061a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f1061a.setAlpha(i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1061a.setColorFilter(colorFilter);
    }
}
