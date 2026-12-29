package p079R;

import p008B2.C0039g;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: R.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1290h {

    /* JADX INFO: renamed from: a */
    public C1295m f4678a;

    /* JADX INFO: renamed from: b */
    public int f4679b;

    /* JADX INFO: renamed from: c */
    public boolean f4680c;

    /* JADX INFO: renamed from: d */
    public int f4681d;

    public AbstractC1290h(int i4, C1295m c1295m) {
        int iM2294a;
        int iNumberOfTrailingZeros;
        this.f4678a = c1295m;
        this.f4679b = i4;
        if (i4 != 0) {
            C1295m c1295mMo2269e = mo2269e();
            C0039g c0039g = AbstractC1298p.f4704a;
            int i5 = c1295mMo2269e.f4697k;
            int[] iArr = c1295mMo2269e.f4698l;
            if (iArr != null) {
                i4 = iArr[0];
            } else {
                long j4 = c1295mMo2269e.f4696j;
                if (j4 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                } else {
                    long j5 = c1295mMo2269e.f4695i;
                    if (j5 != 0) {
                        i5 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j5);
                    }
                }
                i4 = iNumberOfTrailingZeros + i5;
            }
            synchronized (AbstractC1298p.f4705b) {
                iM2294a = AbstractC1298p.f4708e.m2294a(i4);
            }
        } else {
            iM2294a = -1;
        }
        this.f4681d = iM2294a;
    }

    /* JADX INFO: renamed from: p */
    public static void m2291p(AbstractC1290h abstractC1290h) {
        AbstractC1298p.f4704a.m96O(abstractC1290h);
    }

    /* JADX INFO: renamed from: a */
    public final void m2292a() {
        synchronized (AbstractC1298p.f4705b) {
            mo2286b();
            mo2287o();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo2286b() {
        AbstractC1298p.f4706c = AbstractC1298p.f4706c.m2298c(mo2268d());
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo2267c();

    /* JADX INFO: renamed from: d */
    public int mo2268d() {
        return this.f4679b;
    }

    /* JADX INFO: renamed from: e */
    public C1295m mo2269e() {
        return this.f4678a;
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC3204c mo2270f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo2271g();

    /* JADX INFO: renamed from: h */
    public int mo2272h() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public abstract InterfaceC3204c mo2273i();

    /* JADX INFO: renamed from: j */
    public final AbstractC1290h m2293j() {
        C0039g c0039g = AbstractC1298p.f4704a;
        AbstractC1290h abstractC1290h = (AbstractC1290h) c0039g.get();
        c0039g.m96O(this);
        return abstractC1290h;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo2274k();

    /* JADX INFO: renamed from: l */
    public abstract void mo2275l();

    /* JADX INFO: renamed from: m */
    public abstract void mo2276m();

    /* JADX INFO: renamed from: n */
    public abstract void mo2277n(InterfaceC1307y interfaceC1307y);

    /* JADX INFO: renamed from: o */
    public void mo2287o() {
        int i4 = this.f4681d;
        if (i4 >= 0) {
            AbstractC1298p.m2322u(i4);
            this.f4681d = -1;
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo2278q(int i4) {
        this.f4679b = i4;
    }

    /* JADX INFO: renamed from: r */
    public void mo2279r(C1295m c1295m) {
        this.f4678a = c1295m;
    }

    /* JADX INFO: renamed from: s */
    public void mo2280s(int i4) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* JADX INFO: renamed from: t */
    public abstract AbstractC1290h mo2281t(InterfaceC3204c interfaceC3204c);
}
