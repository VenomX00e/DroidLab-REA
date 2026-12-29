package p017D1;

import android.os.Parcel;
import android.util.SparseIntArray;
import p106Y2.AbstractC1489d;
import p176o.C2596e;

/* JADX INFO: renamed from: D1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0155c extends AbstractC0154b {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f421d;

    /* JADX INFO: renamed from: e */
    public final Parcel f422e;

    /* JADX INFO: renamed from: f */
    public final int f423f;

    /* JADX INFO: renamed from: g */
    public final int f424g;

    /* JADX INFO: renamed from: h */
    public final String f425h;

    /* JADX INFO: renamed from: i */
    public int f426i;

    /* JADX INFO: renamed from: j */
    public int f427j;

    /* JADX INFO: renamed from: k */
    public int f428k;

    public C0155c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C2596e(0), new C2596e(0), new C2596e(0));
    }

    @Override // p017D1.AbstractC0154b
    /* JADX INFO: renamed from: a */
    public final C0155c mo430a() {
        Parcel parcel = this.f422e;
        int iDataPosition = parcel.dataPosition();
        int i4 = this.f427j;
        if (i4 == this.f423f) {
            i4 = this.f424g;
        }
        return new C0155c(parcel, iDataPosition, i4, AbstractC1489d.m2667q(new StringBuilder(), this.f425h, "  "), this.f418a, this.f419b, this.f420c);
    }

    @Override // p017D1.AbstractC0154b
    /* JADX INFO: renamed from: e */
    public final boolean mo434e(int i4) {
        while (this.f427j < this.f424g) {
            int i5 = this.f428k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i6 = this.f427j;
            Parcel parcel = this.f422e;
            parcel.setDataPosition(i6);
            int i7 = parcel.readInt();
            this.f428k = parcel.readInt();
            this.f427j += i7;
        }
        return this.f428k == i4;
    }

    @Override // p017D1.AbstractC0154b
    /* JADX INFO: renamed from: h */
    public final void mo437h(int i4) {
        int i5 = this.f426i;
        SparseIntArray sparseIntArray = this.f421d;
        Parcel parcel = this.f422e;
        if (i5 >= 0) {
            int i6 = sparseIntArray.get(i5);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i6);
            parcel.writeInt(iDataPosition - i6);
            parcel.setDataPosition(iDataPosition);
        }
        this.f426i = i4;
        sparseIntArray.put(i4, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i4);
    }

    public C0155c(Parcel parcel, int i4, int i5, String str, C2596e c2596e, C2596e c2596e2, C2596e c2596e3) {
        super(c2596e, c2596e2, c2596e3);
        this.f421d = new SparseIntArray();
        this.f426i = -1;
        this.f428k = -1;
        this.f422e = parcel;
        this.f423f = i4;
        this.f424g = i5;
        this.f427j = i4;
        this.f425h = str;
    }
}
