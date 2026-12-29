package com.google.android.gms.internal.play_billing;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p013C2.RunnableC0131r;
import p106Y2.AbstractC1489d;
import p155j2.BinderC2334s;
import p159k1.C2412i;
import p193r2.AbstractC3002c;
import p197s2.AbstractC3062a;
import p215w2.C3276e;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1933e extends Binder implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6642a;

    /* JADX INFO: renamed from: e */
    public static void m3962e(Parcel parcel) {
        int i4 = AbstractC3002c.f10327a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC1489d.m2665o(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i4 = this.f6642a;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo3963d(Parcel parcel, int i4);

    /* JADX INFO: renamed from: f */
    public boolean mo3964f(int i4, Parcel parcel, Parcel parcel2) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo2019g(int i4, Parcel parcel, Parcel parcel2);

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) throws RemoteException {
        boolean zOnTransact;
        switch (this.f6642a) {
            case 0:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i5)) {
                    return true;
                }
                return mo2019g(i4, parcel, parcel2);
            case 1:
                if (i4 > 16777215) {
                    zOnTransact = super.onTransact(i4, parcel, parcel2, i5);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    zOnTransact = false;
                }
                if (zOnTransact) {
                    return true;
                }
                return mo3963d(parcel, i4);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i5)) {
                    return true;
                }
                return mo3964f(i4, parcel, parcel2);
            default:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i5)) {
                    return true;
                }
                switch (i4) {
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        AbstractC3062a.m5747b(parcel);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        AbstractC3062a.m5747b(parcel);
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    default:
                        return false;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        AbstractC3062a.m5747b(parcel);
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        AbstractC3062a.m5747b(parcel);
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        C3276e c3276e = (C3276e) AbstractC3062a.m5746a(parcel, C3276e.CREATOR);
                        AbstractC3062a.m5747b(parcel);
                        BinderC2334s binderC2334s = (BinderC2334s) this;
                        binderC2334s.f8111c.post(new RunnableC0131r(20, binderC2334s, c3276e, false));
                        break;
                    case 9:
                        AbstractC3062a.m5747b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public AbstractBinderC1933e(int i4, String str) {
        this.f6642a = i4;
        switch (i4) {
            case 1:
                attachInterface(this, str);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }
}
