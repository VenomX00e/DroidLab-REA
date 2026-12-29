package p217x;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: x.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3313f implements Parcelable {
    public static final Parcelable.Creator<C3313f> CREATOR = new C3312e();

    /* JADX INFO: renamed from: i */
    public final int f11207i;

    public C3313f(int i4) {
        this.f11207i = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3313f) && this.f11207i == ((C3313f) obj).f11207i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11207i);
    }

    public final String toString() {
        return "DefaultLazyKey(index=" + this.f11207i + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f11207i);
    }
}
