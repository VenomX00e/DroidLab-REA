package p029F3;

import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F3.H */
/* JADX INFO: loaded from: classes.dex */
public final class C0560H extends AbstractC0579a0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f2517m;

    /* JADX INFO: renamed from: n */
    public final Object f2518n;

    public /* synthetic */ C0560H(int i4, Object obj) {
        this.f2517m = i4;
        this.f2518n = obj;
    }

    @Override // p029F3.AbstractC0579a0
    /* JADX INFO: renamed from: k */
    public final boolean mo1093k() {
        switch (this.f2517m) {
        }
        return false;
    }

    @Override // p029F3.AbstractC0579a0
    /* JADX INFO: renamed from: l */
    public final void mo1094l(Throwable th) {
        switch (this.f2517m) {
            case 0:
                ((InterfaceC0559G) this.f2518n).mo1092a();
                break;
            case 1:
                ((InterfaceC3204c) this.f2518n).mo64h(th);
                break;
            default:
                C0581b0 c0581b0 = (C0581b0) this.f2518n;
                Object obj = C0587e0.f2558i.get(m1128j());
                if (!(obj instanceof C0606o)) {
                    c0581b0.resumeWith(AbstractC0624y.m1222y(obj));
                } else {
                    c0581b0.resumeWith(AbstractC3457a.m6062s(((C0606o) obj).f2578a));
                }
                break;
        }
    }
}
