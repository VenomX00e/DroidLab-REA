package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1990x extends AbstractC1978t {

    /* JADX INFO: renamed from: m */
    public static final C1990x f6726m = new C1990x(0, new Object[0]);

    /* JADX INFO: renamed from: k */
    public final transient Object[] f6727k;

    /* JADX INFO: renamed from: l */
    public final transient int f6728l;

    public C1990x(int i4, Object[] objArr) {
        this.f6727k = objArr;
        this.f6728l = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1978t, com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: b */
    public final int mo3803b(Object[] objArr) {
        Object[] objArr2 = this.f6727k;
        int i4 = this.f6728l;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: c */
    public final int mo4033c() {
        return this.f6728l;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: d */
    public final int mo4034d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: g */
    public final boolean mo3807g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC1541a.m2817Z(i4, this.f6728l);
        Object obj = this.f6727k[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: h */
    public final Object[] mo4035h() {
        return this.f6727k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6728l;
    }
}
