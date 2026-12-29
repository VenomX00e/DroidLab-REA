package p190r;

import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3292p;

/* JADX INFO: renamed from: r.H */
/* JADX INFO: loaded from: classes.dex */
public final class C2830H extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3292p f9649m;

    /* JADX INFO: renamed from: n */
    public int f9650n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f9651o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f9652p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C2831I f9653q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2830H(InterfaceC0717e0 interfaceC0717e0, C2831I c2831i, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9652p = interfaceC0717e0;
        this.f9653q = c2831i;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C2830H) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2830H c2830h = new C2830H(this.f9652p, this.f9653q, interfaceC2542c);
        c2830h.f9651o = obj;
        return c2830h;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e A[PHI: r8 r9
      0x003e: PHI (r8v2 w3.p) = (r8v0 w3.p), (r8v1 w3.p), (r8v1 w3.p), (r8v4 w3.p) binds: [B:10:0x002c, B:17:0x006e, B:19:0x0091, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r9v2 F3.v) = (r9v0 F3.v), (r9v1 F3.v), (r9v1 F3.v), (r9v4 F3.v) binds: [B:10:0x002c, B:17:0x006e, B:19:0x0091, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[PHI: r8 r9
      0x0069: PHI (r8v1 w3.p) = (r8v2 w3.p), (r8v3 w3.p) binds: [B:14:0x0066, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r9v1 F3.v) = (r9v2 F3.v), (r9v3 F3.v) binds: [B:14:0x0066, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006e -> B:11:0x003e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0091 -> B:11:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.f9650n
            r1 = 1
            r2 = 2
            n3.a r3 = p175n3.EnumC2577a.f8847i
            if (r0 == 0) goto L2c
            if (r0 == r1) goto L20
            if (r0 != r2) goto L18
            w3.p r0 = r11.f9649m
            java.lang.Object r4 = r11.f9651o
            F3.v r4 = (p029F3.InterfaceC0620v) r4
            p226y3.AbstractC3457a.m6026U(r12)
            r8 = r0
            r9 = r4
            goto L3e
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L20:
            w3.p r0 = r11.f9649m
            java.lang.Object r4 = r11.f9651o
            F3.v r4 = (p029F3.InterfaceC0620v) r4
            p226y3.AbstractC3457a.m6026U(r12)
            r8 = r0
            r9 = r4
            goto L69
        L2c:
            p226y3.AbstractC3457a.m6026U(r12)
            java.lang.Object r12 = r11.f9651o
            F3.v r12 = (p029F3.InterfaceC0620v) r12
            w3.p r0 = new w3.p
            r0.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r0.f11161i = r4
            r9 = r12
            r8 = r0
        L3e:
            r.F r5 = new r.F
            r.I r7 = r11.f9653q
            r10 = 0
            H.e0 r6 = r11.f9652p
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f9651o = r9
            r11.f9649m = r8
            r11.f9650n = r1
            m3.h r12 = r11.getContext()
            r0.k0 r0 = p191r0.C2961k0.f10137i
            m3.f r12 = r12.mo1163s(r0)
            if (r12 != 0) goto L94
            m3.h r12 = r11.getContext()
            H.a0 r12 = p035H.C0713d.m1364B(r12)
            java.lang.Object r12 = r12.mo1285g(r5, r11)
            if (r12 != r3) goto L69
            goto L93
        L69:
            float r12 = r8.f11161i
            r0 = 0
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r12 != 0) goto L3e
            C.g r12 = new C.g
            r0 = 25
            r12.<init>(r0, r9)
            H.Y0 r0 = new H.Y0
            r4 = 0
            r0.<init>(r12, r4)
            A2.c r12 = new A2.c
            r12.<init>(r0)
            r.G r0 = new r.G
            r0.<init>(r2, r4)
            r11.f9651o = r9
            r11.f9649m = r8
            r11.f9650n = r2
            java.lang.Object r12 = p043I3.AbstractC0860G.m1665g(r12, r0, r11)
            if (r12 != r3) goto L3e
        L93:
            return r3
        L94:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p190r.C2830H.mo585n(java.lang.Object):java.lang.Object");
    }
}
