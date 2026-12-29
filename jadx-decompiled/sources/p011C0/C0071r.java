package p011C0;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0071r {

    /* JADX INFO: renamed from: a */
    public final AbstractC0070q f193a;

    /* JADX INFO: renamed from: b */
    public final C0065l f194b;

    /* JADX INFO: renamed from: c */
    public final int f195c;

    /* JADX INFO: renamed from: d */
    public final int f196d;

    /* JADX INFO: renamed from: e */
    public final Object f197e;

    public C0071r(AbstractC0070q abstractC0070q, C0065l c0065l, int i4, int i5, Object obj) {
        this.f193a = abstractC0070q;
        this.f194b = c0065l;
        this.f195c = i4;
        this.f196d = i5;
        this.f197e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0071r)) {
            return false;
        }
        C0071r c0071r = (C0071r) obj;
        return AbstractC3284h.m5894a(this.f193a, c0071r.f193a) && AbstractC3284h.m5894a(this.f194b, c0071r.f194b) && this.f195c == c0071r.f195c && this.f196d == c0071r.f196d && AbstractC3284h.m5894a(this.f197e, c0071r.f197e);
    }

    public final int hashCode() {
        AbstractC0070q abstractC0070q = this.f193a;
        int iM40b = AbstractC0025a.m40b(this.f196d, AbstractC0025a.m40b(this.f195c, (((abstractC0070q == null ? 0 : abstractC0070q.hashCode()) * 31) + this.f194b.f185i) * 31, 31), 31);
        Object obj = this.f197e;
        return iM40b + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f193a);
        sb.append(", fontWeight=");
        sb.append(this.f194b);
        sb.append(", fontStyle=");
        String str2 = "Invalid";
        int i4 = this.f195c;
        if (i4 == 0) {
            str = "Normal";
        } else {
            str = i4 == 1 ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        int i5 = this.f196d;
        if (i5 == 0) {
            str2 = "None";
        } else if (i5 == 1) {
            str2 = "All";
        } else if (i5 == 2) {
            str2 = "Weight";
        } else if (i5 == 3) {
            str2 = "Style";
        }
        sb.append((Object) str2);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f197e);
        sb.append(')');
        return sb.toString();
    }
}
