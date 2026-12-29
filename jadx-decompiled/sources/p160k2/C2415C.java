package p160k2;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p202t2.AbstractC3157a;

/* JADX INFO: renamed from: k2.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2415C implements InterfaceC2420e, IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f8371a;

    public C2415C(IBinder iBinder) {
        this.f8371a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final Account m4760a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IAccountAccessor");
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                this.f8371a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain.recycle();
                Account account = (Account) AbstractC3157a.m5797a(parcelObtain2, Account.CREATOR);
                parcelObtain2.recycle();
                return account;
            } catch (RuntimeException e2) {
                parcelObtain2.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8371a;
    }
}
