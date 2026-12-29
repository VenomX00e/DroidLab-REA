package p087T;

import p029F3.AbstractC0624y;
import p029F3.C0576Y;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p035H.C0700Y;
import p053K3.C0983c;
import p156j3.AbstractC2350m;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2766c0;
import p186q0.InterfaceC2777i;
import p191r0.C2974r;
import p195s.C3011E;

/* JADX INFO: renamed from: T.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1363k implements InterfaceC2777i {

    /* JADX INFO: renamed from: j */
    public C0983c f4903j;

    /* JADX INFO: renamed from: k */
    public int f4904k;

    /* JADX INFO: renamed from: m */
    public AbstractC1363k f4906m;

    /* JADX INFO: renamed from: n */
    public AbstractC1363k f4907n;

    /* JADX INFO: renamed from: o */
    public C2766c0 f4908o;

    /* JADX INFO: renamed from: p */
    public AbstractC2760Z f4909p;

    /* JADX INFO: renamed from: q */
    public boolean f4910q;

    /* JADX INFO: renamed from: r */
    public boolean f4911r;

    /* JADX INFO: renamed from: s */
    public boolean f4912s;

    /* JADX INFO: renamed from: t */
    public boolean f4913t;

    /* JADX INFO: renamed from: u */
    public boolean f4914u;

    /* JADX INFO: renamed from: i */
    public AbstractC1363k f4902i = this;

    /* JADX INFO: renamed from: l */
    public int f4905l = -1;

    /* JADX INFO: renamed from: A0 */
    public void mo2416A0(AbstractC1363k abstractC1363k) {
        this.f4902i = abstractC1363k;
    }

    /* JADX INFO: renamed from: B0 */
    public void mo2417B0(AbstractC2760Z abstractC2760Z) {
        this.f4909p = abstractC2760Z;
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC0620v m2418q0() {
        C0983c c0983c = this.f4903j;
        if (c0983c != null) {
            return c0983c;
        }
        C0983c c0983cM1199b = AbstractC0624y.m1199b(((C2974r) AbstractC2739D.m5297u(this)).getCoroutineContext().mo1162o(new C0576Y((InterfaceC0574W) ((C2974r) AbstractC2739D.m5297u(this)).getCoroutineContext().mo1163s(C0614s.f2590j))));
        this.f4903j = c0983cM1199b;
        return c0983cM1199b;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean mo2419r0() {
        return !(this instanceof C3011E);
    }

    /* JADX INFO: renamed from: s0 */
    public void mo2420s0() {
        if (this.f4914u) {
            AbstractC2350m.m4566D("node attached multiple times");
            throw null;
        }
        if (this.f4909p == null) {
            AbstractC2350m.m4566D("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f4914u = true;
        this.f4912s = true;
    }

    /* JADX INFO: renamed from: t0 */
    public void mo2421t0() {
        if (!this.f4914u) {
            AbstractC2350m.m4566D("Cannot detach a node that is not attached");
            throw null;
        }
        if (this.f4912s) {
            AbstractC2350m.m4566D("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (this.f4913t) {
            AbstractC2350m.m4566D("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f4914u = false;
        C0983c c0983c = this.f4903j;
        if (c0983c != null) {
            AbstractC0624y.m1201d(c0983c, new C0700Y(2, "The Modifier.Node was detached"));
            this.f4903j = null;
        }
    }

    /* JADX INFO: renamed from: u0 */
    public void mo2422u0() {
    }

    /* JADX INFO: renamed from: v0 */
    public void mo2423v0() {
    }

    /* JADX INFO: renamed from: w0 */
    public void mo2424w0() {
    }

    /* JADX INFO: renamed from: x0 */
    public void mo2425x0() {
        if (this.f4914u) {
            mo2424w0();
        } else {
            AbstractC2350m.m4566D("reset() called on an unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void mo2426y0() {
        if (!this.f4914u) {
            AbstractC2350m.m4566D("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f4912s) {
            AbstractC2350m.m4566D("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f4912s = false;
        mo2422u0();
        this.f4913t = true;
    }

    /* JADX INFO: renamed from: z0 */
    public void mo2427z0() {
        if (!this.f4914u) {
            AbstractC2350m.m4566D("node detached multiple times");
            throw null;
        }
        if (this.f4909p == null) {
            AbstractC2350m.m4566D("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f4913t) {
            AbstractC2350m.m4566D("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f4913t = false;
        mo2423v0();
    }
}
