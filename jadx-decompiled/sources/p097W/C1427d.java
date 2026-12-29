package p097W;

import android.view.DragEvent;
import p003A2.C0020c;
import p075Q.C1251h;
import p087T.AbstractC1363k;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.InterfaceC2777i;
import p186q0.InterfaceC2792p0;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: W.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1427d extends AbstractC1363k implements InterfaceC2792p0, InterfaceC2777i {

    /* JADX INFO: renamed from: v */
    public C1427d f5053v;

    /* JADX INFO: renamed from: C0 */
    public final boolean m2524C0(C0020c c0020c) {
        C1427d c1427d = this.f5053v;
        if (c1427d == null) {
            return false;
        }
        return c1427d.m2524C0(c0020c);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m2525D0(C0020c c0020c) {
        C1427d c1427d = this.f5053v;
        if (c1427d != null) {
            c1427d.m2525D0(c0020c);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m2526E0(C0020c c0020c) {
        C1427d c1427d = this.f5053v;
        if (c1427d != null) {
            c1427d.m2526E0(c0020c);
        }
        this.f5053v = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX INFO: renamed from: F0 */
    public final void m2527F0(C0020c c0020c) {
        InterfaceC2792p0 interfaceC2792p0;
        C1427d c1427d;
        C1427d c1427d2 = this.f5053v;
        if (c1427d2 != null) {
            DragEvent dragEvent = (DragEvent) c0020c.f43j;
            if (AbstractC2686a.m5195g(c1427d2, AbstractC2686a.m5193e(dragEvent.getX(), dragEvent.getY()))) {
                c1427d = c1427d2;
            } else {
                if (this.f4902i.f4914u) {
                    C3295s c3295s = new C3295s();
                    AbstractC2739D.m5299w(this, new C1251h(c3295s, this, c0020c, 1));
                    interfaceC2792p0 = (InterfaceC2792p0) c3295s.f11164i;
                } else {
                    interfaceC2792p0 = null;
                }
                c1427d = (C1427d) interfaceC2792p0;
            }
        } else {
            if (this.f4902i.f4914u) {
                interfaceC2792p0 = null;
            } else {
                C3295s c3295s2 = new C3295s();
                AbstractC2739D.m5299w(this, new C1251h(c3295s2, this, c0020c, 1));
                interfaceC2792p0 = (InterfaceC2792p0) c3295s2.f11164i;
            }
            c1427d = (C1427d) interfaceC2792p0;
        }
        if (c1427d != null && c1427d2 == null) {
            c1427d.m2525D0(c0020c);
            c1427d.m2527F0(c0020c);
        } else if (c1427d == null && c1427d2 != null) {
            c1427d2.m2526E0(c0020c);
        } else if (!AbstractC3284h.m5894a(c1427d, c1427d2)) {
            if (c1427d != null) {
                c1427d.m2525D0(c0020c);
                c1427d.m2527F0(c0020c);
            }
            if (c1427d2 != null) {
                c1427d2.m2526E0(c0020c);
            }
        } else if (c1427d != null) {
            c1427d.m2527F0(c0020c);
        }
        this.f5053v = c1427d;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m2528G0(C0020c c0020c) {
        C1427d c1427d = this.f5053v;
        if (c1427d != null) {
            c1427d.m2528G0(c0020c);
        }
    }

    @Override // p186q0.InterfaceC2792p0
    /* JADX INFO: renamed from: l */
    public final Object mo2529l() {
        return C1425b.f5052a;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        this.f5053v = null;
    }
}
