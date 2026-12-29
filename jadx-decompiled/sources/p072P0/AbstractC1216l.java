package p072P0;

import android.app.Notification;

/* JADX INFO: renamed from: P0.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1216l {
    /* JADX INFO: renamed from: a */
    public static Notification.MessagingStyle m2177a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
        return messagingStyle.addMessage(message);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle m2178b(CharSequence charSequence) {
        return new Notification.MessagingStyle(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.MessagingStyle m2179c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
        return messagingStyle.setConversationTitle(charSequence);
    }
}
