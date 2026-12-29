package p216w3;

import java.io.Serializable;
import p014C3.InterfaceC0140a;

/* JADX INFO: renamed from: w3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3278b implements InterfaceC0140a, Serializable {

    /* JADX INFO: renamed from: i */
    public transient InterfaceC0140a f11146i;

    /* JADX INFO: renamed from: j */
    public final Object f11147j;

    /* JADX INFO: renamed from: k */
    public final Class f11148k;

    /* JADX INFO: renamed from: l */
    public final String f11149l;

    /* JADX INFO: renamed from: m */
    public final String f11150m;

    /* JADX INFO: renamed from: n */
    public final boolean f11151n;

    public AbstractC3278b(Object obj, Class cls, String str, String str2, boolean z4) {
        this.f11147j = obj;
        this.f11148k = cls;
        this.f11149l = str;
        this.f11150m = str2;
        this.f11151n = z4;
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC0140a mo1797d();

    /* JADX INFO: renamed from: e */
    public final InterfaceC3279c m5888e() {
        boolean z4 = this.f11151n;
        Class cls = this.f11148k;
        if (!z4) {
            return AbstractC3296t.m5905a(cls);
        }
        AbstractC3296t.f11165a.getClass();
        return new C3288l(cls);
    }
}
