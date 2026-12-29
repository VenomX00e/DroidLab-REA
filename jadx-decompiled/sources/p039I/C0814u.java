package p039I;

import p035H.C0678M0;
import p035H.C0713d;
import p035H.C0751v;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0814u extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0814u f3223c = new C0814u(0, 0, 3);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        if (c0678m0.f2839n != 0) {
            C0713d.m1401u("Cannot reset when inserting");
            throw null;
        }
        c0678m0.m1350z();
        c0678m0.f2845t = 0;
        c0678m0.f2846u = c0678m0.m1337m() - c0678m0.f2833h;
        c0678m0.f2834i = 0;
        c0678m0.f2835j = 0;
        c0678m0.f2840o = 0;
    }
}
