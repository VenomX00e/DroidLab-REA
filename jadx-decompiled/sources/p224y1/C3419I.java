package p224y1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p017D1.C0153a;

/* JADX INFO: renamed from: y1.I */
/* JADX INFO: loaded from: classes.dex */
public final class C3419I implements Parcelable {
    public static final Parcelable.Creator<C3419I> CREATOR = new C0153a(26);

    /* JADX INFO: renamed from: i */
    public int f11628i;

    /* JADX INFO: renamed from: j */
    public int f11629j;

    /* JADX INFO: renamed from: k */
    public int f11630k;

    /* JADX INFO: renamed from: l */
    public int[] f11631l;

    /* JADX INFO: renamed from: m */
    public int f11632m;

    /* JADX INFO: renamed from: n */
    public int[] f11633n;

    /* JADX INFO: renamed from: o */
    public ArrayList f11634o;

    /* JADX INFO: renamed from: p */
    public boolean f11635p;

    /* JADX INFO: renamed from: q */
    public boolean f11636q;

    /* JADX INFO: renamed from: r */
    public boolean f11637r;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f11628i);
        parcel.writeInt(this.f11629j);
        parcel.writeInt(this.f11630k);
        if (this.f11630k > 0) {
            parcel.writeIntArray(this.f11631l);
        }
        parcel.writeInt(this.f11632m);
        if (this.f11632m > 0) {
            parcel.writeIntArray(this.f11633n);
        }
        parcel.writeInt(this.f11635p ? 1 : 0);
        parcel.writeInt(this.f11636q ? 1 : 0);
        parcel.writeInt(this.f11637r ? 1 : 0);
        parcel.writeList(this.f11634o);
    }
}
