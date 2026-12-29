package p182p1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: p1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2684f extends C2680b {
    public C2684f(byte[] bArr) {
        super(bArr);
        this.f9088i.mark(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public final void m5146b(long j4) throws IOException {
        int i4 = this.f9089j;
        if (i4 > j4) {
            this.f9089j = 0;
            this.f9088i.reset();
        } else {
            j4 -= (long) i4;
        }
        m5138a((int) j4);
    }

    public C2684f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f9088i.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
