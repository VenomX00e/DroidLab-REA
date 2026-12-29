package p223y0;

import p040I0.C0824e;
import p040I0.C0831l;
import p040I0.C0832m;
import p045J0.C0916l;
import p045J0.C0917m;
import p080R0.AbstractC1312d;

/* JADX INFO: renamed from: y0.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3398n {

    /* JADX INFO: renamed from: a */
    public static final long f11496a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f11497b = 0;

    static {
        C0917m[] c0917mArr = C0916l.f3550b;
        f11496a = C0916l.f3551c;
    }

    /* JADX INFO: renamed from: a */
    public static final C3397m m5964a(C3397m c3397m, int i4, int i5, long j4, C0831l c0831l, C3399o c3399o, C0824e c0824e, int i6, int i7, C0832m c0832m) {
        long j5;
        C0831l c0831l2 = c0831l;
        C3399o c3399o2 = c3399o;
        C0824e c0824e2 = c0824e;
        int i8 = i6;
        int i9 = i7;
        if (i4 == Integer.MIN_VALUE || i4 == c3397m.f11487a) {
            if (AbstractC1312d.m2355A(j4)) {
                j5 = j4;
            } else {
                j5 = j4;
                if (C0916l.m1722a(j5, c3397m.f11489c)) {
                }
            }
            if ((c0831l2 == null || c0831l2.equals(c3397m.f11490d)) && ((i5 == Integer.MIN_VALUE || i5 == c3397m.f11488b) && ((c3399o2 == null || c3399o2.equals(c3397m.f11491e)) && ((c0824e2 == null || c0824e2.equals(c3397m.f11492f)) && ((i8 == 0 || i8 == c3397m.f11493g) && ((i9 == Integer.MIN_VALUE || i9 == c3397m.f11494h) && (c0832m == null || c0832m.equals(c3397m.f11495i)))))))) {
                return c3397m;
            }
        } else {
            j5 = j4;
        }
        long j6 = AbstractC1312d.m2355A(j5) ? c3397m.f11489c : j5;
        if (c0831l2 == null) {
            c0831l2 = c3397m.f11490d;
        }
        if (i4 == Integer.MIN_VALUE) {
            i4 = c3397m.f11487a;
        }
        int i10 = i5 == Integer.MIN_VALUE ? c3397m.f11488b : i5;
        C3399o c3399o3 = c3397m.f11491e;
        if (c3399o3 != null && c3399o2 == null) {
            c3399o2 = c3399o3;
        }
        if (c0824e2 == null) {
            c0824e2 = c3397m.f11492f;
        }
        if (i8 == 0) {
            i8 = c3397m.f11493g;
        }
        if (i9 == Integer.MIN_VALUE) {
            i9 = c3397m.f11494h;
        }
        return new C3397m(i4, i10, j6, c0831l2, c3399o2, c0824e2, i8, i9, c0832m == null ? c3397m.f11495i : c0832m);
    }
}
