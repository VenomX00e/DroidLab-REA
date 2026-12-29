package p155j2;

import java.util.Arrays;
import p110Z2.C1522a;
import p146h2.C2144c;
import p160k2.AbstractC2433r;

/* JADX INFO: renamed from: j2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2327l {

    /* JADX INFO: renamed from: a */
    public final C2317b f8092a;

    /* JADX INFO: renamed from: b */
    public final C2144c f8093b;

    public /* synthetic */ C2327l(C2317b c2317b, C2144c c2144c) {
        this.f8092a = c2317b;
        this.f8093b = c2144c;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C2327l)) {
            C2327l c2327l = (C2327l) obj;
            if (AbstractC2433r.m4775d(this.f8092a, c2327l.f8092a) && AbstractC2433r.m4775d(this.f8093b, c2327l.f8093b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8092a, this.f8093b});
    }

    public final String toString() {
        C1522a c1522a = new C1522a(13, this);
        c1522a.m2765w(this.f8092a, "key");
        c1522a.m2765w(this.f8093b, "feature");
        return c1522a.toString();
    }
}
