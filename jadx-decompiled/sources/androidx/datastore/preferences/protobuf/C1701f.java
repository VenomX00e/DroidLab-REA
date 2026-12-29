package androidx.datastore.preferences.protobuf;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1701f extends C1703g {

    /* JADX INFO: renamed from: m */
    public final int f5977m;

    /* JADX INFO: renamed from: n */
    public final int f5978n;

    public C1701f(byte[] bArr, int i4, int i5) {
        super(bArr);
        C1703g.m3430c(i4, i4 + i5, bArr.length);
        this.f5977m = i4;
        this.f5978n = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.C1703g
    /* JADX INFO: renamed from: b */
    public final byte mo3424b(int i4) {
        int i5 = this.f5978n;
        if (((i5 - (i4 + 1)) | i4) >= 0) {
            return this.f5982j[this.f5977m + i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC1489d.m2665o(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "Index > length: ", ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C1703g
    /* JADX INFO: renamed from: f */
    public final void mo3425f(byte[] bArr, int i4) {
        System.arraycopy(this.f5982j, this.f5977m, bArr, 0, i4);
    }

    @Override // androidx.datastore.preferences.protobuf.C1703g
    /* JADX INFO: renamed from: g */
    public final int mo3426g() {
        return this.f5977m;
    }

    @Override // androidx.datastore.preferences.protobuf.C1703g
    /* JADX INFO: renamed from: h */
    public final byte mo3427h(int i4) {
        return this.f5982j[this.f5977m + i4];
    }

    @Override // androidx.datastore.preferences.protobuf.C1703g
    public final int size() {
        return this.f5978n;
    }
}
