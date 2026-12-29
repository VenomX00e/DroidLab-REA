package p039I;

import p035H.C0678M0;
import p035H.C0751v;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0800g extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0800g f3205c = new C0800g(0, 1, 1);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        for (Object obj : (Object[]) c0792d.m1577c(0)) {
            c2488j0.m4821b(obj);
        }
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        return i4 == 0 ? "nodes" : super.mo1574c(i4);
    }
}
