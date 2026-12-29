package p068O1;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p035H.C0742q0;

/* JADX INFO: renamed from: O1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1149m {

    /* JADX INFO: renamed from: a */
    public final String f4285a;

    /* JADX INFO: renamed from: b */
    public final String f4286b;

    /* JADX INFO: renamed from: c */
    public final String f4287c;

    /* JADX INFO: renamed from: d */
    public final C0742q0 f4288d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f4289e;

    /* JADX INFO: renamed from: f */
    public final C1146j f4290f;

    public C1149m(JSONObject jSONObject) throws JSONException {
        this.f4285a = jSONObject.optString("basePlanId");
        String strOptString = jSONObject.optString("offerId");
        this.f4286b = true == strOptString.isEmpty() ? null : strOptString;
        this.f4287c = jSONObject.getString("offerIdToken");
        JSONArray jSONArray = jSONObject.getJSONArray("pricingPhases");
        C0742q0 c0742q0 = new C0742q0();
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new C1148l(jSONObjectOptJSONObject));
                }
            }
        }
        c0742q0.f3026i = arrayList;
        this.f4288d = c0742q0;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("installmentPlanDetails");
        this.f4290f = jSONObjectOptJSONObject2 != null ? new C1146j(jSONObjectOptJSONObject2) : null;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("transitionPlanDetails");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject3.getString("productId");
            jSONObjectOptJSONObject3.optString("title");
            jSONObjectOptJSONObject3.optString("name");
            jSONObjectOptJSONObject3.optString("description");
            jSONObjectOptJSONObject3.optString("basePlanId");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("pricingPhase");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.optString("billingPeriod");
                jSONObjectOptJSONObject4.optString("priceCurrencyCode");
                jSONObjectOptJSONObject4.optString("formattedPrice");
                jSONObjectOptJSONObject4.optLong("priceAmountMicros");
                jSONObjectOptJSONObject4.optInt("recurrenceMode");
                jSONObjectOptJSONObject4.optInt("billingCycleCount");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
        if (jSONArrayOptJSONArray != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                arrayList2.add(jSONArrayOptJSONArray.getString(i5));
            }
        }
        this.f4289e = arrayList2;
    }
}
