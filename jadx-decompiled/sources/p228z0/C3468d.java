package p228z0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: z0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3468d {

    /* JADX INFO: renamed from: a */
    public static final C3468d f11754a = new C3468d();

    /* JADX INFO: renamed from: a */
    public final boolean m6077a(Canvas canvas, Path path) {
        return canvas.clipOutPath(path);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6078b(Canvas canvas, float f, float f4, float f5, float f6) {
        return canvas.clipOutRect(f, f4, f5, f6);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6079c(Canvas canvas, int i4, int i5, int i6, int i7) {
        return canvas.clipOutRect(i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6080d(Canvas canvas, Rect rect) {
        return canvas.clipOutRect(rect);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6081e(Canvas canvas, RectF rectF) {
        return canvas.clipOutRect(rectF);
    }
}
