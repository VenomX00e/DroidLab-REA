package p191r0;

import java.util.Comparator;
import p107Z.C1507d;
import p152i3.C2239f;
import p213w0.C3252m;

/* JADX INFO: renamed from: r0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2986x implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final C2986x f10282b = new C2986x(0);

    /* JADX INFO: renamed from: c */
    public static final C2986x f10283c = new C2986x(1);

    /* JADX INFO: renamed from: d */
    public static final C2986x f10284d = new C2986x(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10285a;

    public /* synthetic */ C2986x(int i4) {
        this.f10285a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f10285a) {
            case 0:
                C1507d c1507dM5843f = ((C3252m) obj).m5843f();
                C1507d c1507dM5843f2 = ((C3252m) obj2).m5843f();
                int iCompare = Float.compare(c1507dM5843f.f5256a, c1507dM5843f2.f5256a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(c1507dM5843f.f5257b, c1507dM5843f2.f5257b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(c1507dM5843f.f5259d, c1507dM5843f2.f5259d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(c1507dM5843f.f5258c, c1507dM5843f2.f5258c);
            case 1:
                C1507d c1507dM5843f3 = ((C3252m) obj).m5843f();
                C1507d c1507dM5843f4 = ((C3252m) obj2).m5843f();
                int iCompare4 = Float.compare(c1507dM5843f4.f5258c, c1507dM5843f3.f5258c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(c1507dM5843f3.f5257b, c1507dM5843f4.f5257b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(c1507dM5843f3.f5259d, c1507dM5843f4.f5259d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(c1507dM5843f4.f5256a, c1507dM5843f3.f5256a);
            default:
                C2239f c2239f = (C2239f) obj;
                C2239f c2239f2 = (C2239f) obj2;
                int iCompare7 = Float.compare(((C1507d) c2239f.f7683i).f5257b, ((C1507d) c2239f2.f7683i).f5257b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((C1507d) c2239f.f7683i).f5259d, ((C1507d) c2239f2.f7683i).f5259d);
        }
    }
}
