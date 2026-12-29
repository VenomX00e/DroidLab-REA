package androidx.compose.foundation.lazy.layout;

import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p199t.EnumC3080L;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p217x.C3300B;
import p222y.C3365j;

/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3202a f5791a;

    /* JADX INFO: renamed from: b */
    public final C3365j f5792b;

    /* JADX INFO: renamed from: c */
    public final boolean f5793c;

    public LazyLayoutSemanticsModifier(InterfaceC3202a interfaceC3202a, C3365j c3365j, boolean z4) {
        this.f5791a = interfaceC3202a;
        this.f5792b = c3365j;
        this.f5793c = z4;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C3300B(this.f5791a, this.f5792b, this.f5793c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f5791a == lazyLayoutSemanticsModifier.f5791a && AbstractC3284h.m5894a(this.f5792b, lazyLayoutSemanticsModifier.f5792b) && this.f5793c == lazyLayoutSemanticsModifier.f5793c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3300B c3300b = (C3300B) abstractC1363k;
        c3300b.f11170v = this.f5791a;
        c3300b.f11171w = this.f5792b;
        boolean z4 = c3300b.f11172x;
        boolean z5 = this.f5793c;
        if (z4 == z5) {
            return;
        }
        c3300b.f11172x = z5;
        c3300b.m5913C0();
        AbstractC2739D.m5291o(c3300b);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC1489d.m2662l((EnumC3080L.f10572j.hashCode() + ((this.f5792b.hashCode() + (this.f5791a.hashCode() * 31)) * 31)) * 31, 31, this.f5793c);
    }
}
