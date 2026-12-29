package p018D2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0303i2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Bitmap f1260a;

    /* JADX INFO: renamed from: b */
    public final float f1261b;

    /* JADX INFO: renamed from: c */
    public final Paint f1262c = new Paint(3);

    /* JADX INFO: renamed from: d */
    public final Paint f1263d;

    /* JADX INFO: renamed from: e */
    public final Paint f1264e;

    /* JADX INFO: renamed from: f */
    public float f1265f;

    /* JADX INFO: renamed from: g */
    public float f1266g;

    /* JADX INFO: renamed from: h */
    public float f1267h;

    /* JADX INFO: renamed from: i */
    public float f1268i;

    /* JADX INFO: renamed from: j */
    public String f1269j;

    /* JADX INFO: renamed from: k */
    public float f1270k;

    /* JADX INFO: renamed from: l */
    public Bitmap f1271l;

    /* JADX INFO: renamed from: m */
    public Bitmap f1272m;

    /* JADX INFO: renamed from: n */
    public String f1273n;

    /* JADX INFO: renamed from: o */
    public float f1274o;

    /* JADX INFO: renamed from: p */
    public final RectF f1275p;

    /* JADX INFO: renamed from: q */
    public final RectF f1276q;

    /* JADX INFO: renamed from: r */
    public final Path f1277r;

    public C0303i2(Bitmap bitmap, float f, float f4, float f5, float f6, float f7, String str, float f8) {
        this.f1260a = bitmap;
        this.f1261b = f;
        Paint paint = new Paint(1);
        this.f1263d = paint;
        this.f1264e = new Paint(1);
        this.f1265f = AbstractC3457a.m6058o(f4, -1.0f, 1.0f);
        this.f1266g = AbstractC3457a.m6058o(f5, -1.0f, 1.0f);
        this.f1267h = AbstractC3457a.m6058o(f6, 1.0f, 2.4f);
        this.f1268i = AbstractC3457a.m6058o(f7, 0.0f, 80.0f);
        this.f1269j = str;
        this.f1270k = AbstractC3457a.m6058o(f8, 0.0f, 100.0f);
        this.f1271l = bitmap;
        this.f1274o = -1.0f;
        this.f1275p = new RectF();
        this.f1276q = new RectF();
        this.f1277r = new Path();
        paint.setColor(Color.argb((int) ((this.f1268i / 100.0f) * 255.0f), 0, 0, 0));
        m674a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public final void m674a() {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        float fM6058o = AbstractC3457a.m6058o(this.f1270k / 100.0f, 0.0f, 1.0f);
        boolean zM5894a = AbstractC3284h.m5894a(this.f1269j, "blur");
        Paint paint = this.f1262c;
        Bitmap bitmap5 = this.f1260a;
        if (zM5894a && fM6058o > 0.0f) {
            float fM6058o2 = AbstractC3457a.m6058o(22.0f * fM6058o, 1.0f, 25.0f);
            float fM6058o3 = AbstractC3457a.m6058o(0.75f - (fM6058o * 0.4f), 0.35f, 0.75f);
            if (!AbstractC3284h.m5894a(this.f1273n, "blur") || Math.abs(this.f1274o - this.f1270k) >= 1.0f || (bitmap4 = this.f1272m) == null || bitmap4.isRecycled()) {
                Bitmap bitmap6 = this.f1272m;
                if (bitmap6 != null && bitmap6 != bitmap5 && !bitmap6.isRecycled() && (bitmap3 = this.f1272m) != null) {
                    bitmap3.recycle();
                }
                this.f1272m = AbstractC3457a.m6008C(bitmap5, fM6058o2, fM6058o3);
                this.f1273n = "blur";
                this.f1274o = this.f1270k;
            }
            Bitmap bitmap7 = this.f1272m;
            if (bitmap7 != null) {
                bitmap5 = bitmap7;
            }
            this.f1271l = bitmap5;
            paint.setColorFilter(null);
            return;
        }
        if (AbstractC3284h.m5894a(this.f1269j, "atmosphere") && fM6058o > 0.0f) {
            float f = 8.0f * fM6058o;
            float fM6058o4 = AbstractC3457a.m6058o(f, 1.0f, 12.0f);
            float fM6058o5 = AbstractC3457a.m6058o(0.8f - (0.35f * fM6058o), 0.45f, 0.8f);
            if (!AbstractC3284h.m5894a(this.f1273n, "atmosphere") || Math.abs(this.f1274o - this.f1270k) >= 1.0f || (bitmap2 = this.f1272m) == null || bitmap2.isRecycled()) {
                Bitmap bitmap8 = this.f1272m;
                if (bitmap8 != null && bitmap8 != bitmap5 && !bitmap8.isRecycled() && (bitmap = this.f1272m) != null) {
                    bitmap.recycle();
                }
                this.f1272m = AbstractC3457a.m6008C(bitmap5, fM6058o4, fM6058o5);
                this.f1273n = "atmosphere";
                this.f1274o = this.f1270k;
            }
            Bitmap bitmap9 = this.f1272m;
            if (bitmap9 != null) {
                bitmap5 = bitmap9;
            }
            this.f1271l = bitmap5;
            paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{(0.15f * fM6058o) + 1.0f, 0.0f, 0.0f, 0.0f, 10.0f * fM6058o, 0.0f, (0.1f * fM6058o) + 1.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, (0.2f * fM6058o) + 1.0f, 0.0f, fM6058o * 18.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
            return;
        }
        Bitmap bitmap10 = this.f1272m;
        if (bitmap10 != null && bitmap10 != bitmap5 && !bitmap10.isRecycled()) {
            Bitmap bitmap11 = this.f1272m;
            if (bitmap11 != null) {
                bitmap11.recycle();
            }
            this.f1272m = null;
        }
        this.f1273n = null;
        this.f1274o = -1.0f;
        this.f1271l = bitmap5;
        String str = this.f1269j;
        switch (str.hashCode()) {
            case -1914143161:
                if (str.equals("eclipse")) {
                    float fM6058o6 = AbstractC3457a.m6058o(1.0f - (0.42f * fM6058o), 0.2f, 1.0f);
                    float f4 = fM6058o * (-15.0f);
                    paint.setColorFilter(new ColorMatrixColorFilter(new float[]{fM6058o6, 0.0f, 0.0f, 0.0f, f4, 0.0f, fM6058o6, 0.0f, 0.0f, f4, 0.0f, 0.0f, fM6058o6, 0.0f, f4, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    return;
                }
                break;
            case 3387050:
                if (str.equals("noir")) {
                    float f5 = (fM6058o * 0.35f) + 1.0f;
                    float f6 = (-0.175f) * fM6058o * 255.0f;
                    float f7 = 1.0f - fM6058o;
                    float f8 = fM6058o * 0.7152f * f5;
                    float f9 = fM6058o * 0.0722f * f5;
                    float f10 = fM6058o * 0.2126f * f5;
                    paint.setColorFilter(new ColorMatrixColorFilter(new float[]{AbstractC1489d.m2674x(f7, 0.7874f, 0.2126f, f5), f8, f9, 0.0f, f6, f10, AbstractC1489d.m2674x(f7, 0.2848f, 0.7152f, f5), f9, 0.0f, f6, f10, f8, AbstractC1489d.m2674x(f7, 0.9278f, 0.0722f, f5), 0.0f, f6, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    return;
                }
                break;
            case 112220286:
                if (str.equals("vivid")) {
                    float f11 = (fM6058o * 0.9f) + 1.0f;
                    float f12 = 1.0f - f11;
                    float f13 = 0.2126f * f12;
                    float f14 = 0.7152f * f12;
                    float f15 = f12 * 0.0722f;
                    paint.setColorFilter(new ColorMatrixColorFilter(new float[]{f13 + f11, f14, f15, 0.0f, 0.0f, f13, f14 + f11, f15, 0.0f, 0.0f, f13, f14, f11 + f15, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    return;
                }
                break;
            case 1666505986:
                if (str.equals("mono_dither")) {
                    paint.setColorFilter(new ColorMatrixColorFilter(new float[]{0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    return;
                }
                break;
            case 2011742320:
                if (str.equals("duotone")) {
                    paint.setColorFilter(new ColorMatrixColorFilter(new float[]{0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.2126f, 0.7152f, 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    return;
                }
                break;
        }
        paint.setColorFilter(null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        AbstractC3284h.m5898e(canvas2, "canvas");
        if (getBounds().isEmpty() || this.f1271l.isRecycled()) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f1276q;
        rectF.set(bounds);
        int iSave = canvas2.save();
        Path path = this.f1277r;
        path.reset();
        Path.Direction direction = Path.Direction.CW;
        float f = this.f1261b;
        path.addRoundRect(rectF, f, f, direction);
        canvas2.clipPath(path);
        float fMax = Math.max(getBounds().width() / this.f1271l.getWidth(), getBounds().height() / this.f1271l.getHeight()) * this.f1267h;
        float width = this.f1271l.getWidth() * fMax;
        float height = this.f1271l.getHeight() * fMax;
        float fWidth = getBounds().width() - width;
        float fHeight = getBounds().height() - height;
        float f4 = (((this.f1265f + 1.0f) / 2.0f) * fWidth) + getBounds().left;
        float f5 = (((this.f1266g + 1.0f) / 2.0f) * fHeight) + getBounds().top;
        RectF rectF2 = this.f1275p;
        rectF2.set(f4, f5, width + f4, height + f5);
        Shader shader = null;
        canvas2.drawBitmap(this.f1271l, (Rect) null, rectF2, this.f1262c);
        float fM6058o = AbstractC3457a.m6058o(this.f1270k / 100.0f, 0.0f, 1.0f);
        if (fM6058o > 0.0f) {
            String str = this.f1269j;
            int iHashCode = str.hashCode();
            int i4 = 255;
            int i5 = 0;
            Paint paint = this.f1264e;
            switch (iHashCode) {
                case -143044020:
                    if (str.equals("pixelate")) {
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(1.5f);
                        paint.setColor(Color.argb((int) (fM6058o * 60.0f), 0, 0, 0));
                        float f6 = rectF.left;
                        while (f6 < rectF.right) {
                            canvas2.drawLine(f6, rectF.top, f6, rectF.bottom, paint);
                            f6 += 20.0f;
                            canvas2 = canvas;
                        }
                        for (float f7 = rectF.top; f7 < rectF.bottom; f7 += 20.0f) {
                            canvas.drawLine(rectF.left, f7, rectF.right, f7, paint);
                        }
                        canvas2 = canvas;
                    }
                    break;
                case -53094363:
                    if (str.equals("halftone")) {
                        paint.setStyle(Paint.Style.FILL);
                        paint.setColor(Color.argb((int) (100.0f * fM6058o), 0, 0, 0));
                        float f8 = rectF.top + 9.0f;
                        int i6 = 0;
                        while (f8 < rectF.bottom) {
                            for (float f9 = rectF.left + (i6 % 2 == 0 ? 0.0f : 9.0f) + 9.0f; f9 < rectF.right; f9 += 18.0f) {
                                canvas2.drawCircle(f9, f8, 3.2f * fM6058o, paint);
                            }
                            f8 += 18.0f;
                            i6++;
                        }
                    }
                    break;
                case 98436988:
                    if (str.equals("glass")) {
                        paint.setStyle(Paint.Style.FILL);
                        float f10 = rectF.left;
                        while (f10 < rectF.right) {
                            float f11 = 24.0f + f10;
                            RectF rectF3 = new RectF(f10, rectF.top, f11, rectF.bottom);
                            int i7 = (int) (35.0f * fM6058o);
                            paint.setShader(new LinearGradient(rectF3.left, 0.0f, rectF3.right, 0.0f, new int[]{Color.argb(i7, i4, i4, i4), Color.argb((int) (fM6058o * 55.0f), i5, i5, i5), Color.argb(i7, 255, 255, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                            canvas2.drawRect(rectF3, paint);
                            f10 = f11;
                            i4 = 255;
                            shader = null;
                            i5 = 0;
                        }
                        paint.setShader(shader);
                    }
                    break;
                case 694303607:
                    if (str.equals("dot_matrix")) {
                        paint.setStyle(Paint.Style.FILL);
                        paint.setColor(Color.argb((int) (90.0f * fM6058o), 0, 0, 0));
                        for (float f12 = rectF.top + 7.0f; f12 < rectF.bottom; f12 += 14.0f) {
                            for (float f13 = rectF.left + 7.0f; f13 < rectF.right; f13 += 14.0f) {
                                canvas2.drawCircle(f13, f12, fM6058o * 2.5f, paint);
                            }
                        }
                    }
                    break;
                case 1666505986:
                    if (str.equals("mono_dither")) {
                        paint.setStyle(Paint.Style.FILL);
                        paint.setColor(Color.argb((int) (fM6058o * 110.0f), 0, 0, 0));
                        float f14 = rectF.top + 4.0f;
                        while (f14 < rectF.bottom) {
                            for (float f15 = rectF.left + (i5 % 2 == 0 ? 0.0f : 4.0f) + 4.0f; f15 < rectF.right; f15 += 10.0f) {
                                canvas2.drawRect(f15, f14, f15 + 2.5f, f14 + 2.5f, paint);
                            }
                            f14 += 10.0f;
                            i5++;
                        }
                    }
                    break;
                case 2011742320:
                    if (str.equals("duotone")) {
                        paint.setStyle(Paint.Style.FILL);
                        paint.setColor(Color.argb((int) (fM6058o * 95.0f), 173, 198, 255));
                        canvas2.drawRect(rectF, paint);
                    }
                    break;
            }
        }
        canvas2.drawRoundRect(rectF, f, f, this.f1263d);
        canvas2.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        AbstractC3284h.m5898e(outline, "outline");
        outline.setRoundRect(getBounds(), this.f1261b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f1262c.setAlpha(i4);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1262c.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
