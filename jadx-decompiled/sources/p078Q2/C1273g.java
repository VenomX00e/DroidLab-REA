package p078Q2;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import p110Z2.InterfaceC1527f;

/* JADX INFO: renamed from: Q2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1273g implements InterfaceC1527f {

    /* JADX INFO: renamed from: a */
    public final FlutterJNI f4622a;

    /* JADX INFO: renamed from: b */
    public final int f4623b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f4624c = new AtomicBoolean(false);

    public C1273g(FlutterJNI flutterJNI, int i4) {
        this.f4622a = flutterJNI;
        this.f4623b = i4;
    }

    @Override // p110Z2.InterfaceC1527f
    /* JADX INFO: renamed from: a */
    public final void mo2127a(ByteBuffer byteBuffer) throws Throwable {
        if (this.f4624c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i4 = this.f4623b;
        FlutterJNI flutterJNI = this.f4622a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i4);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i4, byteBuffer, byteBuffer.position());
        }
    }
}
