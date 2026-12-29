package p228z0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: z0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3470f {

    /* JADX INFO: renamed from: a */
    public static final C3470f f11756a = new C3470f();

    /* JADX INFO: renamed from: a */
    public final boolean m6091a(Canvas canvas, float f, float f4, float f5, float f6) {
        return canvas.quickReject(f, f4, f5, f6);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6092b(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6093c(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }
}
