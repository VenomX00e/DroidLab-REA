package p039I;

import p035H.C0678M0;
import p035H.C0751v;
import p162l.C2488j0;
import p186q0.C2736A;

/* JADX INFO: renamed from: I.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0813t extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0813t f3222c = new C0813t(2, 0, 2);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) throws NoSuchMethodException, ClassNotFoundException {
        ((C2736A) c2488j0.f8629d).m5235K(c0792d.m1576b(0), c0792d.m1576b(1));
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: b */
    public final String mo1573b(int i4) {
        if (i4 == 0) {
            return "removeIndex";
        }
        return i4 == 1 ? "count" : super.mo1573b(i4);
    }
}
