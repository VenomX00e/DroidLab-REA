package p112a0;

import android.graphics.Path;
import android.graphics.RectF;
import p107Z.C1507d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1565i implements InterfaceC1546E {

    /* JADX INFO: renamed from: a */
    public final Path f5384a;

    /* JADX INFO: renamed from: b */
    public RectF f5385b;

    /* JADX INFO: renamed from: c */
    public float[] f5386c;

    public C1565i(Path path) {
        this.f5384a = path;
    }

    /* JADX INFO: renamed from: c */
    public final void m2951c() {
        this.f5384a.close();
    }

    /* JADX INFO: renamed from: d */
    public final C1507d m2952d() {
        if (this.f5385b == null) {
            this.f5385b = new RectF();
        }
        RectF rectF = this.f5385b;
        AbstractC3284h.m5895b(rectF);
        this.f5384a.computeBounds(rectF, true);
        return new C1507d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: e */
    public final void m2953e(float f, float f4) {
        this.f5384a.lineTo(f, f4);
    }

    /* JADX INFO: renamed from: f */
    public final void m2954f(float f, float f4) {
        this.f5384a.moveTo(f, f4);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2955g(InterfaceC1546E interfaceC1546E, InterfaceC1546E interfaceC1546E2, int i4) {
        Path.Op op;
        if (i4 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i4 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i4 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i4 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(interfaceC1546E instanceof C1565i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C1565i) interfaceC1546E).f5384a;
        if (interfaceC1546E2 instanceof C1565i) {
            return this.f5384a.op(path, ((C1565i) interfaceC1546E2).f5384a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    /* JADX INFO: renamed from: h */
    public final void m2956h() {
        this.f5384a.reset();
    }
}
