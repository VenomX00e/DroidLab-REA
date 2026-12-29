package p223y0;

import java.util.List;
import p011C0.C0072s;
import p018D2.C0281e0;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3387c implements CharSequence {

    /* JADX INFO: renamed from: i */
    public final String f11458i;

    /* JADX INFO: renamed from: j */
    public final List f11459j;

    /* JADX INFO: renamed from: k */
    public final List f11460k;

    /* JADX INFO: renamed from: l */
    public final List f11461l;

    static {
        C0072s c0072s = AbstractC3404t.f11547a;
    }

    public C3387c(String str, List list, List list2, List list3) {
        this.f11458i = str;
        this.f11459j = list;
        this.f11460k = list2;
        this.f11461l = list3;
        if (list2 != null) {
            List listM4557c0 = AbstractC2349l.m4557c0(list2, new C0281e0(4));
            int size = listM4557c0.size();
            int i4 = -1;
            int i5 = 0;
            while (i5 < size) {
                C3386b c3386b = (C3386b) listM4557c0.get(i5);
                int i6 = c3386b.f11455b;
                int i7 = c3386b.f11456c;
                if (i6 < i4) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                if (i7 > this.f11458i.length()) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c3386b.f11455b + ", " + i7 + ") is out of boundary").toString());
                }
                i5++;
                i4 = i7;
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f11458i.charAt(i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3387c)) {
            return false;
        }
        C3387c c3387c = (C3387c) obj;
        return AbstractC3284h.m5894a(this.f11458i, c3387c.f11458i) && AbstractC3284h.m5894a(this.f11459j, c3387c.f11459j) && AbstractC3284h.m5894a(this.f11460k, c3387c.f11460k) && AbstractC3284h.m5894a(this.f11461l, c3387c.f11461l);
    }

    public final int hashCode() {
        int iHashCode = this.f11458i.hashCode() * 31;
        List list = this.f11459j;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f11460k;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f11461l;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f11458i.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i5) {
        if (i4 > i5) {
            throw new IllegalArgumentException(("start (" + i4 + ") should be less or equal to end (" + i5 + ')').toString());
        }
        String str = this.f11458i;
        if (i4 == 0 && i5 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i4, i5);
        AbstractC3284h.m5897d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C3387c(strSubstring, AbstractC3388d.m5961a(this.f11459j, i4, i5), AbstractC3388d.m5961a(this.f11460k, i4, i5), AbstractC3388d.m5961a(this.f11461l, i4, i5));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f11458i;
    }
}
