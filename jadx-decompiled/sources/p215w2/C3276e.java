package p215w2;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p146h2.C2142a;
import p156j3.AbstractC2360w;
import p160k2.C2429n;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: w2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3276e extends AbstractC2526a {
    public static final Parcelable.Creator<C3276e> CREATOR = new C0153a(23);

    /* JADX INFO: renamed from: i */
    public final int f11142i;

    /* JADX INFO: renamed from: j */
    public final C2142a f11143j;

    /* JADX INFO: renamed from: k */
    public final C2429n f11144k;

    public C3276e(int i4, C2142a c2142a, C2429n c2429n) {
        this.f11142i = i4;
        this.f11143j = c2142a;
        this.f11144k = c2429n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f11142i);
        AbstractC2360w.m4621t(parcel, 2, this.f11143j, i4);
        AbstractC2360w.m4621t(parcel, 3, this.f11144k, i4);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
