package p173n1;

import java.nio.ByteBuffer;
import p023E2.C0417j;
import p178o1.C2661a;
import p178o1.C2662b;

/* JADX INFO: renamed from: n1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2572q {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f8834d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final int f8835a;

    /* JADX INFO: renamed from: b */
    public final C0417j f8836b;

    /* JADX INFO: renamed from: c */
    public volatile int f8837c = 0;

    public C2572q(C0417j c0417j, int i4) {
        this.f8836b = c0417j;
        this.f8835a = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m4971a(int i4) {
        C2661a c2661aM4972b = m4972b();
        int iM5124a = c2661aM4972b.m5124a(16);
        if (iM5124a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = c2661aM4972b.f9064b;
        int i5 = iM5124a + c2661aM4972b.f9063a;
        return byteBuffer.getInt((i4 * 4) + byteBuffer.getInt(i5) + i5 + 4);
    }

    /* JADX INFO: renamed from: b */
    public final C2661a m4972b() {
        ThreadLocal threadLocal = f8834d;
        C2661a c2661a = (C2661a) threadLocal.get();
        if (c2661a == null) {
            c2661a = new C2661a();
            threadLocal.set(c2661a);
        }
        C2662b c2662b = (C2662b) this.f8836b.f2043i;
        int iM5124a = c2662b.m5124a(6);
        if (iM5124a != 0) {
            int i4 = iM5124a + c2662b.f9063a;
            int i5 = (this.f8835a * 4) + c2662b.f9064b.getInt(i4) + i4 + 4;
            int i6 = c2662b.f9064b.getInt(i5) + i5;
            ByteBuffer byteBuffer = c2662b.f9064b;
            c2661a.f9064b = byteBuffer;
            if (byteBuffer != null) {
                c2661a.f9063a = i6;
                int i7 = i6 - byteBuffer.getInt(i6);
                c2661a.f9065c = i7;
                c2661a.f9066d = c2661a.f9064b.getShort(i7);
                return c2661a;
            }
            c2661a.f9063a = 0;
            c2661a.f9065c = 0;
            c2661a.f9066d = 0;
        }
        return c2661a;
    }

    public final String toString() {
        int i4;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C2661a c2661aM4972b = m4972b();
        int iM5124a = c2661aM4972b.m5124a(4);
        sb.append(Integer.toHexString(iM5124a != 0 ? c2661aM4972b.f9064b.getInt(iM5124a + c2661aM4972b.f9063a) : 0));
        sb.append(", codepoints:");
        C2661a c2661aM4972b2 = m4972b();
        int iM5124a2 = c2661aM4972b2.m5124a(16);
        if (iM5124a2 != 0) {
            int i5 = iM5124a2 + c2661aM4972b2.f9063a;
            i4 = c2661aM4972b2.f9064b.getInt(c2661aM4972b2.f9064b.getInt(i5) + i5);
        } else {
            i4 = 0;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            sb.append(Integer.toHexString(m4971a(i6)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
