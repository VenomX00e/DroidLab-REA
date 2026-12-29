package p068O1;

import org.json.JSONObject;

/* JADX INFO: renamed from: O1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1148l {

    /* JADX INFO: renamed from: a */
    public final String f4279a;

    /* JADX INFO: renamed from: b */
    public final long f4280b;

    /* JADX INFO: renamed from: c */
    public final String f4281c;

    /* JADX INFO: renamed from: d */
    public final String f4282d;

    /* JADX INFO: renamed from: e */
    public final int f4283e;

    /* JADX INFO: renamed from: f */
    public final int f4284f;

    public C1148l(JSONObject jSONObject) {
        this.f4282d = jSONObject.optString("billingPeriod");
        this.f4281c = jSONObject.optString("priceCurrencyCode");
        this.f4279a = jSONObject.optString("formattedPrice");
        this.f4280b = jSONObject.optLong("priceAmountMicros");
        this.f4284f = jSONObject.optInt("recurrenceMode");
        this.f4283e = jSONObject.optInt("billingCycleCount");
    }
}
