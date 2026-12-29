package p199t;

import p035H.C0732l0;
import p074P2.C1235d;
import p213w0.C3257r;

/* JADX INFO: renamed from: t.o */
/* JADX INFO: loaded from: classes.dex */
public final class C3122o implements InterfaceC3084P {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1235d f10725a;

    public C3122o(C1235d c1235d) {
        this.f10725a = c1235d;
    }

    @Override // p199t.InterfaceC3084P
    /* JADX INFO: renamed from: a */
    public final float mo5751a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        C1235d c1235d = this.f10725a;
        float fFloatValue = ((Number) ((C3257r) c1235d.f4534a).mo64h(Float.valueOf(f))).floatValue();
        ((C0732l0) c1235d.f4538e).setValue(Boolean.valueOf(fFloatValue > 0.0f));
        ((C0732l0) c1235d.f4539f).setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
