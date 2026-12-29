package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.P */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1900P {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m3873a(Unsafe unsafe, AbstractC1896N abstractC1896N, long j4, Object obj, Object obj2) {
        while (!AbstractC1898O.m3871a(unsafe, abstractC1896N, j4, obj, obj2)) {
            if (unsafe.getObject(abstractC1896N, j4) != obj) {
                return false;
            }
        }
        return true;
    }
}
