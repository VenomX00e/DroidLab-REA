package p217x;

import p002A1.C0017c;
import p045J0.EnumC0914j;
import p087T.InterfaceC1362j;
import p158k0.C2387f;
import p222y.C3368m;

/* JADX INFO: renamed from: x.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3319l implements InterfaceC1362j {

    /* JADX INFO: renamed from: d */
    public static final C3317j f11217d = new C3317j();

    /* JADX INFO: renamed from: a */
    public final C3368m f11218a;

    /* JADX INFO: renamed from: b */
    public final C2387f f11219b;

    /* JADX INFO: renamed from: c */
    public final EnumC0914j f11220c;

    public C3319l(C3368m c3368m, C2387f c2387f, EnumC0914j enumC0914j) {
        this.f11218a = c3368m;
        this.f11219b = c2387f;
        this.f11220c = enumC0914j;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5922e(C3316i c3316i, int i4) {
        if (i4 == 5 || i4 == 6) {
            return false;
        }
        if (i4 == 3 || i4 == 4 || i4 == 1 || i4 == 2) {
            return !m5923f(i4) ? c3316i.f11212a <= 0 : c3316i.f11213b >= this.f11218a.f11381a.mo5940i() - 1;
        }
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5923f(int i4) {
        if (i4 == 1) {
            return false;
        }
        if (i4 != 2) {
            if (i4 != 5) {
                if (i4 != 6) {
                    EnumC0914j enumC0914j = this.f11220c;
                    if (i4 == 3) {
                        int iOrdinal = enumC0914j.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new C0017c();
                            }
                        }
                    } else {
                        if (i4 != 4) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int iOrdinal2 = enumC0914j.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new C0017c();
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
