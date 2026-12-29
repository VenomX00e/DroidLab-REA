package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1729t implements Cloneable {

    /* JADX INFO: renamed from: i */
    public final AbstractC1732v f6039i;

    /* JADX INFO: renamed from: j */
    public AbstractC1732v f6040j;

    public AbstractC1729t(AbstractC1732v abstractC1732v) {
        this.f6039i = abstractC1732v;
        if (abstractC1732v.m3555g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f6040j = abstractC1732v.m3557i();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1732v m3547a() {
        AbstractC1732v abstractC1732vM3548b = m3548b();
        abstractC1732vM3548b.getClass();
        if (AbstractC1732v.m3552f(abstractC1732vM3548b, true)) {
            return abstractC1732vM3548b;
        }
        throw new C1698d0();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1732v m3548b() {
        if (!this.f6040j.m3555g()) {
            return this.f6040j;
        }
        AbstractC1732v abstractC1732v = this.f6040j;
        abstractC1732v.getClass();
        C1685U c1685u = C1685U.f5935c;
        c1685u.getClass();
        c1685u.m3377a(abstractC1732v.getClass()).mo3359d(abstractC1732v);
        abstractC1732v.m3556h();
        return this.f6040j;
    }

    /* JADX INFO: renamed from: c */
    public final void m3549c() {
        if (this.f6040j.m3555g()) {
            return;
        }
        AbstractC1732v abstractC1732vM3557i = this.f6039i.m3557i();
        AbstractC1732v abstractC1732v = this.f6040j;
        C1685U c1685u = C1685U.f5935c;
        c1685u.getClass();
        c1685u.m3377a(abstractC1732vM3557i.getClass()).mo3356a(abstractC1732vM3557i, abstractC1732v);
        this.f6040j = abstractC1732vM3557i;
    }

    public final Object clone() {
        AbstractC1729t abstractC1729t = (AbstractC1729t) this.f6039i.mo3554c(5);
        abstractC1729t.f6040j = m3548b();
        return abstractC1729t;
    }
}
