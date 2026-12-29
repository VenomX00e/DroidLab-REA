package p162l;

import android.os.Parcel;
import android.os.Parcelable;
import p145h1.AbstractC2141c;
import p145h1.C2140b;

/* JADX INFO: renamed from: l.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2498o0 extends AbstractC2141c {
    public static final Parcelable.Creator<C2498o0> CREATOR = new C2140b(2);

    /* JADX INFO: renamed from: k */
    public int f8653k;

    /* JADX INFO: renamed from: l */
    public boolean f8654l;

    public C2498o0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f8653k = parcel.readInt();
        this.f8654l = parcel.readInt() != 0;
    }

    @Override // p145h1.AbstractC2141c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeInt(this.f8653k);
        parcel.writeInt(this.f8654l ? 1 : 0);
    }
}
