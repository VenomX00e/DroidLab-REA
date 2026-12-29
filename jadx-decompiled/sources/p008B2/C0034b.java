package p008B2;

import java.io.OutputStream;

/* JADX INFO: renamed from: B2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0034b extends OutputStream {

    /* JADX INFO: renamed from: i */
    public long f82i;

    @Override // java.io.OutputStream
    public final void write(int i4) {
        this.f82i++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f82i += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i5) {
        int i6;
        if (i4 >= 0 && i4 <= bArr.length && i5 >= 0 && (i6 = i4 + i5) <= bArr.length && i6 >= 0) {
            this.f82i += (long) i5;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
