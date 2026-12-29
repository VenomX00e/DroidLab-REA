package p028F2;

import java.util.Calendar;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.A */
/* JADX INFO: loaded from: classes.dex */
public final class C0467A extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2195m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC0717e0 f2196n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0467A(InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2196n = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C0467A) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0467A(this.f2196n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objM1204g;
        EnumC2577a enumC2577a;
        int i4 = this.f2195m;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC3457a.m6026U(obj);
        do {
            this.f2196n.setValue(Calendar.getInstance());
            long jCurrentTimeMillis = 1000 - (System.currentTimeMillis() % 1000);
            this.f2195m = 1;
            objM1204g = AbstractC0624y.m1204g(jCurrentTimeMillis, this);
            enumC2577a = EnumC2577a.f8847i;
        } while (objM1204g != enumC2577a);
        return enumC2577a;
    }
}
