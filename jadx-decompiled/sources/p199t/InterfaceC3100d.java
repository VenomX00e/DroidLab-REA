package p199t;

import p190r.InterfaceC2870l;

/* JADX INFO: renamed from: t.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3100d {

    /* JADX INFO: renamed from: a */
    public static final C3098c f10619a = C3098c.f10614a;

    /* JADX INFO: renamed from: a */
    default float mo5752a(float f, float f4, float f5) {
        f10619a.getClass();
        float f6 = f4 + f;
        if ((f >= 0.0f && f6 <= f5) || (f < 0.0f && f6 > f5)) {
            return 0.0f;
        }
        float f7 = f6 - f5;
        return Math.abs(f) < Math.abs(f7) ? f : f7;
    }

    /* JADX INFO: renamed from: b */
    default InterfaceC2870l mo5753b() {
        f10619a.getClass();
        return C3098c.f10615b;
    }
}
