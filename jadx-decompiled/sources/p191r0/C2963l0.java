package p191r0;

import android.graphics.Matrix;
import p112a0.AbstractC1570n;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r0.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2963l0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC3285i f10141a;

    /* JADX INFO: renamed from: b */
    public Matrix f10142b;

    /* JADX INFO: renamed from: c */
    public Matrix f10143c;

    /* JADX INFO: renamed from: d */
    public float[] f10144d;

    /* JADX INFO: renamed from: e */
    public float[] f10145e;

    /* JADX INFO: renamed from: f */
    public boolean f10146f = true;

    /* JADX INFO: renamed from: g */
    public boolean f10147g = true;

    /* JADX INFO: renamed from: h */
    public boolean f10148h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C2963l0(InterfaceC3206e interfaceC3206e) {
        this.f10141a = (AbstractC3285i) interfaceC3206e;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m5642a(Object obj) {
        float[] fArrM2967h = this.f10145e;
        if (fArrM2967h == null) {
            fArrM2967h = AbstractC1570n.m2967h();
            this.f10145e = fArrM2967h;
        }
        if (this.f10147g) {
            this.f10148h = AbstractC2905H.m5570l(m5643b(obj), fArrM2967h);
            this.f10147g = false;
        }
        if (this.f10148h) {
            return fArrM2967h;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [v3.e, w3.i] */
    /* JADX INFO: renamed from: b */
    public final float[] m5643b(Object obj) {
        float[] fArrM2967h = this.f10144d;
        if (fArrM2967h == null) {
            fArrM2967h = AbstractC1570n.m2967h();
            this.f10144d = fArrM2967h;
        }
        if (!this.f10146f) {
            return fArrM2967h;
        }
        Matrix matrix = this.f10142b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f10142b = matrix;
        }
        this.f10141a.mo63f(obj, matrix);
        Matrix matrix2 = this.f10143c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC1570n.m2972m(fArrM2967h, matrix);
            this.f10142b = matrix2;
            this.f10143c = matrix;
        }
        this.f10146f = false;
        return fArrM2967h;
    }

    /* JADX INFO: renamed from: c */
    public final void m5644c() {
        this.f10146f = true;
        this.f10147g = true;
    }
}
