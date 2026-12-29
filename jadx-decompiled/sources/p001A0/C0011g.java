package p001A0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: A0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0011g implements LineHeightSpan {

    /* JADX INFO: renamed from: i */
    public final float f14i;

    /* JADX INFO: renamed from: j */
    public final int f15j;

    /* JADX INFO: renamed from: k */
    public final boolean f16k;

    /* JADX INFO: renamed from: l */
    public final boolean f17l;

    /* JADX INFO: renamed from: m */
    public final float f18m;

    /* JADX INFO: renamed from: n */
    public int f19n = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: o */
    public int f20o = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: p */
    public int f21p = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: q */
    public int f22q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r */
    public int f23r;

    /* JADX INFO: renamed from: s */
    public int f24s;

    public C0011g(float f, int i4, boolean z4, boolean z5, float f4) {
        this.f14i = f;
        this.f15j = i4;
        this.f16k = z4;
        this.f17l = z5;
        this.f18m = f4;
        if ((0.0f > f4 || f4 > 1.0f) && f4 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i4, int i5, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        int i8 = fontMetricsInt.descent;
        int i9 = fontMetricsInt.ascent;
        if (i8 - i9 <= 0) {
            return;
        }
        boolean z4 = i4 == 0;
        boolean z5 = i5 == this.f15j;
        boolean z6 = this.f17l;
        boolean z7 = this.f16k;
        if (z4 && z5 && z7 && z6) {
            return;
        }
        if (this.f19n == Integer.MIN_VALUE) {
            int i10 = i8 - i9;
            int iCeil = (int) Math.ceil(this.f14i);
            int i11 = iCeil - i10;
            float fAbs = this.f18m;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i11 <= 0 ? Math.ceil(i11 * fAbs) : Math.ceil((1.0f - fAbs) * i11));
            int i12 = fontMetricsInt.descent;
            int i13 = iCeil2 + i12;
            this.f21p = i13;
            int i14 = i13 - iCeil;
            this.f20o = i14;
            if (z7) {
                i14 = fontMetricsInt.ascent;
            }
            this.f19n = i14;
            if (z6) {
                i13 = i12;
            }
            this.f22q = i13;
            this.f23r = fontMetricsInt.ascent - i14;
            this.f24s = i13 - i12;
        }
        fontMetricsInt.ascent = z4 ? this.f19n : this.f20o;
        fontMetricsInt.descent = z5 ? this.f22q : this.f21p;
    }
}
