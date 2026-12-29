package p018D2;

import android.graphics.Bitmap;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0285f {

    /* JADX INFO: renamed from: a */
    public final String f1143a;

    /* JADX INFO: renamed from: b */
    public final String f1144b;

    /* JADX INFO: renamed from: c */
    public final String f1145c;

    /* JADX INFO: renamed from: d */
    public final String f1146d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f1147e;

    public C0285f(String str, String str2, String str3, String str4, Bitmap bitmap) {
        this.f1143a = str;
        this.f1144b = str2;
        this.f1145c = str3;
        this.f1146d = str4;
        this.f1147e = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0285f)) {
            return false;
        }
        C0285f c0285f = (C0285f) obj;
        return AbstractC3284h.m5894a(this.f1143a, c0285f.f1143a) && AbstractC3284h.m5894a(this.f1144b, c0285f.f1144b) && AbstractC3284h.m5894a(this.f1145c, c0285f.f1145c) && AbstractC3284h.m5894a(this.f1146d, c0285f.f1146d) && AbstractC3284h.m5894a(this.f1147e, c0285f.f1147e);
    }

    public final int hashCode() {
        int iM41c = AbstractC0025a.m41c(AbstractC0025a.m41c(this.f1143a.hashCode() * 31, 31, this.f1144b), 31, this.f1145c);
        String str = this.f1146d;
        int iHashCode = (iM41c + (str == null ? 0 : str.hashCode())) * 31;
        Bitmap bitmap = this.f1147e;
        return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("OrbItem(type=", this.f1143a, ", value=", this.f1144b, ", label=");
        AbstractC0025a.m57s(sbM52n, this.f1145c, ", extra=", this.f1146d, ", appIcon=");
        sbM52n.append(this.f1147e);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
