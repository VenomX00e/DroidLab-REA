package p089T1;

import java.util.Arrays;
import p077Q1.C1265b;

/* JADX INFO: renamed from: T1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1389m {

    /* JADX INFO: renamed from: a */
    public final C1265b f4975a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4976b;

    public C1389m(C1265b c1265b, byte[] bArr) {
        if (c1265b == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f4975a = c1265b;
        this.f4976b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389m)) {
            return false;
        }
        C1389m c1389m = (C1389m) obj;
        if (this.f4975a.equals(c1389m.f4975a)) {
            return Arrays.equals(this.f4976b, c1389m.f4976b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4975a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4976b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f4975a + ", bytes=[...]}";
    }
}
