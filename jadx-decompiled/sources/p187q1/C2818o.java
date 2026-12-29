package p187q1;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: renamed from: q1.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2818o extends Writer {

    /* JADX INFO: renamed from: j */
    public final StringBuilder f9621j = new StringBuilder(128);

    /* JADX INFO: renamed from: i */
    public final String f9620i = "FragmentManager";

    /* JADX INFO: renamed from: a */
    public final void m5447a() {
        StringBuilder sb = this.f9621j;
        if (sb.length() > 0) {
            Log.d(this.f9620i, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m5447a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m5447a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            char c2 = cArr[i4 + i6];
            if (c2 == '\n') {
                m5447a();
            } else {
                this.f9621j.append(c2);
            }
        }
    }
}
