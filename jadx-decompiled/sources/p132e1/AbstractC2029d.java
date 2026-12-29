package p132e1;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: e1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2029d {
    /* JADX INFO: renamed from: a */
    public static EdgeEffect m4266a(Context context, AttributeSet attributeSet) {
        try {
            return new EdgeEffect(context, attributeSet);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    /* JADX INFO: renamed from: b */
    public static float m4267b(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m4268c(EdgeEffect edgeEffect, float f, float f4) {
        try {
            return edgeEffect.onPullDistance(f, f4);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f4);
            return 0.0f;
        }
    }
}
