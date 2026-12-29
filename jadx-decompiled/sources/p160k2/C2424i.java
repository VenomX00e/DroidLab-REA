package p160k2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2424i extends AbstractC2526a {
    public static final Parcelable.Creator<C2424i> CREATOR = new C0153a(13);

    /* JADX INFO: renamed from: i */
    public final int f8412i;

    /* JADX INFO: renamed from: j */
    public List f8413j;

    public C2424i(int i4, List list) {
        this.f8412i = i4;
        this.f8413j = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f8412i);
        AbstractC2360w.m4624w(parcel, 2, this.f8413j);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
