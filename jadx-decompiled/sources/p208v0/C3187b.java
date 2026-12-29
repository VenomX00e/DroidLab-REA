package p208v0;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import p029F3.InterfaceC0620v;
import p045J0.C0912h;
import p112a0.AbstractC1570n;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: v0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3187b extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10872m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ScrollCaptureCallbackC3191f f10873n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ScrollCaptureSession f10874o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Rect f10875p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Consumer f10876q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3187b(ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10873n = scrollCaptureCallbackC3191f;
        this.f10874o = scrollCaptureSession;
        this.f10875p = rect;
        this.f10876q = consumer;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3187b) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3187b(this.f10873n, this.f10874o, this.f10875p, this.f10876q, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10872m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            ScrollCaptureSession scrollCaptureSession = this.f10874o;
            Rect rect = this.f10875p;
            C0912h c0912h = new C0912h(rect.left, rect.top, rect.right, rect.bottom);
            this.f10872m = 1;
            obj = ScrollCaptureCallbackC3191f.m5810a(this.f10873n, scrollCaptureSession, c0912h, this);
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
        this.f10876q.accept(AbstractC1570n.m2975p((C0912h) obj));
        return C2246m.f7694a;
    }
}
