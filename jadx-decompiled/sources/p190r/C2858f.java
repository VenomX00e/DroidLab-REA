package p190r;

import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p038H3.C0769b;
import p038H3.InterfaceC0774g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: r.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2858f extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C0769b f9773m;

    /* JADX INFO: renamed from: n */
    public int f9774n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f9775o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0774g f9776p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C2852c f9777q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC0717e0 f9778r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC0717e0 f9779s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2858f(InterfaceC0774g interfaceC0774g, C2852c c2852c, InterfaceC0717e0 interfaceC0717e0, InterfaceC0717e0 interfaceC0717e1, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9776p = interfaceC0774g;
        this.f9777q = c2852c;
        this.f9778r = interfaceC0717e0;
        this.f9779s = interfaceC0717e1;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2858f) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2858f c2858f = new C2858f(this.f9776p, this.f9777q, this.f9778r, this.f9779s, interfaceC2542c);
        c2858f.f9775o = obj;
        return c2858f;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r14) {
        /*
            r13 = this;
            int r0 = r13.f9774n
            H3.g r1 = r13.f9776p
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 != r2) goto L13
            H3.b r0 = r13.f9773m
            java.lang.Object r3 = r13.f9775o
            F3.v r3 = (p029F3.InterfaceC0620v) r3
            p226y3.AbstractC3457a.m6026U(r14)
            goto L36
        L13:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1b:
            p226y3.AbstractC3457a.m6026U(r14)
            java.lang.Object r14 = r13.f9775o
            F3.v r14 = (p029F3.InterfaceC0620v) r14
            H3.b r0 = r1.iterator()
            r3 = r14
        L27:
            r13.f9775o = r3
            r13.f9773m = r0
            r13.f9774n = r2
            java.lang.Object r14 = r0.m1528b(r13)
            n3.a r4 = p175n3.EnumC2577a.f8847i
            if (r14 != r4) goto L36
            return r4
        L36:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L63
            java.lang.Object r14 = r0.m1529c()
            java.lang.Object r4 = r1.mo1551p()
            boolean r5 = r4 instanceof p038H3.C0776i
            r6 = 0
            if (r5 != 0) goto L4c
            goto L4d
        L4c:
            r4 = r6
        L4d:
            if (r4 != 0) goto L51
            r8 = r14
            goto L52
        L51:
            r8 = r4
        L52:
            r.e r7 = new r.e
            H.e0 r11 = r13.f9779s
            r12 = 0
            r.c r9 = r13.f9777q
            H.e0 r10 = r13.f9778r
            r7.<init>(r8, r9, r10, r11, r12)
            r14 = 3
            p029F3.AbstractC0624y.m1215r(r3, r6, r7, r14)
            goto L27
        L63:
            i3.m r14 = p152i3.C2246m.f7694a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p190r.C2858f.mo585n(java.lang.Object):java.lang.Object");
    }
}
