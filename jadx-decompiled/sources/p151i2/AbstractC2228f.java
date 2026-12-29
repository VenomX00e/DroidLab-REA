package p151i2;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.common.internal.AbstractC1859a;
import java.util.Collections;
import java.util.Set;
import p008B2.C0039g;
import p069O2.C1183t;
import p090T2.C1395b;
import p098W0.ExecutorC1431d;
import p103Y.C1476r;
import p110Z2.C1522a;
import p155j2.C2316a;
import p155j2.C2317b;
import p155j2.C2319d;
import p155j2.C2326k;
import p155j2.C2331p;
import p155j2.C2333r;
import p155j2.C2335t;
import p160k2.AbstractC2433r;
import p160k2.C2418c;
import p160k2.C2422g;
import p160k2.C2423h;
import p176o.C2597f;
import p197s2.HandlerC3065d;
import p220x2.C3337b;
import p220x2.C3339d;

/* JADX INFO: renamed from: i2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2228f {

    /* JADX INFO: renamed from: a */
    public final Context f7671a;

    /* JADX INFO: renamed from: b */
    public final String f7672b;

    /* JADX INFO: renamed from: c */
    public final C1522a f7673c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2224b f7674d;

    /* JADX INFO: renamed from: e */
    public final C2317b f7675e;

    /* JADX INFO: renamed from: f */
    public final int f7676f;

    /* JADX INFO: renamed from: g */
    public final C2316a f7677g;

    /* JADX INFO: renamed from: h */
    public final C2319d f7678h;

    public AbstractC2228f(Context context, C1522a c1522a, InterfaceC2224b interfaceC2224b, C2227e c2227e) {
        AbstractC2433r.m4774c(context, "Null context is not permitted.");
        AbstractC2433r.m4774c(c1522a, "Api must not be null.");
        AbstractC2433r.m4774c(c2227e, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        AbstractC2433r.m4774c(applicationContext, "The provided context did not have an application context.");
        this.f7671a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.f7672b = attributionTag;
        this.f7673c = c1522a;
        this.f7674d = interfaceC2224b;
        this.f7675e = new C2317b(c1522a, interfaceC2224b, attributionTag);
        C2319d c2319dM4496e = C2319d.m4496e(applicationContext);
        this.f7678h = c2319dM4496e;
        this.f7676f = c2319dM4496e.f8071h.getAndIncrement();
        this.f7677g = c2227e.f7670a;
        HandlerC3065d handlerC3065d = c2319dM4496e.f8076m;
        handlerC3065d.sendMessage(handlerC3065d.obtainMessage(7, this));
    }

    /* JADX INFO: renamed from: a */
    public final C0039g m4398a() {
        C0039g c0039g = new C0039g(29, false);
        Set set = Collections.EMPTY_SET;
        if (((C2597f) c0039g.f98j) == null) {
            c0039g.f98j = new C2597f(0);
        }
        ((C2597f) c0039g.f98j).addAll(set);
        Context context = this.f7671a;
        c0039g.f100l = context.getClass().getName();
        c0039g.f99k = context.getPackageName();
        return c0039g;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX INFO: renamed from: b */
    public final C1395b m4399b(int i4, C1183t c1183t) {
        C2331p c2331p;
        C3337b c3337b = new C3337b();
        C1395b c1395b = c3337b.f11266a;
        C2316a c2316a = this.f7677g;
        C2319d c2319d = this.f7678h;
        HandlerC3065d handlerC3065d = c2319d.f8076m;
        int i5 = c1183t.f4422b;
        if (i5 != 0) {
            C2317b c2317b = this.f7675e;
            if (c2319d.m4497a()) {
                C2423h c2423h = (C2423h) C2422g.m4761b().f8406a;
                boolean z4 = true;
                if (c2423h != null) {
                    if (c2423h.f8408j) {
                        boolean z5 = c2423h.f8409k;
                        C2326k c2326k = (C2326k) c2319d.f8073j.get(c2317b);
                        if (c2326k != null) {
                            InterfaceC2225c interfaceC2225c = c2326k.f8080b;
                            if (interfaceC2225c instanceof AbstractC1859a) {
                                AbstractC1859a abstractC1859a = (AbstractC1859a) interfaceC2225c;
                                if (abstractC1859a.f6493u == null || abstractC1859a.mo3788e()) {
                                    z4 = z5;
                                } else {
                                    C2418c c2418cM4522a = C2331p.m4522a(c2326k, abstractC1859a, i5);
                                    if (c2418cM4522a != null) {
                                        c2326k.f8090l++;
                                        z4 = c2418cM4522a.f8375k;
                                    }
                                }
                            }
                        } else {
                            z4 = z5;
                        }
                    }
                    c2331p = null;
                }
                c2331p = new C2331p(c2319d, i5, c2317b, z4 ? System.currentTimeMillis() : 0L, z4 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                c2331p = null;
            }
            if (c2331p != null) {
                handlerC3065d.getClass();
                ExecutorC1431d executorC1431d = new ExecutorC1431d(handlerC3065d, 1);
                c1395b.getClass();
                ((C1476r) c1395b.f4992c).m2610f(new C3339d(executorC1431d, c2331p));
                c1395b.m2467f();
            }
        }
        handlerC3065d.sendMessage(handlerC3065d.obtainMessage(4, new C2333r(new C2335t(i4, c1183t, c3337b, c2316a), c2319d.f8072i.get(), this)));
        return c1395b;
    }
}
