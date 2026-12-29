package p068O1;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: O1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1150n {

    /* JADX INFO: renamed from: a */
    public final String f4291a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f4292b;

    /* JADX INFO: renamed from: c */
    public final String f4293c;

    /* JADX INFO: renamed from: d */
    public final String f4294d;

    /* JADX INFO: renamed from: e */
    public final String f4295e;

    /* JADX INFO: renamed from: f */
    public final String f4296f;

    /* JADX INFO: renamed from: g */
    public final String f4297g;

    /* JADX INFO: renamed from: h */
    public final String f4298h;

    /* JADX INFO: renamed from: i */
    public final String f4299i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f4300j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f4301k;

    public C1150n(String str) {
        this.f4291a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f4292b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f4293c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f4294d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f4295e = jSONObject.optString("title");
        this.f4296f = jSONObject.optString("name");
        this.f4297g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f4298h = jSONObject.optString("skuDetailsToken");
        this.f4299i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                arrayList.add(new C1149m(jSONArrayOptJSONArray.getJSONObject(i4)));
            }
            this.f4300j = arrayList;
        } else {
            this.f4300j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f4292b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f4292b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                arrayList2.add(new C1147k(jSONArrayOptJSONArray2.getJSONObject(i5)));
            }
            this.f4301k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f4301k = null;
        } else {
            arrayList2.add(new C1147k(jSONObjectOptJSONObject));
            this.f4301k = arrayList2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C1147k m2087a() {
        ArrayList arrayList = this.f4301k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (C1147k) arrayList.get(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1150n) {
            return TextUtils.equals(this.f4291a, ((C1150n) obj).f4291a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4291a.hashCode();
    }

    public final String toString() {
        String string = this.f4292b.toString();
        String strValueOf = String.valueOf(this.f4300j);
        StringBuilder sb = new StringBuilder("ProductDetails{jsonString='");
        AbstractC0025a.m57s(sb, this.f4291a, "', parsedJson=", string, ", productId='");
        sb.append(this.f4293c);
        sb.append("', productType='");
        sb.append(this.f4294d);
        sb.append("', title='");
        sb.append(this.f4295e);
        sb.append("', productDetailsToken='");
        sb.append(this.f4298h);
        sb.append("', subscriptionOfferDetails=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
