package p225y2;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: y2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3452c {

    /* JADX INFO: renamed from: a */
    public final String f11730a;

    /* JADX INFO: renamed from: b */
    public final Map f11731b;

    public C3452c(String str, Map map) {
        this.f11730a = str;
        this.f11731b = map;
    }

    /* JADX INFO: renamed from: a */
    public static C3452c m6005a(String str) {
        return new C3452c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3452c)) {
            return false;
        }
        C3452c c3452c = (C3452c) obj;
        return this.f11730a.equals(c3452c.f11730a) && this.f11731b.equals(c3452c.f11731b);
    }

    public final int hashCode() {
        return this.f11731b.hashCode() + (this.f11730a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f11730a + ", properties=" + this.f11731b.values() + "}";
    }
}
