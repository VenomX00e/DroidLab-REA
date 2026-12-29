package p137f3;

import java.util.List;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2350m;

/* JADX INFO: renamed from: f3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2106g {

    /* JADX INFO: renamed from: a */
    public final String f7291a;

    /* JADX INFO: renamed from: b */
    public final boolean f7292b;

    public C2106g(String str, boolean z4) {
        this.f7291a = str;
        this.f7292b = z4;
    }

    /* JADX INFO: renamed from: a */
    public final List m4321a() {
        return AbstractC2350m.m4592u(this.f7291a, Boolean.valueOf(this.f7292b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2106g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1312d.m2383n(m4321a(), ((C2106g) obj).m4321a());
    }

    public final int hashCode() {
        return m4321a().hashCode();
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f7291a + ", useDataStore=" + this.f7292b + ")";
    }
}
