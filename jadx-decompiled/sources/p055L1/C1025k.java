package p055L1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.C0020c;
import p008B2.C0039g;
import p041I1.C0843k;
import p055L1.C1021g;
import p055L1.C1025k;
import p076Q0.InterfaceC1263e;
import p108Z0.InterfaceC1510a;
import p117b.AbstractActivityC1798l;
import p156j3.C2357t;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1025k implements InterfaceC1015a {

    /* JADX INFO: renamed from: a */
    public final SidecarInterface f3853a;

    /* JADX INFO: renamed from: b */
    public final C1021g f3854b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f3855c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f3856d;

    /* JADX INFO: renamed from: e */
    public C0039g f3857e;

    public C1025k(Context context) {
        AbstractC3284h.m5898e(context, "context");
        SidecarInterface sidecarInterfaceM1887a = AbstractC1023i.m1887a(context);
        C1021g c1021g = new C1021g();
        this.f3853a = sidecarInterfaceM1887a;
        this.f3854b = c1021g;
        this.f3855c = new LinkedHashMap();
        this.f3856d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final C0843k m1890a(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        IBinder iBinder = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
        if (iBinder == null) {
            return new C0843k(C2357t.f8136i);
        }
        SidecarInterface sidecarInterface = this.f3853a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinder) : null;
        SidecarInterface sidecarInterface2 = this.f3853a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f3854b.m1884c(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m1891b(Activity activity) {
        SidecarInterface sidecarInterface;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        IBinder iBinder = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
        if (iBinder == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f3853a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinder);
        }
        LinkedHashMap linkedHashMap = this.f3856d;
        InterfaceC1510a interfaceC1510a = (InterfaceC1510a) linkedHashMap.get(activity);
        if (interfaceC1510a != null) {
            if (activity instanceof InterfaceC1263e) {
                ((AbstractActivityC1798l) ((InterfaceC1263e) activity)).f6289r.remove(interfaceC1510a);
            }
            linkedHashMap.remove(activity);
        }
        C0039g c0039g = this.f3857e;
        if (c0039g != null) {
            ReentrantLock reentrantLock = (ReentrantLock) c0039g.f99k;
            reentrantLock.lock();
            try {
                ((WeakHashMap) c0039g.f100l).put(activity, null);
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        LinkedHashMap linkedHashMap2 = this.f3855c;
        boolean z4 = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinder);
        if (!z4 || (sidecarInterface = this.f3853a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m1892c(IBinder iBinder, final Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f3855c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f3853a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f3853a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        C0039g c0039g = this.f3857e;
        if (c0039g != null) {
            c0039g.m94M(activity, m1890a(activity));
        }
        LinkedHashMap linkedHashMap2 = this.f3856d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof InterfaceC1263e)) {
            InterfaceC1510a interfaceC1510a = new InterfaceC1510a() { // from class: L1.h
                @Override // p108Z0.InterfaceC1510a
                public final void accept(Object obj) {
                    C1025k c1025k = this.f3848a;
                    AbstractC3284h.m5898e(c1025k, "this$0");
                    Activity activity2 = activity;
                    AbstractC3284h.m5898e(activity2, "$activity");
                    C0039g c0039g2 = c1025k.f3857e;
                    if (c0039g2 != null) {
                        c0039g2.m94M(activity2, c1025k.m1890a(activity2));
                    }
                }
            };
            linkedHashMap2.put(activity, interfaceC1510a);
            ((AbstractActivityC1798l) ((InterfaceC1263e) activity)).f6289r.add(interfaceC1510a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1893d(C0020c c0020c) {
        this.f3857e = new C0039g(c0020c);
        SidecarInterface sidecarInterface = this.f3853a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f3854b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
                    SidecarInterface sidecarInterface2;
                    Window window;
                    WindowManager.LayoutParams attributes;
                    AbstractC3284h.m5898e(sidecarDeviceState, "newDeviceState");
                    Collection<Activity> collectionValues = this.f6250a.f3855c.values();
                    C1025k c1025k = this.f6250a;
                    for (Activity activity : collectionValues) {
                        SidecarWindowLayoutInfo windowLayoutInfo = null;
                        IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                        if (iBinder != null && (sidecarInterface2 = c1025k.f3853a) != null) {
                            windowLayoutInfo = sidecarInterface2.getWindowLayoutInfo(iBinder);
                        }
                        C0039g c0039g = c1025k.f3857e;
                        if (c0039g != null) {
                            c0039g.m94M(activity, c1025k.f3854b.m1884c(windowLayoutInfo, sidecarDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
                    SidecarDeviceState sidecarDeviceState;
                    AbstractC3284h.m5898e(iBinder, "windowToken");
                    AbstractC3284h.m5898e(sidecarWindowLayoutInfo, "newLayout");
                    Activity activity = (Activity) this.f6250a.f3855c.get(iBinder);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    C1025k c1025k = this.f6250a;
                    C1021g c1021g = c1025k.f3854b;
                    SidecarInterface sidecarInterface2 = c1025k.f3853a;
                    if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    C0843k c0843kM1884c = c1021g.m1884c(sidecarWindowLayoutInfo, sidecarDeviceState);
                    C0039g c0039g = this.f6250a.f3857e;
                    if (c0039g != null) {
                        c0039g.m94M(activity, c0843kM1884c);
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1894e() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f3853a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!AbstractC3284h.m5894a(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f3853a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f3853a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f3853a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!AbstractC3284h.m5894a(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f3853a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!AbstractC3284h.m5894a(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f3853a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!AbstractC3284h.m5894a(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                AbstractC3284h.m5896c(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            AbstractC3284h.m5897d(rect, "displayFeature.rect");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                AbstractC3284h.m5896c(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (arrayList.equals((List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }
}
