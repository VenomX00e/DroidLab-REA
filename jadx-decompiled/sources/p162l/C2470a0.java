package p162l;

import android.os.Parcel;
import android.os.Parcelable;
import p145h1.AbstractC2141c;
import p145h1.C2140b;

/* JADX INFO: renamed from: l.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2470a0 extends AbstractC2141c {
    public static final Parcelable.Creator<C2470a0> CREATOR = new C2140b(1);

    /* JADX INFO: renamed from: k */
    public boolean f8553k;

    public C2470a0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f8553k = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f8553k + "}";
    }

    @Override // p145h1.AbstractC2141c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeValue(Boolean.valueOf(this.f8553k));
    }
}
