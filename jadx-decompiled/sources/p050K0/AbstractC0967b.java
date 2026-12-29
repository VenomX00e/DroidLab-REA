package p050K0;

import p176o.C2591J;
import p180p.AbstractC2673a;

/* JADX INFO: renamed from: K0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0967b {

    /* JADX INFO: renamed from: a */
    public static final float[] f3714a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b */
    public static volatile C2591J f3715b = new C2591J(0);

    /* JADX INFO: renamed from: c */
    public static final Object[] f3716c;

    static {
        Object[] objArr = new Object[0];
        f3716c = objArr;
        synchronized (objArr) {
            f3715b.m5013d((int) 115.0f, new C0968c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f3715b.m5013d((int) 130.0f, new C0968c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f3715b.m5013d((int) 150.0f, new C0968c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f3715b.m5013d((int) 180.0f, new C0968c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f3715b.m5013d((int) 200.0f, new C0968c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f3715b.f8889i[0] / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0966a m1766a(float f) {
        float f4;
        InterfaceC0966a c0968c;
        float[] fArr = f3714a;
        if (f < 1.03f) {
            return null;
        }
        int i4 = (int) (f * 100.0f);
        InterfaceC0966a interfaceC0966a = (InterfaceC0966a) f3715b.m5012c(i4);
        if (interfaceC0966a != null) {
            return interfaceC0966a;
        }
        C2591J c2591j = f3715b;
        int iM5132a = AbstractC2673a.m5132a(c2591j.f8891k, i4, c2591j.f8889i);
        if (iM5132a >= 0) {
            return (InterfaceC0966a) f3715b.f8890j[iM5132a];
        }
        int i5 = -(iM5132a + 1);
        int i6 = i5 - 1;
        if (i5 >= f3715b.f8891k) {
            C0968c c0968c2 = new C0968c(new float[]{1.0f}, new float[]{f});
            m1767b(f, c0968c2);
            return c0968c2;
        }
        if (i6 < 0) {
            c0968c = new C0968c(fArr, fArr);
            f4 = 1.0f;
        } else {
            f4 = f3715b.f8889i[i6] / 100.0f;
            c0968c = (InterfaceC0966a) f3715b.f8890j[i6];
        }
        float f5 = f3715b.f8889i[i5] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f4 == f5 ? 0.0f : (f - f4) / (f5 - f4))) * 1.0f) + 0.0f;
        InterfaceC0966a interfaceC0966a2 = (InterfaceC0966a) f3715b.f8890j[i5];
        float[] fArr2 = new float[9];
        for (int i7 = 0; i7 < 9; i7++) {
            float f6 = fArr[i7];
            float fMo1721b = c0968c.mo1721b(f6);
            fArr2[i7] = ((interfaceC0966a2.mo1721b(f6) - fMo1721b) * fMax) + fMo1721b;
        }
        C0968c c0968c3 = new C0968c(fArr, fArr2);
        m1767b(f, c0968c3);
        return c0968c3;
    }

    /* JADX INFO: renamed from: b */
    public static void m1767b(float f, C0968c c0968c) {
        synchronized (f3716c) {
            C2591J c2591jM5011b = f3715b.clone();
            c2591jM5011b.m5013d((int) (f * 100.0f), c0968c);
            f3715b = c2591jM5011b;
        }
    }
}
