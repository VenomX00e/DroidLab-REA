package p191r0;

import android.view.View;
import androidx.lifecycle.InterfaceC1783w;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p035H.C0656B0;
import p035H.C0660D0;
import p035H.C0662E0;
import p035H.C0713d;
import p043I3.InterfaceC0868O;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.O0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2920O0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10000m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10001n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3295s f10002o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0662E0 f10003p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC1783w f10004q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C2922P0 f10005r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ View f10006s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920O0(C3295s c3295s, C0662E0 c0662e0, InterfaceC1783w interfaceC1783w, C2922P0 c2922p0, View view, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10002o = c3295s;
        this.f10003p = c0662e0;
        this.f10004q = interfaceC1783w;
        this.f10005r = c2922p0;
        this.f10006s = view;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2920O0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2920O0 c2920o0 = new C2920O0(this.f10002o, this.f10003p, this.f10004q, this.f10005r, this.f10006s, interfaceC2542c);
        c2920o0.f10001n = obj;
        return c2920o0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [F3.W] */
    /* JADX WARN: Type inference failed for: r0v15, types: [F3.W] */
    /* JADX WARN: Type inference failed for: r0v2, types: [F3.W] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        ?? M1215r = this.f10000m;
        C2922P0 c2922p0 = this.f10005r;
        InterfaceC1783w interfaceC1783w = this.f10004q;
        C2246m c2246m = C2246m.f7694a;
        try {
            if (M1215r == 0) {
                AbstractC3457a.m6026U(obj);
                InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f10001n;
                try {
                    C2965m0 c2965m0 = (C2965m0) this.f10002o.f11164i;
                    if (c2965m0 != null) {
                        InterfaceC0868O interfaceC0868OM5582a = AbstractC2925R0.m5582a(this.f10006s.getContext().getApplicationContext());
                        c2965m0.f10154i.m1411h(((Number) interfaceC0868OM5582a.getValue()).floatValue());
                        M1215r = AbstractC0624y.m1215r(interfaceC0620v, null, new C2918N0(interfaceC0868OM5582a, c2965m0, null), 3);
                    } else {
                        M1215r = 0;
                    }
                    C0662E0 c0662e0 = this.f10003p;
                    this.f10001n = M1215r;
                    this.f10000m = 1;
                    C0660D0 c0660d0 = new C0660D0(c0662e0, null);
                    InterfaceC2547h interfaceC2547h = this.f9069j;
                    AbstractC3284h.m5895b(interfaceC2547h);
                    Object objM1196A = AbstractC0624y.m1196A(c0662e0.f2754a, new C0656B0(c0662e0, c0660d0, C0713d.m1364B(interfaceC2547h), null), this);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM1196A != enumC2577a) {
                        objM1196A = c2246m;
                    }
                    if (objM1196A != enumC2577a) {
                        objM1196A = c2246m;
                    }
                    if (objM1196A == enumC2577a) {
                        return enumC2577a;
                    }
                } catch (Throwable th) {
                    th = th;
                    M1215r = 0;
                    if (M1215r != 0) {
                        M1215r.mo1112a(null);
                    }
                    interfaceC1783w.getLifecycle().mo3598b(c2922p0);
                    throw th;
                }
            } else {
                if (M1215r != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                M1215r = (InterfaceC0574W) this.f10001n;
                AbstractC3457a.m6026U(obj);
            }
            if (M1215r != 0) {
                M1215r.mo1112a(null);
            }
            interfaceC1783w.getLifecycle().mo3598b(c2922p0);
            return c2246m;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
