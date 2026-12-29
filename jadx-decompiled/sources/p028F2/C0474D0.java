package p028F2;

import p029F3.InterfaceC0620v;
import p035H.C0726i0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: F2.D0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0474D0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2224m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0726i0 f2225n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474D0(C0726i0 c0726i0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2225n = c0726i0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0474D0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0474D0(this.f2225n, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:0x002e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002c -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.f2224m
            H.i0 r1 = r5.f2225n
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 != r2) goto Ld
            p226y3.AbstractC3457a.m6026U(r6)
            goto L2f
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            p226y3.AbstractC3457a.m6026U(r6)
        L18:
            int r6 = p028F2.AbstractC0476E0.f2232e
            int r6 = r1.m1412g()
            r0 = 12
            if (r6 >= r0) goto L3a
            r5.f2224m = r2
            r3 = 50
            java.lang.Object r6 = p029F3.AbstractC0624y.m1204g(r3, r5)
            n3.a r0 = p175n3.EnumC2577a.f8847i
            if (r6 != r0) goto L2f
            return r0
        L2f:
            int r6 = p028F2.AbstractC0476E0.f2232e
            int r6 = r1.m1412g()
            int r6 = r6 + r2
            r1.m1413h(r6)
            goto L18
        L3a:
            i3.m r6 = p152i3.C2246m.f7694a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p028F2.C0474D0.mo585n(java.lang.Object):java.lang.Object");
    }
}
