package p160k2;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2423h extends AbstractC2526a {
    public static final Parcelable.Creator<C2423h> CREATOR = new C0153a(17);

    /* JADX INFO: renamed from: i */
    public final int f8407i;

    /* JADX INFO: renamed from: j */
    public final boolean f8408j;

    /* JADX INFO: renamed from: k */
    public final boolean f8409k;

    /* JADX INFO: renamed from: l */
    public final int f8410l;

    /* JADX INFO: renamed from: m */
    public final int f8411m;

    public C2423h(int i4, boolean z4, boolean z5, int i5, int i6) {
        this.f8407i = i4;
        this.f8408j = z4;
        this.f8409k = z5;
        this.f8410l = i5;
        this.f8411m = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f8407i);
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f8408j ? 1 : 0);
        AbstractC2360w.m4627z(parcel, 3, 4);
        parcel.writeInt(this.f8409k ? 1 : 0);
        AbstractC2360w.m4627z(parcel, 4, 4);
        parcel.writeInt(this.f8410l);
        AbstractC2360w.m4627z(parcel, 5, 4);
        parcel.writeInt(this.f8411m);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
