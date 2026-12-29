package p053K3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.AbstractC0556D;
import p029F3.AbstractC0567O;
import p029F3.AbstractC0607o0;
import p029F3.AbstractC0612r;
import p029F3.AbstractC0624y;
import p029F3.C0606o;
import p152i3.C2242i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.AbstractC2666c;
import p179o3.InterfaceC2667d;

/* JADX INFO: renamed from: K3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0986f extends AbstractC0556D implements InterfaceC2667d, InterfaceC2542c {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3774p = AtomicReferenceFieldUpdater.newUpdater(C0986f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: l */
    public final AbstractC0612r f3775l;

    /* JADX INFO: renamed from: m */
    public final AbstractC2666c f3776m;

    /* JADX INFO: renamed from: n */
    public Object f3777n;

    /* JADX INFO: renamed from: o */
    public final Object f3778o;

    public C0986f(AbstractC0612r abstractC0612r, AbstractC2666c abstractC2666c) {
        super(-1);
        this.f3775l = abstractC0612r;
        this.f3776m = abstractC2666c;
        this.f3777n = AbstractC0981a.f3763b;
        this.f3778o = AbstractC0981a.m1790k(abstractC2666c.getContext());
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: c */
    public final InterfaceC2542c mo1087c() {
        return this;
    }

    @Override // p179o3.InterfaceC2667d
    /* JADX INFO: renamed from: d */
    public final InterfaceC2667d mo1174d() {
        return this.f3776m;
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return this.f3776m.getContext();
    }

    @Override // p029F3.AbstractC0556D
    /* JADX INFO: renamed from: i */
    public final Object mo1091i() {
        Object obj = this.f3777n;
        this.f3777n = AbstractC0981a.f3763b;
        return obj;
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        Throwable thM4403a = C2242i.m4403a(obj);
        Object c0606o = thM4403a == null ? obj : new C0606o(thM4403a, false);
        AbstractC2666c abstractC2666c = this.f3776m;
        InterfaceC2547h context = abstractC2666c.getContext();
        AbstractC0612r abstractC0612r = this.f3775l;
        if (abstractC0612r.mo1192k(context)) {
            this.f3777n = c0606o;
            this.f2514k = 0;
            abstractC0612r.mo1104h(abstractC2666c.getContext(), this);
            return;
        }
        AbstractC0567O abstractC0567OM1191a = AbstractC0607o0.m1191a();
        if (abstractC0567OM1191a.f2530k >= 4294967296L) {
            this.f3777n = c0606o;
            this.f2514k = 0;
            abstractC0567OM1191a.m1107q(this);
            return;
        }
        abstractC0567OM1191a.m1109v(true);
        try {
            InterfaceC2547h context2 = abstractC2666c.getContext();
            Object objM1791l = AbstractC0981a.m1791l(context2, this.f3778o);
            try {
                abstractC2666c.resumeWith(obj);
                AbstractC0981a.m1786g(context2, objM1791l);
                while (abstractC0567OM1191a.m1110y()) {
                }
            } catch (Throwable th) {
                AbstractC0981a.m1786g(context2, objM1791l);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m1090h(th2);
            } finally {
                abstractC0567OM1191a.m1106p(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f3775l + ", " + AbstractC0624y.m1221x(this.f3776m) + ']';
    }
}
