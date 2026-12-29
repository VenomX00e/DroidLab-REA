package p086S2;

import android.media.MediaDataSource;

/* JADX INFO: renamed from: S2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1351c extends MediaDataSource {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte[] f4869i;

    public C1351c(byte[] bArr) {
        this.f4869i = bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f4869i.length;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j4, byte[] bArr, int i4, int i5) {
        byte[] bArr2 = this.f4869i;
        if (j4 >= bArr2.length) {
            return -1;
        }
        if (((long) i5) + j4 > bArr2.length) {
            i5 = (int) (((long) bArr2.length) - j4);
        }
        System.arraycopy(bArr2, (int) j4, bArr, i4, i5);
        return i5;
    }
}
