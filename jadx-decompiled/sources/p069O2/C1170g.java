package p069O2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.embedding.engine.renderer.InterfaceC2258k;
import java.nio.ByteBuffer;
import java.util.Locale;
import p111a.AbstractC1541a;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: O2.g */
/* JADX INFO: loaded from: classes.dex */
public class C1170g extends View implements InterfaceC2258k {

    /* JADX INFO: renamed from: i */
    public ImageReader f4358i;

    /* JADX INFO: renamed from: j */
    public Image f4359j;

    /* JADX INFO: renamed from: k */
    public Bitmap f4360k;

    /* JADX INFO: renamed from: l */
    public C2255h f4361l;

    /* JADX INFO: renamed from: m */
    public final boolean f4362m;

    /* JADX INFO: renamed from: n */
    public final int f4363n;

    /* JADX INFO: renamed from: o */
    public boolean f4364o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1170g(Context context, int i4, int i5, int i6) {
        super(context, null);
        ImageReader imageReaderM2112f = m2112f(i4, i5);
        this.f4362m = false;
        this.f4364o = false;
        this.f4358i = imageReaderM2112f;
        this.f4363n = i6;
        setAlpha(0.0f);
        this.f4362m = AbstractC1541a.m2807M(getContext());
    }

    /* JADX INFO: renamed from: f */
    public static ImageReader m2112f(int i4, int i5) {
        if (i4 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i4 + ", set width=1");
            i4 = 1;
        }
        if (i5 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i5 + ", set height=1");
            i5 = 1;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i4, i5, 1, 3, 768L) : ImageReader.newInstance(i4, i5, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: a */
    public final void mo2113a() {
        if (this.f4364o) {
            setAlpha(0.0f);
            m2117e();
            this.f4360k = null;
            Image image = this.f4359j;
            if (image != null) {
                image.close();
                this.f4359j = null;
            }
            invalidate();
            this.f4364o = false;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: b */
    public final void mo2114b() {
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: c */
    public final void mo2115c(C2255h c2255h) {
        if (AbstractC2864i.m5506d(this.f4363n) == 0) {
            Surface surface = this.f4358i.getSurface();
            c2255h.f7736b = surface;
            c2255h.f7735a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f4361l = c2255h;
        this.f4364o = true;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    /* JADX INFO: renamed from: d */
    public final void mo2116d() {
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2117e() {
        if (!this.f4364o) {
            return false;
        }
        Image imageAcquireLatestImage = this.f4358i.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image image = this.f4359j;
            if (image != null) {
                image.close();
                this.f4359j = null;
            }
            this.f4359j = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m2118g(int i4, int i5) {
        if (this.f4361l == null) {
            return;
        }
        if (i4 == this.f4358i.getWidth() && i5 == this.f4358i.getHeight()) {
            return;
        }
        Image image = this.f4359j;
        if (image != null) {
            image.close();
            this.f4359j = null;
        }
        this.f4358i.close();
        this.f4358i = m2112f(i4, i5);
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC2258k
    public C2255h getAttachedRenderer() {
        return this.f4361l;
    }

    public ImageReader getImageReader() {
        return this.f4358i;
    }

    public Surface getSurface() {
        return this.f4358i.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f4359j;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                this.f4360k = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f4359j.getHeight();
                    Bitmap bitmap = this.f4360k;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f4360k.getHeight() != height) {
                        this.f4360k = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f4360k.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f4360k;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        if (!this.f4362m) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i4), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i5), View.MeasureSpec.getMode(i5) == 0 ? 1 : 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        if (!(i4 == this.f4358i.getWidth() && i5 == this.f4358i.getHeight()) && this.f4363n == 1 && this.f4364o) {
            m2118g(i4, i5);
            C2255h c2255h = this.f4361l;
            Surface surface = this.f4358i.getSurface();
            c2255h.f7736b = surface;
            c2255h.f7735a.onSurfaceWindowChanged(surface);
        }
    }
}
