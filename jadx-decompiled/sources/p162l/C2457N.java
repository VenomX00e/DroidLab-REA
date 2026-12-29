package p162l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.lightsourcelabs.droidlab.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p012C1.AbstractC0074a;
import p074P2.C1235d;
import p076Q0.AbstractC1259a;
import p092U0.AbstractC1404a;
import p176o.AbstractC2605n;
import p176o.C2591J;
import p176o.C2604m;
import p180p.AbstractC2673a;

/* JADX INFO: renamed from: l.N */
/* JADX INFO: loaded from: classes.dex */
public final class C2457N {

    /* JADX INFO: renamed from: g */
    public static C2457N f8527g;

    /* JADX INFO: renamed from: a */
    public WeakHashMap f8529a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f8530b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public TypedValue f8531c;

    /* JADX INFO: renamed from: d */
    public boolean f8532d;

    /* JADX INFO: renamed from: e */
    public C1235d f8533e;

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f8526f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h */
    public static final C2456M f8528h = new C2456M(6);

    /* JADX INFO: renamed from: b */
    public static synchronized C2457N m4800b() {
        try {
            if (f8527g == null) {
                f8527g = new C2457N();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8527g;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m4801e(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C2456M c2456m = f8528h;
        c2456m.getClass();
        int i5 = (31 + i4) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c2456m.m5027a(Integer.valueOf(mode.hashCode() + i5));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i4, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m4802a(Context context, int i4) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.f8531c == null) {
            this.f8531c = new TypedValue();
        }
        TypedValue typedValue = this.f8531c;
        context.getResources().getValue(i4, typedValue, true);
        long j4 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            C2604m c2604m = (C2604m) this.f8530b.get(context);
            drawableNewDrawable = null;
            if (c2604m != null && (weakReference = (WeakReference) c2604m.m5020b(j4)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iM5133b = AbstractC2673a.m5133b(c2604m.f8916j, c2604m.f8918l, j4);
                    if (iM5133b >= 0) {
                        Object[] objArr = c2604m.f8917k;
                        Object obj = objArr[iM5133b];
                        Object obj2 = AbstractC2605n.f8919a;
                        if (obj != obj2) {
                            objArr[iM5133b] = obj2;
                            c2604m.f8915i = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.f8533e != null && i4 == R.drawable.abc_cab_background_top_material) {
            layerDrawable = new LayerDrawable(new Drawable[]{m4803c(context, R.drawable.abc_cab_background_internal_bg), m4803c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 != null) {
                    C2604m c2604m2 = (C2604m) this.f8530b.get(context);
                    if (c2604m2 == null) {
                        c2604m2 = new C2604m((Object) null);
                        this.f8530b.put(context, c2604m2);
                    }
                    c2604m2.m5022d(j4, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawable;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Drawable m4803c(Context context, int i4) {
        return m4804d(context, i4);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m4804d(Context context, int i4) {
        Drawable drawableM4802a;
        try {
            if (!this.f8532d) {
                this.f8532d = true;
                Drawable drawableM4803c = m4803c(context, R.drawable.abc_vector_test);
                if (drawableM4803c == null || (!(drawableM4803c instanceof AbstractC0074a) && !"android.graphics.drawable.VectorDrawable".equals(drawableM4803c.getClass().getName()))) {
                    this.f8532d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableM4802a = m4802a(context, i4);
            if (drawableM4802a == null) {
                drawableM4802a = AbstractC1259a.m2254b(context, i4);
            }
            if (drawableM4802a != null) {
                drawableM4802a = m4806g(context, i4, drawableM4802a);
            }
            if (drawableM4802a != null) {
                Rect rect = AbstractC2511x.f8702a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM4802a;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized ColorStateList m4805f(Context context, int i4) {
        ColorStateList colorStateList;
        C2591J c2591j;
        WeakHashMap weakHashMap = this.f8529a;
        ColorStateList colorStateListM2240f = null;
        colorStateList = (weakHashMap == null || (c2591j = (C2591J) weakHashMap.get(context)) == null) ? null : (ColorStateList) c2591j.m5012c(i4);
        if (colorStateList == null) {
            C1235d c1235d = this.f8533e;
            if (c1235d != null) {
                colorStateListM2240f = c1235d.m2240f(context, i4);
            }
            if (colorStateListM2240f != null) {
                if (this.f8529a == null) {
                    this.f8529a = new WeakHashMap();
                }
                C2591J c2591j2 = (C2591J) this.f8529a.get(context);
                if (c2591j2 == null) {
                    c2591j2 = new C2591J(0);
                    this.f8529a.put(context, c2591j2);
                }
                c2591j2.m5010a(i4, colorStateListM2240f);
            }
            colorStateList = colorStateListM2240f;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final Drawable m4806g(Context context, int i4, Drawable drawable) {
        int i5;
        int iRound;
        Drawable drawableMutate;
        int iM4813b;
        ColorStateList colorStateListM4805f = m4805f(context, i4);
        if (colorStateListM4805f != null) {
            if (AbstractC2511x.m4895a(drawable)) {
                drawable = drawable.mutate();
            }
            AbstractC1404a.m2493h(drawable, colorStateListM4805f);
            PorterDuff.Mode mode = null;
            if (this.f8533e != null && i4 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                AbstractC1404a.m2494i(drawable, mode);
            }
            return drawable;
        }
        if (this.f8533e != null) {
            if (i4 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iM4813b2 = AbstractC2480f0.m4813b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C2493m.f8644b;
                C1235d.m2236i(drawableFindDrawableByLayerId, iM4813b2, mode2);
                C1235d.m2236i(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC2480f0.m4813b(context, R.attr.colorControlNormal), mode2);
                C1235d.m2236i(layerDrawable.findDrawableByLayerId(android.R.id.progress), AbstractC2480f0.m4813b(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i4 == R.drawable.abc_ratingbar_material || i4 == R.drawable.abc_ratingbar_indicator_material || i4 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iM4812a = AbstractC2480f0.m4812a(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C2493m.f8644b;
                C1235d.m2236i(drawableFindDrawableByLayerId2, iM4812a, mode3);
                C1235d.m2236i(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC2480f0.m4813b(context, R.attr.colorControlActivated), mode3);
                C1235d.m2236i(layerDrawable2.findDrawableByLayerId(android.R.id.progress), AbstractC2480f0.m4813b(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C1235d c1235d = this.f8533e;
        if (c1235d != null) {
            PorterDuff.Mode mode4 = C2493m.f8644b;
            boolean z4 = true;
            if (C1235d.m2234b((int[]) c1235d.f4534a, i4)) {
                i5 = R.attr.colorControlNormal;
            } else if (C1235d.m2234b((int[]) c1235d.f4536c, i4)) {
                i5 = R.attr.colorControlActivated;
            } else {
                if (C1235d.m2234b((int[]) c1235d.f4537d, i4)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i4 == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i5 = 16842800;
                    } else if (i4 != R.drawable.abc_dialog_material_background) {
                        z4 = false;
                        i5 = 0;
                    }
                    if (z4) {
                        if (AbstractC2511x.m4895a(drawable)) {
                            drawableMutate = drawable.mutate();
                        } else {
                            drawableMutate = drawable;
                        }
                        iM4813b = AbstractC2480f0.m4813b(context, i5);
                        synchronized (C2493m.class) {
                            PorterDuffColorFilter porterDuffColorFilterM4801e = m4801e(iM4813b, mode4);
                        }
                        drawableMutate.setColorFilter(porterDuffColorFilterM4801e);
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                    }
                }
                i5 = 16842801;
            }
            iRound = -1;
            if (z4) {
                if (AbstractC2511x.m4895a(drawable)) {
                    drawableMutate = drawable.mutate();
                } else {
                    drawableMutate = drawable;
                }
                iM4813b = AbstractC2480f0.m4813b(context, i5);
                synchronized (C2493m.class) {
                    PorterDuffColorFilter porterDuffColorFilterM4801e2 = m4801e(iM4813b, mode4);
                    drawableMutate.setColorFilter(porterDuffColorFilterM4801e2);
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                }
            }
        }
        return drawable;
    }
}
