package p228z0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: z0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C3486v extends Canvas {

    /* JADX INFO: renamed from: a */
    public Canvas f11790a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3468d.f11754a.m6077a(canvas, path);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3468d.f11754a.m6081e(canvas, rectF);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipPath(path, op);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(rectF, op);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.concat(matrix);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6082a(canvas);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i4, int i5, int i6, int i7) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawARGB(i4, i5, i6, i7);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f, float f4, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawArc(rectF, f, f4, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i4, int i5, float[] fArr, int i6, int[] iArr, int i7, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmapMesh(bitmap, i4, i5, fArr, i6, iArr, i7, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f, float f4, float f5, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawCircle(f, f4, f5, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawColor(i4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f, float f4, RectF rectF2, float f5, float f6, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6086e(canvas, rectF, f, f4, rectF2, f5, f6, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i4, float[] fArr, int i5, int i6, Font font, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3471g.f11757a.m6094a(canvas, iArr, i4, fArr, i5, i6, font, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f, float f4, float f5, float f6, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawLine(f, f4, f5, f6, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i4, int i5, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawLines(fArr, i4, i5, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawOval(rectF, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPaint(paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3471g.f11757a.m6095b(canvas, ninePatch, rect, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPicture(picture);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPoint(f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i4, int i5, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPoints(fArr, i4, i5, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i4, int i5, float[] fArr, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPosText(cArr, i4, i5, fArr, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i4, int i5, int i6) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawRGB(i4, i5, i6);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawRect(rectF, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6088g(canvas, renderNode);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawRoundRect(rectF, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i4, int i5, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawText(cArr, i4, i5, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i4, int i5, Path path, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawTextOnPath(cArr, i4, i5, path, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i4, int i5, int i6, int i7, float f, float f4, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3467c.f11753a.m6076b(canvas, cArr, i4, i5, i6, i7, f, f4, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i4, float[] fArr, int i5, float[] fArr2, int i6, int[] iArr, int i7, short[] sArr, int i8, int i9, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawVertices(vertexMode, i4, fArr, i5, fArr2, i6, iArr, i7, sArr, i8, i9, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6090i(canvas);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        Canvas canvas = this.f11790a;
        if (canvas == null) {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getDensity();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getDrawFilter();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getHeight();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.getMatrix(matrix);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getMaximumBitmapHeight();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getMaximumBitmapWidth();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getSaveCount();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.getWidth();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.isOpaque();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.quickReject(rectF, edgeType);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.restore();
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.restoreToCount(i4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.rotate(f);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.save();
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint, i4);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i4, int i5) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i4, i5);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void scale(float f, float f4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.scale(f, f4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.setBitmap(bitmap);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.setDensity(i4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.setDrawFilter(drawFilter);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.setMatrix(matrix);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void skew(float f, float f4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.skew(f, f4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void translate(float f, float f4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.translate(f, f4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3468d.f11754a.m6080d(canvas, rect);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipPath(path);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(rect, op);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f, float f4, float f5, float f6, float f7, float f8, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawArc(f, f4, f5, f6, f7, f8, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6084c(canvas, j4);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawLines(fArr, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f, float f4, float f5, float f6, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawOval(f, f4, f5, f6, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3471g.f11757a.m6096c(canvas, ninePatch, rectF, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPicture(picture, rectF);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPoints(fArr, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPosText(str, fArr, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f, float f4, float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawRoundRect(f, f4, f5, f6, f7, f8, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawText(str, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawTextOnPath(str, path, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3470f.f11756a.m6093c(canvas, rectF);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i4);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f, float f4, float f5, float f6) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3468d.f11754a.m6078b(canvas, f, f4, f5, f6);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(rectF);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i4, PorterDuff.Mode mode) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawColor(i4, mode);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawPicture(picture, rect);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f, float f4, float f5, float f6, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawRect(f, f4, f5, f6, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i4, int i5, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawText(str, i4, i5, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.quickReject(path, edgeType);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f, float f4, float f5, float f6, Paint paint, int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayer(f, f4, f5, f6, paint, i4);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f, float f4, float f5, float f6, int i4, int i5) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f, f4, f5, f6, i4, i5);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i4, int i5, int i6, int i7) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3468d.f11754a.m6079c(canvas, i4, i5, i6, i7);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(rect);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i4, int i5, float f, float f4, int i6, int i7, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i4, i5, f, f4, i6, i7, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i4, BlendMode blendMode) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6083b(canvas, i4, blendMode);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6087f(canvas, rectF, fArr, rectF2, fArr2, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i4, int i5, float f, float f4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawText(charSequence, i4, i5, f, f4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i4, int i5, int i6, int i7, float f, float f4, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3467c.f11753a.m6075a(canvas, charSequence, i4, i5, i6, i7, f, f4, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3470f.f11756a.m6092b(canvas, path);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f, float f4, float f5, float f6, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayer(f, f4, f5, f6, paint);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f, float f4, float f5, float f6, int i4) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f, f4, f5, f6, i4);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f, float f4, float f5, float f6, Region.Op op) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(f, f4, f5, f6, op);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i4, int i5, int i6, int i7, int i8, int i9, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i4, i5, i6, i7, i8, i9, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j4, BlendMode blendMode) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6085d(canvas, j4, blendMode);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f, float f4, float f5, float f6, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.quickReject(f, f4, f5, f6, edgeType);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f, float f4, float f5, float f6) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(f, f4, f5, f6);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, matrix, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f, float f4, float f5, float f6) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return C3470f.f11756a.m6091a(canvas, f, f4, f5, f6);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i4, int i5, int i6, int i7) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            return canvas.clipRect(i4, i5, i6, i7);
        }
        AbstractC3284h.m5903j("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i4, int i5, int i6, int i7, float f, float f4, boolean z4, Paint paint) {
        Canvas canvas = this.f11790a;
        if (canvas != null) {
            C3469e.f11755a.m6089h(canvas, measuredText, i4, i5, i6, i7, f, f4, z4, paint);
        } else {
            AbstractC3284h.m5903j("nativeCanvas");
            throw null;
        }
    }
}
