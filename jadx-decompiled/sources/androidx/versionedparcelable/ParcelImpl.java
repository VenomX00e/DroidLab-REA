package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p017D1.C0155c;
import p017D1.InterfaceC0156d;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0153a(0);

    /* JADX INFO: renamed from: i */
    public final InterfaceC0156d f6244i;

    public ParcelImpl(Parcel parcel) {
        this.f6244i = new C0155c(parcel).m436g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        new C0155c(parcel).m438i(this.f6244i);
    }
}
