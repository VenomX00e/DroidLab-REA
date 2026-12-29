package p217x;

import p087T.InterfaceC1362j;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.C2549j;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: x.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3311d implements InterfaceC1362j {

    /* JADX INFO: renamed from: a */
    public boolean f11205a;

    /* JADX INFO: renamed from: b */
    public C2549j f11206b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m5921e(AbstractC2666c abstractC2666c) {
        C3310c c3310c;
        C2549j c2549j;
        if (abstractC2666c instanceof C3310c) {
            c3310c = (C3310c) abstractC2666c;
            int i4 = c3310c.f11204o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3310c.f11204o = i4 - Integer.MIN_VALUE;
            } else {
                c3310c = new C3310c(this, abstractC2666c);
            }
        } else {
            c3310c = new C3310c(this, abstractC2666c);
        }
        Object obj = c3310c.f11202m;
        int i5 = c3310c.f11204o;
        C2246m c2246m = C2246m.f7694a;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (!this.f11205a) {
                C2549j c2549j2 = this.f11206b;
                c3310c.f11201l = c2549j2;
                c3310c.f11204o = 1;
                C2549j c2549j3 = new C2549j(AbstractC2350m.m4589r(c3310c), EnumC2577a.f8848j);
                this.f11206b = c2549j3;
                Object objM4957a = c2549j3.m4957a();
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM4957a == enumC2577a) {
                    return enumC2577a;
                }
                c2549j = c2549j2;
            }
            return c2246m;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c2549j = c3310c.f11201l;
        AbstractC3457a.m6026U(obj);
        if (c2549j != null) {
            c2549j.resumeWith(c2246m);
        }
        return c2246m;
    }
}
