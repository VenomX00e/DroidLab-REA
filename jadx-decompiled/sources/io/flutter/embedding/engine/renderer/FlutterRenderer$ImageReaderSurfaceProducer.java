package io.flutter.embedding.engine.renderer;

import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import io.flutter.view.InterfaceC2301p;
import io.flutter.view.InterfaceC2302q;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p013C2.AbstractC0133t;

/* JADX INFO: loaded from: classes.dex */
final class FlutterRenderer$ImageReaderSurfaceProducer implements TextureRegistry$SurfaceProducer, TextureRegistry$ImageConsumer, InterfaceC2301p {
    private static final boolean CLEANUP_ON_MEMORY_PRESSURE = true;
    private static final int MAX_DEQUEUED_IMAGES = 2;
    private static final int MAX_IMAGES = 7;
    private static final String TAG = "ImageReaderSurfaceProducer";
    private static final boolean VERBOSE_LOGS = false;
    private static final boolean trimOnMemoryPressure = true;
    InterfaceC2302q callback;

    /* JADX INFO: renamed from: id */
    private final long f7698id;
    private boolean released;
    final /* synthetic */ C2255h this$0;
    private boolean ignoringFence = VERBOSE_LOGS;
    private int requestedWidth = 1;
    private int requestedHeight = 1;
    private boolean createNewReader = true;
    boolean notifiedDestroy = VERBOSE_LOGS;
    private long lastDequeueTime = 0;
    private long lastQueueTime = 0;
    private long lastScheduleTime = 0;
    private int numTrims = 0;
    private final Object lock = new Object();
    private final ArrayDeque<C2252e> imageReaderQueue = new ArrayDeque<>();
    private final HashMap<ImageReader, C2252e> perImageReaders = new HashMap<>();
    private ArrayList<C2250c> lastDequeuedImage = new ArrayList<>();
    private C2252e lastReaderDequeuedFrom = null;

    public FlutterRenderer$ImageReaderSurfaceProducer(C2255h c2255h, long j4) {
        this.this$0 = c2255h;
        this.f7698id = j4;
    }

    private void cleanup() {
        synchronized (this.lock) {
            try {
                for (C2252e c2252e : this.perImageReaders.values()) {
                    if (this.lastReaderDequeuedFrom == c2252e) {
                        this.lastReaderDequeuedFrom = null;
                    }
                    c2252e.f7709c = true;
                    c2252e.f7707a.close();
                    c2252e.f7708b.clear();
                }
                this.perImageReaders.clear();
                if (this.lastDequeuedImage.size() > 0) {
                    ArrayList<C2250c> arrayList = this.lastDequeuedImage;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        C2250c c2250c = arrayList.get(i4);
                        i4++;
                        c2250c.f7704a.close();
                    }
                    this.lastDequeuedImage.clear();
                }
                C2252e c2252e2 = this.lastReaderDequeuedFrom;
                if (c2252e2 != null) {
                    c2252e2.f7709c = true;
                    c2252e2.f7707a.close();
                    c2252e2.f7708b.clear();
                    this.lastReaderDequeuedFrom = null;
                }
                this.imageReaderQueue.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private ImageReader createImageReader29() {
        return ImageReader.newInstance(this.requestedWidth, this.requestedHeight, 34, 7, 256L);
    }

    private ImageReader createImageReader33() {
        AbstractC0133t.m385p();
        ImageReader.Builder builderM376g = AbstractC0133t.m376g(this.requestedWidth, this.requestedHeight);
        builderM376g.setMaxImages(7);
        builderM376g.setImageFormat(34);
        builderM376g.setUsage(256L);
        return builderM376g.build();
    }

    private C2252e getActiveReader() {
        synchronized (this.lock) {
            try {
                if (!this.createNewReader) {
                    C2252e c2252ePeekLast = this.imageReaderQueue.peekLast();
                    if (c2252ePeekLast.f7707a.getSurface().isValid()) {
                        return c2252ePeekLast;
                    }
                }
                this.createNewReader = VERBOSE_LOGS;
                return getOrCreatePerImageReader(createImageReader());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C2252e getOrCreatePerImageReader(ImageReader imageReader) {
        C2252e c2252e = this.perImageReaders.get(imageReader);
        if (c2252e != null) {
            return c2252e;
        }
        C2252e c2252eCreatePerImageReader = createPerImageReader(imageReader);
        this.perImageReaders.put(imageReader, c2252eCreatePerImageReader);
        this.imageReaderQueue.add(c2252eCreatePerImageReader);
        return c2252eCreatePerImageReader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$dequeueImage$0() {
        if (this.released) {
            return;
        }
        this.this$0.f7735a.scheduleFrame();
    }

    private void maybeWaitOnFence(Image image) {
        if (image == null || this.ignoringFence) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            waitOnFence(image);
        } else {
            this.ignoringFence = true;
        }
    }

    private void releaseInternal() {
        cleanup();
        this.released = true;
        HashSet<WeakReference> hashSet = this.this$0.f7739e;
        for (WeakReference weakReference : hashSet) {
            if (weakReference.get() == this) {
                hashSet.remove(weakReference);
                break;
            }
        }
        this.this$0.f7740f.remove(this);
    }

    private void waitOnFence(Image image) {
        try {
            image.getFence().awaitForever();
        } catch (IOException unused) {
        }
    }

    @Override // io.flutter.view.TextureRegistry$ImageConsumer
    public Image acquireLatestImage() {
        C2250c c2250cDequeueImage = dequeueImage();
        if (c2250cDequeueImage == null) {
            return null;
        }
        Image image = c2250cDequeueImage.f7704a;
        maybeWaitOnFence(image);
        return image;
    }

    public ImageReader createImageReader() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            return createImageReader33();
        }
        if (i4 >= 29) {
            return createImageReader29();
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    public C2252e createPerImageReader(ImageReader imageReader) {
        return new C2252e(this, imageReader);
    }

    public double deltaMillis(long j4) {
        return j4 / 1000000.0d;
    }

    public C2250c dequeueImage() {
        C2250c c2250c;
        boolean z4;
        synchronized (this.lock) {
            try {
                Iterator<C2252e> it = this.imageReaderQueue.iterator();
                c2250c = null;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    z4 = VERBOSE_LOGS;
                    if (!zHasNext) {
                        break;
                    }
                    C2252e next = it.next();
                    ArrayDeque arrayDeque = next.f7708b;
                    C2250c c2250c2 = arrayDeque.isEmpty() ? null : (C2250c) arrayDeque.removeFirst();
                    if (c2250c2 != null) {
                        while (this.lastDequeuedImage.size() > 2) {
                            this.lastDequeuedImage.remove(0).f7704a.close();
                        }
                        this.lastDequeuedImage.add(c2250c2);
                        this.lastReaderDequeuedFrom = next;
                        c2250c = c2250c2;
                        break;
                    }
                    c2250c = c2250c2;
                }
                pruneImageReaderQueue();
                Iterator<C2252e> it2 = this.imageReaderQueue.iterator();
                while (it2.hasNext()) {
                    if (!it2.next().f7708b.isEmpty()) {
                        z4 = true;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            this.this$0.f7738d.post(new Runnable() { // from class: io.flutter.embedding.engine.renderer.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7703i.lambda$dequeueImage$0();
                }
            });
        }
        return c2250c;
    }

    public void disableFenceForTest() {
        this.ignoringFence = true;
    }

    public void finalize() throws Throwable {
        try {
            if (this.released) {
                return;
            }
            releaseInternal();
            C2255h c2255h = this.this$0;
            c2255h.f7738d.post(new RunnableC2253f(this.f7698id, c2255h.f7735a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public Surface getForcedNewSurface() {
        this.createNewReader = true;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public int getHeight() {
        return this.requestedHeight;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public Surface getSurface() {
        return getActiveReader().f7707a.getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public int getWidth() {
        return this.requestedWidth;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public boolean handlesCropAndRotation() {
        return VERBOSE_LOGS;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    /* JADX INFO: renamed from: id */
    public long mo4407id() {
        return this.f7698id;
    }

    public int numImageReaders() {
        int size;
        synchronized (this.lock) {
            size = this.imageReaderQueue.size();
        }
        return size;
    }

    public int numImages() {
        int size;
        synchronized (this.lock) {
            try {
                Iterator<C2252e> it = this.imageReaderQueue.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += it.next().f7708b.size();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return size;
    }

    public int numTrims() {
        int i4;
        synchronized (this.lock) {
            i4 = this.numTrims;
        }
        return i4;
    }

    public void onImage(ImageReader imageReader, Image image) {
        C2250c c2250c;
        synchronized (this.lock) {
            C2252e orCreatePerImageReader = getOrCreatePerImageReader(imageReader);
            ArrayDeque arrayDeque = orCreatePerImageReader.f7708b;
            if (orCreatePerImageReader.f7709c) {
                c2250c = null;
            } else {
                FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = orCreatePerImageReader.f7710d;
                System.nanoTime();
                C2250c c2250c2 = new C2250c(flutterRenderer$ImageReaderSurfaceProducer, image);
                arrayDeque.add(c2250c2);
                while (arrayDeque.size() > 2) {
                    ((C2250c) arrayDeque.removeFirst()).f7704a.close();
                }
                c2250c = c2250c2;
            }
        }
        if (c2250c == null) {
            return;
        }
        this.this$0.f7735a.scheduleFrame();
    }

    @Override // io.flutter.view.InterfaceC2301p
    public void onTrimMemory(int i4) {
        if (i4 < 40) {
            return;
        }
        synchronized (this.lock) {
            this.numTrims++;
        }
        cleanup();
        this.createNewReader = true;
    }

    public int pendingDequeuedImages() {
        return this.lastDequeuedImage.size();
    }

    public void pruneImageReaderQueue() {
        C2252e c2252ePeekFirst;
        while (this.imageReaderQueue.size() > 1 && (c2252ePeekFirst = this.imageReaderQueue.peekFirst()) != null) {
            ImageReader imageReader = c2252ePeekFirst.f7707a;
            ArrayDeque arrayDeque = c2252ePeekFirst.f7708b;
            if (!arrayDeque.isEmpty() || c2252ePeekFirst.f7710d.lastReaderDequeuedFrom == c2252ePeekFirst) {
                return;
            }
            this.imageReaderQueue.removeFirst();
            this.perImageReaders.remove(imageReader);
            c2252ePeekFirst.f7709c = true;
            imageReader.close();
            arrayDeque.clear();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void release() {
        if (this.released) {
            return;
        }
        releaseInternal();
        C2255h c2255h = this.this$0;
        c2255h.f7735a.unregisterTexture(this.f7698id);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void scheduleFrame() {
        this.this$0.f7735a.scheduleFrame();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void setCallback(InterfaceC2302q interfaceC2302q) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void setSize(int i4, int i5) {
        int iMax = Math.max(1, i4);
        int iMax2 = Math.max(1, i5);
        if (this.requestedWidth == iMax && this.requestedHeight == iMax2) {
            return;
        }
        this.createNewReader = true;
        this.requestedHeight = iMax2;
        this.requestedWidth = iMax;
    }
}
