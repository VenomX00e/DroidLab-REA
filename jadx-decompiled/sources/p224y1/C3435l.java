package p224y1;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;

/* JADX INFO: renamed from: y1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3435l implements Parcelable {
    public static final Parcelable.Creator<C3435l> CREATOR = new C0153a(24);

    /* JADX INFO: renamed from: i */
    public int f11709i;

    /* JADX INFO: renamed from: j */
    public int f11710j;

    /* JADX INFO: renamed from: k */
    public boolean f11711k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f11709i);
        parcel.writeInt(this.f11710j);
        parcel.writeInt(this.f11711k ? 1 : 0);
    }
}
