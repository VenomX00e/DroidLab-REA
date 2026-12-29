package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1911V {

    /* JADX INFO: renamed from: a */
    public final C1966p f6617a = new C1966p();

    /* JADX INFO: renamed from: b */
    public final String f6618b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f6619c;

    public C1911V(Class cls) {
        this.f6618b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m3903a() {
        Logger logger = this.f6619c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f6617a) {
            try {
                Logger logger2 = this.f6619c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f6618b);
                this.f6619c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
