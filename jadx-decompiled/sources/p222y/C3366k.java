package p222y;

import java.util.List;
import p045J0.EnumC0914j;
import p087T.C1354b;
import p087T.C1355c;
import p177o0.AbstractC2624G;
import p199t.EnumC3080L;

/* JADX INFO: renamed from: y.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3366k {

    /* JADX INFO: renamed from: a */
    public final int f11367a;

    /* JADX INFO: renamed from: b */
    public final List f11368b;

    /* JADX INFO: renamed from: c */
    public final long f11369c;

    /* JADX INFO: renamed from: d */
    public final Object f11370d;

    /* JADX INFO: renamed from: e */
    public final C1354b f11371e;

    /* JADX INFO: renamed from: f */
    public final C1355c f11372f;

    /* JADX INFO: renamed from: g */
    public final EnumC0914j f11373g;

    /* JADX INFO: renamed from: h */
    public final boolean f11374h;

    /* JADX INFO: renamed from: i */
    public final boolean f11375i;

    /* JADX INFO: renamed from: j */
    public final int f11376j;

    /* JADX INFO: renamed from: k */
    public final int[] f11377k;

    /* JADX INFO: renamed from: l */
    public int f11378l;

    /* JADX INFO: renamed from: m */
    public int f11379m;

    public C3366k(int i4, int i5, List list, long j4, Object obj, EnumC3080L enumC3080L, C1354b c1354b, C1355c c1355c, EnumC0914j enumC0914j, boolean z4) {
        this.f11367a = i4;
        this.f11368b = list;
        this.f11369c = j4;
        this.f11370d = obj;
        this.f11371e = c1354b;
        this.f11372f = c1355c;
        this.f11373g = enumC0914j;
        this.f11374h = z4;
        this.f11375i = enumC3080L == EnumC3080L.f10571i;
        int size = list.size();
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC2624G abstractC2624G = (AbstractC2624G) list.get(i6);
            iMax = Math.max(iMax, !this.f11375i ? abstractC2624G.f8986j : abstractC2624G.f8985i);
        }
        this.f11376j = iMax;
        this.f11377k = new int[this.f11368b.size() * 2];
        this.f11379m = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a */
    public final void m5948a(int i4) {
        this.f11378l += i4;
        int[] iArr = this.f11377k;
        int length = iArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            boolean z4 = this.f11375i;
            if ((z4 && i5 % 2 == 1) || (!z4 && i5 % 2 == 0)) {
                iArr[i5] = iArr[i5] + i4;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5949b(int i4, int i5, int i6) {
        int i7;
        this.f11378l = i4;
        boolean z4 = this.f11375i;
        this.f11379m = z4 ? i6 : i5;
        List list = this.f11368b;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC2624G abstractC2624G = (AbstractC2624G) list.get(i8);
            int i9 = i8 * 2;
            int[] iArr = this.f11377k;
            if (z4) {
                C1354b c1354b = this.f11371e;
                if (c1354b == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i9] = c1354b.m2410a(abstractC2624G.f8985i, i5, this.f11373g);
                iArr[i9 + 1] = i4;
                i7 = abstractC2624G.f8986j;
            } else {
                iArr[i9] = i4;
                int i10 = i9 + 1;
                C1355c c1355c = this.f11372f;
                if (c1355c == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr[i10] = c1355c.m2411a(abstractC2624G.f8986j, i6);
                i7 = abstractC2624G.f8985i;
            }
            i4 += i7;
        }
    }
}
