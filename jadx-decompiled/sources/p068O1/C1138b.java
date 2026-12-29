package p068O1;

import android.content.Context;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import p013C2.C0090P;
import p106Y2.C1496k;

/* JADX INFO: renamed from: O1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1138b {

    /* JADX INFO: renamed from: a */
    public volatile C1145i f4213a;

    /* JADX INFO: renamed from: b */
    public final Context f4214b;

    /* JADX INFO: renamed from: c */
    public volatile C1496k f4215c;

    /* JADX INFO: renamed from: d */
    public volatile C0090P f4216d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f4217e;

    public /* synthetic */ C1138b(Context context) {
        this.f4214b = context;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2048a() {
        try {
            Context context = this.f4214b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e2) {
            AbstractC1987w.m4070i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e2);
            return false;
        }
    }
}
