package androidx.compose.foundation.layout;

import p087T.AbstractC1363k;
import p087T.C1356d;
import p186q0.AbstractC2751P;
import p212w.C3221h;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C1356d f5772a;

    public BoxChildDataElement(C1356d c1356d) {
        this.f5772a = c1356d;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3221h c3221h = new C3221h();
        c3221h.f10942v = this.f5772a;
        return c3221h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        return boxChildDataElement != null && this.f5772a.equals(boxChildDataElement.f5772a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C3221h) abstractC1363k).f10942v = this.f5772a;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f5772a.hashCode() * 31);
    }
}
