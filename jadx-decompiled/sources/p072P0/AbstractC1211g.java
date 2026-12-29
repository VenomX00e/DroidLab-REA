package p072P0;

import android.app.Notification;
import p092U0.AbstractC1405b;

/* JADX INFO: renamed from: P0.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1211g {
    /* JADX INFO: renamed from: a */
    public static Notification.BubbleMetadata m2166a(C1213i c1213i) {
        if (c1213i == null) {
            return null;
        }
        Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(AbstractC1405b.m2500f(c1213i.f4472b, null)).setIntent(c1213i.f4471a).setDeleteIntent(null).setAutoExpandBubble((c1213i.f4474d & 1) != 0).setSuppressNotification((c1213i.f4474d & 2) != 0);
        int i4 = c1213i.f4473c;
        if (i4 != 0) {
            suppressNotification.setDesiredHeight(i4);
        }
        return suppressNotification.build();
    }
}
