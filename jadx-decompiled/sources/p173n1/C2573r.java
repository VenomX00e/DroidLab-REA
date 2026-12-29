package p173n1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import p019D3.AbstractC0388i;
import p023E2.C0417j;
import p178o1.C2661a;

/* JADX INFO: renamed from: n1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2573r extends ReplacementSpan {

    /* JADX INFO: renamed from: j */
    public final C2572q f8839j;

    /* JADX INFO: renamed from: m */
    public TextPaint f8842m;

    /* JADX INFO: renamed from: i */
    public final Paint.FontMetricsInt f8838i = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: k */
    public short f8840k = -1;

    /* JADX INFO: renamed from: l */
    public float f8841l = 1.0f;

    public C2573r(C2572q c2572q) {
        AbstractC0388i.m947s(c2572q, "rasterizer cannot be null");
        this.f8839j = c2572q;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i4, i5, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f8842m;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f8842m = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i6, f + this.f8840k, i8, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        C2564i.m4963a().getClass();
        float f4 = i7;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        C2572q c2572q = this.f8839j;
        C0417j c0417j = c2572q.f8836b;
        Typeface typeface = (Typeface) c0417j.f2046l;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c0417j.f2044j, c2572q.f8835a * 2, 2, f, f4, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f8838i;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C2572q c2572q = this.f8839j;
        C2661a c2661aM4972b = c2572q.m4972b();
        int iM5124a = c2661aM4972b.m5124a(14);
        this.f8841l = fAbs / (iM5124a != 0 ? c2661aM4972b.f9064b.getShort(iM5124a + c2661aM4972b.f9063a) : (short) 0);
        C2661a c2661aM4972b2 = c2572q.m4972b();
        int iM5124a2 = c2661aM4972b2.m5124a(14);
        if (iM5124a2 != 0) {
            c2661aM4972b2.f9064b.getShort(iM5124a2 + c2661aM4972b2.f9063a);
        }
        C2661a c2661aM4972b3 = c2572q.m4972b();
        int iM5124a3 = c2661aM4972b3.m5124a(12);
        short s4 = (short) ((iM5124a3 != 0 ? c2661aM4972b3.f9064b.getShort(iM5124a3 + c2661aM4972b3.f9063a) : (short) 0) * this.f8841l);
        this.f8840k = s4;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s4;
    }
}
