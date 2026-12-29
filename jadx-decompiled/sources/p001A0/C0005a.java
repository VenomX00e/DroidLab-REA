package p001A0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: renamed from: A0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0005a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f7i;

    /* JADX INFO: renamed from: j */
    public final float f8j;

    public /* synthetic */ C0005a(float f, int i4) {
        this.f7i = i4;
        this.f8j = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f7i) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f8j);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f8j);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f7i) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f8j);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f8j);
                break;
        }
    }
}
