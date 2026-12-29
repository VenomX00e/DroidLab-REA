package p040I0;

import p045J0.C0916l;
import p045J0.C0917m;
import p080R0.AbstractC1312d;

/* JADX INFO: renamed from: I0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0831l {

    /* JADX INFO: renamed from: c */
    public static final C0831l f3248c = new C0831l(AbstractC1312d.m2390v(0), AbstractC1312d.m2390v(0));

    /* JADX INFO: renamed from: a */
    public final long f3249a;

    /* JADX INFO: renamed from: b */
    public final long f3250b;

    public C0831l(long j4, long j5) {
        this.f3249a = j4;
        this.f3250b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0831l)) {
            return false;
        }
        C0831l c0831l = (C0831l) obj;
        return C0916l.m1722a(this.f3249a, c0831l.f3249a) && C0916l.m1722a(this.f3250b, c0831l.f3250b);
    }

    public final int hashCode() {
        C0917m[] c0917mArr = C0916l.f3550b;
        return Long.hashCode(this.f3250b) + (Long.hashCode(this.f3249a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C0916l.m1725d(this.f3249a)) + ", restLine=" + ((Object) C0916l.m1725d(this.f3250b)) + ')';
    }
}
