package p023E2;

import android.accessibilityservice.AccessibilityService;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.List;
import p002A1.C0017c;
import p003A2.C0020c;
import p013C2.RunnableC0104c;
import p018D2.C0158A0;
import p018D2.C0378z1;
import p169m1.C2535d;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0419l {

    /* JADX INFO: renamed from: a */
    public final AccessibilityService f2049a;

    /* JADX INFO: renamed from: b */
    public final C0424q f2050b;

    /* JADX INFO: renamed from: c */
    public final C0020c f2051c;

    /* JADX INFO: renamed from: d */
    public final WindowManager f2052d;

    /* JADX INFO: renamed from: e */
    public final DisplayManager f2053e;

    /* JADX INFO: renamed from: f */
    public final Handler f2054f;

    /* JADX INFO: renamed from: g */
    public C0411d f2055g;

    /* JADX INFO: renamed from: h */
    public C0415h f2056h;

    /* JADX INFO: renamed from: i */
    public C0420m f2057i;

    /* JADX INFO: renamed from: j */
    public int f2058j;

    /* JADX INFO: renamed from: k */
    public final RunnableC0418k f2059k;

    /* JADX INFO: renamed from: l */
    public final C0378z1 f2060l;

    /* JADX INFO: renamed from: m */
    public final C0020c f2061m;

    public C0419l(TapAccessibilityService tapAccessibilityService, C0424q c0424q, C0020c c0020c) {
        AbstractC3284h.m5898e(tapAccessibilityService, "service");
        this.f2049a = tapAccessibilityService;
        this.f2050b = c0424q;
        this.f2051c = c0020c;
        Object systemService = tapAccessibilityService.getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f2052d = (WindowManager) systemService;
        Object systemService2 = tapAccessibilityService.getSystemService("display");
        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        this.f2053e = (DisplayManager) systemService2;
        this.f2054f = new Handler(Looper.getMainLooper());
        this.f2057i = new C0420m(false, null, 0.0f, 0.0f, 0.0f, false, 0, 0.0f, 0L, false, 0.0f, false, false, 131071);
        this.f2058j = -1;
        this.f2059k = new RunnableC0418k(this, 0);
        this.f2060l = new C0378z1(1, this);
        this.f2061m = new C0020c(4, this);
    }

    /* JADX INFO: renamed from: b */
    public static WindowManager.LayoutParams m984b() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2032;
        layoutParams.format = -3;
        layoutParams.flags = 16778024;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    public final void m985a(C0420m c0420m) {
        this.f2057i = c0420m;
        C0411d c0411d = this.f2055g;
        if (c0411d == null) {
            return;
        }
        c0411d.f2004m = c0420m;
        float f = c0420m.f2069h;
        ArrayList arrayList = c0411d.f2017z;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            float f4 = 1500.0f * f;
            C2535d c2535d = ((C0429v) obj).f2116c.f8762i;
            c2535d.getClass();
            if (f4 <= 0.0f) {
                throw new IllegalArgumentException("Spring stiffness constant must be positive.");
            }
            c2535d.f8764a = Math.sqrt(f4);
            c2535d.f8766c = false;
        }
        float f5 = f * 200.0f;
        C2535d c2535d2 = c0411d.f1996C.f2116c.f8762i;
        c2535d2.getClass();
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c2535d2.f8764a = Math.sqrt(f5);
        c2535d2.f8766c = false;
        c0411d.m966d();
        c0411d.invalidate();
        m990g();
    }

    /* JADX INFO: renamed from: c */
    public final WindowManager.LayoutParams m986c() {
        AccessibilityService accessibilityService = this.f2049a;
        Rect rectM5183O = AbstractC2686a.m5183O(accessibilityService);
        float f = this.f2057i.f2065d;
        int iM5200o = ((int) AbstractC2686a.m5200o(accessibilityService, 28.0f * f)) + ((int) AbstractC2686a.m5200o(accessibilityService, 12.0f));
        int iM5200o2 = (int) AbstractC2686a.m5200o(accessibilityService, f * 220.0f);
        List list = AbstractC0412e.f2018a;
        EnumC0427t enumC0427tM968a = AbstractC0412e.m968a(this.f2057i.f2063b, m987d());
        WindowManager.LayoutParams layoutParamsM984b = m984b();
        layoutParamsM984b.gravity = 8388659;
        EnumC0427t enumC0427t = EnumC0427t.f2108i;
        if (enumC0427tM968a == enumC0427t || enumC0427tM968a == EnumC0427t.f2109j) {
            layoutParamsM984b.width = iM5200o;
            layoutParamsM984b.height = iM5200o2;
            layoutParamsM984b.x = enumC0427tM968a == enumC0427t ? rectM5183O.left : rectM5183O.right - iM5200o;
            int iHeight = (int) (((rectM5183O.height() - iM5200o2) * this.f2057i.f2064c) + rectM5183O.top);
            int i4 = rectM5183O.top;
            int i5 = rectM5183O.bottom - iM5200o2;
            if (i5 < i4) {
                i5 = i4;
            }
            layoutParamsM984b.y = AbstractC3457a.m6059p(iHeight, i4, i5);
            return layoutParamsM984b;
        }
        layoutParamsM984b.width = iM5200o2;
        layoutParamsM984b.height = iM5200o;
        layoutParamsM984b.y = enumC0427tM968a == EnumC0427t.f2110k ? rectM5183O.top : rectM5183O.bottom - iM5200o;
        int iWidth = (int) (((rectM5183O.width() - iM5200o2) * this.f2057i.f2064c) + rectM5183O.left);
        int i6 = rectM5183O.left;
        int i7 = rectM5183O.right - iM5200o2;
        if (i7 < i6) {
            i7 = i6;
        }
        layoutParamsM984b.x = AbstractC3457a.m6059p(iWidth, i6, i7);
        return layoutParamsM984b;
    }

    /* JADX INFO: renamed from: d */
    public final int m987d() {
        Display display = Build.VERSION.SDK_INT >= 30 ? this.f2053e.getDisplay(0) : this.f2052d.getDefaultDisplay();
        if (display != null) {
            return display.getRotation();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m988e() {
        C0411d c0411d = this.f2055g;
        if (c0411d == null) {
            return;
        }
        this.f2053e.unregisterDisplayListener(this.f2060l);
        this.f2054f.removeCallbacks(this.f2059k);
        C0158A0 c0158a0 = new C0158A0(this, 5, c0411d);
        c0411d.f1996C.m1000a(0.0f, 0.0f);
        c0411d.postDelayed(new RunnableC0104c(14, c0158a0), 180L);
        C0415h c0415h = this.f2056h;
        if (c0415h != null) {
            try {
                this.f2052d.removeViewImmediate(c0415h);
            } catch (Throwable th) {
                AbstractC3457a.m6062s(th);
            }
            this.f2056h = null;
        }
        this.f2050b.m994a();
    }

    /* JADX INFO: renamed from: f */
    public final WindowManager.LayoutParams m989f() {
        AccessibilityService accessibilityService = this.f2049a;
        Rect rectM5183O = AbstractC2686a.m5183O(accessibilityService);
        int iM5200o = (int) AbstractC2686a.m5200o(accessibilityService, 168.0f);
        int iM5200o2 = (int) AbstractC2686a.m5200o(accessibilityService, 132.0f);
        WindowManager.LayoutParams layoutParamsM986c = m986c();
        int iM5200o3 = (int) AbstractC2686a.m5200o(accessibilityService, 4.0f);
        WindowManager.LayoutParams layoutParamsM984b = m984b();
        layoutParamsM984b.flags |= 16;
        layoutParamsM984b.gravity = 8388659;
        layoutParamsM984b.width = iM5200o;
        layoutParamsM984b.height = iM5200o2;
        List list = AbstractC0412e.f2018a;
        int iOrdinal = AbstractC0412e.m968a(this.f2057i.f2063b, m987d()).ordinal();
        if (iOrdinal == 0) {
            layoutParamsM984b.x = layoutParamsM986c.x + layoutParamsM986c.width + iM5200o3;
            layoutParamsM984b.y = ((layoutParamsM986c.height - iM5200o2) / 2) + layoutParamsM986c.y;
        } else if (iOrdinal == 1) {
            layoutParamsM984b.x = (layoutParamsM986c.x - iM5200o) - iM5200o3;
            layoutParamsM984b.y = ((layoutParamsM986c.height - iM5200o2) / 2) + layoutParamsM986c.y;
        } else if (iOrdinal == 2) {
            layoutParamsM984b.x = ((layoutParamsM986c.width - iM5200o) / 2) + layoutParamsM986c.x;
            layoutParamsM984b.y = layoutParamsM986c.y + layoutParamsM986c.height + iM5200o3;
        } else {
            if (iOrdinal != 3) {
                throw new C0017c();
            }
            layoutParamsM984b.x = ((layoutParamsM986c.width - iM5200o) / 2) + layoutParamsM986c.x;
            layoutParamsM984b.y = (layoutParamsM986c.y - iM5200o2) - iM5200o3;
        }
        int i4 = layoutParamsM984b.x;
        int i5 = rectM5183O.left;
        int i6 = rectM5183O.right - iM5200o;
        if (i6 < i5) {
            i6 = i5;
        }
        layoutParamsM984b.x = AbstractC3457a.m6059p(i4, i5, i6);
        int i7 = layoutParamsM984b.y;
        int i8 = rectM5183O.top;
        int i9 = rectM5183O.bottom - iM5200o2;
        if (i9 < i8) {
            i9 = i8;
        }
        layoutParamsM984b.y = AbstractC3457a.m6059p(i7, i8, i9);
        return layoutParamsM984b;
    }

    /* JADX INFO: renamed from: g */
    public final void m990g() {
        C0415h c0415h;
        WindowManager windowManager = this.f2052d;
        C0411d c0411d = this.f2055g;
        if (c0411d == null || (c0415h = this.f2056h) == null) {
            return;
        }
        List list = AbstractC0412e.f2018a;
        EnumC0427t enumC0427tM968a = AbstractC0412e.m968a(this.f2057i.f2063b, m987d());
        c0411d.setScreenEdge(enumC0427tM968a);
        EnumC0426s enumC0426s = this.f2057i.f2063b;
        int iM987d = m987d();
        AbstractC3284h.m5898e(enumC0426s, "physical");
        int iOrdinal = AbstractC0412e.m968a(enumC0426s, iM987d).ordinal();
        boolean z4 = false;
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2 && iOrdinal != 3) {
                throw new C0017c();
            }
            if (iM987d == 1) {
                z4 = true;
            }
        }
        c0411d.setDragInverted(z4);
        c0415h.setScreenEdge(enumC0427tM968a);
        try {
            windowManager.updateViewLayout(c0411d, m986c());
            windowManager.updateViewLayout(c0415h, m989f());
        } catch (Throwable th) {
            Log.w("OverlayController", "updateViewLayout failed", th);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m991h() {
        Handler handler = this.f2054f;
        RunnableC0418k runnableC0418k = this.f2059k;
        handler.removeCallbacks(runnableC0418k);
        handler.postDelayed(runnableC0418k, this.f2057i.f2070i);
    }

    /* JADX INFO: renamed from: i */
    public final void m992i(C0420m c0420m) {
        WindowManager windowManager = this.f2052d;
        this.f2057i = c0420m;
        if (this.f2055g != null) {
            m985a(c0420m);
            return;
        }
        C0020c c0020c = this.f2051c;
        C0020c c0020c2 = this.f2061m;
        AccessibilityService accessibilityService = this.f2049a;
        C0411d c0411d = new C0411d(accessibilityService, c0020c, c0020c2);
        C0415h c0415h = new C0415h(accessibilityService);
        try {
            windowManager.addView(c0415h, m989f());
            windowManager.addView(c0411d, m986c());
            this.f2055g = c0411d;
            this.f2056h = c0415h;
            this.f2053e.registerDisplayListener(this.f2060l, this.f2054f);
            this.f2058j = m987d();
            m985a(c0420m);
            c0411d.f1996C.m1000a(1.0f, 0.0f);
        } catch (Throwable th) {
            Log.w("OverlayController", "addView failed", th);
            try {
                windowManager.removeViewImmediate(c0415h);
            } catch (Throwable th2) {
                AbstractC3457a.m6062s(th2);
            }
        }
    }
}
