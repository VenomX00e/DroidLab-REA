package p068O1;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import com.google.android.gms.internal.play_billing.AbstractC1936f;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: O1.z */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1162z extends AbstractBinderC1933e {

    /* JADX INFO: renamed from: b */
    public final WeakReference f4332b;

    /* JADX INFO: renamed from: c */
    public final ResultReceiverC1158v f4333c;

    public BinderC1162z(WeakReference weakReference, ResultReceiverC1158v resultReceiverC1158v) {
        super(0, "com.android.vending.billing.IInAppBillingGetAlternativeBillingOnlyDialogIntentCallback");
        this.f4332b = weakReference;
        this.f4333c = resultReceiverC1158v;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1933e
    /* JADX INFO: renamed from: g */
    public final boolean mo2019g(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) AbstractC1936f.m3976a(parcel);
        AbstractC1936f.m3977b(parcel);
        ResultReceiverC1158v resultReceiverC1158v = this.f4333c;
        if (bundle == null) {
            resultReceiverC1158v.send(6, null);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            AbstractC1987w.m4069h("BillingClient", "Response bundle doesn't contain a response code");
            resultReceiverC1158v.send(6, bundle);
            return true;
        }
        int iM4062a = AbstractC1987w.m4062a("BillingClient", bundle);
        if (iM4062a != 0) {
            AbstractC1987w.m4069h("BillingClient", "Unable to launch intent for alternative billing only dialog" + iM4062a);
            resultReceiverC1158v.send(iM4062a, bundle);
            return true;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
        if (pendingIntent == null) {
            AbstractC1987w.m4068g("BillingClient", "User has acknowledged the alternative billing only dialog before.");
            resultReceiverC1158v.send(0, bundle);
            return true;
        }
        try {
            Activity activity = (Activity) this.f4332b.get();
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
            intent.putExtra("alternative_billing_only_dialog_result_receiver", resultReceiverC1158v);
            intent.putExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT", pendingIntent);
            activity.startActivity(intent);
            return true;
        } catch (RuntimeException e2) {
            AbstractC1987w.m4070i("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e2);
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 6);
            bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle2.putInt("INTERNAL_LOG_ERROR_REASON", 75);
            String name = e2.getClass().getName();
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            bundle2.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", name + ": " + message);
            resultReceiverC1158v.send(6, bundle2);
            return true;
        }
    }
}
