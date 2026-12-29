package p224y1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p017D1.C0153a;

/* JADX INFO: renamed from: y1.H */
/* JADX INFO: loaded from: classes.dex */
public final class C3418H implements Parcelable {
    public static final Parcelable.Creator<C3418H> CREATOR = new C0153a(25);

    /* JADX INFO: renamed from: i */
    public int f11624i;

    /* JADX INFO: renamed from: j */
    public int f11625j;

    /* JADX INFO: renamed from: k */
    public int[] f11626k;

    /* JADX INFO: renamed from: l */
    public boolean f11627l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f11624i + ", mGapDir=" + this.f11625j + ", mHasUnwantedGapAfter=" + this.f11627l + ", mGapPerSpan=" + Arrays.toString(this.f11626k) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f11624i);
        parcel.writeInt(this.f11625j);
        parcel.writeInt(this.f11627l ? 1 : 0);
        int[] iArr = this.f11626k;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f11626k);
        }
    }
}
