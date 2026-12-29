package p228z0;

import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.fonts.Font;

/* JADX INFO: renamed from: z0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3471g {

    /* JADX INFO: renamed from: a */
    public static final C3471g f11757a = new C3471g();

    /* JADX INFO: renamed from: a */
    public final void m6094a(Canvas canvas, int[] iArr, int i4, float[] fArr, int i5, int i6, Font font, Paint paint) {
        canvas.drawGlyphs(iArr, i4, fArr, i5, i6, font, paint);
    }

    /* JADX INFO: renamed from: b */
    public final void m6095b(Canvas canvas, NinePatch ninePatch, Rect rect, Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    /* JADX INFO: renamed from: c */
    public final void m6096c(Canvas canvas, NinePatch ninePatch, RectF rectF, Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }
}
