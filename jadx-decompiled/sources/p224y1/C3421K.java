package p224y1;

/* JADX INFO: renamed from: y1.K */
/* JADX INFO: loaded from: classes.dex */
public final class C3421K {

    /* JADX INFO: renamed from: a */
    public int f11643a;

    /* JADX INFO: renamed from: b */
    public int f11644b;

    /* JADX INFO: renamed from: c */
    public int f11645c;

    /* JADX INFO: renamed from: d */
    public int f11646d;

    /* JADX INFO: renamed from: e */
    public int f11647e;

    /* JADX INFO: renamed from: a */
    public final boolean m5978a() {
        int i4;
        int i5;
        int i6;
        int i7 = this.f11643a;
        int i8 = 2;
        if ((i7 & 7) != 0) {
            int i9 = this.f11646d;
            int i10 = this.f11644b;
            if (i9 > i10) {
                i6 = 1;
            } else {
                i6 = i9 == i10 ? 2 : 4;
            }
            if ((i6 & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 112) != 0) {
            int i11 = this.f11646d;
            int i12 = this.f11645c;
            if (i11 > i12) {
                i5 = 1;
            } else {
                i5 = i11 == i12 ? 2 : 4;
            }
            if (((i5 << 4) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 1792) != 0) {
            int i13 = this.f11647e;
            int i14 = this.f11644b;
            if (i13 > i14) {
                i4 = 1;
            } else {
                i4 = i13 == i14 ? 2 : 4;
            }
            if (((i4 << 8) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 28672) != 0) {
            int i15 = this.f11647e;
            int i16 = this.f11645c;
            if (i15 > i16) {
                i8 = 1;
            } else if (i15 != i16) {
                i8 = 4;
            }
            if ((i7 & (i8 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
