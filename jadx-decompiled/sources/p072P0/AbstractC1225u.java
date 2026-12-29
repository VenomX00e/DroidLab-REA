package p072P0;

import android.app.Notification;
import android.media.AudioAttributes;
import android.net.Uri;

/* JADX INFO: renamed from: P0.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1225u {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m2205a(Notification.Builder builder, String str) {
        return builder.addPerson(str);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m2206b(Notification.Builder builder, String str) {
        return builder.setCategory(str);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Builder m2207c(Notification.Builder builder, int i4) {
        return builder.setColor(i4);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m2208d(Notification.Builder builder, Notification notification) {
        return builder.setPublicVersion(notification);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Builder m2209e(Notification.Builder builder, Uri uri, Object obj) {
        return builder.setSound(uri, (AudioAttributes) obj);
    }

    /* JADX INFO: renamed from: f */
    public static Notification.Builder m2210f(Notification.Builder builder, int i4) {
        return builder.setVisibility(i4);
    }
}
