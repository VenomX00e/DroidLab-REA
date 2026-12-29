package p193r2;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: r2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3002c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f10327a = 0;

    static {
        AbstractC3002c.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m5700a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
