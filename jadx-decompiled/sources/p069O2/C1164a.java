package p069O2;

import android.content.Context;
import android.graphics.Matrix;
import android.util.LongSparseArray;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import io.flutter.embedding.engine.renderer.C2255h;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.PriorityQueue;
import p011C0.C0072s;

/* JADX INFO: renamed from: O2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1164a {

    /* JADX INFO: renamed from: e */
    public static final Matrix f4335e = new Matrix();

    /* JADX INFO: renamed from: a */
    public final C2255h f4336a;

    /* JADX INFO: renamed from: b */
    public final C0072s f4337b;

    /* JADX INFO: renamed from: c */
    public final boolean f4338c;

    /* JADX INFO: renamed from: d */
    public final HashMap f4339d = new HashMap();

    public C1164a(C2255h c2255h, boolean z4) {
        this.f4336a = c2255h;
        if (C0072s.f198l == null) {
            C0072s.f198l = new C0072s(17);
        }
        this.f4337b = C0072s.f198l;
        this.f4338c = z4;
    }

    /* JADX INFO: renamed from: b */
    public static int m2093b(int i4) {
        if (i4 == 0) {
            return 4;
        }
        if (i4 != 1) {
            if (i4 == 5) {
                return 4;
            }
            if (i4 != 6) {
                if (i4 == 2) {
                    return 5;
                }
                if (i4 != 7) {
                    if (i4 == 3) {
                        return 0;
                    }
                    if (i4 != 8) {
                        return -1;
                    }
                }
                return 3;
            }
        }
        return 6;
    }

    /* JADX INFO: renamed from: a */
    public final void m2094a(MotionEvent motionEvent, int i4, int i5, int i6, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i7;
        int i8;
        long buttonState;
        int i9;
        long jIncrementAndGet;
        int i10;
        double max;
        double min;
        double d3;
        double d4;
        double scaledHorizontalScrollFactor;
        double scaledVerticalScrollFactor;
        InputDevice.MotionRange motionRange;
        if (i5 == -1) {
            return;
        }
        int i11 = 3;
        int pointerId = (motionEvent.getPointerId(i4) << 3) | (motionEvent.getToolType(i4) & 7);
        int toolType = motionEvent.getToolType(i4);
        if (toolType == 1) {
            i11 = 0;
        } else if (toolType == 2) {
            i11 = 2;
        } else if (toolType == 3) {
            i11 = 1;
        } else if (toolType != 4) {
            i11 = 5;
        }
        float[] fArr = {motionEvent.getX(i4), motionEvent.getY(i4)};
        matrix.mapPoints(fArr);
        HashMap map = this.f4339d;
        if (i11 == 1) {
            i7 = 0;
            i8 = 1;
            buttonState = motionEvent.getButtonState() & 31;
            if (buttonState == 0 && motionEvent.getSource() == 8194 && i5 == 4) {
                map.put(Integer.valueOf(pointerId), fArr);
            }
        } else {
            i7 = 0;
            i8 = 1;
            buttonState = i11 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean zContainsKey = map.containsKey(Integer.valueOf(pointerId));
        if (zContainsKey) {
            if (i5 == 4) {
                i9 = 7;
            } else if (i5 == 5) {
                i9 = 8;
            } else {
                i9 = (i5 == 6 || i5 == 0) ? 9 : -1;
            }
            if (i9 == -1) {
                return;
            }
        } else {
            i9 = -1;
        }
        if (this.f4338c) {
            C0072s c0072s = this.f4337b;
            c0072s.getClass();
            jIncrementAndGet = C1163A.f4334a.incrementAndGet();
            ((LongSparseArray) c0072s.f200j).put(jIncrementAndGet, MotionEvent.obtain(motionEvent));
            ((PriorityQueue) c0072s.f201k).add(Long.valueOf(jIncrementAndGet));
        } else {
            jIncrementAndGet = 0;
        }
        int i12 = motionEvent.getActionMasked() == 8 ? i8 : i7;
        long eventTime = motionEvent.getEventTime() * 1000;
        byteBuffer.putLong(jIncrementAndGet);
        byteBuffer.putLong(eventTime);
        if (zContainsKey) {
            byteBuffer.putLong(i9);
            byteBuffer.putLong(4L);
            i10 = i11;
        } else {
            byteBuffer.putLong(i5);
            i10 = i11;
            byteBuffer.putLong(i10);
        }
        byteBuffer.putLong(i12);
        byteBuffer.putLong(pointerId);
        byteBuffer.putLong(0L);
        if (zContainsKey) {
            float[] fArr2 = (float[]) map.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr2[i7]);
            byteBuffer.putDouble(fArr2[i8]);
        } else {
            byteBuffer.putDouble(fArr[i7]);
            byteBuffer.putDouble(fArr[i8]);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(buttonState);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i4));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            max = 1.0d;
            min = 0.0d;
        } else {
            min = motionRange.getMin();
            max = motionRange.getMax();
        }
        byteBuffer.putDouble(min);
        byteBuffer.putDouble(max);
        if (i10 == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(24, i4));
            d3 = 0.0d;
            byteBuffer.putDouble(0.0d);
        } else {
            d3 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(motionEvent.getSize(i4));
        byteBuffer.putDouble(motionEvent.getToolMajor(i4));
        byteBuffer.putDouble(motionEvent.getToolMinor(i4));
        byteBuffer.putDouble(d3);
        byteBuffer.putDouble(d3);
        byteBuffer.putDouble(motionEvent.getAxisValue(8, i4));
        if (i10 == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(25, i4));
        } else {
            byteBuffer.putDouble(d3);
        }
        byteBuffer.putLong(i6);
        if (i12 == i8) {
            if (context != null) {
                scaledHorizontalScrollFactor = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                scaledVerticalScrollFactor = ViewConfiguration.get(context).getScaledVerticalScrollFactor();
            } else {
                scaledHorizontalScrollFactor = 48.0d;
                scaledVerticalScrollFactor = 48.0d;
            }
            double d5 = scaledHorizontalScrollFactor * ((double) (-motionEvent.getAxisValue(10, i4)));
            double d6 = scaledVerticalScrollFactor * ((double) (-motionEvent.getAxisValue(9, i4)));
            byteBuffer.putDouble(d5);
            byteBuffer.putDouble(d6);
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (zContainsKey != 0) {
            float[] fArr3 = (float[]) map.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr[i7] - fArr3[i7]);
            byteBuffer.putDouble(fArr[1] - fArr3[1]);
            d4 = 0.0d;
        } else {
            d4 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d4);
        byteBuffer.putDouble(d4);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d4);
        byteBuffer.putLong(0L);
        if (zContainsKey && i9 == 9) {
            map.remove(Integer.valueOf(pointerId));
        }
    }
}
