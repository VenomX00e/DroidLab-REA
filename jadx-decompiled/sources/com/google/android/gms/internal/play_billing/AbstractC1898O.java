package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1898O {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m3871a(Unsafe unsafe, Object obj, long j4, Object obj2, Object obj3) {
        while (!unsafe.compareAndSwapObject(obj, j4, obj2, obj3)) {
            if (unsafe.getObject(obj, j4) != obj2) {
                return false;
            }
        }
        return true;
    }
}
