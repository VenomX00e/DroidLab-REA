package p105Y1;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p089T1.C1393q;
import p093U1.C1415e;
import p109Z1.C1513c;
import p114a2.InterfaceC1636d;
import p120b2.InterfaceC1844c;

/* JADX INFO: renamed from: Y1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1483b implements InterfaceC1484c {

    /* JADX INFO: renamed from: f */
    public static final Logger f5165f = Logger.getLogger(C1393q.class.getName());

    /* JADX INFO: renamed from: a */
    public final C1513c f5166a;

    /* JADX INFO: renamed from: b */
    public final Executor f5167b;

    /* JADX INFO: renamed from: c */
    public final C1415e f5168c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1636d f5169d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1844c f5170e;

    public C1483b(Executor executor, C1415e c1415e, C1513c c1513c, InterfaceC1636d interfaceC1636d, InterfaceC1844c interfaceC1844c) {
        this.f5167b = executor;
        this.f5168c = c1415e;
        this.f5166a = c1513c;
        this.f5169d = interfaceC1636d;
        this.f5170e = interfaceC1844c;
    }
}
