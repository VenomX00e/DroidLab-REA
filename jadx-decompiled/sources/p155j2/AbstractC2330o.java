package p155j2;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p110Z2.C1522a;
import p146h2.C2144c;

/* JADX INFO: renamed from: j2.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2330o {

    /* JADX INFO: renamed from: a */
    public final int f8096a;

    public AbstractC2330o(int i4) {
        this.f8096a = i4;
    }

    /* JADX INFO: renamed from: g */
    public static Status m4515g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo4516a(C2326k c2326k);

    /* JADX INFO: renamed from: b */
    public abstract C2144c[] mo4517b(C2326k c2326k);

    /* JADX INFO: renamed from: c */
    public abstract void mo4518c(Status status);

    /* JADX INFO: renamed from: d */
    public abstract void mo4519d(Exception exc);

    /* JADX INFO: renamed from: e */
    public abstract void mo4520e(C2326k c2326k);

    /* JADX INFO: renamed from: f */
    public abstract void mo4521f(C1522a c1522a, boolean z4);
}
