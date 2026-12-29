package p039I;

import p035H.C0674K0;
import p035H.C0678M0;
import p035H.C0710c;
import p035H.C0713d;
import p035H.C0751v;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0808o extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0808o f3217c = new C0808o(0, 3, 1);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        C0674K0 c0674k0 = (C0674K0) c0792d.m1577c(1);
        C0710c c0710c = (C0710c) c0792d.m1577c(0);
        C0796c c0796c = (C0796c) c0792d.m1577c(2);
        C0678M0 c0678m0M1312f = c0674k0.m1312f();
        try {
            if (!c0796c.f3201f.m1604Y()) {
                C0713d.m1401u("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0796c.f3200e.m1603X(c2488j0, c0678m0M1312f, c0751v);
            c0678m0M1312f.m1330e(true);
            c0678m0.m1329d();
            c0710c.getClass();
            c0678m0.m1344t(c0674k0, c0674k0.m1309b(c0710c));
            c0678m0.m1334j();
        } catch (Throwable th) {
            c0678m0M1312f.m1330e(false);
            throw th;
        }
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        if (i4 == 1) {
            return "from";
        }
        return i4 == 2 ? "fixups" : super.mo1574c(i4);
    }
}
