package p035H;

import p013C2.C0090P;
import p038H3.InterfaceC0774g;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p176o.C2585D;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.Y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0701Y0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C2585D f2902m;

    /* JADX INFO: renamed from: n */
    public InterfaceC3204c f2903n;

    /* JADX INFO: renamed from: o */
    public InterfaceC0774g f2904o;

    /* JADX INFO: renamed from: p */
    public C0090P f2905p;

    /* JADX INFO: renamed from: q */
    public Object f2906q;

    /* JADX INFO: renamed from: r */
    public int f2907r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f2908s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ AbstractC3285i f2909t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0701Y0(InterfaceC3202a interfaceC3202a, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2909t = (AbstractC3285i) interfaceC3202a;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) throws Throwable {
        ((C0701Y0) mo584k((InterfaceC0880h) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [v3.a, w3.i] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0701Y0 c0701y0 = new C0701Y0(this.f2909t, interfaceC2542c);
        c0701y0.f2908s = obj;
        return c0701y0;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0131 A[Catch: all -> 0x0199, LOOP:1: B:42:0x00e9->B:58:0x0131, LOOP_END, TryCatch #4 {all -> 0x0199, blocks: (B:50:0x011a, B:66:0x0148, B:70:0x0152, B:73:0x0159, B:77:0x0171, B:79:0x017a, B:54:0x0125, B:58:0x0131), top: B:117:0x011a }] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v2, types: [v3.a, w3.i] */
    /* JADX WARN: Type inference failed for: r4v6, types: [v3.a, w3.i] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0192 -> B:85:0x0193). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035H.C0701Y0.mo585n(java.lang.Object):java.lang.Object");
    }
}
