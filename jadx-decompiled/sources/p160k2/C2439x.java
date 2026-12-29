package p160k2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p146h2.C2144c;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2439x extends AbstractC2526a {
    public static final Parcelable.Creator<C2439x> CREATOR = new C0153a(18);

    /* JADX INFO: renamed from: i */
    public Bundle f8447i;

    /* JADX INFO: renamed from: j */
    public C2144c[] f8448j;

    /* JADX INFO: renamed from: k */
    public int f8449k;

    /* JADX INFO: renamed from: l */
    public C2418c f8450l;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4620s(parcel, 1, this.f8447i);
        AbstractC2360w.m4623v(parcel, 2, this.f8448j, i4);
        int i5 = this.f8449k;
        AbstractC2360w.m4627z(parcel, 3, 4);
        parcel.writeInt(i5);
        AbstractC2360w.m4621t(parcel, 4, this.f8450l, i4);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
