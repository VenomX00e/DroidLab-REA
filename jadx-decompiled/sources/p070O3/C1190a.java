package p070O3;

import android.os.Build;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p106Y2.C1497l;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.InterfaceC1535n;

/* JADX INFO: renamed from: O3.a */
/* JADX INFO: loaded from: classes.dex */
public class C1190a implements InterfaceC1423b, InterfaceC1535n {

    /* JADX INFO: renamed from: i */
    public C1530i f4431i;

    @Override // p110Z2.InterfaceC1535n
    /* JADX INFO: renamed from: f */
    public final void mo18f(C1522a c1522a, C1497l c1497l) {
        if (!((String) c1522a.f5312j).equals("getPlatformVersion")) {
            c1497l.m2708b();
            return;
        }
        c1497l.m2709d("Android " + Build.VERSION.RELEASE);
    }

    @Override // p096V2.InterfaceC1423b
    public final void onAttachedToEngine(C1422a c1422a) {
        C1530i c1530i = new C1530i(c1422a.f5051c, "flutter_native_splash");
        this.f4431i = c1530i;
        c1530i.m2772c(this);
    }

    @Override // p096V2.InterfaceC1423b
    public final void onDetachedFromEngine(C1422a c1422a) {
        this.f4431i.m2772c(null);
    }
}
