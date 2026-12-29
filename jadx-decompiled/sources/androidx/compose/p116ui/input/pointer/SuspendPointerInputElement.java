package androidx.compose.p116ui.input.pointer;

import p019D3.AbstractC0388i;
import p087T.AbstractC1363k;
import p158k0.C2403v;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final Object f5831a;

    /* JADX INFO: renamed from: b */
    public final Object f5832b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3206e f5833c;

    public SuspendPointerInputElement(Object obj, AbstractC0388i abstractC0388i, InterfaceC3206e interfaceC3206e, int i4) {
        abstractC0388i = (i4 & 2) != 0 ? null : abstractC0388i;
        this.f5831a = obj;
        this.f5832b = abstractC0388i;
        this.f5833c = interfaceC3206e;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C2403v(this.f5831a, this.f5832b, this.f5833c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        return this.f5831a.equals(suspendPointerInputElement.f5831a) && AbstractC3284h.m5894a(this.f5832b, suspendPointerInputElement.f5832b) && this.f5833c == suspendPointerInputElement.f5833c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C2403v c2403v = (C2403v) abstractC1363k;
        Object obj = c2403v.f8350v;
        Object obj2 = this.f5831a;
        boolean z4 = !AbstractC3284h.m5894a(obj, obj2);
        c2403v.f8350v = obj2;
        Object obj3 = c2403v.f8351w;
        Object obj4 = this.f5832b;
        boolean z5 = AbstractC3284h.m5894a(obj3, obj4) ? z4 : true;
        c2403v.f8351w = obj4;
        if (z5) {
            c2403v.m4726E0();
        }
        c2403v.f8352x = this.f5833c;
    }

    public final int hashCode() {
        int iHashCode = this.f5831a.hashCode() * 31;
        Object obj = this.f5832b;
        return this.f5833c.hashCode() + ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 961);
    }
}
