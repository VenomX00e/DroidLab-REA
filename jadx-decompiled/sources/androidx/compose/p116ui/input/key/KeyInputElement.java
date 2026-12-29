package androidx.compose.p116ui.input.key;

import p087T.AbstractC1363k;
import p149i0.C2161d;
import p186q0.AbstractC2751P;
import p191r0.C2970p;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C2970p f5829a;

    public KeyInputElement(C2970p c2970p) {
        this.f5829a = c2970p;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C2161d c2161d = new C2161d();
        c2161d.f7446v = this.f5829a;
        return c2161d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KeyInputElement) && this.f5829a.equals(((KeyInputElement) obj).f5829a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C2161d) abstractC1363k).f7446v = this.f5829a;
    }

    public final int hashCode() {
        return this.f5829a.hashCode() * 31;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f5829a + ", onPreKeyEvent=null)";
    }
}
