package p035H;

import android.content.Context;
import p191r0.AbstractC2915M;
import p199t.AbstractC3106g;
import p199t.C3098c;
import p199t.C3102e;
import p199t.InterfaceC3100d;

/* JADX INFO: renamed from: H.C */
/* JADX INFO: loaded from: classes.dex */
public final class C0657C implements InterfaceC0715d1 {
    @Override // p035H.InterfaceC0715d1
    /* JADX INFO: renamed from: a */
    public final Object mo1260a(InterfaceC0740p0 interfaceC0740p0) {
        C0709b1 c0709b1 = AbstractC2915M.f9990b;
        interfaceC0740p0.getClass();
        if (((Context) C0713d.m1370H(interfaceC0740p0, c0709b1)).getPackageManager().hasSystemFeature("android.software.leanback")) {
            return AbstractC3106g.f10637b;
        }
        InterfaceC3100d.f10619a.getClass();
        return C3098c.f10616c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0657C)) {
            return false;
        }
        Object obj2 = C3102e.f10623k;
        ((C0657C) obj).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C3102e.f10623k.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + C3102e.f10623k + ')';
    }
}
