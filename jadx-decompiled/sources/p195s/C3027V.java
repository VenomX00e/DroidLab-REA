package p195s;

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
import p199t.C3118m;
import p199t.C3122o;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.V */
/* JADX INFO: loaded from: classes.dex */
public final class C3027V extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public InterfaceC1110a f10382m;

    /* JADX INFO: renamed from: n */
    public Object f10383n;

    /* JADX INFO: renamed from: o */
    public C3122o f10384o;

    /* JADX INFO: renamed from: p */
    public C3028W f10385p;

    /* JADX INFO: renamed from: q */
    public int f10386q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f10387r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ EnumC3025T f10388s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C3028W f10389t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ C3118m f10390u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ C3122o f10391v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3027V(EnumC3025T enumC3025T, C3028W c3028w, C3118m c3118m, C3122o c3122o, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10388s = enumC3025T;
        this.f10389t = c3028w;
        this.f10390u = c3118m;
        this.f10391v = c3122o;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3027V) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3027V c3027v = new C3027V(this.f10388s, this.f10389t, this.f10390u, this.f10391v, interfaceC2542c);
        c3027v.f10387r = obj;
        return c3027v;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        InterfaceC3206e interfaceC3206e;
        C3122o c3122o;
        C3026U c3026u;
        C3028W c3028w;
        InterfaceC1110a interfaceC1110a;
        C3026U c3026u2;
        InterfaceC1110a interfaceC1110a2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        int i4 = this.f10386q;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            try {
                if (i4 == 0) {
                    AbstractC3457a.m6026U(obj);
                    InterfaceC2545f interfaceC2545fMo1163s = ((InterfaceC0620v) this.f10387r).mo1127h().mo1163s(C0614s.f2590j);
                    AbstractC3284h.m5895b(interfaceC2545fMo1163s);
                    C3026U c3026u3 = new C3026U(this.f10388s, (InterfaceC0574W) interfaceC2545fMo1163s);
                    C3028W c3028w2 = this.f10389t;
                    AtomicReference atomicReference3 = c3028w2.f10392a;
                    loop2: while (true) {
                        C3026U c3026u4 = (C3026U) atomicReference3.get();
                        if (c3026u4 != null && c3026u3.f10380a.compareTo(c3026u4.f10380a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(c3026u4, c3026u3)) {
                                if (c3026u4 != null) {
                                    c3026u4.f10381b.mo1112a(new C0700Y(5, "Mutation interrupted"));
                                }
                                C1112c c1112c = c3028w2.f10393b;
                                this.f10387r = c3026u3;
                                this.f10382m = c1112c;
                                interfaceC3206e = this.f10390u;
                                this.f10383n = interfaceC3206e;
                                C3122o c3122o2 = this.f10391v;
                                this.f10384o = c3122o2;
                                this.f10385p = c3028w2;
                                this.f10386q = 1;
                                if (c1112c.m1999c(this) != enumC2577a) {
                                    c3122o = c3122o2;
                                    c3026u = c3026u3;
                                    c3028w = c3028w2;
                                    interfaceC1110a = c1112c;
                                    break loop2;
                                }
                                return enumC2577a;
                            }
                        } while (atomicReference3.get() == c3026u4);
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3028w = (C3028W) this.f10383n;
                        InterfaceC1110a interfaceC1110a3 = this.f10382m;
                        c3026u2 = (C3026U) this.f10387r;
                        try {
                            AbstractC3457a.m6026U(obj);
                            interfaceC1110a2 = interfaceC1110a3;
                            atomicReference2 = c3028w.f10392a;
                            while (!atomicReference2.compareAndSet(c3026u2, null) && atomicReference2.get() == c3026u2) {
                            }
                            ((C1112c) interfaceC1110a2).m2001e(null);
                            return obj;
                        } catch (Throwable th) {
                            th = th;
                            atomicReference = c3028w.f10392a;
                            while (!atomicReference.compareAndSet(c3026u2, null)) {
                            }
                            throw th;
                        }
                    }
                    c3028w = this.f10385p;
                    c3122o = this.f10384o;
                    InterfaceC3206e interfaceC3206e2 = (InterfaceC3206e) this.f10383n;
                    InterfaceC1110a interfaceC1110a4 = this.f10382m;
                    c3026u = (C3026U) this.f10387r;
                    AbstractC3457a.m6026U(obj);
                    interfaceC3206e = interfaceC3206e2;
                    interfaceC1110a = interfaceC1110a4;
                }
                this.f10387r = c3026u;
                this.f10382m = interfaceC1110a;
                this.f10383n = c3028w;
                this.f10384o = null;
                this.f10385p = null;
                this.f10386q = 2;
                obj = interfaceC3206e.mo63f(c3122o, this);
                if (obj != enumC2577a) {
                    interfaceC1110a2 = interfaceC1110a;
                    c3026u2 = c3026u;
                    atomicReference2 = c3028w.f10392a;
                    while (!atomicReference2.compareAndSet(c3026u2, null)) {
                    }
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    return obj;
                }
                return enumC2577a;
            } catch (Throwable th2) {
                th = th2;
                c3026u2 = c3026u;
                atomicReference = c3028w.f10392a;
                while (!atomicReference.compareAndSet(c3026u2, null) && atomicReference.get() == c3026u2) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            ((C1112c) 2).m2001e(null);
            throw th3;
        }
    }
}
