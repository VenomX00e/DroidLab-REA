package p112a0;

import android.graphics.Paint;
import android.graphics.Shader;
import p068O1.C1122A;
import p107Z.C1509f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.I */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1550I extends AbstractC1570n {

    /* JADX INFO: renamed from: e */
    public Shader f5355e;

    /* JADX INFO: renamed from: f */
    public long f5356f = 9205357640488583168L;

    @Override // p112a0.AbstractC1570n
    /* JADX INFO: renamed from: g */
    public final void mo2864g(float f, long j4, C1122A c1122a) {
        Shader shaderMo2857x = this.f5355e;
        if (shaderMo2857x == null || !C1509f.m2736a(this.f5356f, j4)) {
            if (C1509f.m2740e(j4)) {
                shaderMo2857x = null;
                this.f5355e = null;
                this.f5356f = 9205357640488583168L;
            } else {
                shaderMo2857x = mo2857x(j4);
                this.f5355e = shaderMo2857x;
                this.f5356f = j4;
            }
        }
        long color = ((long) ((Paint) c1122a.f4139b).getColor()) << 32;
        long j5 = C1574r.f5398b;
        if (!C1574r.m2987c(color, j5)) {
            c1122a.m2008e(j5);
        }
        if (!AbstractC3284h.m5894a((Shader) c1122a.f4140c, shaderMo2857x)) {
            c1122a.m2010g(shaderMo2857x);
        }
        if (((Paint) c1122a.f4139b).getAlpha() / 255.0f == f) {
            return;
        }
        c1122a.m2006c(f);
    }

    /* JADX INFO: renamed from: x */
    public abstract Shader mo2857x(long j4);
}
