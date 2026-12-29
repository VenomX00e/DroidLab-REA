package p110Z2;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Z2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1540s implements InterfaceC1534m {

    /* JADX INFO: renamed from: a */
    public static final Charset f5330a = Charset.forName("UTF8");

    /* JADX INFO: renamed from: b */
    public static final C1540s f5331b = new C1540s();

    /* JADX INFO: renamed from: c */
    public static String m2793c(ByteBuffer byteBuffer) {
        byte[] bArrArray;
        int iArrayOffset;
        if (byteBuffer == null) {
            return null;
        }
        int iRemaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            bArrArray = byteBuffer.array();
            iArrayOffset = byteBuffer.arrayOffset();
        } else {
            bArrArray = new byte[iRemaining];
            byteBuffer.get(bArrArray);
            iArrayOffset = 0;
        }
        return new String(bArrArray, iArrayOffset, iRemaining, f5330a);
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m2794d(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(f5330a);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bytes.length);
        byteBufferAllocateDirect.put(bytes);
        return byteBufferAllocateDirect;
    }

    @Override // p110Z2.InterfaceC1534m
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ ByteBuffer mo2774a(Object obj) {
        return m2794d((String) obj);
    }

    @Override // p110Z2.InterfaceC1534m
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo2775b(ByteBuffer byteBuffer) {
        return m2793c(byteBuffer);
    }
}
