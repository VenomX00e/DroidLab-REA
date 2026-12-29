package p084S0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: S0.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1324f {
    /* JADX INFO: renamed from: a */
    public static Drawable m2407a(Resources resources, int i4, Resources.Theme theme) {
        return resources.getDrawable(i4, theme);
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m2408b(Resources resources, int i4, int i5, Resources.Theme theme) {
        return resources.getDrawableForDensity(i4, i5, theme);
    }
}
