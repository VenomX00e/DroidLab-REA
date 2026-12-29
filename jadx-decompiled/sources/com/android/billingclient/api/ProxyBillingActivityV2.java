package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import p008B2.C0039g;
import p068O1.C1132K;
import p105Y1.C1485d;
import p117b.AbstractActivityC1798l;
import p130e.C2023f;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends AbstractActivityC1798l {

    /* JADX INFO: renamed from: B */
    public C0039g f6439B;

    /* JADX INFO: renamed from: C */
    public C0039g f6440C;

    /* JADX INFO: renamed from: D */
    public C0039g f6441D;

    /* JADX INFO: renamed from: E */
    public ResultReceiver f6442E;

    /* JADX INFO: renamed from: F */
    public ResultReceiver f6443F;

    /* JADX INFO: renamed from: G */
    public ResultReceiver f6444G;

    @Override // p117b.AbstractActivityC1798l, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        this.f6439B = m3681g(new C1132K(this, 0), new C1485d(23));
        this.f6440C = m3681g(new C1132K(this, 1), new C1485d(23));
        this.f6441D = m3681g(new C1132K(this, 2), new C1485d(23));
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f6442E = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f6443F = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f6444G = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
                return;
            }
            return;
        }
        AbstractC1987w.m4068g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f6442E = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            C0039g c0039g = this.f6439B;
            AbstractC3284h.m5898e(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            AbstractC3284h.m5897d(intentSender, "pendingIntent.intentSender");
            c0039g.m91J(new C2023f(intentSender, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f6443F = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            C0039g c0039g2 = this.f6440C;
            AbstractC3284h.m5898e(pendingIntent2, "pendingIntent");
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            AbstractC3284h.m5897d(intentSender2, "pendingIntent.intentSender");
            c0039g2.m91J(new C2023f(intentSender2, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f6444G = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            C0039g c0039g3 = this.f6441D;
            AbstractC3284h.m5898e(pendingIntent3, "pendingIntent");
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            AbstractC3284h.m5897d(intentSender3, "pendingIntent.intentSender");
            c0039g3.m91J(new C2023f(intentSender3, null, 0, 0));
        }
    }

    @Override // p117b.AbstractActivityC1798l, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f6442E;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f6443F;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f6444G;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }
}
