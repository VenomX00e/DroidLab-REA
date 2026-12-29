package p018D2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C0221Q extends View {

    /* JADX INFO: renamed from: i */
    public float f789i;

    /* JADX INFO: renamed from: j */
    public final Paint f790j;

    /* JADX INFO: renamed from: k */
    public final Paint f791k;

    public C0221Q(Context context) {
        super(context);
        this.f789i = 0.5f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f790j = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.f791k = paint2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC3284h.m5898e(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float f = width / 2.0f;
        float height = getHeight() / 2.0f;
        float f4 = this.f789i;
        int iRgb = Color.rgb((int) ((82 * f4) + 173), (int) ((15 * f4) + 198), (int) (((-176) * f4) + 255));
        Paint paint = this.f790j;
        paint.setColor(iRgb);
        Paint paint2 = this.f791k;
        paint2.setColor(iRgb);
        paint2.setStrokeWidth(TypedValue.applyDimension(1, 1.4f, getResources().getDisplayMetrics()));
        float f5 = (0.08f * width * this.f789i) + (0.22f * width);
        canvas.drawCircle(f, height, f5, paint);
        float fApplyDimension = TypedValue.applyDimension(1, 1.5f, getResources().getDisplayMetrics()) + f5;
        float f6 = (width * 0.14f * this.f789i) + (0.12f * width) + fApplyDimension;
        for (int i4 = 0; i4 < 8; i4++) {
            double radians = Math.toRadians(((double) i4) * 45.0d);
            float fCos = (float) Math.cos(radians);
            float fSin = (float) Math.sin(radians);
            canvas.drawLine((fApplyDimension * fCos) + f, (fApplyDimension * fSin) + height, (fCos * f6) + f, (fSin * f6) + height, paint2);
        }
    }
}
