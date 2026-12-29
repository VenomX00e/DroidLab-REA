package p072P0;

import android.app.Notification;
import android.app.Person;
import android.os.Parcelable;

/* JADX INFO: renamed from: P0.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1220p {
    /* JADX INFO: renamed from: a */
    public static Parcelable m2185a(Person person) {
        return person;
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle.Message m2186b(CharSequence charSequence, long j4, Person person) {
        return new Notification.MessagingStyle.Message(charSequence, j4, person);
    }
}
