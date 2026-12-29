package p036H0;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p123c0.AbstractC1849c;
import p123c0.C1852f;
import p123c0.C1853g;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0761a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: i */
    public final AbstractC1849c f3097i;

    public C0761a(AbstractC1849c abstractC1849c) {
        this.f3097i = abstractC1849c;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Cap cap;
        if (textPaint != null) {
            C1852f c1852f = C1852f.f6426b;
            AbstractC1849c abstractC1849c = this.f3097i;
            if (AbstractC3284h.m5894a(abstractC1849c, c1852f)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC1849c instanceof C1853g) {
                textPaint.setStyle(Paint.Style.STROKE);
                C1853g c1853g = (C1853g) abstractC1849c;
                textPaint.setStrokeWidth(c1853g.f6427b);
                c1853g.getClass();
                textPaint.setStrokeMiter(4.0f);
                c1853g.getClass();
                textPaint.setStrokeJoin(Paint.Join.MITER);
                int i4 = c1853g.f6428c;
                if (i4 == 0) {
                    cap = Paint.Cap.BUTT;
                } else if (i4 == 1) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = i4 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                c1853g.getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
