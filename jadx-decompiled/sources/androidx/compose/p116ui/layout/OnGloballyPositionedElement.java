package androidx.compose.p116ui.layout;

import p087T.AbstractC1363k;
import p177o0.C2619B;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3204c;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f5835a;

    public OnGloballyPositionedElement(InterfaceC3204c interfaceC3204c) {
        this.f5835a = interfaceC3204c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C2619B c2619b = new C2619B();
        c2619b.f8980v = this.f5835a;
        return c2619b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f5835a == ((OnGloballyPositionedElement) obj).f5835a;
        }
        return false;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C2619B) abstractC1363k).f8980v = this.f5835a;
    }

    public final int hashCode() {
        return this.f5835a.hashCode();
    }
}
