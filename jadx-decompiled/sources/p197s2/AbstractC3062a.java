package p197s2;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: s2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3062a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f10511a = 0;

    static {
        AbstractC3062a.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m5746a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m5747b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC1489d.m2665o(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
