package p145h1;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: h1.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2141c implements Parcelable {

    /* JADX INFO: renamed from: i */
    public final Parcelable f7399i;

    /* JADX INFO: renamed from: j */
    public static final C2139a f7398j = new C2139a();
    public static final Parcelable.Creator<AbstractC2141c> CREATOR = new C2140b(0);

    public AbstractC2141c() {
        this.f7399i = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f7399i, i4);
    }

    public AbstractC2141c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f7399i = parcelable == f7398j ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC2141c(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f7399i = parcelable == null ? f7398j : parcelable;
    }
}
