package p217x;

import p009B3.C0044d;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: x.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3326s implements InterfaceC0706a1 {

    /* JADX INFO: renamed from: i */
    public final C0732l0 f11246i;

    /* JADX INFO: renamed from: j */
    public int f11247j;

    public C3326s(int i4) {
        int i5 = (i4 / 30) * 30;
        this.f11246i = C0713d.m1369G(AbstractC3457a.m6028W(Math.max(i5 - 100, 0), i5 + 130), C0702Z.f2914n);
        this.f11247j = i4;
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        return (C0044d) this.f11246i.getValue();
    }
}
