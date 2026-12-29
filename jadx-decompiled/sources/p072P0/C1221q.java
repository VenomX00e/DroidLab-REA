package p072P0;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: renamed from: P0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1221q {

    /* JADX INFO: renamed from: a */
    public final CharSequence f4496a;

    /* JADX INFO: renamed from: b */
    public final long f4497b;

    /* JADX INFO: renamed from: c */
    public final C1203F f4498c;

    /* JADX INFO: renamed from: d */
    public final Bundle f4499d = new Bundle();

    public C1221q(String str, long j4, C1203F c1203f) {
        this.f4496a = str;
        this.f4497b = j4;
        this.f4498c = c1203f;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle[] m2187a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            C1221q c1221q = (C1221q) arrayList.get(i4);
            C1203F c1203f = c1221q.f4498c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = c1221q.f4496a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", c1221q.f4497b);
            if (c1203f != null) {
                bundle.putCharSequence("sender", c1203f.f4455a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", AbstractC1220p.m2185a(AbstractC1202E.m2152b(c1203f)));
                } else {
                    bundle.putBundle("person", c1203f.m2153a());
                }
            }
            Bundle bundle2 = c1221q.f4499d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i4] = bundle;
        }
        return bundleArr;
    }

    /* JADX INFO: renamed from: b */
    public final Notification.MessagingStyle.Message m2188b() {
        int i4 = Build.VERSION.SDK_INT;
        long j4 = this.f4497b;
        CharSequence charSequence = this.f4496a;
        C1203F c1203f = this.f4498c;
        if (i4 >= 28) {
            return AbstractC1220p.m2186b(charSequence, j4, c1203f != null ? AbstractC1202E.m2152b(c1203f) : null);
        }
        return AbstractC1219o.m2183a(charSequence, j4, c1203f != null ? c1203f.f4455a : null);
    }
}
