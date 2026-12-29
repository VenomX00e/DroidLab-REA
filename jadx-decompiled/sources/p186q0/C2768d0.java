package p186q0;

import java.util.Comparator;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2768d0 implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final C2768d0 f9519b = new C2768d0(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9520a;

    public /* synthetic */ C2768d0(int i4) {
        this.f9520a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9520a) {
            case 0:
                C2736A c2736a = (C2736A) obj;
                C2736A c2736a2 = (C2736A) obj2;
                int iM5900g = AbstractC3284h.m5900g(c2736a2.f9329r, c2736a.f9329r);
                return iM5900g != 0 ? iM5900g : AbstractC3284h.m5900g(c2736a.hashCode(), c2736a2.hashCode());
            default:
                C2736A c2736a3 = (C2736A) obj;
                C2736A c2736a4 = (C2736A) obj2;
                int iM5900g2 = AbstractC3284h.m5900g(c2736a3.f9329r, c2736a4.f9329r);
                return iM5900g2 != 0 ? iM5900g2 : AbstractC3284h.m5900g(c2736a3.hashCode(), c2736a4.hashCode());
        }
    }
}
