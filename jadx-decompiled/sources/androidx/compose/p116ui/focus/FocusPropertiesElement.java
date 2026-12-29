package androidx.compose.p116ui.focus;

import p087T.AbstractC1363k;
import p103Y.C1466h;
import p103Y.C1469k;
import p103Y.C1471m;
import p186q0.AbstractC2751P;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C1469k f5811a;

    public FocusPropertiesElement(C1469k c1469k) {
        this.f5811a = c1469k;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C1471m c1471m = new C1471m();
        c1471m.f5140v = this.f5811a;
        return c1471m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && AbstractC3284h.m5894a(this.f5811a, ((FocusPropertiesElement) obj).f5811a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C1471m) abstractC1363k).f5140v = this.f5811a;
    }

    public final int hashCode() {
        return C1466h.f5124k.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f5811a + ')';
    }
}
