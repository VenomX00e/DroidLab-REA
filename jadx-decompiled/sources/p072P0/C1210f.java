package p072P0;

import android.app.Notification;
import android.os.Bundle;
import p008B2.C0039g;

/* JADX INFO: renamed from: P0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1210f extends AbstractC1223s {

    /* JADX INFO: renamed from: b */
    public CharSequence f4470b;

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: a */
    public final void mo2164a(Bundle bundle) {
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: b */
    public final void mo2165b(C0039g c0039g) {
        new Notification.BigTextStyle((Notification.Builder) c0039g.f98j).setBigContentTitle(null).bigText(this.f4470b);
    }
}
