package p028F2;

import android.graphics.Bitmap;
import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0552z0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Bitmap f2510m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC0717e0 f2511n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0552z0(Bitmap bitmap, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2510m = bitmap;
        this.f2511n = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0552z0 c0552z0 = (C0552z0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0552z0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0552z0(this.f2510m, this.f2511n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        int i4 = AbstractC0476E0.f2232e;
        this.f2511n.setValue(this.f2510m);
        return C2246m.f7694a;
    }
}
