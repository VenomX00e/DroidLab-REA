package p002A1;

import android.os.Parcel;

/* JADX INFO: renamed from: A1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0017c extends RuntimeException {
    public C0017c(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }
}
