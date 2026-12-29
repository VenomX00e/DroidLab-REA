package io.flutter.embedding.engine;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.embedding.engine.renderer.InterfaceC2256i;
import io.flutter.embedding.engine.renderer.InterfaceC2257j;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.plugin.platform.C2269a;
import io.flutter.plugin.platform.C2270b;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import io.flutter.view.C2288c;
import io.flutter.view.C2292g;
import io.flutter.view.C2293h;
import io.flutter.view.C2294i;
import io.flutter.view.C2305t;
import io.flutter.view.ChoreographerFrameCallbackC2304s;
import io.flutter.view.EnumC2291f;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p002A1.C0017c;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p011C0.C0072s;
import p013C2.RunnableC0104c;
import p023E2.C0417j;
import p069O2.C1170g;
import p069O2.C1174k;
import p069O2.C1175l;
import p069O2.C1176m;
import p073P1.C1231a;
import p074P2.C1240i;
import p074P2.C1241j;
import p074P2.InterfaceC1233b;
import p074P2.InterfaceC1242k;
import p074P2.InterfaceC1243l;
import p078Q2.C1270d;
import p078Q2.C1272f;
import p078Q2.C1275i;
import p078Q2.InterfaceC1276j;
import p082R2.InterfaceC1316a;
import p086S2.C1350b;
import p086S2.C1351c;
import p086S2.C1352d;
import p106Y2.AbstractC1489d;
import p106Y2.C1499n;
import p106Y2.C1500o;
import p110Z2.C1538q;
import p110Z2.InterfaceC1527f;
import p115a3.C1644a;
import p127d0.AbstractC2007f;
import p146h2.C2148g;
import p182p1.C2681c;
import p182p1.C2685g;
import p183p2.AbstractC2686a;

/* JADX INFO: loaded from: classes.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static InterfaceC1243l asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private InterfaceC1242k accessibilityDelegate;
    private InterfaceC1316a deferredComponentManager;
    private C1644a localizationPlugin;
    private Long nativeShellHolderId;
    private InterfaceC1276j platformMessageHandler;
    private C2277i platformViewsController;
    private C2276h platformViewsController2;
    private C1500o settingsChannel;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<InterfaceC1233b> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<InterfaceC2256i> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Set<InterfaceC2257j> flutterUiResizeListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    private static void asyncWaitForVsync(long j4) {
        InterfaceC1243l interfaceC1243l = asyncWaitForVsyncDelegate;
        if (interfaceC1243l == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        C2288c c2288c = (C2288c) interfaceC1243l;
        c2288c.getClass();
        Choreographer choreographer = Choreographer.getInstance();
        C2305t c2305t = (C2305t) c2288c.f7852a;
        ChoreographerFrameCallbackC2304s choreographerFrameCallbackC2304s = c2305t.f7986c;
        if (choreographerFrameCallbackC2304s != null) {
            choreographerFrameCallbackC2304s.f7980i = j4;
            c2305t.f7986c = null;
        } else {
            choreographerFrameCallbackC2304s = new ChoreographerFrameCallbackC2304s(c2305t, j4);
        }
        choreographer.postFrameCallback(choreographerFrameCallbackC2304s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j4) {
        C1350b c1350b;
        C0020c c0020c = 0;
        c0020c = 0;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        C1241j c1241j = new C1241j(j4);
        C1352d c1352d = new C1352d();
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        int iM5143e = 1;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
            c1352d.f4873d = options.outMimeType;
            c1352d.f4875f = options.outHeight;
            c1352d.f4876g = options.outWidth;
        } catch (Exception e2) {
            Log.e("BitmapMetadataReader", "Failed to decode image for mime type", e2);
        }
        if ("image/heif".equals(c1352d.f4873d)) {
            try {
                C1351c c1351c = new C1351c(bArr);
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(c1351c);
                AbstractC2686a.m5180L(c1352d, mediaExtractor);
            } catch (Exception e4) {
                Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e4);
            }
            nativeImageHeaderCallback(c1241j.f4553a, c1352d.f4870a, c1352d.f4871b);
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    C2685g c2685g = new C2685g(byteArrayInputStream);
                    C2681c c2681cM5150c = c2685g.m5150c("Orientation");
                    if (c2681cM5150c != null) {
                        try {
                            iM5143e = c2681cM5150c.m5143e(c2685g.f9136e);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    c1352d.f4874e = iM5143e;
                    byteArrayInputStream.close();
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e5) {
                Log.e("ExifMetadataReader", "Failed to read EXIF metadata", e5);
            }
        }
        if ("image/heif".equals(c1352d.f4873d)) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 == 36) {
                c1350b = new C1350b(c0020c, 0);
            } else if (i4 < 36) {
                c1350b = new C1350b(c0020c, 1);
            }
            c0020c = c1350b;
        }
        if (c0020c == 0) {
            c0020c = new C0020c(16, c1241j);
        }
        return c0020c.mo22k(byteBuffer, c1352d);
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i4, ByteBuffer byteBuffer) {
        InterfaceC1527f interfaceC1527f;
        InterfaceC1276j interfaceC1276j = this.platformMessageHandler;
        if (interfaceC1276j == null || (interfaceC1527f = (InterfaceC1527f) ((C1275i) interfaceC1276j).f4633n.remove(Integer.valueOf(i4))) == null) {
            return;
        }
        try {
            interfaceC1527f.mo2127a(byteBuffer);
            if (byteBuffer == null || !byteBuffer.isDirect()) {
                return;
            }
            byteBuffer.limit(0);
        } catch (Error e2) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                throw e2;
            }
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e2);
        } catch (Exception e4) {
            Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j4);

    private native void nativeDeferredComponentInstallFailure(int i4, String str, boolean z4);

    private native void nativeDestroy(long j4);

    private native void nativeDispatchEmptyPlatformMessage(long j4, String str, int i4);

    private native void nativeDispatchPlatformMessage(long j4, String str, ByteBuffer byteBuffer, int i4, int i5);

    private native void nativeDispatchPointerDataPacket(long j4, ByteBuffer byteBuffer, int i4);

    private native void nativeDispatchSemanticsAction(long j4, int i4, int i5, ByteBuffer byteBuffer, int i6);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i4);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i4);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i4);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i4);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i4);

    private native Bitmap nativeGetBitmap(long j4);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j4, int i4, int i5);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j4, int i4);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j4, int i4);

    private native void nativeInvokePlatformMessageResponseCallback(long j4, int i4, ByteBuffer byteBuffer, int i5);

    private native boolean nativeIsSurfaceControlEnabled(long j4);

    private native void nativeLoadDartDeferredLibrary(long j4, int i4, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j4);

    private native void nativeMarkTextureFrameAvailable(long j4, long j5);

    private native void nativeNotifyLowMemoryWarning(long j4);

    private native void nativeOnVsync(long j4, long j5, long j6);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j4, long j5, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z4);

    private native void nativeRegisterTexture(long j4, long j5, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j4, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j5);

    private native void nativeScheduleFrame(long j4);

    private native void nativeSetAccessibilityFeatures(long j4, int i4);

    private native void nativeSetSemanticsEnabled(long j4, boolean z4);

    private native void nativeSetViewportMetrics(long j4, float f, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int[] iArr, int[] iArr2, int[] iArr3, int i19, int i20, int i21, int i22);

    private native FlutterJNI nativeSpawn(long j4, String str, String str2, String str3, List<String> list, long j5);

    private native void nativeSurfaceChanged(long j4, int i4, int i5);

    private native void nativeSurfaceCreated(long j4, Surface surface);

    private native void nativeSurfaceDestroyed(long j4);

    private native void nativeSurfaceWindowChanged(long j4, Surface surface);

    private native void nativeUnregisterTexture(long j4, long j5);

    private native void nativeUpdateDisplayMetrics(long j4);

    private native void nativeUpdateJavaAssetManager(long j4, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f);

    private void onPreEngineRestart() {
        Iterator<InterfaceC1233b> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().mo2233b();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        InterfaceC1242k interfaceC1242k = this.accessibilityDelegate;
        if (interfaceC1242k != null) {
            ((C2294i) ((C2288c) interfaceC1242k).f7852a).f7954l = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        InterfaceC1242k interfaceC1242k = this.accessibilityDelegate;
        if (interfaceC1242k != null) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            C2294i c2294i = (C2294i) ((C2288c) interfaceC1242k).f7852a;
            while (byteBuffer.hasRemaining()) {
                C2292g c2292gM4466a = c2294i.m4466a(byteBuffer.getInt());
                c2292gM4466a.f7884c = byteBuffer.getInt();
                c2292gM4466a.f7885d = C2294i.m4465c(byteBuffer, strArr);
                c2292gM4466a.f7886e = C2294i.m4465c(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        InterfaceC1242k interfaceC1242k = this.accessibilityDelegate;
        if (interfaceC1242k != null) {
            ((C2288c) interfaceC1242k).m4453a(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(InterfaceC1233b interfaceC1233b) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(interfaceC1233b);
    }

    public void addIsDisplayingFlutterUiListener(InterfaceC2256i interfaceC2256i) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(interfaceC2256i);
    }

    public void addResizingFlutterUiListener(InterfaceC2257j interfaceC2257j) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.add(interfaceC2257j);
    }

    public void applyTransactions() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("");
        }
        ArrayList arrayList = c2276h.f7816q;
        SurfaceControl.Transaction transactionM4231h = AbstractC2007f.m4231h();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            transactionM4231h = transactionM4231h.merge(AbstractC2007f.m4233j(arrayList.get(i4)));
        }
        transactionM4231h.apply();
        arrayList.clear();
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j4) {
        nativeCleanupMessageData(j4);
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        Locale localeLookup;
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < strArr.length; i4 += 3) {
            String str = strArr[i4];
            String str2 = strArr[i4 + 1];
            String str3 = strArr[i4 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        C1644a c1644a = this.localizationPlugin;
        c1644a.getClass();
        if (arrayList.isEmpty()) {
            localeLookup = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            LocaleList locales = c1644a.f5513b.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i5 = 0; i5 < size; i5++) {
                Locale locale = locales.get(i5);
                String language = locale.getLanguage();
                if (!locale.getScript().isEmpty()) {
                    language = language + "-" + locale.getScript();
                }
                if (!locale.getCountry().isEmpty()) {
                    language = language + "-" + locale.getCountry();
                }
                arrayList2.add(new Locale.LanguageRange(language));
                arrayList2.add(new Locale.LanguageRange(locale.getLanguage()));
                arrayList2.add(new Locale.LanguageRange(locale.getLanguage() + "-*"));
            }
            localeLookup = Locale.lookup(arrayList2, arrayList);
            if (localeLookup == null) {
                localeLookup = (Locale) arrayList.get(0);
            }
        }
        return localeLookup == null ? new String[0] : new String[]{localeLookup.getLanguage(), localeLookup.getCountry(), localeLookup.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        C2277i c2277i = this.platformViewsController;
        if (c2277i == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        Context context = c2277i.f7826k.getContext();
        int width = c2277i.f7826k.getWidth();
        int height = c2277i.f7826k.getHeight();
        C2269a c2269a = c2277i.f7831p;
        C2270b c2270b = new C2270b(context, width, height, 2);
        c2270b.f7800p = c2269a;
        int i4 = c2277i.f7838w;
        c2277i.f7838w = i4 + 1;
        c2277i.f7836u.put(i4, c2270b);
        return new FlutterOverlaySurface(i4, c2270b.getSurface());
    }

    public FlutterOverlaySurface createOverlaySurface2() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        if (c2276h.f7818s == null) {
            SurfaceControl.Builder builderM4230g = AbstractC2007f.m4230g();
            builderM4230g.setBufferSize(c2276h.f7810k.getWidth(), c2276h.f7810k.getHeight());
            builderM4230g.setFormat(1);
            builderM4230g.setName("Flutter Overlay Surface");
            builderM4230g.setOpaque(false);
            builderM4230g.setHidden(false);
            SurfaceControl surfaceControlBuild = builderM4230g.build();
            SurfaceControl.Transaction transactionBuildReparentTransaction = c2276h.f7810k.getRootSurfaceControl().buildReparentTransaction(surfaceControlBuild);
            transactionBuildReparentTransaction.setLayer(surfaceControlBuild, 1000);
            transactionBuildReparentTransaction.apply();
            c2276h.f7818s = AbstractC2007f.m4229f(surfaceControlBuild);
            c2276h.f7819t = surfaceControlBuild;
        }
        return new FlutterOverlaySurface(0, c2276h.f7818s);
    }

    public SurfaceControl.Transaction createTransaction() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction transactionM4231h = AbstractC2007f.m4231h();
        c2276h.f7816q.add(transactionM4231h);
        return transactionM4231h;
    }

    public void deferredComponentInstallFailure(int i4, String str, boolean z4) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i4, str, z4);
    }

    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface = c2276h.f7818s;
        if (surface != null) {
            surface.release();
            c2276h.f7818s = null;
            c2276h.f7819t = null;
        }
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        C2277i c2277i = this.platformViewsController;
        if (c2277i == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        c2277i.m4433b();
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i4);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i4);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i4, int i5) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i4, i5);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i5);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i4);
    }

    public void dispatchSemanticsAction(int i4, EnumC2291f enumC2291f) {
        dispatchSemanticsAction(i4, enumC2291f, null);
    }

    public void endFrame2() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("");
        }
        ArrayList arrayList = c2276h.f7817r;
        SurfaceControl.Transaction transactionM4231h = AbstractC2007f.m4231h();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            transactionM4231h = transactionM4231h.merge(AbstractC2007f.m4233j(arrayList.get(i4)));
        }
        arrayList.clear();
        c2276h.f7810k.invalidate();
        c2276h.f7810k.getRootSurfaceControl().applyTransactionOnDraw(transactionM4231h);
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    public float getScaledFontSize(float f, int i4) {
        C1499n c1499n;
        C1500o c1500o = this.settingsChannel;
        DisplayMetrics displayMetrics = null;
        if (c1500o != null) {
            C0039g c0039g = c1500o.f5225a;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) c0039g.f98j;
            if (((C1499n) c0039g.f99k) == null) {
                c0039g.f99k = (C1499n) concurrentLinkedQueue.poll();
            }
            while (true) {
                c1499n = (C1499n) c0039g.f99k;
                if (c1499n == null || c1499n.f5223a >= i4) {
                    break;
                }
                c0039g.f99k = (C1499n) concurrentLinkedQueue.poll();
            }
            if (c1499n == null) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i4 + ", after exhausting the queue.");
            } else if (c1499n.f5223a != i4) {
                StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Cannot find config with generation: ", ", the oldest config is now: ");
                sbM2668r.append(((C1499n) c0039g.f99k).f5223a);
                Log.e("SettingsChannel", sbM2668r.toString());
            } else if (c1499n != null) {
                displayMetrics = c1499n.f5224b;
            }
            c1499n = null;
            if (c1499n != null) {
                displayMetrics = c1499n.f5224b;
            }
        }
        if (displayMetrics != null) {
            return TypedValue.applyDimension(2, f, displayMetrics) / displayMetrics.density;
        }
        Log.e(TAG, "getScaledFontSize called with configurationId " + String.valueOf(i4) + ", which can't be found.");
        return -1.0f;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i4, long j4) {
        C1272f c1272f;
        boolean z4;
        InterfaceC1276j interfaceC1276j = this.platformMessageHandler;
        if (interfaceC1276j == null) {
            nativeCleanupMessageData(j4);
            return;
        }
        C1275i c1275i = (C1275i) interfaceC1276j;
        synchronized (c1275i.f4631l) {
            try {
                c1272f = (C1272f) c1275i.f4629j.get(str);
                z4 = c1275i.f4632m.get() && c1272f == null;
                if (z4) {
                    if (!c1275i.f4630k.containsKey(str)) {
                        c1275i.f4630k.put(str, new LinkedList());
                    }
                    ((List) c1275i.f4630k.get(str)).add(new C1270d(j4, byteBuffer, i4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            return;
        }
        c1275i.m2262d(str, c1272f, byteBuffer, i4, j4);
    }

    public void hideOverlaySurface2() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (c2276h.f7819t == null) {
            return;
        }
        SurfaceControl.Transaction transactionM4231h = AbstractC2007f.m4231h();
        transactionM4231h.setVisibility(c2276h.f7819t, false);
        transactionM4231h.apply();
    }

    public void hidePlatformView2(int i4) {
        ensureRunningOnMainThread();
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to hide a platform view");
        }
        if (c2276h.f7814o.get(i4) != null) {
            throw new ClassCastException();
        }
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j4, int i4) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j4, i4);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i4) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i4);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i4);
            }
        } finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.flutter.embedding.engine.FlutterJNI] */
    public void invokePlatformMessageResponseCallback(int i4, ByteBuffer byteBuffer, int i5) throws Throwable {
        FlutterJNI flutterJNIIsAttached;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            flutterJNIIsAttached = isAttached();
            try {
                if (flutterJNIIsAttached != 0) {
                    FlutterJNI flutterJNI = this;
                    flutterJNI.nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i4, byteBuffer, i5);
                    flutterJNIIsAttached = flutterJNI;
                } else {
                    flutterJNIIsAttached = this;
                    Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i4);
                }
                flutterJNIIsAttached.shellHolderLock.readLock().unlock();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                flutterJNIIsAttached.shellHolderLock.readLock().unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            flutterJNIIsAttached = this;
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i4) {
        return nativeFlutterTextUtilsIsEmoji(i4);
    }

    public boolean isCodePointEmojiModifier(int i4) {
        return nativeFlutterTextUtilsIsEmojiModifier(i4);
    }

    public boolean isCodePointEmojiModifierBase(int i4) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i4);
    }

    public boolean isCodePointRegionalIndicator(int i4) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i4);
    }

    public boolean isCodePointVariantSelector(int i4) {
        return nativeFlutterTextUtilsIsVariationSelector(i4);
    }

    public void loadDartDeferredLibrary(int i4, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i4, strArr);
    }

    public void loadLibrary(Context context) throws Throwable {
        String[] strArrM4335B;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        C1240i c1240i = new C1240i(0);
        C0417j c0417j = new C0417j(1);
        c0417j.f2046l = c1240i;
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        c0417j.m980l("Beginning load of %s...", "flutter");
        C2148g c2148g = (C2148g) c0417j.f2044j;
        HashSet hashSet = (HashSet) c0417j.f2043i;
        if (hashSet.contains("flutter")) {
            c0417j.m980l("%s already loaded previously!", "flutter");
        } else {
            C0072s c0072s = null;
            try {
                c2148g.getClass();
                System.loadLibrary("flutter");
                hashSet.add("flutter");
                c0417j.m980l("%s (%s) was loaded normally!", "flutter", null);
            } catch (UnsatisfiedLinkError e2) {
                c0417j.m980l("Loading the library normally failed: %s", Log.getStackTraceString(e2));
                c0417j.m980l("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                File fileM979k = c0417j.m979k(context);
                if (!fileM979k.exists()) {
                    File dir = context.getDir("lib", 0);
                    File fileM979k2 = c0417j.m979k(context);
                    c2148g.getClass();
                    File[] fileArrListFiles = dir.listFiles(new C1231a(System.mapLibraryName("flutter")));
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (!file.getAbsolutePath().equals(fileM979k2.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    C2148g c2148g2 = (C2148g) c0417j.f2045k;
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String strMapLibraryName = System.mapLibraryName("flutter");
                    c2148g2.getClass();
                    try {
                        C0072s c0072sM4362r = C2148g.m4362r(context, strArr, strMapLibraryName, c0417j);
                        try {
                            if (c0072sM4362r == null) {
                                try {
                                    strArrM4335B = C2148g.m4335B(context, strMapLibraryName);
                                } catch (Exception e4) {
                                    strArrM4335B = new String[]{e4.toString()};
                                }
                                StringBuilder sb = new StringBuilder("Could not find '");
                                sb.append(strMapLibraryName);
                                sb.append("'. Looked for: ");
                                sb.append(Arrays.toString(strArr));
                                sb.append(", but only found: ");
                                throw new C0017c(AbstractC1489d.m2667q(sb, Arrays.toString(strArrM4335B), "."));
                            }
                            ZipFile zipFile = (ZipFile) c0072sM4362r.f200j;
                            int i4 = 0;
                            while (true) {
                                int i5 = i4 + 1;
                                if (i4 >= 5) {
                                    if (((C1240i) c0417j.f2046l) == null) {
                                        break;
                                    }
                                    lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                    break;
                                }
                                c0417j.m980l("Found %s! Extracting...", strMapLibraryName);
                                try {
                                    if (fileM979k.exists() || fileM979k.createNewFile()) {
                                        try {
                                            inputStream2 = zipFile.getInputStream((ZipEntry) c0072sM4362r.f201k);
                                            try {
                                                fileOutputStream2 = new FileOutputStream(fileM979k);
                                                try {
                                                    byte[] bArr = new byte[4096];
                                                    long j4 = 0;
                                                    while (true) {
                                                        int i6 = inputStream2.read(bArr);
                                                        if (i6 == -1) {
                                                            break;
                                                        }
                                                        fileOutputStream2.write(bArr, 0, i6);
                                                        j4 += (long) i6;
                                                    }
                                                    fileOutputStream2.flush();
                                                    fileOutputStream2.getFD().sync();
                                                    if (j4 == fileM979k.length()) {
                                                        C2148g.m4354i(inputStream2);
                                                        C2148g.m4354i(fileOutputStream2);
                                                        fileM979k.setReadable(true, false);
                                                        fileM979k.setExecutable(true, false);
                                                        fileM979k.setWritable(true);
                                                        break;
                                                    }
                                                    C2148g.m4354i(inputStream2);
                                                    C2148g.m4354i(fileOutputStream2);
                                                } catch (FileNotFoundException unused) {
                                                    C2148g.m4354i(inputStream2);
                                                    C2148g.m4354i(fileOutputStream2);
                                                    i4 = i5;
                                                } catch (IOException unused2) {
                                                    C2148g.m4354i(inputStream2);
                                                    C2148g.m4354i(fileOutputStream2);
                                                    i4 = i5;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream2;
                                                    fileOutputStream = fileOutputStream2;
                                                    C2148g.m4354i(inputStream);
                                                    C2148g.m4354i(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused3) {
                                                fileOutputStream2 = null;
                                                C2148g.m4354i(inputStream2);
                                                C2148g.m4354i(fileOutputStream2);
                                                i4 = i5;
                                            } catch (IOException unused4) {
                                                fileOutputStream2 = null;
                                                C2148g.m4354i(inputStream2);
                                                C2148g.m4354i(fileOutputStream2);
                                                i4 = i5;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = inputStream2;
                                                fileOutputStream = null;
                                                C2148g.m4354i(inputStream);
                                                C2148g.m4354i(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused5) {
                                            inputStream2 = null;
                                        } catch (IOException unused6) {
                                            inputStream2 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream = null;
                                        }
                                    }
                                } catch (IOException unused7) {
                                }
                                i4 = i5;
                            }
                            try {
                                zipFile.close();
                            } catch (IOException unused8) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c0072s = c0072sM4362r;
                            if (c0072s != null) {
                                try {
                                    ((ZipFile) c0072s.f200j).close();
                                } catch (IOException unused9) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                String absolutePath = fileM979k.getAbsolutePath();
                c2148g.getClass();
                System.load(absolutePath);
                hashSet.add("flutter");
                c0417j.m980l("%s (%s) was re-linked!", "flutter", null);
            }
        }
        loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j4);
    }

    public void maybeResizeSurfaceView(int i4, int i5) {
        boolean z4;
        Iterator<InterfaceC2257j> it = this.flutterUiResizeListeners.iterator();
        while (it.hasNext()) {
            C1176m c1176m = ((C1174k) it.next()).f4373a;
            View view = c1176m.f4389l;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z5 = true;
                if (view.getHeight() != i5) {
                    layoutParams.height = i5;
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (view.getWidth() != i4) {
                    layoutParams.width = i4;
                } else {
                    z5 = z4;
                }
                if (z5) {
                    c1176m.f4386i.set(false);
                    view.setLayoutParams(layoutParams);
                }
            } else {
                Log.e("FlutterView", "Flutter engine view not set.");
            }
        }
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        C2277i c2277i = this.platformViewsController;
        if (c2277i == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        c2277i.f7841z.clear();
        c2277i.f7821A.clear();
    }

    public void onDisplayOverlaySurface(int i4, int i5, int i6, int i7, int i8) {
        ensureRunningOnMainThread();
        C2277i c2277i = this.platformViewsController;
        if (c2277i == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray = c2277i.f7836u;
        if (sparseArray.get(i4) == null) {
            throw new IllegalStateException(AbstractC0025a.m46h(i4, "The overlay surface (id:", ") doesn't exist"));
        }
        c2277i.m4435e();
        View view = (C2270b) sparseArray.get(i4);
        if (view.getParent() == null) {
            c2277i.f7826k.addView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8);
        layoutParams.leftMargin = i5;
        layoutParams.topMargin = i6;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.bringToFront();
        c2277i.f7841z.add(Integer.valueOf(i4));
    }

    public void onDisplayPlatformView(int i4, int i5, int i6, int i7, int i8, int i9, int i10, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        C2277i c2277i = this.platformViewsController;
        if (c2277i == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        c2277i.m4435e();
        if (c2277i.f7834s.get(i4) != null) {
            throw new ClassCastException();
        }
    }

    public void onDisplayPlatformView2(int i4, int i5, int i6, int i7, int i8, int i9, int i10, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if (c2276h.f7814o.get(i4) != null) {
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, io.flutter.embedding.engine.renderer.k] */
    public void onEndFrame() {
        ?? r4;
        ensureRunningOnMainThread();
        C2277i c2277i = this.platformViewsController;
        if (c2277i == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        boolean z4 = false;
        if (!c2277i.f7839x || !c2277i.f7821A.isEmpty()) {
            if (c2277i.f7839x) {
                C1170g c1170g = c2277i.f7826k.f4388k;
                if (c1170g != null ? c1170g.m2117e() : false) {
                    z4 = true;
                }
            }
            c2277i.m4434d(z4);
            return;
        }
        c2277i.f7839x = false;
        C1176m c1176m = c2277i.f7826k;
        RunnableC0104c runnableC0104c = new RunnableC0104c(24, c2277i);
        C1170g c1170g2 = c1176m.f4388k;
        if (c1170g2 == null || (r4 = c1176m.f4390m) == 0) {
            return;
        }
        c1176m.f4389l = r4;
        c1176m.f4390m = null;
        C2255h c2255h = c1176m.f4393p.f4511b;
        if (c2255h != null) {
            r4.mo2114b();
            C1175l c1175l = new C1175l(c1176m, c2255h, runnableC0104c);
            c2255h.f7735a.addIsDisplayingFlutterUiListener(c1175l);
            if (c2255h.f7737c) {
                c1175l.mo2105b();
                return;
            }
            return;
        }
        c1170g2.mo2113a();
        C1170g c1170g3 = c1176m.f4388k;
        if (c1170g3 != null) {
            c1170g3.f4358i.close();
            c1176m.removeView(c1176m.f4388k);
            c1176m.f4388k = null;
        }
        runnableC0104c.run();
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<InterfaceC2256i> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().mo2105b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<InterfaceC2256i> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().mo2104a();
        }
    }

    public void onSurfaceChanged(int i4, int i5) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i4, i5);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j4, long j5, long j6) {
        nativeOnVsync(j4, j5, j6);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j4, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j4, new WeakReference<>(textureRegistry$ImageConsumer), z4);
    }

    public void registerTexture(long j4, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j4, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(InterfaceC1233b interfaceC1233b) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(interfaceC1233b);
    }

    public void removeIsDisplayingFlutterUiListener(InterfaceC2256i interfaceC2256i) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(interfaceC2256i);
    }

    public void removeResizingFlutterUiListener(InterfaceC2257j interfaceC2257j) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.remove(interfaceC2257j);
    }

    public void requestDartDeferredLibrary(int i4) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j4);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(InterfaceC1242k interfaceC1242k) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = interfaceC1242k;
    }

    public void setAccessibilityFeatures(int i4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i4);
        }
    }

    public void setAccessibilityFeaturesInNative(int i4) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i4);
    }

    public void setAsyncWaitForVsyncDelegate(InterfaceC1243l interfaceC1243l) {
        asyncWaitForVsyncDelegate = interfaceC1243l;
    }

    public void setDeferredComponentManager(InterfaceC1316a interfaceC1316a) {
        ensureRunningOnMainThread();
        if (interfaceC1316a != null) {
            interfaceC1316a.m2405a();
        }
    }

    public void setLocalizationPlugin(C1644a c1644a) {
        ensureRunningOnMainThread();
        this.localizationPlugin = c1644a;
    }

    public void setPlatformMessageHandler(InterfaceC1276j interfaceC1276j) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = interfaceC1276j;
    }

    public void setPlatformViewsController(C2277i c2277i) {
        ensureRunningOnMainThread();
        this.platformViewsController = c2277i;
    }

    public void setPlatformViewsController2(C2276h c2276h) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = c2276h;
    }

    public void setRefreshRateFPS(float f) {
        refreshRateFPS = f;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z4);
        }
    }

    public void setSemanticsEnabledInNative(boolean z4) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z4);
    }

    public void setSemanticsTreeEnabled(boolean z4) {
        ensureRunningOnMainThread();
        InterfaceC1242k interfaceC1242k = this.accessibilityDelegate;
        if (interfaceC1242k == null || z4) {
            return;
        }
        C2294i c2294i = (C2294i) ((C2288c) interfaceC1242k).f7852a;
        c2294i.f7949g.clear();
        C2293h c2293h = c2294i.f7951i;
        if (c2293h != null) {
            c2294i.m4471g(c2293h.f7915b, 65536);
        }
        c2294i.f7951i = null;
        c2294i.f7957o = null;
        AccessibilityEvent accessibilityEventM4468d = c2294i.m4468d(0, 2048);
        accessibilityEventM4468d.setContentChangeTypes(1);
        c2294i.m4472h(accessibilityEventM4468d);
    }

    public void setSettingsChannel(C1500o c1500o) {
        ensureRunningOnMainThread();
        this.settingsChannel = c1500o;
    }

    public void setViewportMetrics(float f, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int[] iArr, int[] iArr2, int[] iArr3, int i19, int i20, int i21, int i22) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, iArr, iArr2, iArr3, i19, i20, i21, i22);
    }

    public void showOverlaySurface2() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (c2276h.f7819t == null) {
            return;
        }
        SurfaceControl.Transaction transactionM4231h = AbstractC2007f.m4231h();
        transactionM4231h.setVisibility(c2276h.f7819t, true);
        transactionM4231h.apply();
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j4);
        Long l4 = flutterJNINativeSpawn.nativeShellHolderId;
        if ((l4 == null || l4.longValue() == 0) ? false : true) {
            return flutterJNINativeSpawn;
        }
        throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
    }

    public void swapTransactions() {
        C2276h c2276h = this.platformViewsController2;
        if (c2276h == null) {
            throw new RuntimeException("");
        }
        synchronized (c2276h) {
            try {
                c2276h.f7817r.clear();
                for (int i4 = 0; i4 < c2276h.f7816q.size(); i4++) {
                    c2276h.f7817r.add(AbstractC2007f.m4233j(c2276h.f7816q.get(i4)));
                }
                c2276h.f7816q.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterTexture(long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j4);
    }

    public void updateDisplayMetrics(int i4, float f, float f4, float f5) {
        displayWidth = f;
        displayHeight = f4;
        displayDensity = f5;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i4, EnumC2291f enumC2291f, Object obj) {
        ByteBuffer byteBufferMo2774a;
        int iPosition;
        ensureAttachedToNative();
        if (obj != null) {
            byteBufferMo2774a = C1538q.f5326a.mo2774a(obj);
            iPosition = byteBufferMo2774a.position();
        } else {
            byteBufferMo2774a = null;
            iPosition = 0;
        }
        dispatchSemanticsAction(i4, enumC2291f.f7881i, byteBufferMo2774a, iPosition);
    }

    public void dispatchSemanticsAction(int i4, int i5, ByteBuffer byteBuffer, int i6) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i4, i5, byteBuffer, i6);
    }
}
