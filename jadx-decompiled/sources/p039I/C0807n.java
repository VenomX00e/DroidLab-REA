package p039I;

import p035H.C0674K0;
import p035H.C0678M0;
import p035H.C0710c;
import p035H.C0751v;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0807n extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0807n f3216c = new C0807n(0, 2, 1);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        C0674K0 c0674k0 = (C0674K0) c0792d.m1577c(1);
        C0710c c0710c = (C0710c) c0792d.m1577c(0);
        c0678m0.m1329d();
        c0710c.getClass();
        c0678m0.m1344t(c0674k0, c0674k0.m1309b(c0710c));
        c0678m0.m1334j();
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        return i4 == 1 ? "from" : super.mo1574c(i4);
    }
}
