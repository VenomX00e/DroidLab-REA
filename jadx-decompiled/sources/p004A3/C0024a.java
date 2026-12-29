package p004A3;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p216w3.AbstractC3284h;
import p231z3.AbstractC3497a;

/* JADX INFO: renamed from: A3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0024a extends AbstractC3497a {
    @Override // p231z3.AbstractC3500d
    /* JADX INFO: renamed from: f */
    public final int mo37f(int i4, int i5) {
        return ThreadLocalRandom.current().nextInt(i4, i5);
    }

    @Override // p231z3.AbstractC3497a
    /* JADX INFO: renamed from: g */
    public final Random mo38g() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        AbstractC3284h.m5897d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
