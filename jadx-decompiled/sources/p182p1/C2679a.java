package p182p1;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: renamed from: p1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2679a extends MediaDataSource {

    /* JADX INFO: renamed from: i */
    public long f9086i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2684f f9087j;

    public C2679a(C2684f c2684f) {
        this.f9087j = c2684f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j4, byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (j4 < 0) {
            return -1;
        }
        try {
            long j5 = this.f9086i;
            C2684f c2684f = this.f9087j;
            if (j5 != j4) {
                if (j5 >= 0 && j4 >= j5 + ((long) c2684f.f9088i.available())) {
                    return -1;
                }
                c2684f.m5146b(j4);
                this.f9086i = j4;
            }
            if (i5 > c2684f.f9088i.available()) {
                i5 = c2684f.f9088i.available();
            }
            int i6 = c2684f.read(bArr, i4, i5);
            if (i6 >= 0) {
                this.f9086i += (long) i6;
                return i6;
            }
        } catch (IOException unused) {
        }
        this.f9086i = -1L;
        return -1;
    }
}
