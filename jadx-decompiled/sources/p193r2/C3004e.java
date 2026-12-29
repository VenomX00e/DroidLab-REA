package p193r2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: r2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3004e implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f10328a;

    public C3004e(IBinder iBinder) {
        this.f10328a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m5701a(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f10328a.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10328a;
    }
}
