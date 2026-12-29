package p155j2;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p090T2.C1395b;
import p103Y.C1476r;
import p110Z2.C1522a;
import p146h2.C2144c;
import p151i2.C2226d;
import p220x2.C3337b;

/* JADX INFO: renamed from: j2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2336u extends AbstractC2330o {

    /* JADX INFO: renamed from: b */
    public final C3337b f8120b;

    public C2336u(C3337b c3337b) {
        super(4);
        this.f8120b = c3337b;
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: a */
    public final boolean mo4516a(C2326k c2326k) {
        if (c2326k.f8084f.get(null) == null) {
            return false;
        }
        throw new ClassCastException();
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: b */
    public final C2144c[] mo4517b(C2326k c2326k) {
        if (c2326k.f8084f.get(null) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: c */
    public final void mo4518c(Status status) {
        this.f8120b.m5929b(new C2226d(status));
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: d */
    public final void mo4519d(Exception exc) {
        this.f8120b.m5929b(exc);
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: e */
    public final void mo4520e(C2326k c2326k) throws DeadObjectException {
        try {
            m4523h(c2326k);
        } catch (DeadObjectException e2) {
            mo4518c(AbstractC2330o.m4515g(e2));
            throw e2;
        } catch (RemoteException e4) {
            mo4518c(AbstractC2330o.m4515g(e4));
        } catch (RuntimeException e5) {
            this.f8120b.m5929b(e5);
        }
    }

    @Override // p155j2.AbstractC2330o
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ void mo4521f(C1522a c1522a, boolean z4) {
    }

    /* JADX INFO: renamed from: h */
    public final void m4523h(C2326k c2326k) {
        if (c2326k.f8084f.remove(null) != null) {
            throw new ClassCastException();
        }
        C3337b c3337b = this.f8120b;
        Boolean bool = Boolean.FALSE;
        C1395b c1395b = c3337b.f11266a;
        synchronized (c1395b.f4991b) {
            try {
                if (c1395b.f4990a) {
                    return;
                }
                c1395b.f4990a = true;
                c1395b.f4993d = bool;
                ((C1476r) c1395b.f4992c).m2611g(c1395b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
