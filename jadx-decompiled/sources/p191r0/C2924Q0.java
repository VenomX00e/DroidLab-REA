package p191r0;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import p038H3.C0769b;
import p038H3.C0770c;
import p043I3.InterfaceC0880h;
import p069O2.C1173j;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.Q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2924Q0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C0769b f10025m;

    /* JADX INFO: renamed from: n */
    public int f10026n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f10027o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ContentResolver f10028p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Uri f10029q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C1173j f10030r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0770c f10031s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Context f10032t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2924Q0(ContentResolver contentResolver, Uri uri, C1173j c1173j, C0770c c0770c, Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10028p = contentResolver;
        this.f10029q = uri;
        this.f10030r = c1173j;
        this.f10031s = c0770c;
        this.f10032t = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2924Q0) mo584k((InterfaceC0880h) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2924Q0 c2924q0 = new C2924Q0(this.f10028p, this.f10029q, this.f10030r, this.f10031s, this.f10032t, interfaceC2542c);
        c2924q0.f10027o = obj;
        return c2924q0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.mo1227i(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        InterfaceC0880h interfaceC0880h;
        C0769b c0769b;
        InterfaceC0880h interfaceC0880h2;
        C0769b c0769b2;
        Object objM1528b;
        int i4 = this.f10026n;
        C1173j c1173j = this.f10030r;
        ContentResolver contentResolver = this.f10028p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i4 == 0) {
                AbstractC3457a.m6026U(obj);
                interfaceC0880h = (InterfaceC0880h) this.f10027o;
                contentResolver.registerContentObserver(this.f10029q, false, c1173j);
                c0769b = new C0769b(this.f10031s);
                this.f10027o = interfaceC0880h;
                this.f10025m = c0769b;
                this.f10026n = 1;
                objM1528b = c0769b.m1528b(this);
                if (objM1528b == enumC2577a) {
                    C0769b c0769b3 = c0769b;
                    interfaceC0880h2 = interfaceC0880h;
                    obj = objM1528b;
                    c0769b2 = c0769b3;
                    if (!((Boolean) obj).booleanValue()) {
                        contentResolver.unregisterContentObserver(c1173j);
                        return C2246m.f7694a;
                    }
                    c0769b2.m1529c();
                    Float f = new Float(Settings.Global.getFloat(this.f10032t.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f10027o = interfaceC0880h2;
                    this.f10025m = c0769b2;
                    this.f10026n = 2;
                }
                return enumC2577a;
            }
            if (i4 == 1) {
                c0769b2 = this.f10025m;
                interfaceC0880h2 = (InterfaceC0880h) this.f10027o;
                AbstractC3457a.m6026U(obj);
                if (!((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(c1173j);
                    return C2246m.f7694a;
                }
                c0769b2.m1529c();
                Float f4 = new Float(Settings.Global.getFloat(this.f10032t.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f10027o = interfaceC0880h2;
                this.f10025m = c0769b2;
                this.f10026n = 2;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0769b2 = this.f10025m;
                interfaceC0880h2 = (InterfaceC0880h) this.f10027o;
                AbstractC3457a.m6026U(obj);
            }
            interfaceC0880h = interfaceC0880h2;
            c0769b = c0769b2;
            this.f10027o = interfaceC0880h;
            this.f10025m = c0769b;
            this.f10026n = 1;
            objM1528b = c0769b.m1528b(this);
            if (objM1528b == enumC2577a) {
                C0769b c0769b4 = c0769b;
                interfaceC0880h2 = interfaceC0880h;
                obj = objM1528b;
                c0769b2 = c0769b4;
                if (!((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(c1173j);
                    return C2246m.f7694a;
                }
                c0769b2.m1529c();
                Float f5 = new Float(Settings.Global.getFloat(this.f10032t.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f10027o = interfaceC0880h2;
                this.f10025m = c0769b2;
                this.f10026n = 2;
            }
            return enumC2577a;
        } catch (Throwable th) {
            contentResolver.unregisterContentObserver(c1173j);
            throw th;
        }
    }
}
