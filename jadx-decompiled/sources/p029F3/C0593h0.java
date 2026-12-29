package p029F3;

import java.util.concurrent.CancellationException;
import p171m3.AbstractC2540a;
import p179o3.AbstractC2666c;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: F3.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0593h0 extends AbstractC2540a implements InterfaceC0574W {

    /* JADX INFO: renamed from: j */
    public static final C0593h0 f2567j = new C0593h0(C0614s.f2590j);

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: a */
    public final void mo1112a(CancellationException cancellationException) {
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: b */
    public final boolean mo1113b() {
        return true;
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: c */
    public final InterfaceC0596j mo1114c(C0587e0 c0587e0) {
        return C0595i0.f2570i;
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: j */
    public final InterfaceC0559G mo1115j(boolean z4, boolean z5, C0577Z c0577z) {
        return C0595i0.f2570i;
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: m */
    public final InterfaceC0559G mo1116m(InterfaceC3204c interfaceC3204c) {
        return C0595i0.f2570i;
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: n */
    public final CancellationException mo1117n() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p029F3.InterfaceC0574W
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: w */
    public final Object mo1118w(AbstractC2666c abstractC2666c) {
        throw new UnsupportedOperationException("This job is always active");
    }
}
