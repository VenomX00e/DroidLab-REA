package p072P0;

import android.app.Notification;
import android.net.Uri;

/* JADX INFO: renamed from: P0.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1219o {
    /* JADX INFO: renamed from: a */
    public static Notification.MessagingStyle.Message m2183a(CharSequence charSequence, long j4, CharSequence charSequence2) {
        return new Notification.MessagingStyle.Message(charSequence, j4, charSequence2);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle.Message m2184b(Notification.MessagingStyle.Message message, String str, Uri uri) {
        return message.setData(str, uri);
    }
}
