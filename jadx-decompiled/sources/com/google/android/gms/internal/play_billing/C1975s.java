package com.google.android.gms.internal.play_billing;

import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1975s extends AbstractC1978t {

    /* JADX INFO: renamed from: k */
    public final transient int f6704k;

    /* JADX INFO: renamed from: l */
    public final transient int f6705l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AbstractC1978t f6706m;

    public C1975s(AbstractC1978t abstractC1978t, int i4, int i5) {
        this.f6706m = abstractC1978t;
        this.f6704k = i4;
        this.f6705l = i5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: c */
    public final int mo4033c() {
        return this.f6706m.mo4034d() + this.f6704k + this.f6705l;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: d */
    public final int mo4034d() {
        return this.f6706m.mo4034d() + this.f6704k;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: g */
    public final boolean mo3807g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC1541a.m2817Z(i4, this.f6705l);
        return this.f6706m.get(i4 + this.f6704k);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: h */
    public final Object[] mo4035h() {
        return this.f6706m.mo4035h();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1978t, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final AbstractC1978t subList(int i4, int i5) {
        AbstractC1541a.m2823d0(i4, i5, this.f6705l);
        int i6 = this.f6704k;
        return this.f6706m.subList(i4 + i6, i5 + i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6705l;
    }
}
