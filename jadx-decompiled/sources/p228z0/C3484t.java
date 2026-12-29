package p228z0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: z0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C3484t {

    /* JADX INFO: renamed from: a */
    public final CharSequence f11773a;

    /* JADX INFO: renamed from: b */
    public final int f11774b;

    /* JADX INFO: renamed from: c */
    public final TextPaint f11775c;

    /* JADX INFO: renamed from: d */
    public final int f11776d;

    /* JADX INFO: renamed from: e */
    public final TextDirectionHeuristic f11777e;

    /* JADX INFO: renamed from: f */
    public final Layout.Alignment f11778f;

    /* JADX INFO: renamed from: g */
    public final int f11779g;

    /* JADX INFO: renamed from: h */
    public final TextUtils.TruncateAt f11780h;

    /* JADX INFO: renamed from: i */
    public final int f11781i;

    /* JADX INFO: renamed from: j */
    public final int f11782j;

    /* JADX INFO: renamed from: k */
    public final boolean f11783k;

    /* JADX INFO: renamed from: l */
    public final int f11784l;

    /* JADX INFO: renamed from: m */
    public final int f11785m;

    /* JADX INFO: renamed from: n */
    public final int f11786n;

    /* JADX INFO: renamed from: o */
    public final int f11787o;

    public C3484t(CharSequence charSequence, int i4, TextPaint textPaint, int i5, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i6, TextUtils.TruncateAt truncateAt, int i7, int i8, boolean z4, int i9, int i10, int i11, int i12) {
        this.f11773a = charSequence;
        this.f11774b = i4;
        this.f11775c = textPaint;
        this.f11776d = i5;
        this.f11777e = textDirectionHeuristic;
        this.f11778f = alignment;
        this.f11779g = i6;
        this.f11780h = truncateAt;
        this.f11781i = i7;
        this.f11782j = i8;
        this.f11783k = z4;
        this.f11784l = i9;
        this.f11785m = i10;
        this.f11786n = i11;
        this.f11787o = i12;
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i4 < 0 || i4 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
    }
}
