package p158k0;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p107Z.C1506c;
import p110Z2.C1522a;
import p183p2.AbstractC2686a;
import p191r0.C2974r;

/* JADX INFO: renamed from: k0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2384c {

    /* JADX INFO: renamed from: a */
    public long f8282a;

    /* JADX INFO: renamed from: b */
    public final SparseLongArray f8283b = new SparseLongArray();

    /* JADX INFO: renamed from: c */
    public final SparseBooleanArray f8284c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d */
    public final ArrayList f8285d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public int f8286e = -1;

    /* JADX INFO: renamed from: f */
    public int f8287f = -1;

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:72:0x013c  */
    /* JADX WARN: Code duplicated, block: B:74:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0146  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:80:0x014c  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bb  */
    /* JADX INFO: renamed from: a */
    public final C1522a m4698a(MotionEvent motionEvent, C2974r c2974r) {
        long j4;
        int i4;
        int i5;
        long jValueAt;
        long j5;
        long jM5672r;
        long jM4699a;
        long jM5663E;
        int toolType;
        int i6;
        int historySize;
        int i7;
        char c2;
        long jM5193e;
        float historicalX;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f8283b;
        SparseBooleanArray sparseBooleanArray = this.f8284c;
        int i8 = 3;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f8286e || source != this.f8287f) {
                this.f8286e = toolType2;
                this.f8287f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j4 = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j6 = this.f8282a;
                this.f8282a = j6 + 1;
                sparseLongArray.put(pointerId, j6);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 != 9) {
            j4 = 1;
        } else {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j7 = this.f8282a;
                j4 = 1;
                this.f8282a = j7 + 1;
                sparseLongArray.put(pointerId2, j7);
            } else {
                j4 = 1;
            }
        }
        boolean z4 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z5 = actionMasked == 8;
        if (z4) {
            i4 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i4 = 1;
        }
        int actionIndex2 = actionMasked != i4 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f8285d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i9 = 0;
        while (i9 < pointerCount) {
            boolean z6 = (z4 || i9 == actionIndex2 || (z5 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i9);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j8 = this.f8282a;
                this.f8282a = j8 + j4;
                sparseLongArray.put(pointerId3, j8);
                jValueAt = j8;
            }
            float pressure = motionEvent.getPressure(i9);
            long jM5193e2 = AbstractC2686a.m5193e(motionEvent.getX(i9), motionEvent.getY(i9));
            long jM2719a = C1506c.m2719a(jM5193e2, i8);
            if (i9 == 0) {
                jM4699a = AbstractC2686a.m5193e(motionEvent.getRawX(), motionEvent.getRawY());
                jM5663E = c2974r.m5663E(jM4699a);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jM4699a = C2385d.f8288a.m4699a(motionEvent, i9);
                    jM5663E = c2974r.m5663E(jM4699a);
                } else {
                    j5 = jM5193e2;
                    jM5672r = c2974r.m5672r(jM5193e2);
                }
                toolType = motionEvent.getToolType(i9);
                if (toolType == 0) {
                    i6 = 0;
                } else if (toolType != 1) {
                    i6 = 1;
                } else if (toolType != 2) {
                    i6 = i8;
                } else if (toolType != i8) {
                    i6 = 2;
                } else if (toolType != 4) {
                    i6 = 0;
                } else {
                    i6 = 4;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i7 = 0; i7 < historySize; i7++) {
                    historicalX = motionEvent.getHistoricalX(i9, i7);
                    float historicalY = motionEvent.getHistoricalY(i9, i7);
                    if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        long jM5193e3 = AbstractC2686a.m5193e(historicalX, historicalY);
                        arrayList2.add(new C2383b(motionEvent.getHistoricalEventTime(i7), jM5193e3, jM5193e3));
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c2 = '\n';
                    jM5193e = AbstractC2686a.m5193e(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c2 = '\n';
                    jM5193e = 0;
                }
                arrayList.add(new C2397p(jValueAt, motionEvent.getEventTime(), jM5672r, j5, z6, pressure, i6, sparseBooleanArray.get(motionEvent.getPointerId(i9), false), arrayList2, jM5193e, jM2719a));
                i9++;
                z5 = z5;
                z4 = z4;
                i8 = 3;
            }
            jM5672r = jM4699a;
            j5 = jM5663E;
            toolType = motionEvent.getToolType(i9);
            if (toolType == 0) {
                i6 = 0;
            } else if (toolType != 1) {
                i6 = 1;
            } else if (toolType != 2) {
                i6 = i8;
            } else if (toolType != i8) {
                i6 = 2;
            } else if (toolType != 4) {
                i6 = 0;
            } else {
                i6 = 4;
            }
            ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i7 < historySize) {
                historicalX = motionEvent.getHistoricalX(i9, i7);
                float historicalY2 = motionEvent.getHistoricalY(i9, i7);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c2 = '\n';
                jM5193e = AbstractC2686a.m5193e(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c2 = '\n';
                jM5193e = 0;
            }
            arrayList.add(new C2397p(jValueAt, motionEvent.getEventTime(), jM5672r, j5, z6, pressure, i6, sparseBooleanArray.get(motionEvent.getPointerId(i9), false), arrayList3, jM5193e, jM2719a));
            i9++;
            z5 = z5;
            z4 = z4;
            i8 = 3;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i5 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i5 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i10 = i5;
                while (true) {
                    if (i10 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i10) == iKeyAt) {
                        break;
                    }
                    i10++;
                }
            }
        }
        motionEvent.getEventTime();
        return new C1522a(12, arrayList, motionEvent, false);
    }
}
