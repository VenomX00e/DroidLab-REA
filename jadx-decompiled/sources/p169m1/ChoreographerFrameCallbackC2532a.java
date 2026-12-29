package p169m1;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p052K2.C0979e;
import p158k0.C2396o;
import p162l.C2488j0;
import p176o.C2590I;

/* JADX INFO: renamed from: m1.a */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC2532a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2488j0 f8747i;

    public ChoreographerFrameCallbackC2532a(C2488j0 c2488j0) {
        this.f8747i = c2488j0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:29:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        long j5;
        long j6;
        boolean z4;
        float f;
        float f4;
        C2535d c2535d;
        int i4;
        boolean z5;
        C2533b c2533b = (C2533b) ((C2396o) this.f8747i.f8627b).f8324j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = c2533b.f8750b;
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        int i5 = 0;
        while (i5 < arrayList.size()) {
            C2534c c2534c = (C2534c) arrayList.get(i5);
            if (c2534c == null) {
                i4 = i5;
            } else {
                C2590I c2590i = c2533b.f8749a;
                Long l4 = (Long) c2590i.get(c2534c);
                if (l4 == null) {
                    j5 = c2534c.f8758e;
                    if (j5 == 0) {
                        c2534c.f8758e = jUptimeMillis;
                        c2534c.m4955b(c2534c.f8755b);
                        i4 = i5;
                    } else {
                        j6 = jUptimeMillis - j5;
                        c2534c.f8758e = jUptimeMillis;
                        if (c2534c.f8763j != Float.MAX_VALUE) {
                            C2535d c2535d2 = c2534c.f8762i;
                            double d3 = c2535d2.f8772i;
                            z4 = true;
                            long j7 = j6 / 2;
                            C0979e c0979eM4956a = c2535d2.m4956a(c2534c.f8755b, c2534c.f8754a, j7);
                            C2535d c2535d3 = c2534c.f8762i;
                            c2535d3.f8772i = c2534c.f8763j;
                            c2534c.f8763j = Float.MAX_VALUE;
                            C0979e c0979eM4956a2 = c2535d3.m4956a(c0979eM4956a.f3758a, c0979eM4956a.f3759b, j7);
                            c2534c.f8755b = c0979eM4956a2.f3758a;
                            c2534c.f8754a = c0979eM4956a2.f3759b;
                            f = Float.MAX_VALUE;
                        } else {
                            z4 = true;
                            f = Float.MAX_VALUE;
                            C0979e c0979eM4956a3 = c2534c.f8762i.m4956a(c2534c.f8755b, c2534c.f8754a, j6);
                            c2534c.f8755b = c0979eM4956a3.f3758a;
                            c2534c.f8754a = c0979eM4956a3.f3759b;
                        }
                        float fMax = Math.max(c2534c.f8755b, -3.4028235E38f);
                        c2534c.f8755b = fMax;
                        float fMin = Math.min(fMax, f);
                        c2534c.f8755b = fMin;
                        f4 = c2534c.f8754a;
                        c2535d = c2534c.f8762i;
                        c2535d.getClass();
                        i4 = i5;
                        if (Math.abs(f4) < c2535d.f8768e) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        float fMin2 = Math.min(c2534c.f8755b, f);
                        c2534c.f8755b = fMin2;
                        float fMax2 = Math.max(fMin2, -3.4028235E38f);
                        c2534c.f8755b = fMax2;
                        c2534c.m4955b(fMax2);
                        if (z5) {
                            c2534c.m4954a();
                        }
                    }
                } else if (l4.longValue() < jUptimeMillis2) {
                    c2590i.remove(c2534c);
                    j5 = c2534c.f8758e;
                    if (j5 == 0) {
                        c2534c.f8758e = jUptimeMillis;
                        c2534c.m4955b(c2534c.f8755b);
                        i4 = i5;
                    } else {
                        j6 = jUptimeMillis - j5;
                        c2534c.f8758e = jUptimeMillis;
                        if (c2534c.f8763j != Float.MAX_VALUE) {
                            C2535d c2535d4 = c2534c.f8762i;
                            double d4 = c2535d4.f8772i;
                            z4 = true;
                            long j8 = j6 / 2;
                            C0979e c0979eM4956a4 = c2535d4.m4956a(c2534c.f8755b, c2534c.f8754a, j8);
                            C2535d c2535d5 = c2534c.f8762i;
                            c2535d5.f8772i = c2534c.f8763j;
                            c2534c.f8763j = Float.MAX_VALUE;
                            C0979e c0979eM4956a5 = c2535d5.m4956a(c0979eM4956a4.f3758a, c0979eM4956a4.f3759b, j8);
                            c2534c.f8755b = c0979eM4956a5.f3758a;
                            c2534c.f8754a = c0979eM4956a5.f3759b;
                            f = Float.MAX_VALUE;
                        } else {
                            z4 = true;
                            f = Float.MAX_VALUE;
                            C0979e c0979eM4956a6 = c2534c.f8762i.m4956a(c2534c.f8755b, c2534c.f8754a, j6);
                            c2534c.f8755b = c0979eM4956a6.f3758a;
                            c2534c.f8754a = c0979eM4956a6.f3759b;
                        }
                        float fMax3 = Math.max(c2534c.f8755b, -3.4028235E38f);
                        c2534c.f8755b = fMax3;
                        float fMin3 = Math.min(fMax3, f);
                        c2534c.f8755b = fMin3;
                        f4 = c2534c.f8754a;
                        c2535d = c2534c.f8762i;
                        c2535d.getClass();
                        i4 = i5;
                        if (Math.abs(f4) < c2535d.f8768e || Math.abs(fMin3 - ((float) c2535d.f8772i)) >= c2535d.f8767d) {
                            z5 = false;
                        } else {
                            c2534c.f8755b = (float) c2534c.f8762i.f8772i;
                            c2534c.f8754a = 0.0f;
                            z5 = z4;
                        }
                        float fMin4 = Math.min(c2534c.f8755b, f);
                        c2534c.f8755b = fMin4;
                        float fMax4 = Math.max(fMin4, -3.4028235E38f);
                        c2534c.f8755b = fMax4;
                        c2534c.m4955b(fMax4);
                        if (z5) {
                            c2534c.m4954a();
                        }
                    }
                } else {
                    i4 = i5;
                }
            }
            i5 = i4 + 1;
        }
        if (c2533b.f8753e) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            }
            c2533b.f8753e = false;
        }
        if (arrayList.size() > 0) {
            if (c2533b.f8752d == null) {
                c2533b.f8752d = new C2488j0(c2533b.f8751c);
            }
            C2488j0 c2488j0 = c2533b.f8752d;
            ((Choreographer) c2488j0.f8628c).postFrameCallback((ChoreographerFrameCallbackC2532a) c2488j0.f8629d);
        }
    }
}
