package com.google.android.gms.internal.play_billing;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1936f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f6643a = 0;

    static {
        AbstractC1936f.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m3976a(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m3977b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC1489d.m2665o(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
