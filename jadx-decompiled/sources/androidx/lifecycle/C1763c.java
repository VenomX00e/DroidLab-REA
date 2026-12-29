package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1763c {

    /* JADX INFO: renamed from: a */
    public final int f6113a;

    /* JADX INFO: renamed from: b */
    public final Method f6114b;

    public C1763c(int i4, Method method) {
        this.f6113a = i4;
        this.f6114b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1763c)) {
            return false;
        }
        C1763c c1763c = (C1763c) obj;
        return this.f6113a == c1763c.f6113a && this.f6114b.getName().equals(c1763c.f6114b.getName());
    }

    public final int hashCode() {
        return this.f6114b.getName().hashCode() + (this.f6113a * 31);
    }
}
