package p079R;

import p019D3.C0386g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: R.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1294l extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public int[] f4688k;

    /* JADX INFO: renamed from: l */
    public int f4689l;

    /* JADX INFO: renamed from: m */
    public int f4690m;

    /* JADX INFO: renamed from: n */
    public int f4691n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f4692o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C1295m f4693p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1294l(C1295m c1295m, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f4693p = c1295m;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C1294l) mo584k((C0386g) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C1294l c1294l = new C1294l(this.f4693p, interfaceC2542c);
        c1294l.f4692o = obj;
        return c1294l;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0084 -> B:26:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00be -> B:37:0x00bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x009a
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
            R.m r1 = r0.f4693p
            long r2 = r1.f4695i
            int r4 = r1.f4697k
            long r5 = r1.f4696j
            int r7 = r0.f4691n
            r8 = 0
            r11 = 3
            r12 = 2
            r13 = 64
            r16 = 1
            r9 = 1
            n3.a r10 = p175n3.EnumC2577a.f8847i
            if (r7 == 0) goto L50
            if (r7 == r9) goto L3f
            if (r7 == r12) goto L33
            if (r7 != r11) goto L2b
            int r1 = r0.f4689l
            java.lang.Object r5 = r0.f4692o
            D3.g r5 = (p019D3.C0386g) r5
            p226y3.AbstractC3457a.m6026U(r21)
            r18 = 0
            goto Lbf
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L33:
            int r1 = r0.f4689l
            java.lang.Object r7 = r0.f4692o
            D3.g r7 = (p019D3.C0386g) r7
            p226y3.AbstractC3457a.m6026U(r21)
            r18 = 0
            goto L98
        L3f:
            int r1 = r0.f4690m
            int r7 = r0.f4689l
            int[] r14 = r0.f4688k
            r18 = 0
            java.lang.Object r15 = r0.f4692o
            D3.g r15 = (p019D3.C0386g) r15
            p226y3.AbstractC3457a.m6026U(r21)
            int r7 = r7 + r9
            goto L60
        L50:
            r18 = 0
            p226y3.AbstractC3457a.m6026U(r21)
            java.lang.Object r7 = r0.f4692o
            r15 = r7
            D3.g r15 = (p019D3.C0386g) r15
            int[] r14 = r1.f4698l
            if (r14 == 0) goto L77
            int r1 = r14.length
            r7 = 0
        L60:
            if (r7 >= r1) goto L77
            r2 = r14[r7]
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            r0.f4692o = r15
            r0.f4688k = r14
            r0.f4689l = r7
            r0.f4690m = r1
            r0.f4691n = r9
            r15.m897b(r3, r0)
            return r10
        L77:
            int r1 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r1 == 0) goto L9b
            r7 = r15
            r1 = 0
        L7d:
            if (r1 >= r13) goto L9a
            long r14 = r16 << r1
            long r14 = r14 & r5
            int r14 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r14 == 0) goto L98
            int r4 = r4 + r1
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r4)
            r0.f4692o = r7
            r0.f4688k = r8
            r0.f4689l = r1
            r0.f4691n = r12
            r7.m897b(r2, r0)
            return r10
        L98:
            int r1 = r1 + r9
            goto L7d
        L9a:
            r15 = r7
        L9b:
            int r1 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r1 == 0) goto Lc2
            r5 = r15
            r14 = 0
        La1:
            if (r14 >= r13) goto Lc2
            long r6 = r16 << r14
            long r6 = r6 & r2
            int r1 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r1 == 0) goto Lbe
            int r1 = r14 + 64
            int r1 = r1 + r4
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            r0.f4692o = r5
            r0.f4688k = r8
            r0.f4689l = r14
            r0.f4691n = r11
            r5.m897b(r2, r0)
            return r10
        Lbe:
            r1 = r14
        Lbf:
            int r14 = r1 + 1
            goto La1
        Lc2:
            i3.m r1 = p152i3.C2246m.f7694a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p079R.C1294l.mo585n(java.lang.Object):java.lang.Object");
    }
}
