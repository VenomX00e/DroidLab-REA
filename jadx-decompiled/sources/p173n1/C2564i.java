package p173n1;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p018D2.RunnableC0334o3;
import p155j2.C2316a;
import p176o.C2597f;

/* JADX INFO: renamed from: n1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2564i {

    /* JADX INFO: renamed from: j */
    public static final Object f8806j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile C2564i f8807k;

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock f8808a;

    /* JADX INFO: renamed from: b */
    public final C2597f f8809b;

    /* JADX INFO: renamed from: c */
    public volatile int f8810c;

    /* JADX INFO: renamed from: d */
    public final Handler f8811d;

    /* JADX INFO: renamed from: e */
    public final C2561f f8812e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2563h f8813f;

    /* JADX INFO: renamed from: g */
    public final C2316a f8814g;

    /* JADX INFO: renamed from: h */
    public final int f8815h;

    /* JADX INFO: renamed from: i */
    public final C2559d f8816i;

    public C2564i(C2570o c2570o) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f8808a = reentrantReadWriteLock;
        this.f8810c = 3;
        InterfaceC2563h interfaceC2563h = c2570o.f8829a;
        this.f8813f = interfaceC2563h;
        int i4 = c2570o.f8830b;
        this.f8815h = i4;
        this.f8816i = c2570o.f8831c;
        this.f8811d = new Handler(Looper.getMainLooper());
        this.f8809b = new C2597f(0);
        this.f8814g = new C2316a(3);
        C2561f c2561f = new C2561f(this);
        this.f8812e = c2561f;
        reentrantReadWriteLock.writeLock().lock();
        if (i4 == 0) {
            try {
                this.f8810c = 0;
            } catch (Throwable th) {
                this.f8808a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m4964b() == 0) {
            try {
                interfaceC2563h.mo2455a(new C2560e(c2561f));
            } catch (Throwable th2) {
                m4966d(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C2564i m4963a() {
        C2564i c2564i;
        synchronized (f8806j) {
            try {
                c2564i = f8807k;
                if (!(c2564i != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2564i;
    }

    /* JADX INFO: renamed from: b */
    public final int m4964b() {
        this.f8808a.readLock().lock();
        try {
            return this.f8810c;
        } finally {
            this.f8808a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4965c() {
        if (!(this.f8815h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (m4964b() == 1) {
            return;
        }
        this.f8808a.writeLock().lock();
        try {
            if (this.f8810c == 0) {
                this.f8808a.writeLock().unlock();
                return;
            }
            this.f8810c = 0;
            this.f8808a.writeLock().unlock();
            C2561f c2561f = this.f8812e;
            C2564i c2564i = c2561f.f8803a;
            try {
                c2564i.f8813f.mo2455a(new C2560e(c2561f));
            } catch (Throwable th) {
                c2564i.m4966d(th);
            }
        } catch (Throwable th2) {
            this.f8808a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4966d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f8808a.writeLock().lock();
        try {
            this.f8810c = 2;
            arrayList.addAll(this.f8809b);
            this.f8809b.clear();
            this.f8808a.writeLock().unlock();
            this.f8811d.post(new RunnableC0334o3(arrayList, this.f8810c, th));
        } catch (Throwable th2) {
            this.f8808a.writeLock().unlock();
            throw th2;
        }
    }
}
