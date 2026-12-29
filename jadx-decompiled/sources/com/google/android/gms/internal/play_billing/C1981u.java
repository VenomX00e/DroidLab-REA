package com.google.android.gms.internal.play_billing;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1981u {

    /* JADX INFO: renamed from: a */
    public final Object f6715a;

    /* JADX INFO: renamed from: b */
    public final Object f6716b;

    /* JADX INFO: renamed from: c */
    public final Object f6717c;

    public C1981u(Object obj, Object obj2, Object obj3) {
        this.f6715a = obj;
        this.f6716b = obj2;
        this.f6717c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m4044a() {
        Object obj = this.f6715a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f6716b);
        String strValueOf3 = String.valueOf(obj);
        String strValueOf4 = String.valueOf(this.f6717c);
        StringBuilder sbM52n = AbstractC0025a.m52n("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and ");
        sbM52n.append(strValueOf3);
        sbM52n.append("=");
        sbM52n.append(strValueOf4);
        return new IllegalArgumentException(sbM52n.toString());
    }
}
