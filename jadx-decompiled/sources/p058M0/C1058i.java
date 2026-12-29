package p058M0;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: M0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1058i extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3941m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3942n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C1071v f3943o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1058i(C1071v c1071v, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3943o = c1071v;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C1058i) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C1058i c1058i = new C1058i(this.f3943o, interfaceC2542c);
        c1058i.f3942n = obj;
        return c1058i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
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
            int r0 = r7.f3941m
            r1 = 1
            if (r0 == 0) goto L17
            if (r0 != r1) goto Lf
            java.lang.Object r0 = r7.f3942n
            F3.v r0 = (p029F3.InterfaceC0620v) r0
            p226y3.AbstractC3457a.m6026U(r8)
            goto L48
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            p226y3.AbstractC3457a.m6026U(r8)
            java.lang.Object r8 = r7.f3942n
            F3.v r8 = (p029F3.InterfaceC0620v) r8
            r0 = r8
        L1f:
            boolean r8 = p029F3.AbstractC0624y.m1213p(r0)
            if (r8 == 0) goto L68
            M0.h r8 = p058M0.C1057h.f3935k
            r7.f3942n = r0
            r7.f3941m = r1
            m3.h r2 = r7.f9069j
            p216w3.AbstractC3284h.m5895b(r2)
            r0.k0 r3 = p191r0.C2961k0.f10137i
            m3.f r3 = r2.mo1163s(r3)
            if (r3 != 0) goto L62
            p216w3.AbstractC3284h.m5895b(r2)
            H.a0 r2 = p035H.C0713d.m1364B(r2)
            java.lang.Object r8 = r2.mo1285g(r8, r7)
            n3.a r2 = p175n3.EnumC2577a.f8847i
            if (r8 != r2) goto L48
            return r2
        L48:
            M0.v r8 = r7.f3943o
            int[] r2 = r8.f3977I
            r3 = 0
            r4 = r2[r3]
            r5 = r2[r1]
            android.view.View r6 = r8.f3981t
            r6.getLocationOnScreen(r2)
            r3 = r2[r3]
            if (r4 != r3) goto L5e
            r2 = r2[r1]
            if (r5 == r2) goto L1f
        L5e:
            r8.m1944j()
            goto L1f
        L62:
            java.lang.ClassCastException r8 = new java.lang.ClassCastException
            r8.<init>()
            throw r8
        L68:
            i3.m r8 = p152i3.C2246m.f7694a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p058M0.C1058i.mo585n(java.lang.Object):java.lang.Object");
    }
}
