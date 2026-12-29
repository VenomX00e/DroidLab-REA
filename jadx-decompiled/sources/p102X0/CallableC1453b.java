package p102X0;

import android.content.Context;
import java.util.concurrent.Callable;
import p018D2.C0321m0;

/* JADX INFO: renamed from: X0.b */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC1453b implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5095a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f5096b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f5097c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0321m0 f5098d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f5099e;

    public /* synthetic */ CallableC1453b(String str, Context context, C0321m0 c0321m0, int i4, int i5) {
        this.f5095a = i5;
        this.f5096b = str;
        this.f5097c = context;
        this.f5098d = c0321m0;
        this.f5099e = i4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5095a) {
            case 0:
                return AbstractC1455d.m2553a(this.f5096b, this.f5097c, this.f5098d, this.f5099e);
            default:
                try {
                    return AbstractC1455d.m2553a(this.f5096b, this.f5097c, this.f5098d, this.f5099e);
                } catch (Throwable unused) {
                    return new C1454c(-3);
                }
        }
    }
}
