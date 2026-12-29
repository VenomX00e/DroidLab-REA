package p155j2;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p069O2.C1183t;
import p090T2.C1395b;
import p103Y.C1476r;
import p110Z2.C1522a;
import p146h2.C2144c;
import p151i2.C2226d;
import p151i2.C2232j;
import p158k0.C2396o;
import p220x2.AbstractC3338c;
import p220x2.C3337b;
import p220x2.C3339d;

/* JADX INFO: renamed from: j2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2335t extends AbstractC2330o {

    /* JADX INFO: renamed from: b */
    public final C1183t f8117b;

    /* JADX INFO: renamed from: c */
    public final C3337b f8118c;

    /* JADX INFO: renamed from: d */
    public final C2316a f8119d;

    public C2335t(int i4, C1183t c1183t, C3337b c3337b, C2316a c2316a) {
        super(i4);
        this.f8118c = c3337b;
        this.f8117b = c1183t;
        this.f8119d = c2316a;
        if (i4 == 2 && c1183t.f4421a) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: a */
    public final boolean mo4516a(C2326k c2326k) {
        return this.f8117b.f4421a;
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: b */
    public final C2144c[] mo4517b(C2326k c2326k) {
        return (C2144c[]) this.f8117b.f4423c;
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: c */
    public final void mo4518c(Status status) {
        this.f8119d.getClass();
        this.f8118c.m5929b(status.f6470k != null ? new C2232j(status) : new C2226d(status));
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: d */
    public final void mo4519d(Exception exc) {
        this.f8118c.m5929b(exc);
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: e */
    public final void mo4520e(C2326k c2326k) throws DeadObjectException {
        C3337b c3337b = this.f8118c;
        try {
            C1183t c1183t = this.f8117b;
            ((C2396o) ((C1183t) c1183t.f4424d).f4423c).m4715l(c2326k.f8080b, c3337b);
        } catch (DeadObjectException e2) {
            throw e2;
        } catch (RemoteException e4) {
            mo4518c(AbstractC2330o.m4515g(e4));
        } catch (RuntimeException e5) {
            c3337b.m5929b(e5);
        }
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: f */
    public final void mo4521f(C1522a c1522a, boolean z4) {
        Boolean boolValueOf = Boolean.valueOf(z4);
        Map map = (Map) c1522a.f5313k;
        C3337b c3337b = this.f8118c;
        map.put(c3337b, boolValueOf);
        C1395b c1395b = c3337b.f11266a;
        C1522a c1522a2 = new C1522a(c1522a, 8, c3337b);
        c1395b.getClass();
        ((C1476r) c1395b.f4992c).m2610f(new C3339d(AbstractC3338c.f11267a, c1522a2));
        c1395b.m2467f();
    }
}
