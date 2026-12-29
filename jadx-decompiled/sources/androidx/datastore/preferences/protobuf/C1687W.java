package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.W */
/* JADX INFO: loaded from: classes.dex */
public final class C1687W {

    /* JADX INFO: renamed from: a */
    public final AbstractC1691a f5941a;

    /* JADX INFO: renamed from: b */
    public final String f5942b;

    /* JADX INFO: renamed from: c */
    public final Object[] f5943c;

    /* JADX INFO: renamed from: d */
    public final int f5944d;

    public C1687W(AbstractC1732v abstractC1732v, String str, Object[] objArr) {
        this.f5941a = abstractC1732v;
        this.f5942b = str;
        this.f5943c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f5944d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i5 = 13;
        int i6 = 1;
        while (true) {
            int i7 = i6 + 1;
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 < 55296) {
                this.f5944d = i4 | (cCharAt2 << i5);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i5;
                i5 += 13;
                i6 = i7;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3380a() {
        int i4 = this.f5944d;
        if ((i4 & 1) != 0) {
            return 1;
        }
        return (i4 & 4) == 4 ? 3 : 2;
    }
}
