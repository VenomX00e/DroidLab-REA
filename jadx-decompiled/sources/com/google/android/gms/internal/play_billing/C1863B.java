package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.B */
/* JADX INFO: loaded from: classes.dex */
public final class C1863B extends AbstractC1978t {

    /* JADX INFO: renamed from: k */
    public final transient Object[] f6500k;

    /* JADX INFO: renamed from: l */
    public final transient int f6501l;

    /* JADX INFO: renamed from: m */
    public final transient int f6502m;

    public C1863B(Object[] objArr, int i4, int i5) {
        this.f6500k = objArr;
        this.f6501l = i4;
        this.f6502m = i5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: g */
    public final boolean mo3807g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC1541a.m2817Z(i4, this.f6502m);
        Object obj = this.f6500k[i4 + i4 + this.f6501l];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6502m;
    }
}
