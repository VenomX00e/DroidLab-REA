package p072P0;

import android.app.Notification;
import android.app.Person;

/* JADX INFO: renamed from: P0.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1218n {
    /* JADX INFO: renamed from: a */
    public static Notification.MessagingStyle m2181a(Person person) {
        return new Notification.MessagingStyle(person);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle m2182b(Notification.MessagingStyle messagingStyle, boolean z4) {
        return messagingStyle.setGroupConversation(z4);
    }
}
