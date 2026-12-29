package p110Z2;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: Z2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1539r implements InterfaceC1536o {

    /* JADX INFO: renamed from: a */
    public static final C1539r f5329a;

    static {
        C1538q c1538q = C1538q.f5326a;
        f5329a = new C1539r();
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo2776a(Object obj) throws IOException {
        C1537p c1537p = new C1537p();
        c1537p.write(0);
        C1538q.f5326a.mo2792k(c1537p, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1537p.size());
        byteBufferAllocateDirect.put(c1537p.m2782a(), 0, c1537p.size());
        return byteBufferAllocateDirect;
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo2777b(String str, String str2) throws IOException {
        C1537p c1537p = new C1537p();
        c1537p.write(1);
        C1538q c1538q = C1538q.f5326a;
        c1538q.mo2792k(c1537p, "error");
        c1538q.mo2792k(c1537p, str);
        c1538q.mo2792k(c1537p, null);
        c1538q.mo2792k(c1537p, str2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1537p.size());
        byteBufferAllocateDirect.put(c1537p.m2782a(), 0, c1537p.size());
        return byteBufferAllocateDirect;
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo2778c(String str, String str2, Object obj) throws IOException {
        C1537p c1537p = new C1537p();
        c1537p.write(1);
        C1538q c1538q = C1538q.f5326a;
        c1538q.mo2792k(c1537p, str);
        c1538q.mo2792k(c1537p, str2);
        if (obj instanceof Throwable) {
            c1538q.mo2792k(c1537p, Log.getStackTraceString((Throwable) obj));
        } else {
            c1538q.mo2792k(c1537p, obj);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1537p.size());
        byteBufferAllocateDirect.put(c1537p.m2782a(), 0, c1537p.size());
        return byteBufferAllocateDirect;
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: d */
    public final C1522a mo2779d(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        C1538q c1538q = C1538q.f5326a;
        Object objM2790e = c1538q.m2790e(byteBuffer);
        Object objM2790e2 = c1538q.m2790e(byteBuffer);
        if (!(objM2790e instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new C1522a(1, (String) objM2790e, objM2790e2, false);
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: e */
    public final Object mo2780e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b4 = byteBuffer.get();
        if (b4 != 0) {
            if (b4 == 1) {
            }
            throw new IllegalArgumentException("Envelope corrupted");
        }
        Object objM2790e = C1538q.f5326a.m2790e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objM2790e;
        }
        C1538q c1538q = C1538q.f5326a;
        Object objM2790e2 = c1538q.m2790e(byteBuffer);
        Object objM2790e3 = c1538q.m2790e(byteBuffer);
        Object objM2790e4 = c1538q.m2790e(byteBuffer);
        if ((objM2790e2 instanceof String) && ((objM2790e3 == null || (objM2790e3 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new C1531j((String) objM2790e2, (String) objM2790e3, objM2790e4);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }

    @Override // p110Z2.InterfaceC1536o
    /* JADX INFO: renamed from: f */
    public final ByteBuffer mo2781f(C1522a c1522a) {
        C1537p c1537p = new C1537p();
        C1538q c1538q = C1538q.f5326a;
        c1538q.mo2792k(c1537p, (String) c1522a.f5312j);
        c1538q.mo2792k(c1537p, c1522a.f5313k);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c1537p.size());
        byteBufferAllocateDirect.put(c1537p.m2782a(), 0, c1537p.size());
        return byteBufferAllocateDirect;
    }
}
