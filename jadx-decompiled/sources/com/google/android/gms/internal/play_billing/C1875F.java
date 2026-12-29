package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1875F extends Throwable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f6531i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1875F(int i4, String str) {
        super(str);
        this.f6531i = i4;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        int i4 = this.f6531i;
        return this;
    }
}
