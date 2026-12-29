package p078Q2;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.C0020c;
import p007B1.AbstractC0032a;
import p008B2.C0039g;
import p110Z2.C1533l;
import p110Z2.InterfaceC1526e;
import p110Z2.InterfaceC1527f;
import p110Z2.InterfaceC1528g;
import p142g3.AbstractC2133a;
import p146h2.C2148g;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: Q2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1275i implements InterfaceC1528g, InterfaceC1276j {

    /* JADX INFO: renamed from: i */
    public final FlutterJNI f4628i;

    /* JADX INFO: renamed from: j */
    public final HashMap f4629j;

    /* JADX INFO: renamed from: k */
    public final HashMap f4630k;

    /* JADX INFO: renamed from: l */
    public final Object f4631l;

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f4632m;

    /* JADX INFO: renamed from: n */
    public final HashMap f4633n;

    /* JADX INFO: renamed from: o */
    public int f4634o;

    /* JADX INFO: renamed from: p */
    public final C1277k f4635p;

    /* JADX INFO: renamed from: q */
    public final WeakHashMap f4636q;

    /* JADX INFO: renamed from: r */
    public final C0020c f4637r;

    public C1275i(FlutterJNI flutterJNI) {
        C0020c c0020c = new C0020c(15, false);
        c0020c.f43j = (ExecutorService) C0039g.m82H().f100l;
        this.f4629j = new HashMap();
        this.f4630k = new HashMap();
        this.f4631l = new Object();
        this.f4632m = new AtomicBoolean(false);
        this.f4633n = new HashMap();
        this.f4634o = 1;
        this.f4635p = new C1277k();
        this.f4636q = new WeakHashMap();
        this.f4628i = flutterJNI;
        this.f4637r = c0020c;
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: a */
    public final void mo13a(String str, InterfaceC1526e interfaceC1526e, C2148g c2148g) {
        InterfaceC1271e interfaceC1271e;
        if (interfaceC1526e == null) {
            synchronized (this.f4631l) {
                this.f4629j.remove(str);
            }
            return;
        }
        if (c2148g != null) {
            interfaceC1271e = (InterfaceC1271e) this.f4636q.get(c2148g);
            if (interfaceC1271e == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            interfaceC1271e = null;
        }
        synchronized (this.f4631l) {
            try {
                this.f4629j.put(str, new C1272f(interfaceC1526e, interfaceC1271e));
                List<C1270d> list = (List) this.f4630k.remove(str);
                if (list == null) {
                    return;
                }
                for (C1270d c1270d : list) {
                    m2262d(str, (C1272f) this.f4629j.get(str), c1270d.f4617a, c1270d.f4618b, c1270d.f4619c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: b */
    public final void mo14b(String str, InterfaceC1526e interfaceC1526e) {
        mo13a(str, interfaceC1526e, null);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: c */
    public final void mo15c(String str, ByteBuffer byteBuffer) {
        mo19g(str, byteBuffer, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [Q2.c] */
    /* JADX INFO: renamed from: d */
    public final void m2262d(final String str, final C1272f c1272f, final ByteBuffer byteBuffer, final int i4, final long j4) {
        InterfaceC1271e interfaceC1271e = c1272f != null ? c1272f.f4621b : null;
        String strM4322a = AbstractC2133a.m4322a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0032a.m73a(i4, AbstractC2686a.m5186R(strM4322a));
        } else {
            String strM5186R = AbstractC2686a.m5186R(strM4322a);
            try {
                if (AbstractC2686a.f9147e == null) {
                    AbstractC2686a.f9147e = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                AbstractC2686a.f9147e.invoke(null, Long.valueOf(AbstractC2686a.f9145c), strM5186R, Integer.valueOf(i4));
            } catch (Exception e2) {
                AbstractC2686a.m5211z("asyncTraceBegin", e2);
            }
        }
        ?? r4 = new Runnable() { // from class: Q2.c
            @Override // java.lang.Runnable
            public final void run() {
                long j5 = j4;
                FlutterJNI flutterJNI = this.f4611i.f4628i;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String strM4322a2 = AbstractC2133a.m4322a(sb.toString());
                int i5 = Build.VERSION.SDK_INT;
                int i6 = i4;
                if (i5 >= 29) {
                    AbstractC0032a.m74b(i6, AbstractC2686a.m5186R(strM4322a2));
                } else {
                    String strM5186R2 = AbstractC2686a.m5186R(strM4322a2);
                    try {
                        if (AbstractC2686a.f9148f == null) {
                            AbstractC2686a.f9148f = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        AbstractC2686a.f9148f.invoke(null, Long.valueOf(AbstractC2686a.f9145c), strM5186R2, Integer.valueOf(i6));
                    } catch (Exception e4) {
                        AbstractC2686a.m5211z("asyncTraceEnd", e4);
                    }
                }
                try {
                    AbstractC2133a.m4323b("DartMessenger#handleMessageFromDart on " + str2);
                    C1272f c1272f2 = c1272f;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (c1272f2 != null) {
                            try {
                                try {
                                    c1272f2.f4620a.mo110h(byteBuffer2, new C1273g(flutterJNI, i6));
                                } catch (Exception e5) {
                                    Log.e("DartMessenger", "Uncaught exception in binary message listener", e5);
                                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i6);
                                }
                            } catch (Error e6) {
                                Thread threadCurrentThread = Thread.currentThread();
                                if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                                    throw e6;
                                }
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e6);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i6);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                        flutterJNI.cleanupMessageData(j5);
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    flutterJNI.cleanupMessageData(j5);
                    throw th3;
                }
            }
        };
        InterfaceC1271e interfaceC1271e2 = interfaceC1271e;
        if (interfaceC1271e == null) {
            interfaceC1271e2 = this.f4635p;
        }
        interfaceC1271e2.mo2261a(r4);
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: e */
    public final C2148g mo17e(C1533l c1533l) {
        C0020c c0020c = this.f4637r;
        c0020c.getClass();
        C1274h c1274h = new C1274h((ExecutorService) c0020c.f43j);
        C2148g c2148g = new C2148g(25);
        this.f4636q.put(c2148g, c1274h);
        return c2148g;
    }

    @Override // p110Z2.InterfaceC1528g
    /* JADX INFO: renamed from: g */
    public final void mo19g(String str, ByteBuffer byteBuffer, InterfaceC1527f interfaceC1527f) {
        AbstractC2133a.m4323b("DartMessenger#send on " + str);
        try {
            int i4 = this.f4634o;
            this.f4634o = i4 + 1;
            if (interfaceC1527f != null) {
                this.f4633n.put(Integer.valueOf(i4), interfaceC1527f);
            }
            FlutterJNI flutterJNI = this.f4628i;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i4);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i4);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
