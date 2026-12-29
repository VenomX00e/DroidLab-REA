package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import p079R.C1305w;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1954l {
    f6668j("RESPONSE_CODE_UNSPECIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF18("SERVICE_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("FEATURE_NOT_SUPPORTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF36("SERVICE_DISCONNECTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("OK"),
    /* JADX INFO: Fake field, exist only in values array */
    EF53("USER_CANCELED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF63("SERVICE_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF71("BILLING_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF80("ITEM_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF92("DEVELOPER_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF101("ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF110("ITEM_ALREADY_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF119("ITEM_NOT_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF133("EXPIRED_OFFER_TOKEN"),
    /* JADX INFO: Fake field, exist only in values array */
    EF146("NETWORK_ERROR");


    /* JADX INFO: renamed from: k */
    public static final C1866C f6669k;

    /* JADX INFO: renamed from: i */
    public final int f6671i;

    static {
        C1305w c1305w = new C1305w();
        c1305w.f4742b = new Object[8];
        c1305w.f4741a = 0;
        for (EnumC1954l enumC1954l : values()) {
            Integer numValueOf = Integer.valueOf(enumC1954l.f6671i);
            int i4 = c1305w.f4741a + 1;
            Object[] objArr = (Object[]) c1305w.f4742b;
            int length = objArr.length;
            int i5 = i4 + i4;
            if (i5 > length) {
                if (i5 > length) {
                    length = length + (length >> 1) + 1;
                    if (length < i5) {
                        int iHighestOneBit = Integer.highestOneBit(i5 - 1);
                        length = iHighestOneBit + iHighestOneBit;
                    }
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                c1305w.f4742b = Arrays.copyOf(objArr, length);
            }
            Object[] objArr2 = (Object[]) c1305w.f4742b;
            int i6 = c1305w.f4741a;
            int i7 = i6 + i6;
            objArr2[i7] = numValueOf;
            objArr2[i7 + 1] = enumC1954l;
            c1305w.f4741a = i6 + 1;
        }
        C1981u c1981u = (C1981u) c1305w.f4743c;
        if (c1981u != null) {
            throw c1981u.m4044a();
        }
        C1866C c1866cM3810a = C1866C.m3810a(c1305w.f4741a, (Object[]) c1305w.f4742b, c1305w);
        C1981u c1981u2 = (C1981u) c1305w.f4743c;
        if (c1981u2 != null) {
            throw c1981u2.m4044a();
        }
        f6669k = c1866cM3810a;
    }

    EnumC1954l(String str) {
        this.f6671i = i;
    }
}
