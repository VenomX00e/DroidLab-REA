package p040I0;

/* JADX INFO: renamed from: I0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0824e {

    /* JADX INFO: renamed from: c */
    public static final C0824e f3236c = new C0824e(AbstractC0823d.f3234b, 17);

    /* JADX INFO: renamed from: a */
    public final float f3237a;

    /* JADX INFO: renamed from: b */
    public final int f3238b;

    public C0824e(float f, int i4) {
        this.f3237a = f;
        this.f3238b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0824e)) {
            return false;
        }
        C0824e c0824e = (C0824e) obj;
        float f = c0824e.f3237a;
        float f4 = AbstractC0823d.f3233a;
        return Float.compare(this.f3237a, f) == 0 && this.f3238b == c0824e.f3238b;
    }

    public final int hashCode() {
        float f = AbstractC0823d.f3233a;
        return Integer.hashCode(this.f3238b) + (Float.hashCode(this.f3237a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f = this.f3237a;
        if (f == 0.0f) {
            float f4 = AbstractC0823d.f3233a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f == AbstractC0823d.f3233a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f == AbstractC0823d.f3234b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f == AbstractC0823d.f3235c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i4 = this.f3238b;
        if (i4 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i4 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i4 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i4 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
