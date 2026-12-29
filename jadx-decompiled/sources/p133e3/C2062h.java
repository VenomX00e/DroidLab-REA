package p133e3;

import android.app.Activity;
import p068O1.C1139c;
import p074P2.C1235d;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p100W2.InterfaceC1443a;
import p100W2.InterfaceC1444b;
import p105Y1.C1485d;
import p110Z2.InterfaceC1528g;

/* JADX INFO: renamed from: e3.h */
/* JADX INFO: loaded from: classes.dex */
public class C2062h implements InterfaceC1423b, InterfaceC1443a {

    /* JADX INFO: renamed from: i */
    public C2065k f7139i;

    @Override // p100W2.InterfaceC1443a
    public final void onAttachedToActivity(InterfaceC1444b interfaceC1444b) {
        ((Activity) ((C1235d) interfaceC1444b).f4534a).getIntent().putExtra("PROXY_PACKAGE", "io.flutter.plugins.inapppurchase");
        this.f7139i.f7147k = (Activity) ((C1235d) interfaceC1444b).f4534a;
    }

    @Override // p096V2.InterfaceC1423b
    public final void onAttachedToEngine(C1422a c1422a) {
        InterfaceC1528g interfaceC1528g = c1422a.f5051c;
        C2065k c2065k = new C2065k(c1422a.f5049a, new C2061g(interfaceC1528g), new C1485d(15));
        this.f7139i = c2065k;
        InterfaceC2059e.f7133f.getClass();
        C2058d.m4298b(interfaceC1528g, c2065k);
    }

    @Override // p100W2.InterfaceC1443a
    public final void onDetachedFromActivity() {
        C2065k c2065k = this.f7139i;
        c2065k.f7147k = null;
        C1139c c1139c = c2065k.f7145i;
        if (c1139c != null) {
            c1139c.mo2030c();
            c2065k.f7145i = null;
        }
    }

    @Override // p100W2.InterfaceC1443a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f7139i.f7147k = null;
    }

    @Override // p096V2.InterfaceC1423b
    public final void onDetachedFromEngine(C1422a c1422a) {
        InterfaceC1528g interfaceC1528g = c1422a.f5051c;
        InterfaceC2059e.f7133f.getClass();
        C2058d.m4298b(interfaceC1528g, null);
        this.f7139i = null;
    }

    @Override // p100W2.InterfaceC1443a
    public final void onReattachedToActivityForConfigChanges(InterfaceC1444b interfaceC1444b) {
        onAttachedToActivity(interfaceC1444b);
    }
}
