package p145h1;

import android.os.Parcel;
import android.os.Parcelable;
import p159k1.C2412i;
import p162l.C2470a0;
import p162l.C2498o0;
import p224y1.C3411A;

/* JADX INFO: renamed from: h1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2140b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7397a;

    public /* synthetic */ C2140b(int i4) {
        this.f7397a = i4;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f7397a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC2141c.f7398j;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C2470a0(parcel, classLoader);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C2498o0(parcel, classLoader);
            default:
                return new C3411A(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f7397a) {
            case 0:
                return new AbstractC2141c[i4];
            case 1:
                return new C2470a0[i4];
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C2498o0[i4];
            default:
                return new C3411A[i4];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f7397a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC2141c.f7398j;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C2470a0(parcel, null);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C2498o0(parcel, null);
            default:
                return new C3411A(parcel, null);
        }
    }
}
