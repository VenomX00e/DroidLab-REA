package p028F2;

import android.graphics.Bitmap;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0488M {

    /* JADX INFO: renamed from: a */
    public final String f2293a;

    /* JADX INFO: renamed from: b */
    public final String f2294b;

    /* JADX INFO: renamed from: c */
    public final String f2295c;

    /* JADX INFO: renamed from: d */
    public final String f2296d;

    /* JADX INFO: renamed from: e */
    public final String f2297e;

    /* JADX INFO: renamed from: f */
    public final long f2298f;

    /* JADX INFO: renamed from: g */
    public final Bitmap f2299g;

    public C0488M(String str, String str2, String str3, String str4, String str5, long j4, Bitmap bitmap) {
        this.f2293a = str;
        this.f2294b = str2;
        this.f2295c = str3;
        this.f2296d = str4;
        this.f2297e = str5;
        this.f2298f = j4;
        this.f2299g = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0488M)) {
            return false;
        }
        C0488M c0488m = (C0488M) obj;
        return AbstractC3284h.m5894a(this.f2293a, c0488m.f2293a) && AbstractC3284h.m5894a(this.f2294b, c0488m.f2294b) && AbstractC3284h.m5894a(this.f2295c, c0488m.f2295c) && AbstractC3284h.m5894a(this.f2296d, c0488m.f2296d) && AbstractC3284h.m5894a(this.f2297e, c0488m.f2297e) && this.f2298f == c0488m.f2298f && AbstractC3284h.m5894a(this.f2299g, c0488m.f2299g);
    }

    public final int hashCode() {
        int iM2663m = AbstractC1489d.m2663m(this.f2298f, AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(this.f2293a.hashCode() * 31, 31, this.f2294b), 31, this.f2295c), 31, this.f2296d), 31, this.f2297e), 31);
        Bitmap bitmap = this.f2299g;
        return iM2663m + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("NotifItem(key=", this.f2293a, ", pkg=", this.f2294b, ", appName=");
        AbstractC0025a.m57s(sbM52n, this.f2295c, ", title=", this.f2296d, ", text=");
        sbM52n.append(this.f2297e);
        sbM52n.append(", postedAt=");
        sbM52n.append(this.f2298f);
        sbM52n.append(", icon=");
        sbM52n.append(this.f2299g);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
