package p150i1;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import p023E2.C0417j;
import p065N3.C1112c;
import p065N3.InterfaceC1110a;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.C3291o;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2208l extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public Object f7610m;

    /* JADX INFO: renamed from: n */
    public Serializable f7611n;

    /* JADX INFO: renamed from: o */
    public Object f7612o;

    /* JADX INFO: renamed from: p */
    public Object f7613p;

    /* JADX INFO: renamed from: q */
    public Iterator f7614q;

    /* JADX INFO: renamed from: r */
    public int f7615r;

    /* JADX INFO: renamed from: s */
    public int f7616s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C2173L f7617t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ C0417j f7618u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2208l(C2173L c2173l, C0417j c0417j, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f7617t = c2173l;
        this.f7618u = c0417j;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        return new C2208l(this.f7617t, this.f7618u, (InterfaceC2542c) obj).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a1->B:50:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0102, code lost:
    
        if (r14 == r8) goto L39;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        InterfaceC1110a c1112c;
        C3291o c3291o;
        C3295s c3295s;
        C3295s c3295s2;
        Iterator it;
        InterfaceC1110a interfaceC1110a;
        C3291o c3291o2;
        C3295s c3295s3;
        C2207k c2207k;
        C1112c c1112c2;
        C3295s c3295s4;
        C3291o c3291o3;
        InterfaceC3206e interfaceC3206e;
        InterfaceC1110a interfaceC1110a2;
        Object obj2;
        int iHashCode;
        int i4;
        int i5 = this.f7616s;
        C0417j c0417j = this.f7618u;
        C2173L c2173l = this.f7617t;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c1112c = new C1112c();
            c3291o = new C3291o();
            c3295s = new C3295s();
            this.f7610m = c1112c;
            this.f7611n = c3291o;
            this.f7612o = c3295s;
            this.f7613p = c3295s;
            this.f7616s = 1;
            obj = C2173L.m4381e(c2173l, true, this);
            if (obj != enumC2577a) {
                c3295s2 = c3295s;
            }
            return enumC2577a;
        }
        if (i5 == 1) {
            c3295s = (C3295s) this.f7613p;
            c3295s2 = (C3295s) this.f7612o;
            c3291o = (C3291o) this.f7611n;
            c1112c = (InterfaceC1110a) this.f7610m;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i5 == 2) {
                it = this.f7614q;
                c2207k = (C2207k) this.f7613p;
                c3295s3 = (C3295s) this.f7612o;
                c3291o2 = (C3291o) this.f7611n;
                interfaceC1110a = (InterfaceC1110a) this.f7610m;
                AbstractC3457a.m6026U(obj);
                while (it.hasNext()) {
                    interfaceC3206e = (InterfaceC3206e) it.next();
                    this.f7610m = interfaceC1110a;
                    this.f7611n = c3291o2;
                    this.f7612o = c3295s3;
                    this.f7613p = c2207k;
                    this.f7614q = it;
                    this.f7616s = 2;
                    if (interfaceC3206e.mo63f(c2207k, this) == enumC2577a) {
                        return enumC2577a;
                    }
                }
                c3295s2 = c3295s3;
                c3291o = c3291o2;
                c1112c = interfaceC1110a;
                c0417j.f2043i = null;
                this.f7610m = c3291o;
                this.f7611n = c3295s2;
                this.f7612o = c1112c;
                this.f7613p = null;
                this.f7614q = null;
                this.f7616s = 3;
                c1112c2 = (C1112c) c1112c;
                if (c1112c2.m1999c(this) != enumC2577a) {
                    c3295s4 = c3295s2;
                    c3291o3 = c3291o;
                    interfaceC1110a2 = c1112c2;
                    c3291o3.f11160i = true;
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    obj2 = c3295s4.f11164i;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    i4 = iHashCode;
                    C2196e0 c2196e0M4382f = c2173l.m4382f();
                    this.f7610m = obj2;
                    this.f7611n = null;
                    this.f7612o = null;
                    this.f7615r = i4;
                    this.f7616s = 4;
                    obj = c2196e0M4382f.m4392a();
                }
                return enumC2577a;
            }
            if (i5 == 3) {
                InterfaceC1110a interfaceC1110a3 = (InterfaceC1110a) this.f7612o;
                c3295s4 = (C3295s) this.f7611n;
                c3291o3 = (C3291o) this.f7610m;
                AbstractC3457a.m6026U(obj);
                interfaceC1110a2 = interfaceC1110a3;
                try {
                    c3291o3.f11160i = true;
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    obj2 = c3295s4.f11164i;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    i4 = iHashCode;
                    C2196e0 c2196e0M4382f2 = c2173l.m4382f();
                    this.f7610m = obj2;
                    this.f7611n = null;
                    this.f7612o = null;
                    this.f7615r = i4;
                    this.f7616s = 4;
                    obj = c2196e0M4382f2.m4392a();
                } catch (Throwable th) {
                    ((C1112c) interfaceC1110a2).m2001e(null);
                    throw th;
                }
            } else {
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = this.f7615r;
                obj2 = this.f7610m;
                AbstractC3457a.m6026U(obj);
            }
        }
        return new C2191c(i4, ((Number) obj).intValue(), obj2);
        c3295s.f11164i = ((C2191c) obj).f7564b;
        C2207k c2207k2 = new C2207k(c1112c, c3291o, c3295s2, c2173l);
        List list = (List) c0417j.f2043i;
        if (list != null) {
            it = list.iterator();
            interfaceC1110a = c1112c;
            c3291o2 = c3291o;
            c3295s3 = c3295s2;
            c2207k = c2207k2;
            while (it.hasNext()) {
                interfaceC3206e = (InterfaceC3206e) it.next();
                this.f7610m = interfaceC1110a;
                this.f7611n = c3291o2;
                this.f7612o = c3295s3;
                this.f7613p = c2207k;
                this.f7614q = it;
                this.f7616s = 2;
                if (interfaceC3206e.mo63f(c2207k, this) == enumC2577a) {
                }
            }
            c3295s2 = c3295s3;
            c3291o = c3291o2;
            c1112c = interfaceC1110a;
            c0417j.f2043i = null;
            this.f7610m = c3291o;
            this.f7611n = c3295s2;
            this.f7612o = c1112c;
            this.f7613p = null;
            this.f7614q = null;
            this.f7616s = 3;
            c1112c2 = (C1112c) c1112c;
            if (c1112c2.m1999c(this) != enumC2577a) {
                c3295s4 = c3295s2;
                c3291o3 = c3291o;
                interfaceC1110a2 = c1112c2;
                c3291o3.f11160i = true;
                ((C1112c) interfaceC1110a2).m2001e(null);
                obj2 = c3295s4.f11164i;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                i4 = iHashCode;
                C2196e0 c2196e0M4382f3 = c2173l.m4382f();
                this.f7610m = obj2;
                this.f7611n = null;
                this.f7612o = null;
                this.f7615r = i4;
                this.f7616s = 4;
                obj = c2196e0M4382f3.m4392a();
            }
        } else {
            c0417j.f2043i = null;
            this.f7610m = c3291o;
            this.f7611n = c3295s2;
            this.f7612o = c1112c;
            this.f7613p = null;
            this.f7614q = null;
            this.f7616s = 3;
            c1112c2 = (C1112c) c1112c;
            if (c1112c2.m1999c(this) != enumC2577a) {
                c3295s4 = c3295s2;
                c3291o3 = c3291o;
                interfaceC1110a2 = c1112c2;
                c3291o3.f11160i = true;
                ((C1112c) interfaceC1110a2).m2001e(null);
                obj2 = c3295s4.f11164i;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                i4 = iHashCode;
                C2196e0 c2196e0M4382f4 = c2173l.m4382f();
                this.f7610m = obj2;
                this.f7611n = null;
                this.f7612o = null;
                this.f7615r = i4;
                this.f7616s = 4;
                obj = c2196e0M4382f4.m4392a();
            }
        }
        return enumC2577a;
    }
}
