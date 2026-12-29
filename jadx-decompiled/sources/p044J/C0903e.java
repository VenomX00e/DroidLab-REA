package p044J;

import p019D3.C0386g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: J.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0903e extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public Object[] f3520k;

    /* JADX INFO: renamed from: l */
    public long[] f3521l;

    /* JADX INFO: renamed from: m */
    public int f3522m;

    /* JADX INFO: renamed from: n */
    public int f3523n;

    /* JADX INFO: renamed from: o */
    public int f3524o;

    /* JADX INFO: renamed from: p */
    public int f3525p;

    /* JADX INFO: renamed from: q */
    public long f3526q;

    /* JADX INFO: renamed from: r */
    public int f3527r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3528s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0904f f3529t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0903e(C0904f c0904f, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f3529t = c0904f;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0903e) mo584k((C0386g) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0903e c0903e = new C0903e(this.f3529t, interfaceC2542c);
        c0903e.f3528s = obj;
        return c0903e;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:22:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0069 -> B:19:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            int r1 = r0.f3527r
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 != r4) goto L22
            int r1 = r0.f3525p
            int r5 = r0.f3524o
            long r6 = r0.f3526q
            int r8 = r0.f3523n
            int r9 = r0.f3522m
            long[] r10 = r0.f3521l
            java.lang.Object[] r11 = r0.f3520k
            java.lang.Object r12 = r0.f3528s
            D3.g r12 = (p019D3.C0386g) r12
            p226y3.AbstractC3457a.m6026U(r20)
            goto L88
        L22:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2a:
            p226y3.AbstractC3457a.m6026U(r20)
            java.lang.Object r1 = r0.f3528s
            D3.g r1 = (p019D3.C0386g) r1
            J.f r5 = r0.f3529t
            o.D r5 = r5.f3530i
            java.lang.Object[] r6 = r5.f8878b
            long[] r5 = r5.f8877a
            int r7 = r5.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L96
            r8 = r2
        L3f:
            r9 = r5[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L91
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            int r11 = 8 - r11
            r12 = r1
            r1 = r2
            r17 = r9
            r10 = r5
            r9 = r7
            r5 = r11
            r11 = r6
            r6 = r17
        L60:
            if (r1 >= r5) goto L8b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r6
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L88
            int r2 = r8 << 3
            int r2 = r2 + r1
            r2 = r11[r2]
            r0.f3528s = r12
            r0.f3520k = r11
            r0.f3521l = r10
            r0.f3522m = r9
            r0.f3523n = r8
            r0.f3526q = r6
            r0.f3524o = r5
            r0.f3525p = r1
            r0.f3527r = r4
            r12.m897b(r2, r0)
            n3.a r1 = p175n3.EnumC2577a.f8847i
            return r1
        L88:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L60
        L8b:
            if (r5 != r3) goto L96
            r7 = r9
            r5 = r10
            r6 = r11
            r1 = r12
        L91:
            if (r8 == r7) goto L96
            int r8 = r8 + 1
            goto L3f
        L96:
            i3.m r1 = p152i3.C2246m.f7694a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p044J.C0903e.mo585n(java.lang.Object):java.lang.Object");
    }
}
