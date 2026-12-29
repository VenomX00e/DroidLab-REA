package p106Y2;

import org.json.JSONObject;

/* JADX INFO: renamed from: Y2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1503r {

    /* JADX INFO: renamed from: a */
    public final String f5243a;

    /* JADX INFO: renamed from: b */
    public final int f5244b;

    /* JADX INFO: renamed from: c */
    public final int f5245c;

    /* JADX INFO: renamed from: d */
    public final int f5246d;

    /* JADX INFO: renamed from: e */
    public final int f5247e;

    public C1503r(String str, int i4, int i5, int i6, int i7) {
        if (!(i4 == -1 && i5 == -1) && (i4 < 0 || i5 < 0)) {
            throw new IndexOutOfBoundsException("invalid selection: (" + i4 + ", " + i5 + ")");
        }
        if (!(i6 == -1 && i7 == -1) && (i6 < 0 || i6 > i7)) {
            throw new IndexOutOfBoundsException("invalid composing range: (" + i6 + ", " + i7 + ")");
        }
        if (i7 > str.length()) {
            throw new IndexOutOfBoundsException(AbstractC1489d.m2665o(i6, "invalid composing start: "));
        }
        if (i4 > str.length()) {
            throw new IndexOutOfBoundsException(AbstractC1489d.m2665o(i4, "invalid selection start: "));
        }
        if (i5 > str.length()) {
            throw new IndexOutOfBoundsException(AbstractC1489d.m2665o(i5, "invalid selection end: "));
        }
        this.f5243a = str;
        this.f5244b = i4;
        this.f5245c = i5;
        this.f5246d = i6;
        this.f5247e = i7;
    }

    /* JADX INFO: renamed from: a */
    public static C1503r m2712a(JSONObject jSONObject) {
        return new C1503r(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}
