package p028F2;

import android.content.Context;
import p152i3.C2246m;
import p158k0.C2401t;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3206e;
import p216w3.C3294r;

/* JADX INFO: renamed from: F2.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0524l0 extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public int f2410k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f2411l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3294r f2412m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f2413n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Context f2414o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0524l0(C3294r c3294r, boolean z4, Context context, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f2412m = c3294r;
        this.f2413n = z4;
        this.f2414o = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C0524l0) mo584k((C2401t) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0524l0 c0524l0 = new C0524l0(this.f2412m, this.f2413n, this.f2414o, interfaceC2542c);
        c0524l0.f2411l = obj;
        return c0524l0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:12:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x004e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f2411l
            k0.t r0 = (p158k0.C2401t) r0
            int r1 = r9.f2410k
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p226y3.AbstractC3457a.m6026U(r10)
            goto L29
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L17:
            p226y3.AbstractC3457a.m6026U(r10)
        L1a:
            r9.f2411l = r0
            r9.f2410k = r2
            k0.h r10 = p158k0.EnumC2389h.f8300i
            java.lang.Object r10 = r0.m4723b(r10, r9)
            n3.a r1 = p175n3.EnumC2577a.f8847i
            if (r10 != r1) goto L29
            return r1
        L29:
            k0.g r10 = (p158k0.C2388g) r10
            int r10 = r10.f8299b
            if (r10 != r2) goto L1a
            long r3 = android.os.SystemClock.uptimeMillis()
            w3.r r10 = r9.f2412m
            long r5 = r10.f11163i
            long r5 = r3 - r5
            r7 = 40
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 > 0) goto L6b
            r7 = 401(0x191, double:1.98E-321)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 >= 0) goto L6b
            boolean r1 = r9.f2413n
            if (r1 != 0) goto L6b
            android.content.SharedPreferences r1 = p080R0.AbstractC1312d.f4762d
            r5 = 0
            if (r1 == 0) goto L65
            java.lang.String r6 = "feature_config_standby_double_tap_to_close"
            boolean r1 = r1.getBoolean(r6, r2)
            if (r1 == 0) goto L6b
            android.content.Context r1 = r9.f2414o
            boolean r6 = r1 instanceof android.app.Activity
            if (r6 == 0) goto L5f
            r5 = r1
            android.app.Activity r5 = (android.app.Activity) r5
        L5f:
            if (r5 == 0) goto L6b
            r5.finish()
            goto L6b
        L65:
            java.lang.String r10 = "mainSp"
            p216w3.AbstractC3284h.m5903j(r10)
            throw r5
        L6b:
            r10.f11163i = r3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: p028F2.C0524l0.mo585n(java.lang.Object):java.lang.Object");
    }
}
