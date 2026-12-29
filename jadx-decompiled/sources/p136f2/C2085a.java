package p136f2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: f2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2085a {

    /* JADX INFO: renamed from: c */
    public static final ReentrantLock f7230c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static C2085a f7231d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f7232a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f7233b;

    public C2085a(Context context) {
        this.f7233b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public final String m4309a(String str) {
        ReentrantLock reentrantLock = this.f7232a;
        reentrantLock.lock();
        try {
            return this.f7233b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
