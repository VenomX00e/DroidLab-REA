package p141g2;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: g2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2132d extends AbstractC2526a {
    public static final Parcelable.Creator<C2132d> CREATOR = new C0153a(8);

    /* JADX INFO: renamed from: i */
    public final byte[] f7391i;

    /* JADX INFO: renamed from: j */
    public final boolean f7392j;

    /* JADX INFO: renamed from: k */
    public final String f7393k;

    public C2132d(byte[] bArr, boolean z4, String str) {
        this.f7391i = bArr;
        this.f7392j = z4;
        this.f7393k = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        byte[] bArr = this.f7391i;
        if (bArr != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 1);
            parcel.writeByteArray(bArr);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f7392j ? 1 : 0);
        AbstractC2360w.m4622u(parcel, 3, this.f7393k);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
