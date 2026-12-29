package p155j2;

import java.util.Arrays;
import p110Z2.C1522a;
import p151i2.InterfaceC2224b;
import p160k2.AbstractC2433r;

/* JADX INFO: renamed from: j2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2317b {

    /* JADX INFO: renamed from: a */
    public final int f8051a;

    /* JADX INFO: renamed from: b */
    public final C1522a f8052b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2224b f8053c;

    /* JADX INFO: renamed from: d */
    public final String f8054d;

    public C2317b(C1522a c1522a, InterfaceC2224b interfaceC2224b, String str) {
        this.f8052b = c1522a;
        this.f8053c = interfaceC2224b;
        this.f8054d = str;
        this.f8051a = Arrays.hashCode(new Object[]{c1522a, interfaceC2224b, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2317b)) {
            return false;
        }
        C2317b c2317b = (C2317b) obj;
        return AbstractC2433r.m4775d(this.f8052b, c2317b.f8052b) && AbstractC2433r.m4775d(this.f8053c, c2317b.f8053c) && AbstractC2433r.m4775d(this.f8054d, c2317b.f8054d);
    }

    public final int hashCode() {
        return this.f8051a;
    }
}
