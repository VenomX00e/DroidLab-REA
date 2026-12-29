package p018D2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.G2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0184G2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f534a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f535b;

    public C0184G2(ActionBarContainer actionBarContainer) {
        this.f535b = actionBarContainer;
    }

    /* JADX INFO: renamed from: a */
    private final void m462a(int i4) {
    }

    /* JADX INFO: renamed from: b */
    private final void m463b(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.f534a) {
            case 0:
                AbstractC3284h.m5898e(canvas, "canvas");
                Rect bounds = getBounds();
                AbstractC3284h.m5897d(bounds, "getBounds(...)");
                float fWidth = bounds.width();
                float fHeight = bounds.height();
                float f = fWidth / 2.0f;
                float f4 = fHeight / 2.0f;
                float f5 = f4 - (fHeight * 0.15f);
                Paint paint = (Paint) this.f535b;
                canvas.drawCircle(f, f5, 0.18f * fWidth, paint);
                paint.setStrokeWidth(0.08f * fWidth);
                paint.setStyle(Paint.Style.STROKE);
                canvas.drawLine(f, f5, f, (0.25f * fHeight) + f4, paint);
                float f6 = fWidth * 0.15f;
                float f7 = f4 - (fHeight * 0.05f);
                canvas.drawLine(f - f6, f7, f + f6, f7, paint);
                paint.setStyle(Paint.Style.FILL);
                break;
            case 1:
                AbstractC3284h.m5898e(canvas, "canvas");
                Rect bounds2 = getBounds();
                AbstractC3284h.m5897d(bounds2, "getBounds(...)");
                float fWidth2 = bounds2.width();
                float fHeight2 = bounds2.height();
                Paint paint2 = (Paint) this.f535b;
                paint2.setStrokeWidth(0.08f * fWidth2);
                float f8 = 0.22f * fWidth2;
                float f9 = fWidth2 * 0.42f;
                float f10 = 0.42f * fHeight2;
                paint2.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(f9, f10, f8, paint2);
                float f11 = f8 * 0.7071f;
                canvas.drawLine(f9 + f11, f10 + f11, fWidth2 * 0.78f, fHeight2 * 0.78f, paint2);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3284h.m5898e(canvas, "canvas");
                float fWidth3 = getBounds().width();
                float fHeight3 = getBounds().height();
                float f12 = fWidth3 * 0.75f;
                float f13 = 0.75f * fHeight3;
                Paint paint3 = (Paint) this.f535b;
                canvas.drawLine(fWidth3 * 0.25f, 0.25f * fHeight3, f12, f13, paint3);
                canvas.drawLine(fWidth3 * 0.35f, f13, f12, f13, paint3);
                canvas.drawLine(f12, fHeight3 * 0.35f, f12, f13, paint3);
                break;
            default:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f535b;
                if (actionBarContainer.f5549o) {
                    Drawable drawable = actionBarContainer.f5548n;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.f5546l;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f5547m;
                    if (drawable3 != null && actionBarContainer.f5550p) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f534a) {
            case 0:
                return -3;
            case 1:
                return -3;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return -3;
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        switch (this.f534a) {
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f535b;
                if (!actionBarContainer.f5549o) {
                    Drawable drawable = actionBarContainer.f5546l;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else {
                    Drawable drawable2 = actionBarContainer.f5548n;
                    if (drawable2 != null) {
                        drawable2.getOutline(outline);
                    }
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        switch (this.f534a) {
            case 0:
                ((Paint) this.f535b).setAlpha(i4);
                break;
            case 1:
                ((Paint) this.f535b).setAlpha(i4);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Paint) this.f535b).setAlpha(i4);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.f534a) {
            case 0:
                ((Paint) this.f535b).setColorFilter(colorFilter);
                break;
            case 1:
                ((Paint) this.f535b).setColorFilter(colorFilter);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Paint) this.f535b).setColorFilter(colorFilter);
                break;
        }
    }

    public C0184G2(boolean z4) {
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor(z4 ? "#adc6ff" : "#4DFFFFFF"));
        paint.setStyle(Paint.Style.FILL);
        this.f535b = paint;
    }

    public C0184G2() {
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#adc6ff"));
        paint.setStyle(Paint.Style.STROKE);
        this.f535b = paint;
    }

    public C0184G2(C0279d3 c0279d3) {
        Paint paint = new Paint(1);
        paint.setColor(Color.argb(180, 255, 255, 255));
        paint.setStrokeWidth(c0279d3.m645c(1.6f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        this.f535b = paint;
    }
}
