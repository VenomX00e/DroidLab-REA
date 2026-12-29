package p001A0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: A0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0012h extends ReplacementSpan {

    /* JADX INFO: renamed from: i */
    public Paint.FontMetricsInt f25i;

    /* JADX INFO: renamed from: j */
    public int f26j;

    /* JADX INFO: renamed from: k */
    public int f27k;

    /* JADX INFO: renamed from: l */
    public boolean f28l;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt m4a() {
        Paint.FontMetricsInt fontMetricsInt = this.f25i;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        AbstractC3284h.m5903j("fontMetrics");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final int m5b() {
        if (this.f28l) {
            return this.f27k;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        this.f28l = true;
        paint.getTextSize();
        this.f25i = paint.getFontMetricsInt();
        if (m4a().descent <= m4a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        this.f26j = (int) Math.ceil(0.0f);
        this.f27k = (int) Math.ceil(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m4a().ascent;
            fontMetricsInt.descent = m4a().descent;
            fontMetricsInt.leading = m4a().leading;
            if (fontMetricsInt.ascent > (-m5b())) {
                fontMetricsInt.ascent = -m5b();
            }
            fontMetricsInt.top = Math.min(m4a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m4a().bottom, fontMetricsInt.descent);
        }
        if (this.f28l) {
            return this.f26j;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }
}
