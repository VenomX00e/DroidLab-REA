package androidx.compose.foundation.layout;

import p087T.AbstractC1363k;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3204c;
import p212w.C3235v;

/* JADX INFO: loaded from: classes.dex */
final class OffsetPxElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f5776a;

    public OffsetPxElement(InterfaceC3204c interfaceC3204c) {
        this.f5776a = interfaceC3204c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3235v c3235v = new C3235v();
        c3235v.f10981v = this.f5776a;
        c3235v.f10982w = true;
        return c3235v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && this.f5776a == offsetPxElement.f5776a;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3235v c3235v = (C3235v) abstractC1363k;
        c3235v.f10981v = this.f5776a;
        c3235v.f10982w = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f5776a.hashCode() * 31);
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f5776a + ", rtlAware=true)";
    }
}
