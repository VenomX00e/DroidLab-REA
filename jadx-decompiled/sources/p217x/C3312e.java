package p217x;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: x.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3312e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new C3313f(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new C3313f[i4];
    }
}
