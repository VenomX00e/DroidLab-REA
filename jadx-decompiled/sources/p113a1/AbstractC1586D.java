package p113a1;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: a1.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1586D {
    /* JADX INFO: renamed from: a */
    public static int m3001a(ViewConfiguration viewConfiguration, int i4, int i5, int i6) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i4, i5, i6);
    }

    /* JADX INFO: renamed from: b */
    public static int m3002b(ViewConfiguration viewConfiguration, int i4, int i5, int i6) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i4, i5, i6);
    }
}
