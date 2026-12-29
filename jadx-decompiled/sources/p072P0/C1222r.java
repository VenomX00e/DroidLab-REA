package p072P0;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import p008B2.C0039g;

/* JADX INFO: renamed from: P0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1222r extends AbstractC1223s {

    /* JADX INFO: renamed from: b */
    public final ArrayList f4500b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f4501c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final C1203F f4502d;

    /* JADX INFO: renamed from: e */
    public String f4503e;

    /* JADX INFO: renamed from: f */
    public Boolean f4504f;

    public C1222r(C1203F c1203f) {
        if (TextUtils.isEmpty(c1203f.f4455a)) {
            throw new IllegalArgumentException("User's name must not be empty.");
        }
        this.f4502d = c1203f;
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: a */
    public final void mo2164a(Bundle bundle) {
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$MessagingStyle");
        C1203F c1203f = this.f4502d;
        bundle.putCharSequence("android.selfDisplayName", c1203f.f4455a);
        bundle.putBundle("android.messagingStyleUser", c1203f.m2153a());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f4503e);
        if (this.f4503e != null && this.f4504f.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f4503e);
        }
        ArrayList arrayList = this.f4500b;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", C1221q.m2187a(arrayList));
        }
        ArrayList arrayList2 = this.f4501c;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", C1221q.m2187a(arrayList2));
        }
        Boolean bool = this.f4504f;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: b */
    public final void mo2165b(C0039g c0039g) {
        boolean zBooleanValue;
        Notification.MessagingStyle messagingStyleM2178b;
        C1215k c1215k = (C1215k) this.f4505a;
        int i4 = 0;
        if (c1215k == null || c1215k.f4475a.getApplicationInfo().targetSdkVersion >= 28 || this.f4504f != null) {
            Boolean bool = this.f4504f;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else if (this.f4503e != null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        this.f4504f = Boolean.valueOf(zBooleanValue);
        int i5 = Build.VERSION.SDK_INT;
        C1203F c1203f = this.f4502d;
        if (i5 >= 28) {
            c1203f.getClass();
            messagingStyleM2178b = AbstractC1218n.m2181a(AbstractC1202E.m2152b(c1203f));
        } else {
            messagingStyleM2178b = AbstractC1216l.m2178b(c1203f.f4455a);
        }
        ArrayList arrayList = this.f4500b;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            AbstractC1216l.m2177a(messagingStyleM2178b, ((C1221q) obj).m2188b());
        }
        ArrayList arrayList2 = this.f4501c;
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            AbstractC1217m.m2180a(messagingStyleM2178b, ((C1221q) obj2).m2188b());
        }
        if (this.f4504f.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            AbstractC1216l.m2179c(messagingStyleM2178b, this.f4503e);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC1218n.m2182b(messagingStyleM2178b, this.f4504f.booleanValue());
        }
        messagingStyleM2178b.setBuilder((Notification.Builder) c0039g.f98j);
    }
}
