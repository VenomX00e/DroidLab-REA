package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1734x {

    /* JADX INFO: renamed from: a */
    public static final Charset f6052a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f6053b;

    static {
        Charset.forName("US-ASCII");
        f6052a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f6053b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C1705h(bArr, 0, 0, false).mo3443e(0);
        } catch (C1736z e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3559a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m3560b(long j4) {
        return (int) (j4 ^ (j4 >>> 32));
    }
}
