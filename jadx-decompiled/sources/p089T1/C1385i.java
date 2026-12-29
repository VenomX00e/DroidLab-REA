package p089T1;

import android.util.Base64;
import java.util.Arrays;
import p008B2.C0039g;
import p077Q1.EnumC1266c;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: T1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1385i {

    /* JADX INFO: renamed from: a */
    public final String f4965a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4966b;

    /* JADX INFO: renamed from: c */
    public final EnumC1266c f4967c;

    public C1385i(String str, byte[] bArr, EnumC1266c enumC1266c) {
        this.f4965a = str;
        this.f4966b = bArr;
        this.f4967c = enumC1266c;
    }

    /* JADX INFO: renamed from: a */
    public static C0039g m2454a() {
        C0039g c0039g = new C0039g(13, false);
        c0039g.f100l = EnumC1266c.f4598i;
        return c0039g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1385i) {
            C1385i c1385i = (C1385i) obj;
            if (this.f4965a.equals(c1385i.f4965a) && Arrays.equals(this.f4966b, c1385i.f4966b) && this.f4967c.equals(c1385i.f4967c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f4965a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4966b)) * 1000003) ^ this.f4967c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f4966b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f4965a);
        sb.append(", ");
        sb.append(this.f4967c);
        sb.append(", ");
        return AbstractC1489d.m2667q(sb, strEncodeToString, ")");
    }
}
