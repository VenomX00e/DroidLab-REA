package p202t2;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: t2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3157a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f10817a = 0;

    static {
        AbstractC3157a.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m5797a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m5798b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC1489d.m2665o(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
