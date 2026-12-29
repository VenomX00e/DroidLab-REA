package p223y0;

import java.util.ArrayList;
import p018D2.C0321m0;
import p045J0.C0913i;
import p079R.C1293k;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p167m.C2528a;
import p216w3.AbstractC3284h;
import p228z0.C3487w;

/* JADX INFO: renamed from: y0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3408x {

    /* JADX INFO: renamed from: a */
    public final C3407w f11596a;

    /* JADX INFO: renamed from: b */
    public final C1293k f11597b;

    /* JADX INFO: renamed from: c */
    public final long f11598c;

    /* JADX INFO: renamed from: d */
    public final float f11599d;

    /* JADX INFO: renamed from: e */
    public final float f11600e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f11601f;

    public C3408x(C3407w c3407w, C1293k c1293k, long j4) {
        this.f11596a = c3407w;
        this.f11597b = c1293k;
        this.f11598c = j4;
        ArrayList arrayList = (ArrayList) c1293k.f4687e;
        float fM6110c = 0.0f;
        this.f11599d = arrayList.isEmpty() ? 0.0f : ((C3394j) arrayList.get(0)).f11477a.f11451d.m6110c(0);
        if (!arrayList.isEmpty()) {
            C3394j c3394j = (C3394j) AbstractC2349l.m4552X(arrayList);
            C3487w c3487w = c3394j.f11477a.f11451d;
            fM6110c = c3487w.m6110c(c3487w.f11795e - 1) + c3394j.f11482f;
        }
        this.f11600e = fM6110c;
        this.f11601f = (ArrayList) c1293k.f4686d;
    }

    /* JADX INFO: renamed from: a */
    public final int m5969a(int i4) {
        int iM4941j;
        C1293k c1293k = this.f11597b;
        ArrayList arrayList = (ArrayList) c1293k.f4687e;
        if (i4 >= ((C3387c) ((C0321m0) c1293k.f4685c).f1420j).f11458i.length()) {
            iM4941j = AbstractC2350m.m4588q(arrayList);
        } else {
            iM4941j = i4 < 0 ? 0 : C2528a.m4941j(i4, arrayList);
        }
        C3394j c3394j = (C3394j) arrayList.get(iM4941j);
        return c3394j.f11477a.f11451d.f11794d.getLineForOffset(c3394j.m5963a(i4)) + c3394j.f11480d;
    }

    /* JADX INFO: renamed from: b */
    public final int m5970b(float f) {
        byte b4;
        ArrayList arrayList = (ArrayList) this.f11597b.f4687e;
        int iM4588q = 0;
        if (f > 0.0f) {
            if (f < ((C3394j) AbstractC2349l.m4552X(arrayList)).f11483g) {
                int size = arrayList.size() - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > size) {
                        iM4588q = -(i4 + 1);
                        break;
                    }
                    int i5 = (i4 + size) >>> 1;
                    C3394j c3394j = (C3394j) arrayList.get(i5);
                    if (c3394j.f11482f > f) {
                        b4 = 1;
                    } else {
                        b4 = c3394j.f11483g <= f ? (byte) -1 : (byte) 0;
                    }
                    if (b4 >= 0) {
                        if (b4 <= 0) {
                            iM4588q = i5;
                            break;
                        }
                        size = i5 - 1;
                    } else {
                        i4 = i5 + 1;
                    }
                }
            } else {
                iM4588q = AbstractC2350m.m4588q(arrayList);
            }
        }
        C3394j c3394j2 = (C3394j) arrayList.get(iM4588q);
        int i6 = c3394j2.f11479c;
        int i7 = c3394j2.f11480d;
        if (i6 - c3394j2.f11478b == 0) {
            return i7;
        }
        C3385a c3385a = c3394j2.f11477a;
        float f4 = f - c3394j2.f11482f;
        C3487w c3487w = c3385a.f11451d;
        return c3487w.f11794d.getLineForVertical(((int) f4) - c3487w.f11796f) + i7;
    }

    /* JADX INFO: renamed from: c */
    public final int m5971c(int i4) {
        C1293k c1293k = this.f11597b;
        c1293k.m2295b(i4);
        ArrayList arrayList = (ArrayList) c1293k.f4687e;
        C3394j c3394j = (C3394j) arrayList.get(C2528a.m4942k(i4, arrayList));
        C3385a c3385a = c3394j.f11477a;
        return c3385a.f11451d.f11794d.getLineStart(i4 - c3394j.f11480d) + c3394j.f11478b;
    }

    /* JADX INFO: renamed from: d */
    public final float m5972d(int i4) {
        C1293k c1293k = this.f11597b;
        c1293k.m2295b(i4);
        ArrayList arrayList = (ArrayList) c1293k.f4687e;
        C3394j c3394j = (C3394j) arrayList.get(C2528a.m4942k(i4, arrayList));
        C3385a c3385a = c3394j.f11477a;
        return c3385a.f11451d.m6113f(i4 - c3394j.f11480d) + c3394j.f11482f;
    }

    /* JADX INFO: renamed from: e */
    public final int m5973e(int i4) {
        C1293k c1293k = this.f11597b;
        ArrayList arrayList = (ArrayList) c1293k.f4687e;
        C0321m0 c0321m0 = (C0321m0) c1293k.f4685c;
        if (i4 < 0 || i4 > ((C3387c) c0321m0.f1420j).f11458i.length()) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "offset(", ") is out of bounds [0, ");
            sbM2668r.append(((C3387c) c0321m0.f1420j).f11458i.length());
            sbM2668r.append(']');
            throw new IllegalArgumentException(sbM2668r.toString().toString());
        }
        C3394j c3394j = (C3394j) arrayList.get(i4 == ((C3387c) ((C0321m0) c1293k.f4685c).f1420j).f11458i.length() ? AbstractC2350m.m4588q(arrayList) : C2528a.m4941j(i4, arrayList));
        C3385a c3385a = c3394j.f11477a;
        int iM5963a = c3394j.m5963a(i4);
        C3487w c3487w = c3385a.f11451d;
        return c3487w.f11794d.getParagraphDirection(c3487w.f11794d.getLineForOffset(iM5963a)) == 1 ? 1 : 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3408x)) {
            return false;
        }
        C3408x c3408x = (C3408x) obj;
        return AbstractC3284h.m5894a(this.f11596a, c3408x.f11596a) && this.f11597b.equals(c3408x.f11597b) && C0913i.m1718a(this.f11598c, c3408x.f11598c) && this.f11599d == c3408x.f11599d && this.f11600e == c3408x.f11600e && AbstractC3284h.m5894a(this.f11601f, c3408x.f11601f);
    }

    public final int hashCode() {
        return this.f11601f.hashCode() + AbstractC1489d.m2658h(this.f11600e, AbstractC1489d.m2658h(this.f11599d, AbstractC1489d.m2663m(this.f11598c, (this.f11597b.hashCode() + (this.f11596a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f11596a + ", multiParagraph=" + this.f11597b + ", size=" + ((Object) C0913i.m1719b(this.f11598c)) + ", firstBaseline=" + this.f11599d + ", lastBaseline=" + this.f11600e + ", placeholderRects=" + this.f11601f + ')';
    }
}
