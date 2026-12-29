package p029F3;

import java.util.concurrent.CancellationException;
import p053K3.AbstractC0981a;
import p053K3.C0986f;
import p061M3.AbstractRunnableC1094i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.AbstractC2666c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F3.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0556D extends AbstractRunnableC1094i {

    /* JADX INFO: renamed from: k */
    public int f2514k;

    public AbstractC0556D(int i4) {
        super(0L, false);
        this.f2514k = i4;
    }

    /* JADX INFO: renamed from: b */
    public void mo1086b(CancellationException cancellationException) {
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC2542c mo1087c();

    /* JADX INFO: renamed from: f */
    public Throwable mo1088f(Object obj) {
        C0606o c0606o = obj instanceof C0606o ? (C0606o) obj : null;
        if (c0606o != null) {
            return c0606o.f2578a;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public Object mo1089g(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public final void m1090h(Throwable th) {
        AbstractC0624y.m1211n(new C0623x("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), mo1087c().getContext());
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo1091i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC2542c interfaceC2542cMo1087c = mo1087c();
            AbstractC3284h.m5896c(interfaceC2542cMo1087c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C0986f c0986f = (C0986f) interfaceC2542cMo1087c;
            AbstractC2666c abstractC2666c = c0986f.f3776m;
            Object obj = c0986f.f3778o;
            InterfaceC2547h context = abstractC2666c.getContext();
            Object objM1791l = AbstractC0981a.m1791l(context, obj);
            InterfaceC0574W interfaceC0574W = null;
            C0617t0 c0617t0M1223z = objM1791l != AbstractC0981a.f3765d ? AbstractC0624y.m1223z(abstractC2666c, context, objM1791l) : null;
            try {
                InterfaceC2547h context2 = abstractC2666c.getContext();
                Object objMo1091i = mo1091i();
                Throwable thMo1088f = mo1088f(objMo1091i);
                if (thMo1088f == null) {
                    int i4 = this.f2514k;
                    boolean z4 = true;
                    if (i4 != 1 && i4 != 2) {
                        z4 = false;
                    }
                    if (z4) {
                        interfaceC0574W = (InterfaceC0574W) context2.mo1163s(C0614s.f2590j);
                    }
                }
                if (interfaceC0574W != null && !interfaceC0574W.mo1113b()) {
                    CancellationException cancellationExceptionMo1117n = interfaceC0574W.mo1117n();
                    mo1086b(cancellationExceptionMo1117n);
                    abstractC2666c.resumeWith(AbstractC3457a.m6062s(cancellationExceptionMo1117n));
                } else if (thMo1088f != null) {
                    abstractC2666c.resumeWith(AbstractC3457a.m6062s(thMo1088f));
                } else {
                    abstractC2666c.resumeWith(mo1089g(objMo1091i));
                }
            } finally {
                if (c0617t0M1223z == null || c0617t0M1223z.m1194h0()) {
                    AbstractC0981a.m1786g(context, objM1791l);
                }
            }
        } catch (Throwable th) {
            m1090h(th);
        }
    }
}
