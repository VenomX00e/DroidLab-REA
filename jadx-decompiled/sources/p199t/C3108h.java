package p199t;

import p029F3.AbstractC0618u;
import p029F3.C0590g;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;
import p227z.C3459b;

/* JADX INFO: renamed from: t.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3108h {

    /* JADX INFO: renamed from: a */
    public final C3459b f10657a;

    /* JADX INFO: renamed from: b */
    public final C0590g f10658b;

    public C3108h(C3459b c3459b, C0590g c0590g) {
        this.f10657a = c3459b;
        this.f10658b = c0590g;
    }

    public final String toString() {
        C0590g c0590g = this.f10658b;
        if (c0590g.f2565m.mo1163s(AbstractC0618u.f2593j) != null) {
            throw new ClassCastException();
        }
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        AbstractC3457a.m6056m(16);
        String string = Integer.toString(iHashCode, 16);
        AbstractC3284h.m5897d(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.f10657a.mo135a());
        sb.append(", continuation=");
        sb.append(c0590g);
        sb.append(')');
        return sb.toString();
    }
}
