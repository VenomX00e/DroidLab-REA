package p029F3;

import p018D2.C0344r;
import p053K3.AbstractC0981a;
import p053K3.C0987g;
import p171m3.AbstractC2540a;
import p171m3.C2543d;
import p171m3.InterfaceC2544e;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0612r extends AbstractC2540a implements InterfaceC2544e {

    /* JADX INFO: renamed from: j */
    public static final C0610q f2585j = new C0610q(C2543d.f8780i, new C0344r(11));

    public AbstractC0612r() {
        super(C2543d.f8780i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (((p171m3.InterfaceC2545f) r3.f2582i.mo64h(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        if (p171m3.C2543d.f8780i == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        return p171m3.C2548i.f8781i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return r2;
     */
    @Override // p171m3.AbstractC2540a, p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        AbstractC3284h.m5898e(interfaceC2546g, "key");
        if (interfaceC2546g instanceof C0610q) {
            C0610q c0610q = (C0610q) interfaceC2546g;
            InterfaceC2546g interfaceC2546g2 = this.f8777i;
            if (interfaceC2546g2 != c0610q) {
                if (c0610q.f2583j != interfaceC2546g2) {
                    return this;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable);

    /* JADX INFO: renamed from: k */
    public boolean mo1192k(InterfaceC2547h interfaceC2547h) {
        return !(this instanceof AbstractC0615s0);
    }

    /* JADX INFO: renamed from: l */
    public AbstractC0612r mo1193l(int i4) {
        AbstractC0981a.m1780a(i4);
        return new C0987g(this, i4);
    }

    @Override // p171m3.AbstractC2540a, p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        InterfaceC2545f interfaceC2545f;
        AbstractC3284h.m5898e(interfaceC2546g, "key");
        if (interfaceC2546g instanceof C0610q) {
            C0610q c0610q = (C0610q) interfaceC2546g;
            InterfaceC2546g interfaceC2546g2 = this.f8777i;
            if ((interfaceC2546g2 == c0610q || c0610q.f2583j == interfaceC2546g2) && (interfaceC2545f = (InterfaceC2545f) c0610q.f2582i.mo64h(this)) != null) {
                return interfaceC2545f;
            }
        } else if (C2543d.f8780i == interfaceC2546g) {
            return this;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0624y.m1208k(this);
    }
}
