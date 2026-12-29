package p039I;

import java.util.ArrayList;
import p035H.C0678M0;
import p035H.C0751v;
import p162l.C2488j0;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: I.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0815v extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0815v f3224c;

    static {
        int i4 = 1;
        f3224c = new C0815v(0, i4, i4);
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        ((ArrayList) c0751v.f3045e).add((InterfaceC3202a) c0792d.m1577c(0));
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        return i4 == 0 ? "effect" : super.mo1574c(i4);
    }
}
