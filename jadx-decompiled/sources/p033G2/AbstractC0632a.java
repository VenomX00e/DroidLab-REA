package p033G2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: G2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0632a {

    /* JADX INFO: renamed from: a */
    public final String f2625a;

    /* JADX INFO: renamed from: b */
    public float f2626b;

    /* JADX INFO: renamed from: c */
    public float f2627c;

    /* JADX INFO: renamed from: d */
    public C0637f f2628d = new C0637f(0, (String) null, (String) null, 0.0f, (String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2047);

    /* JADX INFO: renamed from: e */
    public final Paint f2629e;

    /* JADX INFO: renamed from: f */
    public final Paint f2630f;

    /* JADX INFO: renamed from: g */
    public final RectF f2631g;

    /* JADX INFO: renamed from: h */
    public final Path f2632h;

    public AbstractC0632a(String str, String str2, String str3) {
        this.f2625a = str;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f2629e = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.f2630f = paint2;
        this.f2631g = new RectF();
        this.f2632h = new Path();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1228a(Canvas canvas, float f, int i4, int i5);
}
