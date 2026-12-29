package p224y1;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: y1.n */
/* JADX INFO: loaded from: classes.dex */
public final class InterpolatorC3437n implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f4 = f - 1.0f;
        return (f4 * f4 * f4 * f4 * f4) + 1.0f;
    }
}
