package p035H;

import android.os.Parcel;
import android.os.Parcelable;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: H.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0730k0 implements Parcelable.ClassLoaderCreator {
    /* JADX INFO: renamed from: a */
    public static C0732l0 m1418a(Parcel parcel, ClassLoader classLoader) {
        C0702Z c0702z;
        if (classLoader == null) {
            classLoader = C0730k0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i4 = parcel.readInt();
        if (i4 == 0) {
            c0702z = C0702Z.f2911k;
        } else if (i4 == 1) {
            c0702z = C0702Z.f2914n;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException(AbstractC0025a.m46h(i4, "Unsupported MutableState policy ", " was restored"));
            }
            c0702z = C0702Z.f2912l;
        }
        return new C0732l0(value, c0702z);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return m1418a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new C0732l0[i4];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return m1418a(parcel, null);
    }
}
