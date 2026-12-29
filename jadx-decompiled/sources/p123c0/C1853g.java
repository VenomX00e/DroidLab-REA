package p123c0;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: c0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1853g extends AbstractC1849c {

    /* JADX INFO: renamed from: b */
    public final float f6427b;

    /* JADX INFO: renamed from: c */
    public final int f6428c;

    public C1853g(float f, int i4) {
        int i5 = (i4 & 4) != 0 ? 0 : 1;
        this.f6427b = f;
        this.f6428c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853g)) {
            return false;
        }
        C1853g c1853g = (C1853g) obj;
        return this.f6427b == c1853g.f6427b && this.f6428c == c1853g.f6428c;
    }

    public final int hashCode() {
        return AbstractC0025a.m40b(0, AbstractC0025a.m40b(this.f6428c, AbstractC1489d.m2658h(4.0f, Float.hashCode(this.f6427b) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f6427b);
        sb.append(", miter=4.0, cap=");
        int i4 = this.f6428c;
        if (i4 == 0) {
            str = "Butt";
        } else if (i4 == 1) {
            str = "Round";
        } else {
            str = i4 == 2 ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        sb.append((Object) "Miter");
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
