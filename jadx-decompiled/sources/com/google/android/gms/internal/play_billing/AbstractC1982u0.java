package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1982u0 implements Cloneable {

    /* JADX INFO: renamed from: i */
    public final AbstractC1985v0 f6718i;

    /* JADX INFO: renamed from: j */
    public AbstractC1985v0 f6719j;

    public AbstractC1982u0(AbstractC1985v0 abstractC1985v0) {
        this.f6718i = abstractC1985v0;
        if (abstractC1985v0.m4060m()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f6719j = (AbstractC1985v0) abstractC1985v0.mo3806d(4);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1985v0 m4045a() {
        AbstractC1985v0 abstractC1985v0M4046b = m4046b();
        abstractC1985v0M4046b.getClass();
        if (AbstractC1985v0.m4051c(abstractC1985v0M4046b, true)) {
            return abstractC1985v0M4046b;
        }
        throw new C1910U0();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1985v0 m4046b() {
        if (!this.f6719j.m4060m()) {
            return this.f6719j;
        }
        AbstractC1985v0 abstractC1985v0 = this.f6719j;
        abstractC1985v0.getClass();
        C1899O0.f6595c.m3872a(abstractC1985v0.getClass()).mo3849a(abstractC1985v0);
        abstractC1985v0.m4058j();
        return this.f6719j;
    }

    /* JADX INFO: renamed from: c */
    public final void m4047c() {
        if (this.f6719j.m4060m()) {
            return;
        }
        AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) this.f6718i.mo3806d(4);
        C1899O0.f6595c.m3872a(abstractC1985v0.getClass()).mo3850b(abstractC1985v0, this.f6719j);
        this.f6719j = abstractC1985v0;
    }

    public final Object clone() {
        AbstractC1982u0 abstractC1982u0 = (AbstractC1982u0) this.f6718i.mo3806d(5);
        abstractC1982u0.f6719j = m4046b();
        return abstractC1982u0;
    }
}
