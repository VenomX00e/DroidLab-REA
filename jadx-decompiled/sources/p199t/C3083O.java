package p199t;

import p045J0.InterfaceC0906b;
import p065N3.C1112c;
import p152i3.C2246m;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.O */
/* JADX INFO: loaded from: classes.dex */
public final class C3083O implements InterfaceC0906b {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC0906b f10582i;

    /* JADX INFO: renamed from: j */
    public boolean f10583j;

    /* JADX INFO: renamed from: k */
    public boolean f10584k;

    /* JADX INFO: renamed from: l */
    public final C1112c f10585l = new C1112c();

    public C3083O(InterfaceC0906b interfaceC0906b) {
        this.f10582i = interfaceC0906b;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: E */
    public final float mo1701E(long j4) {
        return this.f10582i.mo1701E(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: K */
    public final int mo1702K(float f) {
        return this.f10582i.mo1702K(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: S */
    public final long mo1703S(long j4) {
        return this.f10582i.mo1703S(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: Z */
    public final float mo1704Z(long j4) {
        return this.f10582i.mo1704Z(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f10582i.mo1705a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5749b(AbstractC2666c abstractC2666c) {
        C3081M c3081m;
        C3083O c3083o;
        if (abstractC2666c instanceof C3081M) {
            c3081m = (C3081M) abstractC2666c;
            int i4 = c3081m.f10577o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3081m.f10577o = i4 - Integer.MIN_VALUE;
            } else {
                c3081m = new C3081M(this, abstractC2666c);
            }
        } else {
            c3081m = new C3081M(this, abstractC2666c);
        }
        Object obj = c3081m.f10575m;
        int i5 = c3081m.f10577o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c3081m.f10574l = this;
            c3081m.f10577o = 1;
            Object objM1999c = this.f10585l.m1999c(c3081m);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1999c == enumC2577a) {
                return enumC2577a;
            }
            c3083o = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3083o = c3081m.f10574l;
            AbstractC3457a.m6026U(obj);
        }
        c3083o.f10583j = false;
        c3083o.f10584k = false;
        return C2246m.f7694a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m5750d(AbstractC2666c abstractC2666c) {
        C3082N c3082n;
        C3083O c3083o;
        if (abstractC2666c instanceof C3082N) {
            c3082n = (C3082N) abstractC2666c;
            int i4 = c3082n.f10581o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3082n.f10581o = i4 - Integer.MIN_VALUE;
            } else {
                c3082n = new C3082N(this, abstractC2666c);
            }
        } else {
            c3082n = new C3082N(this, abstractC2666c);
        }
        Object obj = c3082n.f10579m;
        int i5 = c3082n.f10581o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (this.f10583j || this.f10584k) {
                c3083o = this;
            } else {
                c3082n.f10578l = this;
                c3082n.f10581o = 1;
                Object objM1999c = this.f10585l.m1999c(c3082n);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1999c == enumC2577a) {
                    return enumC2577a;
                }
                c3083o = this;
            }
            return Boolean.valueOf(c3083o.f10583j);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c3083o = c3082n.f10578l;
        AbstractC3457a.m6026U(obj);
        c3083o.f10585l.m2001e(null);
        return Boolean.valueOf(c3083o.f10583j);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: d0 */
    public final long mo1706d0(float f) {
        return this.f10582i.mo1706d0(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f10582i.mo1707k();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k0 */
    public final float mo1708k0(int i4) {
        return this.f10582i.mo1708k0(i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: m0 */
    public final float mo1709m0(float f) {
        return this.f10582i.mo1709m0(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: p */
    public final long mo1710p(float f) {
        return this.f10582i.mo1710p(f);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: r */
    public final float mo1711r(float f) {
        return this.f10582i.mo1711r(f);
    }
}
