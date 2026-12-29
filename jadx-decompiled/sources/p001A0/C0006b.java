package p001A0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: renamed from: A0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0006b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f9i;

    /* JADX INFO: renamed from: j */
    public final Object f10j;

    public /* synthetic */ C0006b(int i4, Object obj) {
        this.f9i = i4;
        this.f10j = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f9i) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f10j);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f10j);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f9i) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f10j);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f10j);
                break;
        }
    }
}
