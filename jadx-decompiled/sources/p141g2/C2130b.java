package p141g2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: g2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2130b extends AbstractC2526a {
    public static final Parcelable.Creator<C2130b> CREATOR = new C0153a(5);

    /* JADX INFO: renamed from: i */
    public final byte[] f7386i;

    /* JADX INFO: renamed from: j */
    public final String f7387j;

    public C2130b(byte[] bArr, String str) {
        this.f7386i = bArr;
        this.f7387j = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2130b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Arrays.equals(this.f7386i, ((C2130b) obj).f7386i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f7386i))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        byte[] bArr = this.f7386i;
        if (bArr != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 1);
            parcel.writeByteArray(bArr);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4622u(parcel, 2, this.f7387j);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
