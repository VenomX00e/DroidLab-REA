package p176o;

import p019D3.C0384e;
import p019D3.C0386g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: o.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2583B extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public C0384e f8863k;

    /* JADX INFO: renamed from: l */
    public C2585D f8864l;

    /* JADX INFO: renamed from: m */
    public long[] f8865m;

    /* JADX INFO: renamed from: n */
    public int f8866n;

    /* JADX INFO: renamed from: o */
    public int f8867o;

    /* JADX INFO: renamed from: p */
    public int f8868p;

    /* JADX INFO: renamed from: q */
    public int f8869q;

    /* JADX INFO: renamed from: r */
    public long f8870r;

    /* JADX INFO: renamed from: s */
    public int f8871s;

    /* JADX INFO: renamed from: t */
    public /* synthetic */ Object f8872t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ C2585D f8873u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ C0384e f8874v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2583B(C2585D c2585d, C0384e c0384e, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f8873u = c2585d;
        this.f8874v = c0384e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2583B) mo584k((C0386g) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2583B c2583b = new C2583B(this.f8873u, this.f8874v, interfaceC2542c);
        c2583b.f8872t = obj;
        return c2583b;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:22:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:14:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:19:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.f8871s
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2d
            if (r1 != r4) goto L25
            int r1 = r0.f8869q
            int r5 = r0.f8868p
            long r6 = r0.f8870r
            int r8 = r0.f8867o
            int r9 = r0.f8866n
            long[] r10 = r0.f8865m
            o.D r11 = r0.f8864l
            D3.e r12 = r0.f8863k
            java.lang.Object r13 = r0.f8872t
            D3.g r13 = (p019D3.C0386g) r13
            p226y3.AbstractC3457a.m6026U(r21)
            goto L91
        L25:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2d:
            p226y3.AbstractC3457a.m6026U(r21)
            java.lang.Object r1 = r0.f8872t
            D3.g r1 = (p019D3.C0386g) r1
            o.D r5 = r0.f8873u
            long[] r6 = r5.f8877a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La1
            D3.e r8 = r0.f8874v
            r9 = r2
        L40:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9c
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L63:
            if (r1 >= r5) goto L94
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L91
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.f1906k = r2
            java.lang.Object[] r3 = r11.f8878b
            r2 = r3[r2]
            r0.f8872t = r13
            r0.f8863k = r12
            r0.f8864l = r11
            r0.f8865m = r10
            r0.f8866n = r9
            r0.f8867o = r8
            r0.f8870r = r6
            r0.f8868p = r5
            r0.f8869q = r1
            r0.f8871s = r4
            r13.m897b(r2, r0)
            n3.a r1 = p175n3.EnumC2577a.f8847i
            return r1
        L91:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L63
        L94:
            if (r5 != r3) goto La1
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9c:
            if (r9 == r7) goto La1
            int r9 = r9 + 1
            goto L40
        La1:
            i3.m r1 = p152i3.C2246m.f7694a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p176o.C2583B.mo585n(java.lang.Object):java.lang.Object");
    }
}
