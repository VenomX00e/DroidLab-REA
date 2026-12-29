package p224y1;

import android.os.Parcel;
import android.os.Parcelable;
import p145h1.AbstractC2141c;
import p145h1.C2140b;

/* JADX INFO: renamed from: y1.A */
/* JADX INFO: loaded from: classes.dex */
public final class C3411A extends AbstractC2141c {
    public static final Parcelable.Creator<C3411A> CREATOR = new C2140b(3);

    /* JADX INFO: renamed from: k */
    public Parcelable f11609k;

    public C3411A(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f11609k = parcel.readParcelable(classLoader == null ? AbstractC3443t.class.getClassLoader() : classLoader);
    }

    @Override // p145h1.AbstractC2141c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeParcelable(this.f11609k, 0);
    }
}
