package androidx.compose.p116ui.input.rotary;

import p087T.AbstractC1363k;
import p168m0.C2530a;
import p186q0.AbstractC2751P;
import p191r0.C2964m;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends AbstractC2751P {
    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C2964m c2964m = C2964m.f10151m;
        C2530a c2530a = new C2530a();
        c2530a.f8746v = c2964m;
        return c2530a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        Object obj2 = C2964m.f10151m;
        ((RotaryInputElement) obj).getClass();
        return obj2.equals(obj2);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C2530a) abstractC1363k).f8746v = C2964m.f10151m;
    }

    public final int hashCode() {
        return C2964m.f10151m.hashCode() * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C2964m.f10151m + ", onPreRotaryScrollEvent=null)";
    }
}
