package p068O1;

import android.text.TextUtils;
import org.json.JSONObject;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: O1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1153q {

    /* JADX INFO: renamed from: a */
    public final String f4305a;

    /* JADX INFO: renamed from: b */
    public final String f4306b;

    /* JADX INFO: renamed from: c */
    public final String f4307c;

    /* JADX INFO: renamed from: d */
    public final int f4308d;

    public C1153q(String str) {
        this.f4305a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f4306b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f4307c = strOptString;
        this.f4308d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        jSONObject.optString("serializedDocid");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1153q) {
            return TextUtils.equals(this.f4305a, ((C1153q) obj).f4305a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4305a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnfetchedProduct{productId='");
        sb.append(this.f4306b);
        sb.append("', productType='");
        sb.append(this.f4307c);
        sb.append("', statusCode=");
        return AbstractC0025a.m50l(sb, this.f4308d, "}");
    }
}
