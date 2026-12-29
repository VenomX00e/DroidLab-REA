package p223y0;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3394j {

    /* JADX INFO: renamed from: a */
    public final C3385a f11477a;

    /* JADX INFO: renamed from: b */
    public final int f11478b;

    /* JADX INFO: renamed from: c */
    public final int f11479c;

    /* JADX INFO: renamed from: d */
    public final int f11480d;

    /* JADX INFO: renamed from: e */
    public final int f11481e;

    /* JADX INFO: renamed from: f */
    public final float f11482f;

    /* JADX INFO: renamed from: g */
    public final float f11483g;

    public C3394j(C3385a c3385a, int i4, int i5, int i6, int i7, float f, float f4) {
        this.f11477a = c3385a;
        this.f11478b = i4;
        this.f11479c = i5;
        this.f11480d = i6;
        this.f11481e = i7;
        this.f11482f = f;
        this.f11483g = f4;
    }

    /* JADX INFO: renamed from: a */
    public final int m5963a(int i4) {
        int i5 = this.f11479c;
        int i6 = this.f11478b;
        return AbstractC3457a.m6059p(i4, i6, i5) - i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3394j)) {
            return false;
        }
        C3394j c3394j = (C3394j) obj;
        return this.f11477a.equals(c3394j.f11477a) && this.f11478b == c3394j.f11478b && this.f11479c == c3394j.f11479c && this.f11480d == c3394j.f11480d && this.f11481e == c3394j.f11481e && Float.compare(this.f11482f, c3394j.f11482f) == 0 && Float.compare(this.f11483g, c3394j.f11483g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11483g) + AbstractC1489d.m2658h(this.f11482f, AbstractC0025a.m40b(this.f11481e, AbstractC0025a.m40b(this.f11480d, AbstractC0025a.m40b(this.f11479c, AbstractC0025a.m40b(this.f11478b, this.f11477a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.f11477a + ", startIndex=" + this.f11478b + ", endIndex=" + this.f11479c + ", startLineIndex=" + this.f11480d + ", endLineIndex=" + this.f11481e + ", top=" + this.f11482f + ", bottom=" + this.f11483g + ')';
    }
}
