package p151i2;

import p146h2.C2144c;

/* JADX INFO: renamed from: i2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2233k extends UnsupportedOperationException {

    /* JADX INFO: renamed from: i */
    public final C2144c f7679i;

    public C2233k(C2144c c2144c) {
        this.f7679i = c2144c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f7679i));
    }
}
