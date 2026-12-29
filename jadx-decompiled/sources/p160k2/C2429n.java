package p160k2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p146h2.C2142a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2429n extends AbstractC2526a {
    public static final Parcelable.Creator<C2429n> CREATOR = new C0153a(16);

    /* JADX INFO: renamed from: i */
    public final int f8424i;

    /* JADX INFO: renamed from: j */
    public final IBinder f8425j;

    /* JADX INFO: renamed from: k */
    public final C2142a f8426k;

    /* JADX INFO: renamed from: l */
    public final boolean f8427l;

    /* JADX INFO: renamed from: m */
    public final boolean f8428m;

    public C2429n(int i4, IBinder iBinder, C2142a c2142a, boolean z4, boolean z5) {
        this.f8424i = i4;
        this.f8425j = iBinder;
        this.f8426k = c2142a;
        this.f8427l = z4;
        this.f8428m = z5;
    }

    public final boolean equals(Object obj) {
        Object c2415c;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2429n)) {
            return false;
        }
        C2429n c2429n = (C2429n) obj;
        if (!this.f8426k.equals(c2429n.f8426k)) {
            return false;
        }
        Object c2415c2 = null;
        IBinder iBinder = this.f8425j;
        if (iBinder == null) {
            c2415c = null;
        } else {
            int i4 = AbstractBinderC2416a.f8372b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            c2415c = iInterfaceQueryLocalInterface instanceof InterfaceC2420e ? (InterfaceC2420e) iInterfaceQueryLocalInterface : new C2415C(iBinder);
        }
        IBinder iBinder2 = c2429n.f8425j;
        if (iBinder2 != null) {
            int i5 = AbstractBinderC2416a.f8372b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            c2415c2 = iInterfaceQueryLocalInterface2 instanceof InterfaceC2420e ? (InterfaceC2420e) iInterfaceQueryLocalInterface2 : new C2415C(iBinder2);
        }
        return AbstractC2433r.m4775d(c2415c, c2415c2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f8424i);
        IBinder iBinder = this.f8425j;
        if (iBinder != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4621t(parcel, 3, this.f8426k, i4);
        AbstractC2360w.m4627z(parcel, 4, 4);
        parcel.writeInt(this.f8427l ? 1 : 0);
        AbstractC2360w.m4627z(parcel, 5, 4);
        parcel.writeInt(this.f8428m ? 1 : 0);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
