package p228z0;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;

/* JADX INFO: renamed from: z0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3469e {

    /* JADX INFO: renamed from: a */
    public static final C3469e f11755a = new C3469e();

    /* JADX INFO: renamed from: a */
    public final void m6082a(Canvas canvas) {
        canvas.disableZ();
    }

    /* JADX INFO: renamed from: b */
    public final void m6083b(Canvas canvas, int i4, BlendMode blendMode) {
        canvas.drawColor(i4, blendMode);
    }

    /* JADX INFO: renamed from: c */
    public final void m6084c(Canvas canvas, long j4) {
        canvas.drawColor(j4);
    }

    /* JADX INFO: renamed from: d */
    public final void m6085d(Canvas canvas, long j4, BlendMode blendMode) {
        canvas.drawColor(j4, blendMode);
    }

    /* JADX INFO: renamed from: e */
    public final void m6086e(Canvas canvas, RectF rectF, float f, float f4, RectF rectF2, float f5, float f6, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f, f4, rectF2, f5, f6, paint);
    }

    /* JADX INFO: renamed from: f */
    public final void m6087f(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    /* JADX INFO: renamed from: g */
    public final void m6088g(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    /* JADX INFO: renamed from: h */
    public final void m6089h(Canvas canvas, MeasuredText measuredText, int i4, int i5, int i6, int i7, float f, float f4, boolean z4, Paint paint) {
        canvas.drawTextRun(measuredText, i4, i5, i6, i7, f, f4, z4, paint);
    }

    /* JADX INFO: renamed from: i */
    public final void m6090i(Canvas canvas) {
        canvas.enableZ();
    }
}
