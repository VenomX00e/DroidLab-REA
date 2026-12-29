package p071P;

import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: P.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1193c {

    /* JADX INFO: renamed from: a */
    public int f4442a = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f4442a);
        sb.append(")@");
        int iHashCode = hashCode();
        AbstractC3457a.m6056m(16);
        String string = Integer.toString(iHashCode, 16);
        AbstractC3284h.m5897d(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }
}
