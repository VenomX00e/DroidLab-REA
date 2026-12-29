package p158k0;

import java.util.ArrayList;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;

/* JADX INFO: renamed from: k0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2397p {

    /* JADX INFO: renamed from: a */
    public final long f8325a;

    /* JADX INFO: renamed from: b */
    public final long f8326b;

    /* JADX INFO: renamed from: c */
    public final long f8327c;

    /* JADX INFO: renamed from: d */
    public final long f8328d;

    /* JADX INFO: renamed from: e */
    public final boolean f8329e;

    /* JADX INFO: renamed from: f */
    public final float f8330f;

    /* JADX INFO: renamed from: g */
    public final int f8331g;

    /* JADX INFO: renamed from: h */
    public final boolean f8332h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f8333i;

    /* JADX INFO: renamed from: j */
    public final long f8334j;

    /* JADX INFO: renamed from: k */
    public final long f8335k;

    public C2397p(long j4, long j5, long j6, long j7, boolean z4, float f, int i4, boolean z5, ArrayList arrayList, long j8, long j9) {
        this.f8325a = j4;
        this.f8326b = j5;
        this.f8327c = j6;
        this.f8328d = j7;
        this.f8329e = z4;
        this.f8330f = f;
        this.f8331g = i4;
        this.f8332h = z5;
        this.f8333i = arrayList;
        this.f8334j = j8;
        this.f8335k = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2397p)) {
            return false;
        }
        C2397p c2397p = (C2397p) obj;
        return C2393l.m4709a(this.f8325a, c2397p.f8325a) && this.f8326b == c2397p.f8326b && C1506c.m2720b(this.f8327c, c2397p.f8327c) && C1506c.m2720b(this.f8328d, c2397p.f8328d) && this.f8329e == c2397p.f8329e && Float.compare(this.f8330f, c2397p.f8330f) == 0 && this.f8331g == c2397p.f8331g && this.f8332h == c2397p.f8332h && this.f8333i.equals(c2397p.f8333i) && C1506c.m2720b(this.f8334j, c2397p.f8334j) && C1506c.m2720b(this.f8335k, c2397p.f8335k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f8335k) + AbstractC1489d.m2663m(this.f8334j, (this.f8333i.hashCode() + AbstractC1489d.m2662l(AbstractC0025a.m40b(this.f8331g, AbstractC1489d.m2658h(this.f8330f, AbstractC1489d.m2662l(AbstractC1489d.m2663m(this.f8328d, AbstractC1489d.m2663m(this.f8327c, AbstractC1489d.m2663m(this.f8326b, Long.hashCode(this.f8325a) * 31, 31), 31), 31), 31, this.f8329e), 31), 31), 31, this.f8332h)) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) C2393l.m4710b(this.f8325a));
        sb.append(", uptime=");
        sb.append(this.f8326b);
        sb.append(", positionOnScreen=");
        sb.append((Object) C1506c.m2728j(this.f8327c));
        sb.append(", position=");
        sb.append((Object) C1506c.m2728j(this.f8328d));
        sb.append(", down=");
        sb.append(this.f8329e);
        sb.append(", pressure=");
        sb.append(this.f8330f);
        sb.append(", type=");
        int i4 = this.f8331g;
        if (i4 == 1) {
            str = "Touch";
        } else if (i4 == 2) {
            str = "Mouse";
        } else if (i4 != 3) {
            str = i4 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", activeHover=");
        sb.append(this.f8332h);
        sb.append(", historical=");
        sb.append(this.f8333i);
        sb.append(", scrollDelta=");
        sb.append((Object) C1506c.m2728j(this.f8334j));
        sb.append(", originalEventPosition=");
        sb.append((Object) C1506c.m2728j(this.f8335k));
        sb.append(')');
        return sb.toString();
    }
}
