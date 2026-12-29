package p072P0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.os.Bundle;

/* JADX INFO: renamed from: P0.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1224t {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m2195a(Notification.Builder builder, Notification.Action action) {
        return builder.addAction(action);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Action.Builder m2196b(Notification.Action.Builder builder, Bundle bundle) {
        return builder.addExtras(bundle);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Action.Builder m2197c(Notification.Action.Builder builder, RemoteInput remoteInput) {
        return builder.addRemoteInput(remoteInput);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Action m2198d(Notification.Action.Builder builder) {
        return builder.build();
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Action.Builder m2199e(int i4, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(i4, charSequence, pendingIntent);
    }

    /* JADX INFO: renamed from: f */
    public static String m2200f(Notification notification) {
        return notification.getGroup();
    }

    /* JADX INFO: renamed from: g */
    public static Notification.Builder m2201g(Notification.Builder builder, String str) {
        return builder.setGroup(str);
    }

    /* JADX INFO: renamed from: h */
    public static Notification.Builder m2202h(Notification.Builder builder, boolean z4) {
        return builder.setGroupSummary(z4);
    }

    /* JADX INFO: renamed from: i */
    public static Notification.Builder m2203i(Notification.Builder builder, boolean z4) {
        return builder.setLocalOnly(z4);
    }

    /* JADX INFO: renamed from: j */
    public static Notification.Builder m2204j(Notification.Builder builder, String str) {
        return builder.setSortKey(str);
    }
}
