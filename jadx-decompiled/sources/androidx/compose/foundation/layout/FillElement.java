package androidx.compose.foundation.layout;

import p087T.AbstractC1363k;
import p186q0.AbstractC2751P;
import p190r.AbstractC2864i;
import p212w.C3233t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final int f5773a;

    /* JADX INFO: renamed from: b */
    public final float f5774b;

    public FillElement(float f, int i4) {
        this.f5773a = i4;
        this.f5774b = f;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3233t c3233t = new C3233t();
        c3233t.f10977v = this.f5773a;
        c3233t.f10978w = this.f5774b;
        return c3233t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f5773a == fillElement.f5773a && this.f5774b == fillElement.f5774b;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3233t c3233t = (C3233t) abstractC1363k;
        c3233t.f10977v = this.f5773a;
        c3233t.f10978w = this.f5774b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5774b) + (AbstractC2864i.m5506d(this.f5773a) * 31);
    }
}
