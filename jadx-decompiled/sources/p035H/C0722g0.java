package p035H;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: H.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0722g0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2941a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2941a) {
            case 0:
                return new C0724h0(parcel.readFloat());
            case 1:
                return new C0726i0(parcel.readInt());
            default:
                return new C0728j0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f2941a) {
            case 0:
                return new C0724h0[i4];
            case 1:
                return new C0726i0[i4];
            default:
                return new C0728j0[i4];
        }
    }
}
