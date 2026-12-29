package p222y;

import p029F3.AbstractC0624y;
import p171m3.C2548i;
import p199t.EnumC3080L;
import p204u.C3171l;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.I */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3353I {

    /* JADX INFO: renamed from: a */
    public static final float f11323a = 56;

    /* JADX INFO: renamed from: b */
    public static final C3378w f11324b;

    /* JADX INFO: renamed from: c */
    public static final C3350F f11325c;

    static {
        C3349E c3349e = new C3349E();
        AbstractC0624y.m1199b(C2548i.f8781i);
        f11324b = new C3378w(0, 0, 0, 0, 0, C3171l.f10860a, c3349e);
        f11325c = new C3350F();
    }

    /* JADX INFO: renamed from: a */
    public static final long m5947a(C3378w c3378w, int i4) {
        long j4 = (((long) i4) * ((long) (c3378w.f11420c + c3378w.f11419b))) + ((long) (-c3378w.f11423f)) + ((long) c3378w.f11421d);
        EnumC3080L enumC3080L = c3378w.f11422e;
        EnumC3080L enumC3080L2 = EnumC3080L.f10572j;
        long jM5954a = c3378w.m5954a();
        int i5 = (int) (enumC3080L == enumC3080L2 ? jM5954a >> 32 : jM5954a & 4294967295L);
        c3378w.f11430m.getClass();
        long jM6059p = j4 - ((long) (i5 - AbstractC3457a.m6059p(0, 0, i5)));
        if (jM6059p < 0) {
            return 0L;
        }
        return jM6059p;
    }
}
