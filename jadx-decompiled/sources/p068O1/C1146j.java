package p068O1;

import org.json.JSONObject;
import p159k1.C2412i;

/* JADX INFO: renamed from: O1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1146j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4269a = 1;

    /* JADX INFO: renamed from: b */
    public int f4270b;

    /* JADX INFO: renamed from: c */
    public int f4271c;

    public /* synthetic */ C1146j() {
    }

    public String toString() {
        switch (this.f4269a) {
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return "LayoutState{mAvailable=0, mCurrentPosition=0, mItemDirection=0, mLayoutDirection=0, mStartLine=" + this.f4270b + ", mEndLine=" + this.f4271c + '}';
            default:
                return super.toString();
        }
    }

    public C1146j(JSONObject jSONObject) {
        this.f4270b = jSONObject.getInt("commitmentPaymentsCount");
        this.f4271c = jSONObject.optInt("subsequentCommitmentPaymentsCount");
    }

    public C1146j(int i4, int i5) {
        this.f4270b = i4;
        this.f4271c = i5;
    }
}
