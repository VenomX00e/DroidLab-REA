package p146h2;

import java.util.Arrays;

/* JADX INFO: renamed from: h2.l */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2153l extends AbstractBinderC2152k {

    /* JADX INFO: renamed from: c */
    public final byte[] f7425c;

    public BinderC2153l(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f7425c = bArr;
    }

    @Override // p146h2.AbstractBinderC2152k
    /* JADX INFO: renamed from: i */
    public final byte[] mo4372i() {
        return this.f7425c;
    }
}
