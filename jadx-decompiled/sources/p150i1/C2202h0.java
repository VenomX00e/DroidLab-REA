package p150i1;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: i1.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2202h0 extends OutputStream {

    /* JADX INFO: renamed from: i */
    public final FileOutputStream f7590i;

    public C2202h0(FileOutputStream fileOutputStream) {
        this.f7590i = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f7590i.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i4) throws IOException {
        this.f7590i.write(i4);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        AbstractC3284h.m5898e(bArr, "b");
        this.f7590i.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i5) throws IOException {
        AbstractC3284h.m5898e(bArr, "bytes");
        this.f7590i.write(bArr, i4, i5);
    }
}
