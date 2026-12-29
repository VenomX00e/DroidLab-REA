package p190r;

import p023E2.C0417j;

/* JADX INFO: renamed from: r.A */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2823A extends InterfaceC2870l {
    @Override // p190r.InterfaceC2870l
    /* JADX INFO: renamed from: a */
    default InterfaceC2875n0 mo5451a(C2871l0 c2871l0) {
        return new C0417j(this);
    }

    /* JADX INFO: renamed from: b */
    long mo5452b(float f, float f4, float f5);

    /* JADX INFO: renamed from: c */
    float mo5453c(float f, float f4, float f5, long j4);

    /* JADX INFO: renamed from: d */
    float mo5454d(float f, float f4, float f5, long j4);

    /* JADX INFO: renamed from: e */
    default float mo5455e(float f, float f4, float f5) {
        return mo5454d(f, f4, f5, mo5452b(f, f4, f5));
    }
}
