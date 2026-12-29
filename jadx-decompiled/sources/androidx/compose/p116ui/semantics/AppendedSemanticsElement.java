package androidx.compose.p116ui.semantics;

import p087T.AbstractC1363k;
import p087T.InterfaceC1362j;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3204c;
import p213w0.C3242c;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends AbstractC2751P implements InterfaceC1362j {

    /* JADX INFO: renamed from: a */
    public final boolean f5838a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3204c f5839b;

    public AppendedSemanticsElement(InterfaceC3204c interfaceC3204c, boolean z4) {
        this.f5838a = z4;
        this.f5839b = interfaceC3204c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3242c c3242c = new C3242c();
        c3242c.f10998v = this.f5838a;
        c3242c.f10999w = this.f5839b;
        return c3242c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f5838a == appendedSemanticsElement.f5838a && AbstractC3284h.m5894a(this.f5839b, appendedSemanticsElement.f5839b);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3242c c3242c = (C3242c) abstractC1363k;
        c3242c.f10998v = this.f5838a;
        c3242c.f10999w = this.f5839b;
    }

    public final int hashCode() {
        return this.f5839b.hashCode() + (Boolean.hashCode(this.f5838a) * 31);
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f5838a + ", properties=" + this.f5839b + ')';
    }
}
