package p160k2;

import android.os.Bundle;
import com.google.android.gms.common.internal.AbstractC1859a;
import p146h2.C2142a;

/* JADX INFO: renamed from: k2.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2430o {

    /* JADX INFO: renamed from: a */
    public Boolean f8429a;

    /* JADX INFO: renamed from: b */
    public boolean f8430b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1859a f8431c;

    /* JADX INFO: renamed from: d */
    public final int f8432d;

    /* JADX INFO: renamed from: e */
    public final Bundle f8433e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC1859a f8434f;

    public AbstractC2430o(AbstractC1859a abstractC1859a, int i4, Bundle bundle) {
        this.f8434f = abstractC1859a;
        Boolean bool = Boolean.TRUE;
        this.f8431c = abstractC1859a;
        this.f8429a = bool;
        this.f8430b = false;
        this.f8432d = i4;
        this.f8433e = bundle;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4768a(C2142a c2142a);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo4769b();

    /* JADX INFO: renamed from: c */
    public final void m4770c() {
        synchronized (this) {
            this.f8429a = null;
        }
        synchronized (this.f8431c.f6483k) {
            this.f8431c.f6483k.remove(this);
        }
    }
}
