package p158k0;

import java.util.ArrayList;
import p107Z.C1506c;
import p156j3.C2357t;

/* JADX INFO: renamed from: k0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2394m {

    /* JADX INFO: renamed from: a */
    public final long f8307a;

    /* JADX INFO: renamed from: b */
    public final long f8308b;

    /* JADX INFO: renamed from: c */
    public final long f8309c;

    /* JADX INFO: renamed from: d */
    public final boolean f8310d;

    /* JADX INFO: renamed from: e */
    public final float f8311e;

    /* JADX INFO: renamed from: f */
    public final long f8312f;

    /* JADX INFO: renamed from: g */
    public final long f8313g;

    /* JADX INFO: renamed from: h */
    public final boolean f8314h;

    /* JADX INFO: renamed from: i */
    public final int f8315i;

    /* JADX INFO: renamed from: j */
    public final long f8316j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f8317k;

    /* JADX INFO: renamed from: l */
    public final long f8318l;

    /* JADX INFO: renamed from: m */
    public C2382a f8319m;

    public C2394m(long j4, long j5, long j6, boolean z4, float f, long j7, long j8, boolean z5, boolean z6, int i4, long j9) {
        this.f8307a = j4;
        this.f8308b = j5;
        this.f8309c = j6;
        this.f8310d = z4;
        this.f8311e = f;
        this.f8312f = j7;
        this.f8313g = j8;
        this.f8314h = z5;
        this.f8315i = i4;
        this.f8316j = j9;
        this.f8318l = 0L;
        C2382a c2382a = new C2382a();
        c2382a.f8277a = z6;
        c2382a.f8278b = z6;
        this.f8319m = c2382a;
    }

    /* JADX INFO: renamed from: a */
    public final void m4711a() {
        C2382a c2382a = this.f8319m;
        c2382a.f8278b = true;
        c2382a.f8277a = true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4712b() {
        C2382a c2382a = this.f8319m;
        return c2382a.f8278b || c2382a.f8277a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) C2393l.m4710b(this.f8307a));
        sb.append(", uptimeMillis=");
        sb.append(this.f8308b);
        sb.append(", position=");
        sb.append((Object) C1506c.m2728j(this.f8309c));
        sb.append(", pressed=");
        sb.append(this.f8310d);
        sb.append(", pressure=");
        sb.append(this.f8311e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f8312f);
        sb.append(", previousPosition=");
        sb.append((Object) C1506c.m2728j(this.f8313g));
        sb.append(", previousPressed=");
        sb.append(this.f8314h);
        sb.append(", isConsumed=");
        sb.append(m4712b());
        sb.append(", type=");
        int i4 = this.f8315i;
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
        sb.append(", historical=");
        Object obj = this.f8317k;
        if (obj == null) {
            obj = C2357t.f8136i;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) C1506c.m2728j(this.f8316j));
        sb.append(')');
        return sb.toString();
    }

    public C2394m(long j4, long j5, long j6, boolean z4, float f, long j7, long j8, boolean z5, int i4, ArrayList arrayList, long j9, long j10) {
        this(j4, j5, j6, z4, f, j7, j8, z5, false, i4, j9);
        this.f8317k = arrayList;
        this.f8318l = j10;
    }
}
