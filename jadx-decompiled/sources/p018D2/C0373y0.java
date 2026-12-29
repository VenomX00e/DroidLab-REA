package p018D2;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: D2.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0373y0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public CameraManager f1857m;

    /* JADX INFO: renamed from: n */
    public String f1858n;

    /* JADX INFO: renamed from: o */
    public int f1859o;

    /* JADX INFO: renamed from: p */
    public int f1860p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f1861q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f1862r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Context f1863s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f1864t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0373y0(boolean z4, Context context, String str, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f1862r = z4;
        this.f1863s = context;
        this.f1864t = str;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0373y0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0373y0 c0373y0 = new C0373y0(this.f1862r, this.f1863s, this.f1864t, interfaceC2542c);
        c0373y0.f1861q = obj;
        return c0373y0;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01cb A[Catch: all -> 0x002e, Exception -> 0x0032, TRY_ENTER, TryCatch #6 {Exception -> 0x0032, blocks: (B:7:0x0026, B:168:0x02d2, B:160:0x029c, B:162:0x02a2, B:165:0x02ba, B:14:0x003b, B:18:0x0048, B:117:0x01cb, B:119:0x01d1, B:123:0x01ec, B:125:0x01f1, B:21:0x0053, B:24:0x005f, B:171:0x02d9, B:173:0x02df, B:176:0x02f6, B:27:0x006d, B:30:0x0079, B:139:0x0225, B:141:0x022b, B:144:0x0243, B:147:0x025b, B:150:0x0273, B:152:0x0278, B:33:0x0087, B:37:0x0096, B:40:0x00a2), top: B:197:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f1 A[Catch: all -> 0x002e, Exception -> 0x0032, TRY_LEAVE, TryCatch #6 {Exception -> 0x0032, blocks: (B:7:0x0026, B:168:0x02d2, B:160:0x029c, B:162:0x02a2, B:165:0x02ba, B:14:0x003b, B:18:0x0048, B:117:0x01cb, B:119:0x01d1, B:123:0x01ec, B:125:0x01f1, B:21:0x0053, B:24:0x005f, B:171:0x02d9, B:173:0x02df, B:176:0x02f6, B:27:0x006d, B:30:0x0079, B:139:0x0225, B:141:0x022b, B:144:0x0243, B:147:0x025b, B:150:0x0273, B:152:0x0278, B:33:0x0087, B:37:0x0096, B:40:0x00a2), top: B:197:0x0015 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.hardware.camera2.CameraManager] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x01ef -> B:128:0x0207). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0203 -> B:128:0x0207). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x0276 -> B:155:0x028d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x0289 -> B:155:0x028d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x02cf -> B:168:0x02d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x030a -> B:179:0x030d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final java.lang.Object mo585n(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018D2.C0373y0.mo585n(java.lang.Object):java.lang.Object");
    }
}
