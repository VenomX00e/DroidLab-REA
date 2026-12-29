package p035H;

import java.util.ArrayList;
import p010C.C0051g;
import p152i3.C2243j;
import p176o.C2610s;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: H.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0738o0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f2976a;

    /* JADX INFO: renamed from: b */
    public final int f2977b;

    /* JADX INFO: renamed from: c */
    public int f2978c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f2979d;

    /* JADX INFO: renamed from: e */
    public final C2610s f2980e;

    /* JADX INFO: renamed from: f */
    public final C2243j f2981f;

    public C0738o0(int i4, ArrayList arrayList) {
        this.f2976a = arrayList;
        this.f2977b = i4;
        if (i4 < 0) {
            C0713d.m1377O("Invalid start index");
            throw null;
        }
        this.f2979d = new ArrayList();
        C2610s c2610s = new C2610s();
        int size = arrayList.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            C0692U c0692u = (C0692U) this.f2976a.get(i6);
            int i7 = c0692u.f2878c;
            int i8 = c0692u.f2879d;
            c2610s.m5047h(i7, new C0679N(i6, i5, i8));
            i5 += i8;
        }
        this.f2980e = c2610s;
        this.f2981f = AbstractC2686a.m5179I(new C0051g(6, this));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1425a(int i4, int i5) {
        int i6;
        C2610s c2610s = this.f2980e;
        C0679N c0679n = (C0679N) c2610s.m5044e(i4);
        if (c0679n == null) {
            return false;
        }
        int i7 = c0679n.f2851b;
        int i8 = i5 - c0679n.f2852c;
        c0679n.f2852c = i5;
        if (i8 == 0) {
            return true;
        }
        Object[] objArr = c2610s.f8940c;
        long[] jArr = c2610s.f8938a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i9 = 0;
        while (true) {
            long j4 = jArr[i9];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i9 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j4) < 128) {
                        C0679N c0679n2 = (C0679N) objArr[(i9 << 3) + i11];
                        if (c0679n2.f2851b >= i7 && !c0679n2.equals(c0679n) && (i6 = c0679n2.f2851b + i8) >= 0) {
                            c0679n2.f2851b = i6;
                        }
                    }
                    j4 >>= 8;
                }
                if (i10 != 8) {
                    return true;
                }
            }
            if (i9 == length) {
                return true;
            }
            i9++;
        }
    }
}
