package p150i1;

import java.io.Serializable;
import p029F3.AbstractC0624y;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3293q;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.E */
/* JADX INFO: loaded from: classes.dex */
public final class C2166E extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f7469m = 1;

    /* JADX INFO: renamed from: n */
    public int f7470n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2173L f7471o;

    /* JADX INFO: renamed from: p */
    public Object f7472p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f7473q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Serializable f7474r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2166E(C2173L c2173l, InterfaceC2547h interfaceC2547h, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f7471o = c2173l;
        this.f7473q = interfaceC2547h;
        this.f7474r = (AbstractC2672i) interfaceC3206e;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [o3.i, v3.e] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        InterfaceC2542c interfaceC2542c = (InterfaceC2542c) obj;
        switch (this.f7469m) {
            case 0:
                return new C2166E((C3295s) this.f7473q, this.f7471o, (C3293q) this.f7474r, interfaceC2542c).mo585n(C2246m.f7694a);
            default:
                return new C2166E(this.f7471o, (InterfaceC2547h) this.f7473q, (InterfaceC3206e) this.f7474r, interfaceC2542c).mo585n(C2246m.f7694a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v3, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        C3295s c3295s;
        C3293q c3293q;
        C2191c c2191c;
        Object obj2;
        int iHashCode;
        switch (this.f7469m) {
            case 0:
                C3293q c3293q2 = (C3293q) this.f7474r;
                C3295s c3295s2 = (C3295s) this.f7473q;
                int i4 = this.f7470n;
                C2173L c2173l = this.f7471o;
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            c3295s = (C3295s) ((Serializable) this.f7472p);
                            AbstractC3457a.m6026U(obj);
                        } else {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c3293q2 = (C3293q) ((Serializable) this.f7472p);
                                AbstractC3457a.m6026U(obj);
                                c3293q2.f11162i = ((Number) obj).intValue();
                                return C2246m.f7694a;
                            }
                            c3293q = (C3293q) ((Serializable) this.f7472p);
                            AbstractC3457a.m6026U(obj);
                        }
                        c3293q.f11162i = ((Number) obj).intValue();
                        return C2246m.f7694a;
                    }
                    AbstractC3457a.m6026U(obj);
                    this.f7472p = c3295s2;
                    this.f7470n = 1;
                    obj = c2173l.m4384h(this);
                    if (obj == enumC2577a) {
                        return enumC2577a;
                    }
                    c3295s = c3295s2;
                    c3295s.f11164i = obj;
                    C2196e0 c2196e0M4382f = c2173l.m4382f();
                    this.f7472p = c3293q2;
                    this.f7470n = 2;
                    obj = c2196e0M4382f.m4392a();
                    if (obj == enumC2577a) {
                        return enumC2577a;
                    }
                    c3293q = c3293q2;
                    c3293q.f11162i = ((Number) obj).intValue();
                    return C2246m.f7694a;
                } catch (C2189b unused) {
                    Object obj3 = c3295s2.f11164i;
                    this.f7472p = c3293q2;
                    this.f7470n = 3;
                    obj = c2173l.m4386j(obj3, true, this);
                    if (obj == enumC2577a) {
                        return enumC2577a;
                    }
                }
            default:
                int i5 = this.f7470n;
                C2173L c2173l2 = this.f7471o;
                EnumC2577a enumC2577a2 = EnumC2577a.f8847i;
                if (i5 != 0) {
                    if (i5 == 1) {
                        AbstractC3457a.m6026U(obj);
                    } else {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj4 = this.f7472p;
                            AbstractC3457a.m6026U(obj);
                            return obj4;
                        }
                        c2191c = (C2191c) this.f7472p;
                        AbstractC3457a.m6026U(obj);
                    }
                    obj2 = c2191c.f7564b;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    if (iHashCode == c2191c.f7565c) {
                        throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    }
                    if (!AbstractC3284h.m5894a(c2191c.f7564b, obj)) {
                        this.f7472p = obj;
                        this.f7470n = 3;
                        if (c2173l2.m4386j(obj, true, this) == enumC2577a2) {
                            return enumC2577a2;
                        }
                    }
                    return obj;
                }
                AbstractC3457a.m6026U(obj);
                this.f7470n = 1;
                obj = C2173L.m4381e(c2173l2, true, this);
                if (obj == enumC2577a2) {
                    return enumC2577a2;
                }
                c2191c = (C2191c) obj;
                InterfaceC2547h interfaceC2547h = (InterfaceC2547h) this.f7473q;
                C2168G c2168g = new C2168G((AbstractC2672i) this.f7474r, c2191c, null);
                this.f7472p = c2191c;
                this.f7470n = 2;
                obj = AbstractC0624y.m1196A(interfaceC2547h, c2168g, this);
                if (obj == enumC2577a2) {
                    return enumC2577a2;
                }
                obj2 = c2191c.f7564b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == c2191c.f7565c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!AbstractC3284h.m5894a(c2191c.f7564b, obj)) {
                    this.f7472p = obj;
                    this.f7470n = 3;
                    if (c2173l2.m4386j(obj, true, this) == enumC2577a2) {
                        return enumC2577a2;
                    }
                }
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2166E(C3295s c3295s, C2173L c2173l, C3293q c3293q, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f7473q = c3295s;
        this.f7471o = c2173l;
        this.f7474r = c3293q;
    }
}
