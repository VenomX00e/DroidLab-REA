package p208v0;

import p107Z.C1506c;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3206e;
import p213w0.AbstractC3247h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: v0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3190e extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10889m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ float f10890n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ScrollCaptureCallbackC3191f f10891o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3190e(ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10891o = scrollCaptureCallbackC3191f;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3190e) mo584k(Float.valueOf(((Number) obj).floatValue()), (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3190e c3190e = new C3190e(this.f10891o, interfaceC2542c);
        c3190e.f10890n = ((Number) obj).floatValue();
        return c3190e;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10889m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            float f = this.f10890n;
            ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f = this.f10891o;
            Object obj2 = scrollCaptureCallbackC3191f.f10892a.f11039d.f11031i.get(AbstractC3247h.f11009e);
            if (obj2 == null) {
                obj2 = null;
            }
            InterfaceC3206e interfaceC3206e = (InterfaceC3206e) obj2;
            if (interfaceC3206e == null) {
                AbstractC2350m.m4567E("Required value was null.");
                throw null;
            }
            C1506c c1506c = new C1506c(AbstractC2686a.m5193e(0.0f, f));
            this.f10889m = 1;
            obj = interfaceC3206e.mo63f(c1506c, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (obj == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return new Float(C1506c.m2723e(((C1506c) obj).f5254a));
    }
}
