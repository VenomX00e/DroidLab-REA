package p068O1;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import p130e.C2018a;

/* JADX INFO: renamed from: O1.K */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1132K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4190a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ProxyBillingActivityV2 f4191b;

    public /* synthetic */ C1132K(ProxyBillingActivityV2 proxyBillingActivityV2, int i4) {
        this.f4190a = i4;
        this.f4191b = proxyBillingActivityV2;
    }

    /* JADX INFO: renamed from: a */
    public final void m2038a(Object obj) {
        C2018a c2018a = (C2018a) obj;
        switch (this.f4190a) {
            case 0:
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.f4191b;
                proxyBillingActivityV2.getClass();
                Intent intent = c2018a.f7012j;
                int i4 = AbstractC1987w.m4066e(intent, "ProxyBillingActivityV2").f4265a;
                ResultReceiver resultReceiver = proxyBillingActivityV2.f6442E;
                if (resultReceiver != null) {
                    resultReceiver.send(i4, intent == null ? null : intent.getExtras());
                }
                int i5 = c2018a.f7011i;
                if (i5 != -1 || i4 != 0) {
                    AbstractC1987w.m4069h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i5 + " and billing's responseCode: " + i4);
                }
                proxyBillingActivityV2.finish();
                break;
            case 1:
                ProxyBillingActivityV2 proxyBillingActivityV3 = this.f4191b;
                proxyBillingActivityV3.getClass();
                Intent intent2 = c2018a.f7012j;
                int i6 = AbstractC1987w.m4066e(intent2, "ProxyBillingActivityV2").f4265a;
                ResultReceiver resultReceiver2 = proxyBillingActivityV3.f6443F;
                if (resultReceiver2 != null) {
                    resultReceiver2.send(i6, intent2 == null ? null : intent2.getExtras());
                }
                int i7 = c2018a.f7011i;
                if (i7 != -1 || i6 != 0) {
                    AbstractC1987w.m4069h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i7 + " and billing's responseCode: " + i6);
                }
                proxyBillingActivityV3.finish();
                break;
            default:
                ProxyBillingActivityV2 proxyBillingActivityV4 = this.f4191b;
                proxyBillingActivityV4.getClass();
                Intent intent3 = c2018a.f7012j;
                int i8 = c2018a.f7011i;
                Bundle extras = intent3 == null ? null : intent3.getExtras();
                if (i8 != -1) {
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    AbstractC1987w.m4069h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i8);
                    extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                    extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i8);
                }
                int i9 = AbstractC1987w.m4066e(intent3, "ProxyBillingActivityV2").f4265a;
                ResultReceiver resultReceiver3 = proxyBillingActivityV4.f6444G;
                if (resultReceiver3 != null) {
                    resultReceiver3.send(i9, extras);
                } else {
                    AbstractC1987w.m4069h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                }
                if (i9 != 0) {
                    AbstractC1987w.m4069h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i9);
                }
                proxyBillingActivityV4.finish();
                break;
        }
    }
}
