package p222y;

import p152i3.C2246m;
import p158k0.C2394m;
import p158k0.C2401t;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: y.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3362g extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public C2394m f11354k;

    /* JADX INFO: renamed from: l */
    public C2394m f11355l;

    /* JADX INFO: renamed from: m */
    public int f11356m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f11357n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3359d f11358o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3362g(C3359d c3359d, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f11358o = c3359d;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3362g) mo584k((C2401t) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3362g c3362g = new C3362g(this.f11358o, interfaceC2542c);
        c3362g.f11357n = obj;
        return c3362g;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[LOOP:0: B:19:0x006c->B:23:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0052 A[EDGE_INSN: B:28:0x0052->B:14:0x0052 BREAK  A[LOOP:0: B:19:0x006c->B:23:0x007b], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0060 -> B:18:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r13) {
        /*
            r12 = this;
            y.d r0 = r12.f11358o
            H.l0 r0 = r0.f11288a
            int r1 = r12.f11356m
            k0.h r2 = p158k0.EnumC2389h.f8300i
            r3 = 2
            r4 = 0
            r5 = 1
            n3.a r6 = p175n3.EnumC2577a.f8847i
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L27
            if (r1 != r3) goto L1f
            k0.m r1 = r12.f11355l
            k0.m r5 = r12.f11354k
            java.lang.Object r7 = r12.f11357n
            k0.t r7 = (p158k0.C2401t) r7
            p226y3.AbstractC3457a.m6026U(r13)
            goto L63
        L1f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L27:
            java.lang.Object r1 = r12.f11357n
            k0.t r1 = (p158k0.C2401t) r1
            p226y3.AbstractC3457a.m6026U(r13)
            goto L42
        L2f:
            p226y3.AbstractC3457a.m6026U(r13)
            java.lang.Object r13 = r12.f11357n
            r1 = r13
            k0.t r1 = (p158k0.C2401t) r1
            r12.f11357n = r1
            r12.f11356m = r5
            java.lang.Object r13 = p199t.AbstractC3141x0.m5770a(r1, r4, r2, r12)
            if (r13 != r6) goto L42
            goto L62
        L42:
            k0.m r13 = (p158k0.C2394m) r13
            Z.c r5 = new Z.c
            r7 = 0
            r5.<init>(r7)
            r0.setValue(r5)
            r5 = 0
            r7 = r1
            r1 = r5
            r5 = r13
        L52:
            if (r1 != 0) goto L88
            r12.f11357n = r7
            r12.f11354k = r5
            r12.f11355l = r1
            r12.f11356m = r3
            java.lang.Object r13 = r7.m4723b(r2, r12)
            if (r13 != r6) goto L63
        L62:
            return r6
        L63:
            k0.g r13 = (p158k0.C2388g) r13
            java.lang.Object r8 = r13.f8298a
            int r9 = r8.size()
            r10 = r4
        L6c:
            if (r10 >= r9) goto L7e
            java.lang.Object r11 = r8.get(r10)
            k0.m r11 = (p158k0.C2394m) r11
            boolean r11 = p158k0.AbstractC2400s.m4719b(r11)
            if (r11 != 0) goto L7b
            goto L52
        L7b:
            int r10 = r10 + 1
            goto L6c
        L7e:
            java.lang.Object r13 = r13.f8298a
            java.lang.Object r13 = r13.get(r4)
            r1 = r13
            k0.m r1 = (p158k0.C2394m) r1
            goto L52
        L88:
            long r1 = r1.f8309c
            long r3 = r5.f8309c
            long r1 = p107Z.C1506c.m2725g(r1, r3)
            Z.c r13 = new Z.c
            r13.<init>(r1)
            r0.setValue(r13)
            i3.m r13 = p152i3.C2246m.f7694a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p222y.C3362g.mo585n(java.lang.Object):java.lang.Object");
    }
}
