package p039I;

import p035H.C0678M0;
import p035H.C0751v;
import p035H.InterfaceC0745s;
import p162l.C2488j0;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: I.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0801h extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0801h f3206c = new C0801h(0, 2, 1);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        ((InterfaceC3204c) c0792d.m1577c(0)).mo64h((InterfaceC0745s) c0792d.m1577c(1));
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        return i4 == 1 ? "composition" : super.mo1574c(i4);
    }
}
