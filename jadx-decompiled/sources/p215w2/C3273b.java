package p215w2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: w2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3273b extends AbstractC2526a {
    public static final Parcelable.Creator<C3273b> CREATOR = new C0153a(21);

    /* JADX INFO: renamed from: i */
    public final int f11137i;

    /* JADX INFO: renamed from: j */
    public final int f11138j;

    /* JADX INFO: renamed from: k */
    public final Intent f11139k;

    public C3273b(int i4, int i5, Intent intent) {
        this.f11137i = i4;
        this.f11138j = i5;
        this.f11139k = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f11137i);
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f11138j);
        AbstractC2360w.m4621t(parcel, 3, this.f11139k, i4);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
