package p160k2;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2418c extends AbstractC2526a {
    public static final Parcelable.Creator<C2418c> CREATOR = new C0153a(19);

    /* JADX INFO: renamed from: i */
    public final C2423h f8373i;

    /* JADX INFO: renamed from: j */
    public final boolean f8374j;

    /* JADX INFO: renamed from: k */
    public final boolean f8375k;

    /* JADX INFO: renamed from: l */
    public final int[] f8376l;

    /* JADX INFO: renamed from: m */
    public final int f8377m;

    /* JADX INFO: renamed from: n */
    public final int[] f8378n;

    public C2418c(C2423h c2423h, boolean z4, boolean z5, int[] iArr, int i4, int[] iArr2) {
        this.f8373i = c2423h;
        this.f8374j = z4;
        this.f8375k = z5;
        this.f8376l = iArr;
        this.f8377m = i4;
        this.f8378n = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4621t(parcel, 1, this.f8373i, i4);
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f8374j ? 1 : 0);
        AbstractC2360w.m4627z(parcel, 3, 4);
        parcel.writeInt(this.f8375k ? 1 : 0);
        int[] iArr = this.f8376l;
        if (iArr != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 4);
            parcel.writeIntArray(iArr);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4627z(parcel, 5, 4);
        parcel.writeInt(this.f8377m);
        int[] iArr2 = this.f8378n;
        if (iArr2 != null) {
            int iM4625x3 = AbstractC2360w.m4625x(parcel, 6);
            parcel.writeIntArray(iArr2);
            AbstractC2360w.m4626y(parcel, iM4625x3);
        }
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
