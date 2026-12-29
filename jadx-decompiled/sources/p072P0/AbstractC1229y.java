package p072P0;

import android.app.Notification;
import android.app.Person;

/* JADX INFO: renamed from: P0.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1229y {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m2226a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Action.Builder m2227b(Notification.Action.Builder builder, int i4) {
        return builder.setSemanticAction(i4);
    }
}
