package p215w2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: w2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3275d extends AbstractC2526a {
    public static final Parcelable.Creator<C3275d> CREATOR = new C0153a(22);

    /* JADX INFO: renamed from: i */
    public final List f11140i;

    /* JADX INFO: renamed from: j */
    public final String f11141j;

    public C3275d(ArrayList arrayList, String str) {
        this.f11140i = arrayList;
        this.f11141j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        List<String> list = this.f11140i;
        if (list != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 1);
            parcel.writeStringList(list);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4622u(parcel, 2, this.f11141j);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
