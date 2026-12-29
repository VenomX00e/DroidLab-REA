package p190r;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p035H.C0700Y;
import p065N3.C1112c;
import p065N3.InterfaceC1110a;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2545f;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.M */
/* JADX INFO: loaded from: classes.dex */
public final class C2835M extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public InterfaceC1110a f9666m;

    /* JADX INFO: renamed from: n */
    public Object f9667n;

    /* JADX INFO: renamed from: o */
    public C2836N f9668o;

    /* JADX INFO: renamed from: p */
    public int f9669p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f9670q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C2836N f9671r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC2672i f9672s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2835M(C2836N c2836n, InterfaceC3204c interfaceC3204c, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9671r = c2836n;
        this.f9672s = (AbstractC2672i) interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2835M) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [o3.i, v3.c] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2835M c2835m = new C2835M(this.f9671r, this.f9672s, interfaceC2542c);
        c2835m.f9670q = obj;
        return c2835m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [v3.c] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        ?? r4;
        C2834L c2834l;
        C2836N c2836n;
        InterfaceC1110a interfaceC1110a;
        C2834L c2834l2;
        InterfaceC1110a interfaceC1110a2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        int i4 = this.f9669p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            try {
                if (i4 == 0) {
                    AbstractC3457a.m6026U(obj);
                    InterfaceC2545f interfaceC2545fMo1163s = ((InterfaceC0620v) this.f9670q).mo1127h().mo1163s(C0614s.f2590j);
                    AbstractC3284h.m5895b(interfaceC2545fMo1163s);
                    C2834L c2834l3 = new C2834L((InterfaceC0574W) interfaceC2545fMo1163s);
                    C2836N c2836n2 = this.f9671r;
                    AtomicReference atomicReference3 = c2836n2.f9673a;
                    loop2: while (true) {
                        C2834L c2834l4 = (C2834L) atomicReference3.get();
                        if (c2834l4 != null && 1 - 1 < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(c2834l4, c2834l3)) {
                                if (c2834l4 != null) {
                                    c2834l4.f9665a.mo1112a(new C0700Y(4, "Mutation interrupted"));
                                }
                                C1112c c1112c = c2836n2.f9674b;
                                this.f9670q = c2834l3;
                                this.f9666m = c1112c;
                                AbstractC2672i abstractC2672i = this.f9672s;
                                this.f9667n = abstractC2672i;
                                this.f9668o = c2836n2;
                                this.f9669p = 1;
                                if (c1112c.m1999c(this) != enumC2577a) {
                                    r4 = abstractC2672i;
                                    c2834l = c2834l3;
                                    c2836n = c2836n2;
                                    interfaceC1110a = c1112c;
                                    break loop2;
                                }
                                return enumC2577a;
                            }
                        } while (atomicReference3.get() == c2834l4);
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2836n = (C2836N) this.f9667n;
                        InterfaceC1110a interfaceC1110a3 = this.f9666m;
                        c2834l2 = (C2834L) this.f9670q;
                        try {
                            AbstractC3457a.m6026U(obj);
                            interfaceC1110a2 = interfaceC1110a3;
                            atomicReference2 = c2836n.f9673a;
                            while (!atomicReference2.compareAndSet(c2834l2, null) && atomicReference2.get() == c2834l2) {
                            }
                            ((C1112c) interfaceC1110a2).m2001e(null);
                            return obj;
                        } catch (Throwable th) {
                            th = th;
                            atomicReference = c2836n.f9673a;
                            while (!atomicReference.compareAndSet(c2834l2, null)) {
                            }
                            throw th;
                        }
                    }
                    c2836n = this.f9668o;
                    InterfaceC3204c interfaceC3204c = (InterfaceC3204c) this.f9667n;
                    InterfaceC1110a interfaceC1110a4 = this.f9666m;
                    c2834l = (C2834L) this.f9670q;
                    AbstractC3457a.m6026U(obj);
                    r4 = interfaceC3204c;
                    interfaceC1110a = interfaceC1110a4;
                }
                this.f9670q = c2834l;
                this.f9666m = interfaceC1110a;
                this.f9667n = c2836n;
                this.f9668o = null;
                this.f9669p = 2;
                obj = r4.mo64h(this);
                if (obj != enumC2577a) {
                    interfaceC1110a2 = interfaceC1110a;
                    c2834l2 = c2834l;
                    atomicReference2 = c2836n.f9673a;
                    while (!atomicReference2.compareAndSet(c2834l2, null)) {
                    }
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    return obj;
                }
                return enumC2577a;
            } catch (Throwable th2) {
                th = th2;
                c2834l2 = c2834l;
                atomicReference = c2836n.f9673a;
                while (!atomicReference.compareAndSet(c2834l2, null) && atomicReference.get() == c2834l2) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            ((C1112c) 2).m2001e(null);
            throw th3;
        }
    }
}
