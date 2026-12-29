package p039I;

import java.util.ArrayList;
import p035H.C0678M0;
import p035H.C0751v;
import p035H.InterfaceC0664F0;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0811r extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0811r f3220c = new C0811r(0, 1, 1);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        ((ArrayList) c0751v.f3043c).add((InterfaceC0664F0) c0792d.m1577c(0));
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        return i4 == 0 ? "value" : super.mo1574c(i4);
    }
}
