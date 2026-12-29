package p222y;

import p044J.C0902d;
import p079R.C1305w;
import p106Y2.AbstractC1489d;
import p110Z2.C1522a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3208g;
import p217x.C3315h;

/* JADX INFO: renamed from: y.t */
/* JADX INFO: loaded from: classes.dex */
public final class C3375t {

    /* JADX INFO: renamed from: a */
    public final C1305w f11406a;

    public C3375t(InterfaceC3208g interfaceC3208g, InterfaceC3204c interfaceC3204c, int i4) {
        C1305w c1305w = new C1305w();
        c1305w.f4742b = new C0902d(new C3315h[16]);
        C1522a c1522a = new C1522a(29, interfaceC3204c, interfaceC3208g, false);
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "size should be >=0, but was ").toString());
        }
        if (i4 != 0) {
            C3315h c3315h = new C3315h(c1305w.f4741a, i4, c1522a);
            c1305w.f4741a += i4;
            ((C0902d) c1305w.f4742b).m1675c(c3315h);
        }
        this.f11406a = c1305w;
    }
}
