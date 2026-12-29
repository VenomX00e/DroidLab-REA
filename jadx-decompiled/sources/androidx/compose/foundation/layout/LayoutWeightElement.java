package androidx.compose.foundation.layout;

import p087T.AbstractC1363k;
import p186q0.AbstractC2751P;
import p212w.C3234u;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final float f5775a;

    public LayoutWeightElement(float f) {
        this.f5775a = f;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3234u c3234u = new C3234u();
        c3234u.f10979v = this.f5775a;
        c3234u.f10980w = true;
        return c3234u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        return layoutWeightElement != null && this.f5775a == layoutWeightElement.f5775a;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3234u c3234u = (C3234u) abstractC1363k;
        c3234u.f10979v = this.f5775a;
        c3234u.f10980w = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Float.hashCode(this.f5775a) * 31);
    }
}
