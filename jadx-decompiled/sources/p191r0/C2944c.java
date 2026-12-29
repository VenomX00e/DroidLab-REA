package p191r0;

import java.text.BreakIterator;
import java.util.ArrayList;
import p079R.C1293k;
import p167m.C2528a;
import p216w3.AbstractC3284h;
import p223y0.C3394j;
import p223y0.C3408x;

/* JADX INFO: renamed from: r0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2944c extends AbstractC2942b {

    /* JADX INFO: renamed from: e */
    public static C2944c f10090e;

    /* JADX INFO: renamed from: f */
    public static C2944c f10091f;

    /* JADX INFO: renamed from: g */
    public static C2944c f10092g;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f10093c;

    /* JADX INFO: renamed from: d */
    public Object f10094d;

    @Override // p191r0.AbstractC2942b
    /* JADX INFO: renamed from: a */
    public final int[] mo5591a(int i4) {
        int iM5969a;
        switch (this.f10093c) {
            case 0:
                int length = m5593c().length();
                if (length <= 0 || i4 >= length) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f10094d;
                    if (breakIterator == null) {
                        AbstractC3284h.m5903j("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f10094d;
                        if (breakIterator2 == null) {
                            AbstractC3284h.m5903j("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i4);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return m5592b(i4, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f10094d;
                    if (breakIterator3 == null) {
                        AbstractC3284h.m5903j("impl");
                        throw null;
                    }
                    i4 = breakIterator3.following(i4);
                } while (i4 != -1);
                return null;
            case 1:
                if (m5593c().length() <= 0 || i4 >= m5593c().length()) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                while (!m5600h(i4) && (!m5600h(i4) || (i4 != 0 && m5600h(i4 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f10094d;
                    if (breakIterator4 == null) {
                        AbstractC3284h.m5903j("impl");
                        throw null;
                    }
                    i4 = breakIterator4.following(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f10094d;
                if (breakIterator5 == null) {
                    AbstractC3284h.m5903j("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i4);
                if (iFollowing2 == -1 || !m5599g(iFollowing2)) {
                    return null;
                }
                return m5592b(i4, iFollowing2);
            default:
                if (m5593c().length() <= 0 || i4 >= m5593c().length()) {
                    return null;
                }
                if (i4 < 0) {
                    C3408x c3408x = (C3408x) this.f10094d;
                    if (c3408x == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    iM5969a = c3408x.m5969a(0);
                } else {
                    C3408x c3408x2 = (C3408x) this.f10094d;
                    if (c3408x2 == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    int iM5969a2 = c3408x2.m5969a(i4);
                    iM5969a = m5597e(iM5969a2, 2) == i4 ? iM5969a2 : iM5969a2 + 1;
                }
                C3408x c3408x3 = (C3408x) this.f10094d;
                if (c3408x3 == null) {
                    AbstractC3284h.m5903j("layoutResult");
                    throw null;
                }
                if (iM5969a >= c3408x3.f11597b.f4684b) {
                    return null;
                }
                return m5592b(m5597e(iM5969a, 2), m5597e(iM5969a, 1) + 1);
        }
    }

    @Override // p191r0.AbstractC2942b
    /* JADX INFO: renamed from: d */
    public final int[] mo5594d(int i4) {
        int iM5969a;
        switch (this.f10093c) {
            case 0:
                int length = m5593c().length();
                if (length <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length) {
                    i4 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f10094d;
                    if (breakIterator == null) {
                        AbstractC3284h.m5903j("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f10094d;
                        if (breakIterator2 == null) {
                            AbstractC3284h.m5903j("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i4);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return m5592b(iPreceding, i4);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f10094d;
                    if (breakIterator3 == null) {
                        AbstractC3284h.m5903j("impl");
                        throw null;
                    }
                    i4 = breakIterator3.preceding(i4);
                } while (i4 != -1);
                return null;
            case 1:
                int length2 = m5593c().length();
                if (length2 <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length2) {
                    i4 = length2;
                }
                while (i4 > 0 && !m5600h(i4 - 1) && !m5599g(i4)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f10094d;
                    if (breakIterator4 == null) {
                        AbstractC3284h.m5903j("impl");
                        throw null;
                    }
                    i4 = breakIterator4.preceding(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f10094d;
                if (breakIterator5 == null) {
                    AbstractC3284h.m5903j("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i4);
                if (iPreceding2 == -1 || !m5600h(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !m5600h(iPreceding2 - 1)) {
                    return m5592b(iPreceding2, i4);
                }
                return null;
            default:
                if (m5593c().length() <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > m5593c().length()) {
                    C3408x c3408x = (C3408x) this.f10094d;
                    if (c3408x == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    iM5969a = c3408x.m5969a(m5593c().length());
                } else {
                    C3408x c3408x2 = (C3408x) this.f10094d;
                    if (c3408x2 == null) {
                        AbstractC3284h.m5903j("layoutResult");
                        throw null;
                    }
                    int iM5969a2 = c3408x2.m5969a(i4);
                    iM5969a = m5597e(iM5969a2, 1) + 1 == i4 ? iM5969a2 : iM5969a2 - 1;
                }
                if (iM5969a < 0) {
                    return null;
                }
                return m5592b(m5597e(iM5969a, 2), m5597e(iM5969a, 1) + 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public int m5597e(int i4, int i5) {
        C3408x c3408x = (C3408x) this.f10094d;
        if (c3408x == null) {
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        int iM5971c = c3408x.m5971c(i4);
        C3408x c3408x2 = (C3408x) this.f10094d;
        if (c3408x2 == null) {
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        if (i5 != c3408x2.m5973e(iM5971c)) {
            C3408x c3408x3 = (C3408x) this.f10094d;
            if (c3408x3 != null) {
                return c3408x3.m5971c(i4);
            }
            AbstractC3284h.m5903j("layoutResult");
            throw null;
        }
        C3408x c3408x4 = (C3408x) this.f10094d;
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

    /* JADX INFO: renamed from: f */
    public void m5598f(String str) {
        switch (this.f10093c) {
            case 0:
                this.f10068a = str;
                BreakIterator breakIterator = (BreakIterator) this.f10094d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    AbstractC3284h.m5903j("impl");
                    throw null;
                }
            default:
                this.f10068a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f10094d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    AbstractC3284h.m5903j("impl");
                    throw null;
                }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m5599g(int i4) {
        if (i4 <= 0 || !m5600h(i4 - 1)) {
            return false;
        }
        return i4 == m5593c().length() || !m5600h(i4);
    }

    /* JADX INFO: renamed from: h */
    public boolean m5600h(int i4) {
        if (i4 < 0 || i4 >= m5593c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m5593c().codePointAt(i4));
    }
}
