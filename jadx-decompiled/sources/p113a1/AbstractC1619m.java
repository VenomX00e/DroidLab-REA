package p113a1;

import android.view.VelocityTracker;

/* JADX INFO: renamed from: a1.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1619m {
    /* JADX INFO: renamed from: a */
    public static float m3128a(VelocityTracker velocityTracker, int i4) {
        return velocityTracker.getAxisVelocity(i4);
    }

    /* JADX INFO: renamed from: b */
    public static float m3129b(VelocityTracker velocityTracker, int i4, int i5) {
        return velocityTracker.getAxisVelocity(i4, i5);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3130c(VelocityTracker velocityTracker, int i4) {
        return velocityTracker.isAxisSupported(i4);
    }
}
