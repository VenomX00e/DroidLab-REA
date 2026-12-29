package p171m3;

import java.io.Serializable;
import p029F3.C0608p;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: m3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2541b implements InterfaceC2547h, Serializable {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2547h f8778i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2545f f8779j;

    public C2541b(InterfaceC2545f interfaceC2545f, InterfaceC2547h interfaceC2547h) {
        AbstractC3284h.m5898e(interfaceC2547h, "left");
        AbstractC3284h.m5898e(interfaceC2545f, "element");
        this.f8778i = interfaceC2547h;
        this.f8779j = interfaceC2545f;
    }

    public final boolean equals(Object obj) {
        boolean zM5894a;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2541b) {
            C2541b c2541b = (C2541b) obj;
            c2541b.getClass();
            int i4 = 2;
            C2541b c2541b2 = c2541b;
            int i5 = 2;
            while (true) {
                InterfaceC2547h interfaceC2547h = c2541b2.f8778i;
                c2541b2 = interfaceC2547h instanceof C2541b ? (C2541b) interfaceC2547h : null;
                if (c2541b2 == null) {
                    break;
                }
                i5++;
            }
            C2541b c2541b3 = this;
            while (true) {
                InterfaceC2547h interfaceC2547h2 = c2541b3.f8778i;
                c2541b3 = interfaceC2547h2 instanceof C2541b ? (C2541b) interfaceC2547h2 : null;
                if (c2541b3 == null) {
                    break;
                }
                i4++;
            }
            if (i5 == i4) {
                C2541b c2541b4 = this;
                while (true) {
                    InterfaceC2545f interfaceC2545f = c2541b4.f8779j;
                    if (!AbstractC3284h.m5894a(c2541b.mo1163s(interfaceC2545f.getKey()), interfaceC2545f)) {
                        zM5894a = false;
                        break;
                    }
                    InterfaceC2547h interfaceC2547h3 = c2541b4.f8778i;
                    if (!(interfaceC2547h3 instanceof C2541b)) {
                        AbstractC3284h.m5896c(interfaceC2547h3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        InterfaceC2545f interfaceC2545f2 = (InterfaceC2545f) interfaceC2547h3;
                        zM5894a = AbstractC3284h.m5894a(c2541b.mo1163s(interfaceC2545f2.getKey()), interfaceC2545f2);
                        break;
                    }
                    c2541b4 = (C2541b) interfaceC2547h3;
                }
                if (zM5894a) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        AbstractC3284h.m5898e(interfaceC2546g, "key");
        InterfaceC2545f interfaceC2545f = this.f8779j;
        InterfaceC2545f interfaceC2545fMo1163s = interfaceC2545f.mo1163s(interfaceC2546g);
        InterfaceC2547h interfaceC2547h = this.f8778i;
        if (interfaceC2545fMo1163s != null) {
            return interfaceC2547h;
        }
        InterfaceC2547h interfaceC2547hMo1160f = interfaceC2547h.mo1160f(interfaceC2546g);
        if (interfaceC2547hMo1160f == interfaceC2547h) {
            return this;
        }
        return interfaceC2547hMo1160f == C2548i.f8781i ? interfaceC2545f : new C2541b(interfaceC2545f, interfaceC2547hMo1160f);
    }

    public final int hashCode() {
        return this.f8779j.hashCode() + this.f8778i.hashCode();
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        return interfaceC3206e.mo63f(this.f8778i.mo1161i(obj, interfaceC3206e), this.f8779j);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        AbstractC3284h.m5898e(interfaceC2547h, "context");
        return interfaceC2547h == C2548i.f8781i ? this : (InterfaceC2547h) interfaceC2547h.mo1161i(this, new C0608p(8));
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        AbstractC3284h.m5898e(interfaceC2546g, "key");
        C2541b c2541b = this;
        while (true) {
            InterfaceC2545f interfaceC2545fMo1163s = c2541b.f8779j.mo1163s(interfaceC2546g);
            if (interfaceC2545fMo1163s != null) {
                return interfaceC2545fMo1163s;
            }
            InterfaceC2547h interfaceC2547h = c2541b.f8778i;
            if (!(interfaceC2547h instanceof C2541b)) {
                return interfaceC2547h.mo1163s(interfaceC2546g);
            }
            c2541b = (C2541b) interfaceC2547h;
        }
    }

    public final String toString() {
        return "[" + ((String) mo1161i("", new C0608p(7))) + ']';
    }
}
