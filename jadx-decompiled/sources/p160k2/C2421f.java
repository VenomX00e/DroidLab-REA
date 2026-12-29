package p160k2;

import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2421f extends AbstractC2526a {
    public static final Parcelable.Creator<C2421f> CREATOR = new C0153a(14);

    /* JADX INFO: renamed from: i */
    public final int f8395i;

    /* JADX INFO: renamed from: j */
    public final int f8396j;

    /* JADX INFO: renamed from: k */
    public final int f8397k;

    /* JADX INFO: renamed from: l */
    public final long f8398l;

    /* JADX INFO: renamed from: m */
    public final long f8399m;

    /* JADX INFO: renamed from: n */
    public final String f8400n;

    /* JADX INFO: renamed from: o */
    public final String f8401o;

    /* JADX INFO: renamed from: p */
    public final int f8402p;

    /* JADX INFO: renamed from: q */
    public final int f8403q;

    public C2421f(int i4, int i5, int i6, long j4, long j5, String str, String str2, int i7, int i8) {
        this.f8395i = i4;
        this.f8396j = i5;
        this.f8397k = i6;
        this.f8398l = j4;
        this.f8399m = j5;
        this.f8400n = str;
        this.f8401o = str2;
        this.f8402p = i7;
        this.f8403q = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f8395i);
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f8396j);
        AbstractC2360w.m4627z(parcel, 3, 4);
        parcel.writeInt(this.f8397k);
        AbstractC2360w.m4627z(parcel, 4, 8);
        parcel.writeLong(this.f8398l);
        AbstractC2360w.m4627z(parcel, 5, 8);
        parcel.writeLong(this.f8399m);
        AbstractC2360w.m4622u(parcel, 6, this.f8400n);
        AbstractC2360w.m4622u(parcel, 7, this.f8401o);
        AbstractC2360w.m4627z(parcel, 8, 4);
        parcel.writeInt(this.f8402p);
        AbstractC2360w.m4627z(parcel, 9, 4);
        parcel.writeInt(this.f8403q);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
