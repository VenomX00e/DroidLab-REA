package p028F2;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.C2852c;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: F2.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0522k0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2403m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2404n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2852c f2405o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2852c f2406p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0522k0(C2852c c2852c, C2852c c2852c2, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2405o = c2852c;
        this.f2406p = c2852c2;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C0522k0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0522k0 c0522k0 = new C0522k0(this.f2405o, this.f2406p, interfaceC2542c);
        c0522k0.f2404n = obj;
        return c0522k0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0059 -> B:11:0x0020). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f2404n
            F3.v r0 = (p029F3.InterfaceC0620v) r0
            int r1 = r7.f2403m
            r2 = 2
            r3 = 1
            n3.a r4 = p175n3.EnumC2577a.f8847i
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            goto L1d
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            p226y3.AbstractC3457a.m6026U(r8)
            goto L2e
        L1d:
            p226y3.AbstractC3457a.m6026U(r8)
        L20:
            r7.f2404n = r0
            r7.f2403m = r3
            r5 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r8 = p029F3.AbstractC0624y.m1204g(r5, r7)
            if (r8 != r4) goto L2e
            goto L5b
        L2e:
            F2.j0 r8 = new F2.j0
            r.c r1 = r7.f2406p
            r5 = 0
            r8.<init>(r1, r5)
            r1 = 3
            p029F3.AbstractC0624y.m1215r(r0, r5, r8, r1)
            r8 = 7
            z3.a r1 = p231z3.AbstractC3500d.f11821i
            r6 = -6
            int r8 = r1.mo37f(r6, r8)
            float r8 = (float) r8
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r8)
            r8 = 4000(0xfa0, float:5.605E-42)
            r6 = 6
            r.k0 r8 = p190r.AbstractC2854d.m5487n(r8, r6, r5)
            r7.f2404n = r0
            r7.f2403m = r2
            r.c r5 = r7.f2405o
            java.lang.Object r8 = p190r.C2852c.m5468b(r5, r1, r8, r7)
            if (r8 != r4) goto L20
        L5b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p028F2.C0522k0.mo585n(java.lang.Object):java.lang.Object");
    }
}
