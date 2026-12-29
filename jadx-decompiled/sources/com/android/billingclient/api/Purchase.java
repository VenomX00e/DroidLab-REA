package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Purchase {

    /* JADX INFO: renamed from: a */
    public final String f6445a;

    /* JADX INFO: renamed from: b */
    public final String f6446b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f6447c;

    public Purchase(String str, String str2) {
        this.f6445a = str;
        this.f6446b = str2;
        this.f6447c = new JSONObject(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f6445a, purchase.f6445a) && TextUtils.equals(this.f6446b, purchase.f6446b);
    }

    public final int hashCode() {
        return this.f6445a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f6445a));
    }
}
