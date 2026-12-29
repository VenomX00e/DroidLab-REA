package p231z3;

import java.util.Random;

/* JADX INFO: renamed from: z3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3497a extends AbstractC3500d {
    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: a */
    public final int mo6121a(int i4) {
        return ((-i4) >> 31) & (mo38g().nextInt() >>> (32 - i4));
    }

    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: b */
    public final boolean mo6122b() {
        return mo38g().nextBoolean();
    }

    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: c */
    public final float mo6123c() {
        return mo38g().nextFloat();
    }

    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: d */
    public final int mo6124d() {
        return mo38g().nextInt();
    }

    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: e */
    public final int mo6125e(int i4) {
        return mo38g().nextInt(i4);
    }

    /* JADX INFO: renamed from: g */
    public abstract Random mo38g();
}
