package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import org.json.JSONException;
import p068O1.C1143g;
import p068O1.C1144h;
import p068O1.C1145i;
import p068O1.C1152p;
import p080R0.AbstractC1312d;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1987w {

    /* JADX INFO: renamed from: a */
    public static final int f6721a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static int m4062a(String str, Bundle bundle) {
        if (bundle == null) {
            m4069h(str, "Unexpected null bundle received!");
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            m4068g(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        m4069h(str, "Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
        return 6;
    }

    /* JADX INFO: renamed from: b */
    public static void m4063b(Bundle bundle, String str, String str2, long j4) {
        bundle.putString("playBillingLibraryVersion", str);
        if (str2 != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str2);
        }
        bundle.putLong("billingClientSessionId", j4);
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m4064c(int i4, C1144h c1144h) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", c1144h.f4265a);
        bundle.putString("DEBUG_MESSAGE", c1144h.f4267c);
        bundle.putInt("LOG_REASON", AbstractC1489d.m2656f(i4));
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m4065d(String str, String str2, ArrayList arrayList, C1145i c1145i, long j4) {
        Bundle bundle = new Bundle();
        m4063b(bundle, str, str2, j4);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        C1972r c1972r = AbstractC1978t.f6712j;
        Object[] objArr = {"subs", "inapp"};
        AbstractC1312d.m2372U(2, objArr);
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList<>(AbstractC1978t.m4040j(2, objArr)));
        Object[] objArr2 = {"inapp"};
        AbstractC1312d.m2372U(1, objArr2);
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList<>(AbstractC1978t.m4040j(1, objArr2)));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        if (c1145i.f4268a) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        int size = arrayList.size();
        boolean z4 = false;
        boolean z5 = false;
        for (int i4 = 0; i4 < size; i4++) {
            C1152p c1152p = (C1152p) arrayList.get(i4);
            arrayList2.add(null);
            z4 |= !TextUtils.isEmpty(null);
            arrayList4.add(null);
            z5 |= !TextUtils.isEmpty(null);
            if (c1152p.f4304b.equals("first_party")) {
                throw new NullPointerException("Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
            }
        }
        if (z4) {
            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("accountName", null);
        }
        if (z5) {
            bundle.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", arrayList4);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    public static C1144h m4066e(Intent intent, String str) {
        if (intent != null) {
            C1143g c1143gM2086a = C1144h.m2086a();
            c1143gM2086a.f4262a = m4062a(str, intent.getExtras());
            c1143gM2086a.f4263b = m4067f(str, intent.getExtras());
            return c1143gM2086a.m2085a();
        }
        m4069h("BillingHelper", "Got null intent!");
        C1143g c1143gM2086a2 = C1144h.m2086a();
        c1143gM2086a2.f4262a = 6;
        c1143gM2086a2.f4263b = "An internal error occurred.";
        return c1143gM2086a2.m2085a();
    }

    /* JADX INFO: renamed from: f */
    public static String m4067f(String str, Bundle bundle) {
        if (bundle == null) {
            m4069h(str, "Unexpected null bundle received!");
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            m4068g(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        m4069h(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
        return "";
    }

    /* JADX INFO: renamed from: g */
    public static void m4068g(String str, String str2) {
        if (Log.isLoggable(str, 2)) {
            if (str2.isEmpty()) {
                Log.v(str, str2);
                return;
            }
            int i4 = 40000;
            while (!str2.isEmpty() && i4 > 0) {
                int iMin = Math.min(str2.length(), Math.min(4000, i4));
                Log.v(str, str2.substring(0, iMin));
                str2 = str2.substring(iMin);
                i4 -= iMin;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m4069h(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m4070i(String str, String str2, Throwable th) {
        try {
            if (Log.isLoggable(str, 5)) {
                if (th == null) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, th);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public static Purchase m4071j(String str, String str2) {
        if (str == null || str2 == null) {
            m4068g("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            return new Purchase(str, str2);
        } catch (JSONException e2) {
            m4069h("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e2.toString()));
            return null;
        }
    }
}
