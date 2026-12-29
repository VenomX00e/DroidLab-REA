package p191r0;

import p029F3.InterfaceC0620v;
import p038H3.C0769b;
import p038H3.C0770c;
import p038H3.InterfaceC0786s;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: r0.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2955h0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public InterfaceC0786s f10109m;

    /* JADX INFO: renamed from: n */
    public C0769b f10110n;

    /* JADX INFO: renamed from: o */
    public int f10111o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0770c f10112p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2955h0(C0770c c0770c, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10112p = c0770c;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2955h0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2955h0(this.f10112p, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0034, B:19:0x003c, B:20:0x004a, B:28:0x0061, B:14:0x0027, B:30:0x0064, B:31:0x0068, B:32:0x0069, B:13:0x0021, B:21:0x004b, B:23:0x0057), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x004b, B:23:0x0057), top: B:48:0x004b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0034, B:19:0x003c, B:20:0x004a, B:28:0x0061, B:14:0x0027, B:30:0x0064, B:31:0x0068, B:32:0x0069, B:13:0x0021, B:21:0x004b, B:23:0x0057), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0031 -> B:17:0x0034). Please report as a decompilation issue!!! */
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
            n3.a r0 = p175n3.EnumC2577a.f8847i
            int r1 = r7.f10111o
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            H3.b r1 = r7.f10110n
            H3.s r4 = r7.f10109m
            p226y3.AbstractC3457a.m6026U(r8)     // Catch: java.lang.Throwable -> L12
            goto L34
        L12:
            r8 = move-exception
            goto L70
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            p226y3.AbstractC3457a.m6026U(r8)
            H3.c r4 = r7.f10112p
            H3.b r8 = new H3.b     // Catch: java.lang.Throwable -> L12
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L27:
            r7.f10109m = r4     // Catch: java.lang.Throwable -> L12
            r7.f10110n = r1     // Catch: java.lang.Throwable -> L12
            r7.f10111o = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.m1528b(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L34
            return r0
        L34:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L6a
            java.lang.Object r8 = r1.m1529c()     // Catch: java.lang.Throwable -> L12
            i3.m r8 = (p152i3.C2246m) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = p191r0.AbstractC2957i0.f10115b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = p079R.AbstractC1298p.f4705b     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r6 = p079R.AbstractC1298p.f4712i     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L5f
            R.c r6 = (p079R.C1285c) r6     // Catch: java.lang.Throwable -> L5f
            o.D r6 = r6.f4666h     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L61
            boolean r6 = r6.m4992h()     // Catch: java.lang.Throwable -> L5f
            if (r6 != r3) goto L61
            r5 = r3
            goto L61
        L5f:
            r0 = move-exception
            goto L68
        L61:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L27
            p079R.AbstractC1298p.m2302a()     // Catch: java.lang.Throwable -> L12
            goto L27
        L68:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r0     // Catch: java.lang.Throwable -> L12
        L6a:
            r4.mo1539a(r2)
            i3.m r8 = p152i3.C2246m.f7694a
            return r8
        L70:
            throw r8     // Catch: java.lang.Throwable -> L71
        L71:
            r0 = move-exception
            boolean r1 = r8 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L79
            r2 = r8
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L79:
            if (r2 != 0) goto L85
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            r2.<init>(r1)
            r2.initCause(r8)
        L85:
            r4.mo1539a(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p191r0.C2955h0.mo585n(java.lang.Object):java.lang.Object");
    }
}
