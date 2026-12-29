package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.S */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1905S implements Executor {

    /* JADX INFO: renamed from: i */
    public static final EnumC1905S f6606i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1905S[] f6607j;

    static {
        EnumC1905S enumC1905S = new EnumC1905S("INSTANCE", 0);
        f6606i = enumC1905S;
        f6607j = new EnumC1905S[]{enumC1905S};
    }

    public static EnumC1905S[] values() {
        return (EnumC1905S[]) f6607j.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
