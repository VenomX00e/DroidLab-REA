package p072P0;

import android.app.Notification;
import android.content.Context;

/* JADX INFO: renamed from: P0.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1228x {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m2219a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m2220b(Notification.Builder builder, int i4) {
        return builder.setBadgeIconType(i4);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Builder m2221c(Notification.Builder builder, boolean z4) {
        return builder.setColorized(z4);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m2222d(Notification.Builder builder, int i4) {
        return builder.setGroupAlertBehavior(i4);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Builder m2223e(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSettingsText(charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static Notification.Builder m2224f(Notification.Builder builder, String str) {
        return builder.setShortcutId(str);
    }

    /* JADX INFO: renamed from: g */
    public static Notification.Builder m2225g(Notification.Builder builder, long j4) {
        return builder.setTimeoutAfter(j4);
    }
}
