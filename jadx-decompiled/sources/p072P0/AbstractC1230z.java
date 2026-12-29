package p072P0;

import android.app.Notification;
import android.content.LocusId;

/* JADX INFO: renamed from: P0.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1230z {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m2228a(Notification.Builder builder, boolean z4) {
        return builder.setAllowSystemGeneratedContextualActions(z4);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m2229b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Action.Builder m2230c(Notification.Action.Builder builder, boolean z4) {
        return builder.setContextual(z4);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m2231d(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}
