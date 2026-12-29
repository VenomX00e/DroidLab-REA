package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.X0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1916X0 extends AbstractC1920Z0 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: a */
    public final double mo3909a(long j4, Object obj) {
        return Double.longBitsToDouble(this.f6629a.getLong(obj, j4));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: b */
    public final float mo3910b(long j4, Object obj) {
        return Float.intBitsToFloat(this.f6629a.getInt(obj, j4));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: c */
    public final void mo3911c(Object obj, long j4, boolean z4) {
        if (AbstractC1923a1.f6636g) {
            AbstractC1923a1.m3938c(obj, j4, z4 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC1923a1.m3939d(obj, j4, z4 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: d */
    public final void mo3912d(Object obj, long j4, byte b4) {
        if (AbstractC1923a1.f6636g) {
            AbstractC1923a1.m3938c(obj, j4, b4);
        } else {
            AbstractC1923a1.m3939d(obj, j4, b4);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: e */
    public final void mo3913e(Object obj, long j4, double d3) {
        this.f6629a.putLong(obj, j4, Double.doubleToLongBits(d3));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: f */
    public final void mo3914f(Object obj, long j4, float f) {
        this.f6629a.putInt(obj, j4, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1920Z0
    /* JADX INFO: renamed from: g */
    public final boolean mo3915g(long j4, Object obj) {
        return AbstractC1923a1.f6636g ? AbstractC1923a1.m3948m(j4, obj) : AbstractC1923a1.m3949n(j4, obj);
    }
}
