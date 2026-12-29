package p208v0;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: v0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3186a extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10869m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ScrollCaptureCallbackC3191f f10870n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Runnable f10871o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3186a(ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f, Runnable runnable, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10870n = scrollCaptureCallbackC3191f;
        this.f10871o = runnable;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3186a) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3186a(this.f10870n, this.f10871o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10869m;
        C2246m c2246m = C2246m.f7694a;
        ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f = this.f10870n;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3195j c3195j = scrollCaptureCallbackC3191f.f10896e;
            this.f10869m = 1;
            Object objM5811a = c3195j.m5811a(0.0f - c3195j.f10905c, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5811a != enumC2577a) {
                objM5811a = c2246m;
            }
            if (objM5811a == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        scrollCaptureCallbackC3191f.f10894c.f10907a.setValue(Boolean.FALSE);
        this.f10871o.run();
        return c2246m;
    }
}
