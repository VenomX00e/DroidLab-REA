package p107Z;

import p019D3.AbstractC0388i;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: Z.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1508e {

    /* JADX INFO: renamed from: a */
    public final float f5260a;

    /* JADX INFO: renamed from: b */
    public final float f5261b;

    /* JADX INFO: renamed from: c */
    public final float f5262c;

    /* JADX INFO: renamed from: d */
    public final float f5263d;

    /* JADX INFO: renamed from: e */
    public final long f5264e;

    /* JADX INFO: renamed from: f */
    public final long f5265f;

    /* JADX INFO: renamed from: g */
    public final long f5266g;

    /* JADX INFO: renamed from: h */
    public final long f5267h;

    static {
        long j4 = AbstractC1504a.f5248a;
        AbstractC1541a.m2825f(AbstractC1504a.m2714b(j4), AbstractC1504a.m2715c(j4));
    }

    public C1508e(float f, float f4, float f5, float f6, long j4, long j5, long j6, long j7) {
        this.f5260a = f;
        this.f5261b = f4;
        this.f5262c = f5;
        this.f5263d = f6;
        this.f5264e = j4;
        this.f5265f = j5;
        this.f5266g = j6;
        this.f5267h = j7;
    }

    /* JADX INFO: renamed from: a */
    public final float m2734a() {
        return this.f5263d - this.f5261b;
    }

    /* JADX INFO: renamed from: b */
    public final float m2735b() {
        return this.f5262c - this.f5260a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1508e)) {
            return false;
        }
        C1508e c1508e = (C1508e) obj;
        return Float.compare(this.f5260a, c1508e.f5260a) == 0 && Float.compare(this.f5261b, c1508e.f5261b) == 0 && Float.compare(this.f5262c, c1508e.f5262c) == 0 && Float.compare(this.f5263d, c1508e.f5263d) == 0 && AbstractC1504a.m2713a(this.f5264e, c1508e.f5264e) && AbstractC1504a.m2713a(this.f5265f, c1508e.f5265f) && AbstractC1504a.m2713a(this.f5266g, c1508e.f5266g) && AbstractC1504a.m2713a(this.f5267h, c1508e.f5267h);
    }

    public final int hashCode() {
        int iM2658h = AbstractC1489d.m2658h(this.f5263d, AbstractC1489d.m2658h(this.f5262c, AbstractC1489d.m2658h(this.f5261b, Float.hashCode(this.f5260a) * 31, 31), 31), 31);
        int i4 = AbstractC1504a.f5249b;
        return Long.hashCode(this.f5267h) + AbstractC1489d.m2663m(this.f5266g, AbstractC1489d.m2663m(this.f5265f, AbstractC1489d.m2663m(this.f5264e, iM2658h, 31), 31), 31);
    }

    public final String toString() {
        String str = AbstractC0388i.m924W(this.f5260a) + ", " + AbstractC0388i.m924W(this.f5261b) + ", " + AbstractC0388i.m924W(this.f5262c) + ", " + AbstractC0388i.m924W(this.f5263d);
        long j4 = this.f5264e;
        long j5 = this.f5265f;
        boolean zM2713a = AbstractC1504a.m2713a(j4, j5);
        long j6 = this.f5266g;
        long j7 = this.f5267h;
        if (!zM2713a || !AbstractC1504a.m2713a(j5, j6) || !AbstractC1504a.m2713a(j6, j7)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) AbstractC1504a.m2716d(j4)) + ", topRight=" + ((Object) AbstractC1504a.m2716d(j5)) + ", bottomRight=" + ((Object) AbstractC1504a.m2716d(j6)) + ", bottomLeft=" + ((Object) AbstractC1504a.m2716d(j7)) + ')';
        }
        if (AbstractC1504a.m2714b(j4) == AbstractC1504a.m2715c(j4)) {
            return "RoundRect(rect=" + str + ", radius=" + AbstractC0388i.m924W(AbstractC1504a.m2714b(j4)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + AbstractC0388i.m924W(AbstractC1504a.m2714b(j4)) + ", y=" + AbstractC0388i.m924W(AbstractC1504a.m2715c(j4)) + ')';
    }
}
