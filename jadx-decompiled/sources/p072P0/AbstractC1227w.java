package p072P0;

import android.app.Notification;
import android.widget.RemoteViews;

/* JADX INFO: renamed from: P0.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1227w {
    /* JADX INFO: renamed from: a */
    public static Notification.Action.Builder m2214a(Notification.Action.Builder builder, boolean z4) {
        return builder.setAllowGeneratedReplies(z4);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m2215b(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomBigContentView(remoteViews);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Builder m2216c(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomContentView(remoteViews);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m2217d(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomHeadsUpContentView(remoteViews);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Builder m2218e(Notification.Builder builder, CharSequence[] charSequenceArr) {
        return builder.setRemoteInputHistory(charSequenceArr);
    }
}
