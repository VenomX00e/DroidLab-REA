package p113a1;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p088T0.C1369c;

/* JADX INFO: renamed from: a1.M */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1595M extends C1601T {

    /* JADX INFO: renamed from: h */
    public static boolean f5430h = false;

    /* JADX INFO: renamed from: i */
    public static Method f5431i;

    /* JADX INFO: renamed from: j */
    public static Class f5432j;

    /* JADX INFO: renamed from: k */
    public static Field f5433k;

    /* JADX INFO: renamed from: l */
    public static Field f5434l;

    /* JADX INFO: renamed from: c */
    public final WindowInsets f5435c;

    /* JADX INFO: renamed from: d */
    public C1369c[] f5436d;

    /* JADX INFO: renamed from: e */
    public C1369c f5437e;

    /* JADX INFO: renamed from: f */
    public C1603V f5438f;

    /* JADX INFO: renamed from: g */
    public C1369c f5439g;

    public AbstractC1595M(C1603V c1603v, WindowInsets windowInsets) {
        super(c1603v);
        this.f5437e = null;
        this.f5435c = windowInsets;
    }

    /* JADX INFO: renamed from: r */
    private C1369c m3016r() {
        C1603V c1603v = this.f5438f;
        return c1603v != null ? c1603v.f5447a.mo3030g() : C1369c.f4917e;
    }

    /* JADX INFO: renamed from: s */
    private C1369c m3017s(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f5430h) {
            m3018u();
        }
        Method method = f5431i;
        if (method != null && f5432j != null && f5433k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f5433k.get(f5434l.get(objInvoke));
                if (rect != null) {
                    return C1369c.m2434a(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static void m3018u() {
        try {
            f5431i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f5432j = cls;
            f5433k = cls.getDeclaredField("mVisibleInsets");
            f5434l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f5433k.setAccessible(true);
            f5434l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f5430h = true;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: d */
    public void mo3019d(View view) {
        C1369c c1369cM3017s = m3017s(view);
        if (c1369cM3017s == null) {
            c1369cM3017s = C1369c.f4917e;
        }
        m3027v(c1369cM3017s);
    }

    @Override // p113a1.C1601T
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f5439g, ((AbstractC1595M) obj).f5439g);
        }
        return false;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: i */
    public final C1369c mo3020i() {
        if (this.f5437e == null) {
            WindowInsets windowInsets = this.f5435c;
            this.f5437e = C1369c.m2434a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f5437e;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: l */
    public boolean mo3021l() {
        return this.f5435c.isRound();
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: m */
    public boolean mo3022m(int i4) {
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((i4 & i5) != 0 && !m3026t(i5)) {
                return false;
            }
        }
        return true;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: n */
    public void mo3023n(C1369c[] c1369cArr) {
        this.f5436d = c1369cArr;
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: o */
    public void mo3024o(C1603V c1603v) {
        this.f5438f = c1603v;
    }

    /* JADX INFO: renamed from: q */
    public C1369c m3025q(int i4, boolean z4) {
        C1369c c1369cMo3030g;
        int i5;
        if (i4 == 1) {
            return z4 ? C1369c.m2434a(0, Math.max(m3016r().f4919b, mo3020i().f4919b), 0, 0) : C1369c.m2434a(0, mo3020i().f4919b, 0, 0);
        }
        if (i4 == 2) {
            if (z4) {
                C1369c c1369cM3016r = m3016r();
                C1369c c1369cMo3030g2 = mo3030g();
                return C1369c.m2434a(Math.max(c1369cM3016r.f4918a, c1369cMo3030g2.f4918a), 0, Math.max(c1369cM3016r.f4920c, c1369cMo3030g2.f4920c), Math.max(c1369cM3016r.f4921d, c1369cMo3030g2.f4921d));
            }
            C1369c c1369cMo3020i = mo3020i();
            C1603V c1603v = this.f5438f;
            c1369cMo3030g = c1603v != null ? c1603v.f5447a.mo3030g() : null;
            int iMin = c1369cMo3020i.f4921d;
            if (c1369cMo3030g != null) {
                iMin = Math.min(iMin, c1369cMo3030g.f4921d);
            }
            return C1369c.m2434a(c1369cMo3020i.f4918a, 0, c1369cMo3020i.f4920c, iMin);
        }
        C1369c c1369c = C1369c.f4917e;
        if (i4 == 8) {
            C1369c[] c1369cArr = this.f5436d;
            c1369cMo3030g = c1369cArr != null ? c1369cArr[3] : null;
            if (c1369cMo3030g != null) {
                return c1369cMo3030g;
            }
            C1369c c1369cMo3020i2 = mo3020i();
            C1369c c1369cM3016r2 = m3016r();
            int i6 = c1369cMo3020i2.f4921d;
            if (i6 > c1369cM3016r2.f4921d) {
                return C1369c.m2434a(0, 0, 0, i6);
            }
            C1369c c1369c2 = this.f5439g;
            if (c1369c2 != null && !c1369c2.equals(c1369c) && (i5 = this.f5439g.f4921d) > c1369cM3016r2.f4921d) {
                return C1369c.m2434a(0, 0, 0, i5);
            }
        } else {
            if (i4 == 16) {
                return mo3066h();
            }
            if (i4 == 32) {
                return mo3065f();
            }
            if (i4 == 64) {
                return mo3067j();
            }
            if (i4 == 128) {
                C1603V c1603v2 = this.f5438f;
                C1611e c1611eMo3034e = c1603v2 != null ? c1603v2.f5447a.mo3034e() : mo3034e();
                if (c1611eMo3034e != null) {
                    int i7 = Build.VERSION.SDK_INT;
                    return C1369c.m2434a(i7 >= 28 ? AbstractC1610d.m3098d(c1611eMo3034e.f5464a) : 0, i7 >= 28 ? AbstractC1610d.m3100f(c1611eMo3034e.f5464a) : 0, i7 >= 28 ? AbstractC1610d.m3099e(c1611eMo3034e.f5464a) : 0, i7 >= 28 ? AbstractC1610d.m3097c(c1611eMo3034e.f5464a) : 0);
                }
            }
        }
        return c1369c;
    }

    /* JADX INFO: renamed from: t */
    public boolean m3026t(int i4) {
        if (i4 != 1 && i4 != 2) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 8 && i4 != 128) {
                return true;
            }
        }
        return !m3025q(i4, false).equals(C1369c.f4917e);
    }

    /* JADX INFO: renamed from: v */
    public void m3027v(C1369c c1369c) {
        this.f5439g = c1369c;
    }
}
