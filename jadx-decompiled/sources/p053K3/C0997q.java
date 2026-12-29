package p053K3;

import p029F3.AbstractC0578a;
import p029F3.AbstractC0624y;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.InterfaceC2667d;

/* JADX INFO: renamed from: K3.q */
/* JADX INFO: loaded from: classes.dex */
public class C0997q extends AbstractC0578a implements InterfaceC2667d {

    /* JADX INFO: renamed from: l */
    public final InterfaceC2542c f3801l;

    public C0997q(InterfaceC2542c interfaceC2542c, InterfaceC2547h interfaceC2547h) {
        super(interfaceC2547h, true);
        this.f3801l = interfaceC2542c;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: Q */
    public final boolean mo1149Q() {
        return true;
    }

    @Override // p179o3.InterfaceC2667d
    /* JADX INFO: renamed from: d */
    public final InterfaceC2667d mo1174d() {
        InterfaceC2542c interfaceC2542c = this.f3801l;
        if (interfaceC2542c instanceof InterfaceC2667d) {
            return (InterfaceC2667d) interfaceC2542c;
        }
        return null;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: x */
    public void mo1084x(Object obj) {
        AbstractC0981a.m1787h(AbstractC0624y.m1216s(obj), AbstractC2350m.m4589r(this.f3801l));
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: y */
    public void mo1085y(Object obj) {
        this.f3801l.resumeWith(AbstractC0624y.m1216s(obj));
    }
}
