package p072P0;

import android.app.Notification;

/* JADX INFO: renamed from: P0.A */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1198A {
    /* JADX INFO: renamed from: a */
    public static Notification.Action.Builder m2145a(Notification.Action.Builder builder, boolean z4) {
        return builder.setAuthenticationRequired(z4);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m2146b(Notification.Builder builder, int i4) {
        return builder.setForegroundServiceBehavior(i4);
    }
}
