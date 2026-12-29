package p191r0;

import java.util.ArrayList;
import p079R.C1293k;
import p167m.C2528a;
import p213w0.C3252m;
import p216w3.AbstractC3284h;
import p223y0.C3394j;
import p223y0.C3408x;

/* JADX INFO: renamed from: r0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2946d extends AbstractC2942b {

    /* JADX INFO: renamed from: e */
    public static C2946d f10095e;

    /* JADX INFO: renamed from: c */
    public C3408x f10096c;

    /* JADX INFO: renamed from: d */
    public C3252m f10097d;

    @Override // p191r0.AbstractC2942b
    /* JADX INFO: renamed from: a */
    public final int[] mo5591a(int i4) {
        int iM5970b;
        if (m5593c().length() > 0 && i4 < m5593c().length()) {
            try {
                C3252m c3252m = this.f10097d;
                if (c3252m == null) {
                    AbstractC3284h.m5903j("node");
                    throw null;
                }
                int iRound = Math.round(c3252m.m5842e().m2730b());
                if (i4 <= 0) {
                    i4 = 0;
                }
                C3408x c3408x = this.f10096c;
                if (c3408x == null) {
                    AbstractC3284h.m5903j("layoutResult");
                    throw null;
                }
                int iM5969a = c3408x.m5969a(i4);
                C3408x c3408x2 = this.f10096c;
                if (c3408x2 == null) {
                    AbstractC3284h.m5903j("layoutResult");
                    throw null;
                }
                float fM5972d = c3408x2.m5972d(iM5969a) + iRound;
                C3408x c3408x3 = this.f10096c;
                if (c3408x3 == null) {
                    AbstractC3284h.m5903j("layoutResult");
                    throw null;
                }
                if (fM5972d < c3408x3.m5972d(c3408x3.f11597b.f4684b - 1)) {
                    C3408x c3408x4 = this.f10096c;
                    if (c3408x4 == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    iM5970b = c3408x4.m5970b(fM5972d);
                } else {
                    C3408x c3408x5 = this.f10096c;
                    if (c3408x5 == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    iM5970b = c3408x5.f11597b.f4684b;
                }
                return m5592b(i4, m5637e(iM5970b - 1, 1) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // p191r0.AbstractC2942b
    /* JADX INFO: renamed from: d */
    public final int[] mo5594d(int i4) {
        int iM5970b;
        if (m5593c().length() > 0 && i4 > 0) {
            try {
                C3252m c3252m = this.f10097d;
                if (c3252m == null) {
                    AbstractC3284h.m5903j("node");
                    throw null;
                }
                int iRound = Math.round(c3252m.m5842e().m2730b());
                int length = m5593c().length();
                if (length <= i4) {
                    i4 = length;
                }
                C3408x c3408x = this.f10096c;
                if (c3408x == null) {
                    AbstractC3284h.m5903j("layoutResult");
                    throw null;
                }
                int iM5969a = c3408x.m5969a(i4);
                C3408x c3408x2 = this.f10096c;
                if (c3408x2 == null) {
                    AbstractC3284h.m5903j("layoutResult");
                    throw null;
                }
                float fM5972d = c3408x2.m5972d(iM5969a) - iRound;
                if (fM5972d > 0.0f) {
                    C3408x c3408x3 = this.f10096c;
                    if (c3408x3 == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    iM5970b = c3408x3.m5970b(fM5972d);
                } else {
                    iM5970b = 0;
                }
                if (i4 == m5593c().length() && iM5970b < iM5969a) {
                    iM5970b++;
                }
                return m5592b(m5637e(iM5970b, 2), i4);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final int m5637e(int i4, int i5) {
        C3408x c3408x = this.f10096c;
        if (c3408x == null) {
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        int iM5971c = c3408x.m5971c(i4);
        C3408x c3408x2 = this.f10096c;
        if (c3408x2 == null) {
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        if (i5 != c3408x2.m5973e(iM5971c)) {
            C3408x c3408x3 = this.f10096c;
            if (c3408x3 != null) {
                return c3408x3.m5971c(i4);
            }
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        C3408x c3408x4 = this.f10096c;
        if (c3408x4 == null) {
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        C1293k c1293k = c3408x4.f11597b;
        c1293k.m2295b(i4);
        ArrayList arrayList = (ArrayList) c1293k.f4687e;
        C3394j c3394j = (C3394j) arrayList.get(C2528a.m4942k(i4, arrayList));
        return (c3394j.f11477a.f11451d.m6112e(i4 - c3394j.f11480d) + c3394j.f11478b) - 1;
    }
}
