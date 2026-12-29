package p195s;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p199t.C3083O;
import p207v.C3182g;
import p207v.C3183h;
import p207v.C3184i;
import p207v.C3185j;
import p207v.InterfaceC3181f;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3037d extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public boolean f10410m;

    /* JADX INFO: renamed from: n */
    public int f10411n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f10412o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3083O f10413p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f10414q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C3182g f10415r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3055v f10416s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3037d(C3083O c3083o, long j4, C3182g c3182g, C3055v c3055v, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10413p = c3083o;
        this.f10414q = j4;
        this.f10415r = c3182g;
        this.f10416s = c3055v;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3037d) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3037d c3037d = new C3037d(this.f10413p, this.f10414q, this.f10415r, this.f10416s, interfaceC2542c);
        c3037d.f10412o = obj;
        return c3037d;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
    
        if (r13.m5808a(r1, r17) == r9) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cd, code lost:
    
        if (r13.m5808a(r1, r17) == r9) goto L43;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        EnumC2577a enumC2577a;
        InterfaceC0574W interfaceC0574WM1215r;
        Object objM5750d;
        boolean z4;
        C3184i c3184i;
        C3185j c3185j;
        C3185j c3185j2;
        int i4 = this.f10411n;
        C3055v c3055v = this.f10416s;
        C2246m c2246m = C2246m.f7694a;
        C3182g c3182g = this.f10415r;
        EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            enumC2577a = enumC2577a2;
            interfaceC0574WM1215r = AbstractC0624y.m1215r((InterfaceC0620v) this.f10412o, null, new C3036c(c3055v, this.f10414q, this.f10415r, null), 3);
            this.f10412o = interfaceC0574WM1215r;
            this.f10411n = 1;
            objM5750d = this.f10413p.m5750d(this);
            if (objM5750d != enumC2577a) {
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            interfaceC0574WM1215r = (InterfaceC0574W) this.f10412o;
            AbstractC3457a.m6026U(obj);
            enumC2577a = enumC2577a2;
            objM5750d = obj;
        } else if (i4 == 2) {
            z4 = this.f10410m;
            AbstractC3457a.m6026U(obj);
            enumC2577a = enumC2577a2;
            if (z4) {
                c3184i = new C3184i();
                c3185j = new C3185j();
                this.f10412o = c3185j;
                this.f10411n = 3;
                if (c3182g.m5808a(c3184i, this) != enumC2577a) {
                    c3185j2 = c3185j;
                    this.f10412o = null;
                    this.f10411n = 4;
                }
                return enumC2577a;
            }
        } else if (i4 == 3) {
            c3185j2 = (C3185j) this.f10412o;
            AbstractC3457a.m6026U(obj);
            enumC2577a = enumC2577a2;
            this.f10412o = null;
            this.f10411n = 4;
        } else {
            if (i4 != 4 && i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        c3055v.f10490F = null;
        return c2246m;
        boolean zBooleanValue = ((Boolean) objM5750d).booleanValue();
        if (!interfaceC0574WM1215r.mo1113b()) {
            if (c3055v.f10490F != null) {
                InterfaceC3181f c3185j3 = zBooleanValue ? new C3185j() : new C3183h();
                this.f10412o = null;
                this.f10411n = 5;
            }
            c3055v.f10490F = null;
            return c2246m;
        }
        this.f10412o = null;
        this.f10410m = zBooleanValue;
        this.f10411n = 2;
        interfaceC0574WM1215r.mo1112a(null);
        Object objMo1118w = interfaceC0574WM1215r.mo1118w(this);
        if (objMo1118w != enumC2577a) {
            objMo1118w = c2246m;
        }
        if (objMo1118w != enumC2577a) {
            z4 = zBooleanValue;
            if (z4) {
                c3184i = new C3184i();
                c3185j = new C3185j();
                this.f10412o = c3185j;
                this.f10411n = 3;
                if (c3182g.m5808a(c3184i, this) != enumC2577a) {
                    c3185j2 = c3185j;
                    this.f10412o = null;
                    this.f10411n = 4;
                }
            }
            c3055v.f10490F = null;
            return c2246m;
        }
        return enumC2577a;
    }
}
