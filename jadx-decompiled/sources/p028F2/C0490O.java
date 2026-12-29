package p028F2;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import p029F3.InterfaceC0620v;
import p043I3.C0870Q;
import p053K3.C0983c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.O */
/* JADX INFO: loaded from: classes.dex */
public final class C0490O extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ StatusBarNotification f2301m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Context f2302n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0490O(StatusBarNotification statusBarNotification, Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2301m = statusBarNotification;
        this.f2302n = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0490O c0490o = (C0490O) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0490o.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0490O(this.f2301m, this.f2302n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        StatusBarNotification statusBarNotification = this.f2301m;
        Context context = this.f2302n;
        AbstractC3457a.m6026U(obj);
        try {
            C0983c c0983c = C0493S.f2306a;
            AbstractC3284h.m5895b(context);
            if (!C0493S.m1077b(statusBarNotification, context)) {
                C0488M c0488mM1078c = C0493S.m1078c(statusBarNotification, context);
                C0870Q c0870q = C0493S.f2312g;
                c0870q.getClass();
                c0870q.m1671g(null, c0488mM1078c);
            }
            C0493S.m1076a(context);
        } catch (Throwable unused) {
        }
        return C2246m.f7694a;
    }
}
