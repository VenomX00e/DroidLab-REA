package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1930d implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6639a;

    /* JADX INFO: renamed from: b */
    public final IBinder f6640b;

    /* JADX INFO: renamed from: c */
    public final String f6641c;

    public /* synthetic */ AbstractC1930d(IBinder iBinder, String str, int i4) {
        this.f6639a = i4;
        this.f6640b = iBinder;
        this.f6641c = str;
    }

    /* JADX INFO: renamed from: a */
    public Parcel m3956a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6641c);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f6639a) {
            case 0:
                break;
        }
        return this.f6640b;
    }

    /* JADX INFO: renamed from: b */
    public Parcel m3957b(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f6640b.transact(i4, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e2) {
                parcelObtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3958c(Parcel parcel, int i4) {
        try {
            this.f6640b.transact(i4, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
