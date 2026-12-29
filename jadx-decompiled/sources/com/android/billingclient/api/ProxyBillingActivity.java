package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import p068O1.AbstractC1129H;
import p068O1.C1143g;
import p068O1.C1144h;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: i */
    public ResultReceiver f6433i;

    /* JADX INFO: renamed from: j */
    public boolean f6434j;

    /* JADX INFO: renamed from: k */
    public boolean f6435k;

    /* JADX INFO: renamed from: l */
    public int f6436l;

    /* JADX INFO: renamed from: m */
    public long f6437m;

    /* JADX INFO: renamed from: n */
    public boolean f6438n;

    /* JADX INFO: renamed from: a */
    public final Intent m3770a(long j4, int i4) {
        Intent intentM3771b = m3771b();
        intentM3771b.putExtra("RESPONSE_CODE", 6);
        intentM3771b.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        C1143g c1143gM2086a = C1144h.m2086a();
        c1143gM2086a.f4262a = 6;
        c1143gM2086a.f4263b = "An internal error occurred.";
        C1144h c1144hM2085a = c1143gM2086a.m2085a();
        int i5 = AbstractC1129H.f4157a;
        intentM3771b.putExtra("FAILURE_LOGGING_PAYLOAD", AbstractC1129H.m2035b(i4, 2, c1144hM2085a, null, EnumC1953k1.f6662j).m3986a());
        intentM3771b.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentM3771b.putExtra("billingClientTransactionId", j4);
        intentM3771b.putExtra("wasServiceAutoReconnected", this.f6438n);
        return intentM3771b;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m3771b() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        int i6;
        Intent intentM3770a;
        int i7;
        ResultReceiver resultReceiver;
        Bundle extras;
        super.onActivityResult(i4, i5, intent);
        if (i4 == 100 || i4 == 110) {
            int i8 = AbstractC1987w.m4066e(intent, "ProxyBillingActivity").f4265a;
            if (i5 != -1) {
                AbstractC1987w.m4069h("ProxyBillingActivity", "Activity finished with resultCode " + i5 + " and billing's responseCode: " + i8);
            } else if (i8 != 0) {
                i5 = -1;
                AbstractC1987w.m4069h("ProxyBillingActivity", "Activity finished with resultCode " + i5 + " and billing's responseCode: " + i8);
            } else {
                i5 = -1;
            }
            if (intent == null) {
                AbstractC1987w.m4069h("ProxyBillingActivity", "Got null data with resultCode " + i5 + "!");
                if (i5 == -1) {
                    i6 = 113;
                } else if (i5 == 0) {
                    i6 = 114;
                } else if (i5 == 3) {
                    i6 = 115;
                } else if (i5 != 4) {
                    i6 = i5 != 5 ? 117 : 118;
                } else {
                    i6 = 116;
                }
                intentM3770a = m3770a(this.f6437m, i6);
            } else if (intent.getExtras() != null) {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentM3770a = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intentM3770a.setPackage(getApplicationContext().getPackageName());
                    intentM3770a.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intentM3770a.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    Intent intentM3771b = m3771b();
                    intentM3771b.putExtras(intent.getExtras());
                    intentM3771b.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentM3770a = intentM3771b;
                }
                intentM3770a.putExtra("billingClientTransactionId", this.f6437m);
                intentM3770a.putExtra("wasServiceAutoReconnected", this.f6438n);
            } else {
                AbstractC1987w.m4069h("ProxyBillingActivity", "Got null bundle!");
                intentM3770a = m3770a(this.f6437m, 22);
            }
            if (i4 == 110) {
                intentM3770a.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM3770a);
        } else if (i4 == 101) {
            if (intent == null) {
                AbstractC1987w.m4069h("ProxyBillingActivity", "Got null intent!");
            } else {
                int i9 = AbstractC1987w.f6721a;
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    AbstractC1987w.m4069h("ProxyBillingActivity", "Unexpected null bundle received!");
                } else {
                    i7 = extras2.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                }
                resultReceiver = this.f6433i;
                if (resultReceiver != null) {
                    if (intent == null) {
                        extras = null;
                    } else {
                        extras = intent.getExtras();
                    }
                    resultReceiver.send(i7, extras);
                }
            }
            i7 = 0;
            resultReceiver = this.f6433i;
            if (resultReceiver != null) {
                if (intent == null) {
                    extras = null;
                } else {
                    extras = intent.getExtras();
                }
                resultReceiver.send(i7, extras);
            }
        } else {
            AbstractC1987w.m4069h("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i4 + "; skipping...");
        }
        this.f6434j = false;
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            AbstractC1987w.m4068g("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f6434j = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f6433i = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f6435k = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f6436l = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f6437m = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f6438n = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        AbstractC1987w.m4068g("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f6436l = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f6435k = true;
                this.f6436l = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f6433i = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f6436l = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f6437m = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f6438n = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f6434j = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f6436l, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e2) {
            AbstractC1987w.m4070i("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e2);
            ResultReceiver resultReceiver = this.f6433i;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentM3770a = m3770a(this.f6437m, 137);
                if (this.f6435k) {
                    intentM3770a.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentM3770a);
            }
            this.f6434j = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f6434j) {
            Intent intentM3771b = m3771b();
            intentM3771b.putExtra("RESPONSE_CODE", 1);
            intentM3771b.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f6435k) {
                intentM3771b.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i4 = this.f6436l;
            if (i4 == 110 || i4 == 100) {
                intentM3771b.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentM3771b.putExtra("billingClientTransactionId", this.f6437m);
            }
            sendBroadcast(intentM3771b);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f6433i;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f6434j);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f6435k);
        bundle.putInt("activity_code", this.f6436l);
        bundle.putLong("billingClientTransactionId", this.f6437m);
        bundle.putBoolean("wasServiceAutoReconnected", this.f6438n);
    }
}
