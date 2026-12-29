package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.A0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1861A0 {

    /* JADX INFO: renamed from: a */
    public static final Charset f6498a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f6499b;

    static {
        Charset.forName("US-ASCII");
        f6498a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f6499b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
