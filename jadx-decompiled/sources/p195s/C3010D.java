package p195s;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p045J0.C0913i;

/* JADX INFO: renamed from: s.D */
/* JADX INFO: loaded from: classes.dex */
public final class C3010D {

    /* JADX INFO: renamed from: a */
    public final Context f10337a;

    /* JADX INFO: renamed from: b */
    public final int f10338b;

    /* JADX INFO: renamed from: c */
    public long f10339c = 0;

    /* JADX INFO: renamed from: d */
    public EdgeEffect f10340d;

    /* JADX INFO: renamed from: e */
    public EdgeEffect f10341e;

    /* JADX INFO: renamed from: f */
    public EdgeEffect f10342f;

    /* JADX INFO: renamed from: g */
    public EdgeEffect f10343g;

    /* JADX INFO: renamed from: h */
    public EdgeEffect f10344h;

    /* JADX INFO: renamed from: i */
    public EdgeEffect f10345i;

    /* JADX INFO: renamed from: j */
    public EdgeEffect f10346j;

    /* JADX INFO: renamed from: k */
    public EdgeEffect f10347k;

    public C3010D(Context context, int i4) {
        this.f10337a = context;
        this.f10338b = i4;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5715f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5716g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C3047n.f10447a.m5742b(edgeEffect) : 0.0f) == 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final EdgeEffect m5717a() {
        int i4 = Build.VERSION.SDK_INT;
        Context context = this.f10337a;
        EdgeEffect edgeEffectM5741a = i4 >= 31 ? C3047n.f10447a.m5741a(context, null) : new C3019M(context);
        edgeEffectM5741a.setColor(this.f10338b);
        if (!C0913i.m1718a(this.f10339c, 0L)) {
            long j4 = this.f10339c;
            edgeEffectM5741a.setSize((int) (j4 >> 32), (int) (j4 & 4294967295L));
        }
        return edgeEffectM5741a;
    }

    /* JADX INFO: renamed from: b */
    public final EdgeEffect m5718b() {
        EdgeEffect edgeEffect = this.f10341e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5717a = m5717a();
        this.f10341e = edgeEffectM5717a;
        return edgeEffectM5717a;
    }

    /* JADX INFO: renamed from: c */
    public final EdgeEffect m5719c() {
        EdgeEffect edgeEffect = this.f10342f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5717a = m5717a();
        this.f10342f = edgeEffectM5717a;
        return edgeEffectM5717a;
    }

    /* JADX INFO: renamed from: d */
    public final EdgeEffect m5720d() {
        EdgeEffect edgeEffect = this.f10343g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5717a = m5717a();
        this.f10343g = edgeEffectM5717a;
        return edgeEffectM5717a;
    }

    /* JADX INFO: renamed from: e */
    public final EdgeEffect m5721e() {
        EdgeEffect edgeEffect = this.f10340d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5717a = m5717a();
        this.f10340d = edgeEffectM5717a;
        return edgeEffectM5717a;
    }
}
