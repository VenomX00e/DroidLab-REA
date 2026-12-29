package p110Z2;

import java.util.HashMap;
import p003A2.C0020c;
import p008B2.C0039g;
import p013C2.C0099Z;
import p106Y2.C1497l;

/* JADX INFO: renamed from: Z2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1530i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1528g f5319a;

    /* JADX INFO: renamed from: b */
    public final String f5320b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1536o f5321c;

    public C1530i(InterfaceC1528g interfaceC1528g, String str) {
        this(interfaceC1528g, str, C1539r.f5329a);
    }

    /* JADX INFO: renamed from: a */
    public void m2770a(String str, Object obj, C1497l c1497l) {
        this.f5319a.mo19g(this.f5320b, this.f5321c.mo2781f(new C1522a(1, str, obj, false)), c1497l == null ? null : new C1523b(this, 1, c1497l));
    }

    /* JADX INFO: renamed from: b */
    public void m2771b(HashMap map) {
        m2770a("openFeatureDetail", map, null);
    }

    /* JADX INFO: renamed from: c */
    public void m2772c(InterfaceC1535n interfaceC1535n) {
        this.f5319a.mo14b(this.f5320b, interfaceC1535n == null ? null : new C1522a(this, 2, interfaceC1535n));
    }

    /* JADX INFO: renamed from: d */
    public void m2773d(C0099Z c0099z) {
        this.f5319a.mo14b(this.f5320b, new C0039g(this, c0099z));
    }

    public C1530i(C0020c c0020c, String str) {
        C1539r c1539r = C1539r.f5329a;
        this.f5319a = c0020c;
        this.f5320b = str;
        this.f5321c = c1539r;
    }

    public C1530i(InterfaceC1528g interfaceC1528g, String str, InterfaceC1536o interfaceC1536o) {
        this.f5319a = interfaceC1528g;
        this.f5320b = str;
        this.f5321c = interfaceC1536o;
    }
}
