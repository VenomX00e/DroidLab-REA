package p160k2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p017D1.C0153a;

/* JADX INFO: renamed from: k2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2432q implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f8435a;

    public C2432q(IBinder iBinder) {
        this.f8435a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m4771a(BinderC2435t binderC2435t, C2419d c2419d) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(binderC2435t);
            parcelObtain.writeInt(1);
            C0153a.m429a(c2419d, parcelObtain, 0);
            this.f8435a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8435a;
    }
}
