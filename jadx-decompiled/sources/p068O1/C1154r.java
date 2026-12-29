package p068O1;

import java.util.Objects;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: O1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1154r {

    /* JADX INFO: renamed from: a */
    public final String f4309a;

    /* JADX INFO: renamed from: b */
    public final String f4310b;

    /* JADX INFO: renamed from: c */
    public final String f4311c;

    public C1154r(JSONObject jSONObject) {
        this.f4309a = jSONObject.optString("productId");
        this.f4310b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f4311c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1154r)) {
            return false;
        }
        C1154r c1154r = (C1154r) obj;
        return this.f4309a.equals(c1154r.f4309a) && this.f4310b.equals(c1154r.f4310b) && Objects.equals(this.f4311c, c1154r.f4311c);
    }

    public final int hashCode() {
        return Objects.hash(this.f4309a, this.f4310b, this.f4311c);
    }

    public final String toString() {
        return AbstractC1489d.m2667q(AbstractC0025a.m52n("{id: ", this.f4309a, ", type: ", this.f4310b, ", offer token: "), this.f4311c, "}");
    }
}
