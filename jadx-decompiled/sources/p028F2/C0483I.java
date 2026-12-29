package p028F2;

import android.graphics.Bitmap;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0483I {

    /* JADX INFO: renamed from: a */
    public final boolean f2257a;

    /* JADX INFO: renamed from: b */
    public final String f2258b;

    /* JADX INFO: renamed from: c */
    public final String f2259c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f2260d;

    /* JADX INFO: renamed from: e */
    public final long f2261e;

    /* JADX INFO: renamed from: f */
    public final long f2262f;

    public C0483I(boolean z4, String str, String str2, Bitmap bitmap, long j4, long j5) {
        this.f2257a = z4;
        this.f2258b = str;
        this.f2259c = str2;
        this.f2260d = bitmap;
        this.f2261e = j4;
        this.f2262f = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0483I)) {
            return false;
        }
        C0483I c0483i = (C0483I) obj;
        return this.f2257a == c0483i.f2257a && AbstractC3284h.m5894a(this.f2258b, c0483i.f2258b) && AbstractC3284h.m5894a(this.f2259c, c0483i.f2259c) && AbstractC3284h.m5894a(this.f2260d, c0483i.f2260d) && this.f2261e == c0483i.f2261e && this.f2262f == c0483i.f2262f;
    }

    public final int hashCode() {
        int iM41c = AbstractC0025a.m41c(AbstractC0025a.m41c(Boolean.hashCode(this.f2257a) * 31, 31, this.f2258b), 31, this.f2259c);
        Bitmap bitmap = this.f2260d;
        return Long.hashCode(this.f2262f) + AbstractC1489d.m2663m(this.f2261e, (iM41c + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "MediaState(isPlaying=" + this.f2257a + ", title=" + this.f2258b + ", artist=" + this.f2259c + ", artwork=" + this.f2260d + ", position=" + this.f2261e + ", duration=" + this.f2262f + ")";
    }
}
