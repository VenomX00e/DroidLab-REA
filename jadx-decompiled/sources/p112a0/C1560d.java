package p112a0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import p068O1.C1122A;
import p107Z.C1506c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1560d implements InterfaceC1571o {

    /* JADX INFO: renamed from: a */
    public Canvas f5377a = AbstractC1561e.f5380a;

    /* JADX INFO: renamed from: b */
    public Rect f5378b;

    /* JADX INFO: renamed from: c */
    public Rect f5379c;

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: a */
    public final void mo2930a(float f, float f4, float f5, float f6, C1122A c1122a) {
        this.f5377a.drawRect(f, f4, f5, f6, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: b */
    public final void mo2931b(InterfaceC1546E interfaceC1546E, C1122A c1122a) {
        Canvas canvas = this.f5377a;
        if (!(interfaceC1546E instanceof C1565i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C1565i) interfaceC1546E).f5384a, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: c */
    public final void mo2932c(float f, float f4) {
        this.f5377a.scale(f, f4);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: d */
    public final void mo2933d(float f) {
        this.f5377a.rotate(f);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: e */
    public final void mo2934e(float f, float f4, float f5, float f6, C1122A c1122a) {
        this.f5377a.drawOval(f, f4, f5, f6, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: f */
    public final void mo2935f(InterfaceC1546E interfaceC1546E) {
        Canvas canvas = this.f5377a;
        if (!(interfaceC1546E instanceof C1565i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C1565i) interfaceC1546E).f5384a, Region.Op.INTERSECT);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: h */
    public final void mo2936h(float f, float f4, float f5, float f6, int i4) {
        this.f5377a.clipRect(f, f4, f5, f6, i4 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: i */
    public final void mo2937i(float f, long j4, C1122A c1122a) {
        this.f5377a.drawCircle(C1506c.m2722d(j4), C1506c.m2723e(j4), f, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: j */
    public final void mo2938j(float f, float f4) {
        this.f5377a.translate(f, f4);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: k */
    public final void mo2939k() {
        this.f5377a.restore();
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: l */
    public final void mo2940l() {
        this.f5377a.save();
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: m */
    public final void mo2941m() {
        AbstractC1570n.m2968i(this.f5377a, false);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: n */
    public final void mo2942n(float f, float f4, float f5, float f6, float f7, float f8, C1122A c1122a) {
        this.f5377a.drawArc(f, f4, f5, f6, f7, f8, false, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: o */
    public final void mo2943o(C1563g c1563g, long j4, long j5, long j6, C1122A c1122a) {
        if (this.f5378b == null) {
            this.f5378b = new Rect();
            this.f5379c = new Rect();
        }
        Canvas canvas = this.f5377a;
        if (c1563g == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
        }
        Bitmap bitmap = c1563g.f5381a;
        Rect rect = this.f5378b;
        AbstractC3284h.m5895b(rect);
        int i4 = (int) (j4 >> 32);
        rect.left = i4;
        int i5 = (int) (j4 & 4294967295L);
        rect.top = i5;
        rect.right = i4 + ((int) (j5 >> 32));
        rect.bottom = i5 + ((int) (j5 & 4294967295L));
        Rect rect2 = this.f5379c;
        AbstractC3284h.m5895b(rect2);
        int i6 = (int) 0;
        rect2.left = i6;
        int i7 = (int) 0;
        rect2.top = i7;
        rect2.right = i6 + ((int) (j6 >> 32));
        rect2.bottom = i7 + ((int) (4294967295L & j6));
        canvas.drawBitmap(bitmap, rect, rect2, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: p */
    public final void mo2944p(float f, float f4, float f5, float f6, float f7, float f8, C1122A c1122a) {
        this.f5377a.drawRoundRect(f, f4, f5, f6, f7, f8, (Paint) c1122a.f4139b);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: q */
    public final void mo2945q(float[] fArr) {
        int i4 = 0;
        while (i4 < 4) {
            int i5 = 0;
            while (i5 < 4) {
                if (fArr[(i4 * 4) + i5] != (i4 == i5 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f = fArr[0];
                    float f4 = fArr[1];
                    float f5 = fArr[2];
                    float f6 = fArr[3];
                    float f7 = fArr[4];
                    float f8 = fArr[5];
                    float f9 = fArr[6];
                    float f10 = fArr[7];
                    float f11 = fArr[8];
                    float f12 = fArr[12];
                    float f13 = fArr[13];
                    float f14 = fArr[15];
                    fArr[0] = f;
                    fArr[1] = f7;
                    fArr[2] = f12;
                    fArr[3] = f4;
                    fArr[4] = f8;
                    fArr[5] = f13;
                    fArr[6] = f6;
                    fArr[7] = f10;
                    fArr[8] = f14;
                    matrix.setValues(fArr);
                    fArr[0] = f;
                    fArr[1] = f4;
                    fArr[2] = f5;
                    fArr[3] = f6;
                    fArr[4] = f7;
                    fArr[5] = f8;
                    fArr[6] = f9;
                    fArr[7] = f10;
                    fArr[8] = f11;
                    this.f5377a.concat(matrix);
                    return;
                }
                i5++;
            }
            i4++;
        }
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: r */
    public final void mo2946r() {
        AbstractC1570n.m2968i(this.f5377a, true);
    }

    @Override // p112a0.InterfaceC1571o
    /* JADX INFO: renamed from: s */
    public final void mo2947s(long j4, long j5, C1122A c1122a) {
        this.f5377a.drawLine(C1506c.m2722d(j4), C1506c.m2723e(j4), C1506c.m2722d(j5), C1506c.m2723e(j5), (Paint) c1122a.f4139b);
    }
}
