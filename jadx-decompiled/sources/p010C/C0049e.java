package p010C;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0049e {

    /* JADX INFO: renamed from: a */
    public final String f143a;

    /* JADX INFO: renamed from: b */
    public String f144b;

    /* JADX INFO: renamed from: c */
    public boolean f145c = false;

    /* JADX INFO: renamed from: d */
    public C0048d f146d = null;

    public C0049e(String str, String str2) {
        this.f143a = str;
        this.f144b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0049e)) {
            return false;
        }
        C0049e c0049e = (C0049e) obj;
        return AbstractC3284h.m5894a(this.f143a, c0049e.f143a) && AbstractC3284h.m5894a(this.f144b, c0049e.f144b) && this.f145c == c0049e.f145c && AbstractC3284h.m5894a(this.f146d, c0049e.f146d);
    }

    public final int hashCode() {
        int iM2662l = AbstractC1489d.m2662l(AbstractC0025a.m41c(this.f143a.hashCode() * 31, 31, this.f144b), 31, this.f145c);
        C0048d c0048d = this.f146d;
        return iM2662l + (c0048d == null ? 0 : c0048d.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f146d + ", isShowingSubstitution=" + this.f145c + ')';
    }
}
