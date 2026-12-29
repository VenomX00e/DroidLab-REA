package androidx.compose.p116ui.layout;

import p087T.AbstractC1363k;
import p177o0.C2620C;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f5836a;

    public OnSizeChangedModifier(InterfaceC3204c interfaceC3204c) {
        this.f5836a = interfaceC3204c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C2620C c2620c = new C2620C();
        c2620c.f8981v = this.f5836a;
        c2620c.f8982w = AbstractC3457a.m6040e(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return c2620c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f5836a == ((OnSizeChangedModifier) obj).f5836a;
        }
        return false;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C2620C c2620c = (C2620C) abstractC1363k;
        c2620c.f8981v = this.f5836a;
        c2620c.f8982w = AbstractC3457a.m6040e(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final int hashCode() {
        return this.f5836a.hashCode();
    }
}
