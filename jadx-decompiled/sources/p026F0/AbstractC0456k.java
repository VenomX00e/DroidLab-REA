package p026F0;

import android.text.TextPaint;

/* JADX INFO: renamed from: F0.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0456k {

    /* JADX INFO: renamed from: a */
    public static final C0457l f2170a = new C0457l(false);

    /* JADX INFO: renamed from: a */
    public static final void m1049a(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255));
    }
}
