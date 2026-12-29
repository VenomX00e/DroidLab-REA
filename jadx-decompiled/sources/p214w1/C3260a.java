package p214w1;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import p013C2.RunnableC0082H;

/* JADX INFO: renamed from: w1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3260a {

    /* JADX INFO: renamed from: a */
    public final Executor f11095a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3263d f11096b;

    /* JADX INFO: renamed from: c */
    public final byte[] f11097c;

    /* JADX INFO: renamed from: d */
    public final File f11098d;

    /* JADX INFO: renamed from: e */
    public final String f11099e;

    /* JADX INFO: renamed from: f */
    public boolean f11100f = false;

    /* JADX INFO: renamed from: g */
    public C3261b[] f11101g;

    /* JADX INFO: renamed from: h */
    public byte[] f11102h;

    public C3260a(AssetManager assetManager, Executor executor, InterfaceC3263d interfaceC3263d, String str, File file) {
        this.f11095a = executor;
        this.f11096b = interfaceC3263d;
        this.f11099e = str;
        this.f11098d = file;
        int i4 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i4 <= 34) {
            switch (i4) {
                case 26:
                    bArr = AbstractC3264e.f11118g;
                    break;
                case 27:
                    bArr = AbstractC3264e.f11117f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = AbstractC3264e.f11116e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = AbstractC3264e.f11115d;
                    break;
            }
        }
        this.f11097c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m5857a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.f11096b.mo4491f();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5858b(int i4, Serializable serializable) {
        this.f11095a.execute(new RunnableC0082H(i4, 2, this, serializable));
    }
}
