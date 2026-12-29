package p018D2;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.H1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0187H1 {

    /* JADX INFO: renamed from: a */
    public final String f549a;

    /* JADX INFO: renamed from: b */
    public final String f550b;

    /* JADX INFO: renamed from: c */
    public final String f551c;

    /* JADX INFO: renamed from: d */
    public final String f552d;

    /* JADX INFO: renamed from: e */
    public final String f553e;

    /* JADX INFO: renamed from: f */
    public final Bitmap f554f;

    /* JADX INFO: renamed from: g */
    public final int f555g;

    /* JADX INFO: renamed from: h */
    public final PendingIntent f556h;

    /* JADX INFO: renamed from: i */
    public final boolean f557i;

    public C0187H1(String str, String str2, String str3, String str4, String str5, Bitmap bitmap, int i4, PendingIntent pendingIntent, boolean z4) {
        AbstractC3284h.m5898e(str5, "text");
        this.f549a = str;
        this.f550b = str2;
        this.f551c = str3;
        this.f552d = str4;
        this.f553e = str5;
        this.f554f = bitmap;
        this.f555g = i4;
        this.f556h = pendingIntent;
        this.f557i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0187H1)) {
            return false;
        }
        C0187H1 c0187h1 = (C0187H1) obj;
        return this.f549a.equals(c0187h1.f549a) && this.f550b.equals(c0187h1.f550b) && this.f551c.equals(c0187h1.f551c) && this.f552d.equals(c0187h1.f552d) && AbstractC3284h.m5894a(this.f553e, c0187h1.f553e) && AbstractC3284h.m5894a(this.f554f, c0187h1.f554f) && this.f555g == c0187h1.f555g && AbstractC3284h.m5894a(this.f556h, c0187h1.f556h) && this.f557i == c0187h1.f557i;
    }

    public final int hashCode() {
        int iM41c = AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(this.f549a.hashCode() * 31, 31, this.f550b), 31, this.f551c), 31, this.f552d), 31, this.f553e);
        Bitmap bitmap = this.f554f;
        int iM40b = AbstractC0025a.m40b(this.f555g, (iM41c + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31);
        PendingIntent pendingIntent = this.f556h;
        return Boolean.hashCode(this.f557i) + ((iM40b + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("TickerItem(key=", this.f549a, ", packageName=", this.f550b, ", appName=");
        AbstractC0025a.m57s(sbM52n, this.f551c, ", title=", this.f552d, ", text=");
        sbM52n.append(this.f553e);
        sbM52n.append(", icon=");
        sbM52n.append(this.f554f);
        sbM52n.append(", accentColor=");
        sbM52n.append(this.f555g);
        sbM52n.append(", contentIntent=");
        sbM52n.append(this.f556h);
        sbM52n.append(", isPreview=");
        sbM52n.append(this.f557i);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
