package p112a0;

import android.graphics.Path;
import android.graphics.RectF;
import p107Z.AbstractC1504a;
import p107Z.C1507d;
import p107Z.C1508e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.E */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1546E {
    /* JADX INFO: renamed from: a */
    static void m2855a(InterfaceC1546E interfaceC1546E, C1507d c1507d) {
        C1565i c1565i = (C1565i) interfaceC1546E;
        float f = c1507d.f5256a;
        float f4 = c1507d.f5259d;
        float f5 = c1507d.f5258c;
        float f6 = c1507d.f5257b;
        if (Float.isNaN(f) || Float.isNaN(f6) || Float.isNaN(f5) || Float.isNaN(f4)) {
            throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
        }
        if (c1565i.f5385b == null) {
            c1565i.f5385b = new RectF();
        }
        RectF rectF = c1565i.f5385b;
        AbstractC3284h.m5895b(rectF);
        rectF.set(f, f6, f5, f4);
        Path path = c1565i.f5384a;
        RectF rectF2 = c1565i.f5385b;
        AbstractC3284h.m5895b(rectF2);
        path.addRect(rectF2, AbstractC1570n.m2966f(1));
    }

    /* JADX INFO: renamed from: b */
    static void m2856b(InterfaceC1546E interfaceC1546E, C1508e c1508e) {
        C1565i c1565i = (C1565i) interfaceC1546E;
        if (c1565i.f5385b == null) {
            c1565i.f5385b = new RectF();
        }
        RectF rectF = c1565i.f5385b;
        AbstractC3284h.m5895b(rectF);
        float f = c1508e.f5260a;
        long j4 = c1508e.f5267h;
        long j5 = c1508e.f5266g;
        long j6 = c1508e.f5265f;
        long j7 = c1508e.f5264e;
        rectF.set(f, c1508e.f5261b, c1508e.f5262c, c1508e.f5263d);
        if (c1565i.f5386c == null) {
            c1565i.f5386c = new float[8];
        }
        float[] fArr = c1565i.f5386c;
        AbstractC3284h.m5895b(fArr);
        fArr[0] = AbstractC1504a.m2714b(j7);
        fArr[1] = AbstractC1504a.m2715c(j7);
        fArr[2] = AbstractC1504a.m2714b(j6);
        fArr[3] = AbstractC1504a.m2715c(j6);
        fArr[4] = AbstractC1504a.m2714b(j5);
        fArr[5] = AbstractC1504a.m2715c(j5);
        fArr[6] = AbstractC1504a.m2714b(j4);
        fArr[7] = AbstractC1504a.m2715c(j4);
        Path path = c1565i.f5384a;
        RectF rectF2 = c1565i.f5385b;
        AbstractC3284h.m5895b(rectF2);
        float[] fArr2 = c1565i.f5386c;
        AbstractC3284h.m5895b(fArr2);
        path.addRoundRect(rectF2, fArr2, AbstractC1570n.m2966f(1));
    }
}
