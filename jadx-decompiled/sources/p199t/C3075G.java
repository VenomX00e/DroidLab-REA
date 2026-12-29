package p199t;

import p038H3.C0770c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.G */
/* JADX INFO: loaded from: classes.dex */
public final class C3075G extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3295s f10554m;

    /* JADX INFO: renamed from: n */
    public int f10555n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f10556o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3295s f10557p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C3107g0 f10558q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3075G(C3295s c3295s, C3107g0 c3107g0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10557p = c3295s;
        this.f10558q = c3107g0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3075G) mo584k((InterfaceC3204c) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3075G c3075g = new C3075G(this.f10557p, this.f10558q, interfaceC2542c);
        c3075g.f10556o = obj;
        return c3075g;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x003f -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        InterfaceC3204c interfaceC3204c;
        C3295s c3295s;
        Object obj2;
        AbstractC3132t abstractC3132t;
        int i4 = this.f10555n;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            interfaceC3204c = (InterfaceC3204c) this.f10556o;
            c3295s = this.f10557p;
            obj2 = c3295s.f11164i;
            if (!(obj2 instanceof C3130s) || (obj2 instanceof C3124p)) {
                return C2246m.f7694a;
            }
            abstractC3132t = null;
            C3126q c3126q = obj2 instanceof C3126q ? (C3126q) obj2 : null;
            if (c3126q != null) {
                interfaceC3204c.mo64h(c3126q);
            }
            C0770c c0770c = this.f10558q.f10639B;
            if (c0770c != null) {
                this.f10556o = interfaceC3204c;
                this.f10554m = c3295s;
                this.f10555n = 1;
                obj = c0770c.mo1553r(this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (obj == enumC2577a) {
                    return enumC2577a;
                }
            }
            c3295s.f11164i = abstractC3132t;
            c3295s = this.f10557p;
            obj2 = c3295s.f11164i;
            if (obj2 instanceof C3130s) {
            }
            return C2246m.f7694a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c3295s = this.f10554m;
        interfaceC3204c = (InterfaceC3204c) this.f10556o;
        AbstractC3457a.m6026U(obj);
        abstractC3132t = (AbstractC3132t) obj;
        c3295s.f11164i = abstractC3132t;
        c3295s = this.f10557p;
        obj2 = c3295s.f11164i;
        if (obj2 instanceof C3130s) {
        }
        return C2246m.f7694a;
    }
}
