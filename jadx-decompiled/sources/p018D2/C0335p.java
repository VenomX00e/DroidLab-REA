package p018D2;

import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.OverScroller;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import p005B.AbstractC0025a;
import p009B3.C0043c;
import p009B3.C0044d;
import p013C2.AbstractC0100a;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p106Y2.AbstractC1489d;
import p146h2.C2148g;
import p152i3.C2239f;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2355r;
import p156j3.AbstractC2361x;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0335p extends View {

    /* JADX INFO: renamed from: A */
    public boolean f1492A;

    /* JADX INFO: renamed from: A0 */
    public String f1493A0;

    /* JADX INFO: renamed from: B */
    public boolean f1494B;

    /* JADX INFO: renamed from: B0 */
    public Float f1495B0;

    /* JADX INFO: renamed from: C */
    public float f1496C;

    /* JADX INFO: renamed from: C0 */
    public final RunnableC0300i f1497C0;

    /* JADX INFO: renamed from: D */
    public ValueAnimator f1498D;

    /* JADX INFO: renamed from: D0 */
    public int f1499D0;

    /* JADX INFO: renamed from: E */
    public ValueAnimator f1500E;

    /* JADX INFO: renamed from: E0 */
    public final RunnableC0300i f1501E0;

    /* JADX INFO: renamed from: F */
    public ValueAnimator f1502F;

    /* JADX INFO: renamed from: F0 */
    public final /* synthetic */ C0340q f1503F0;

    /* JADX INFO: renamed from: G */
    public VelocityTracker f1504G;

    /* JADX INFO: renamed from: H */
    public float f1505H;

    /* JADX INFO: renamed from: I */
    public float f1506I;

    /* JADX INFO: renamed from: J */
    public int f1507J;

    /* JADX INFO: renamed from: K */
    public int f1508K;

    /* JADX INFO: renamed from: L */
    public boolean f1509L;

    /* JADX INFO: renamed from: M */
    public int f1510M;

    /* JADX INFO: renamed from: N */
    public boolean f1511N;

    /* JADX INFO: renamed from: O */
    public float f1512O;

    /* JADX INFO: renamed from: P */
    public float f1513P;

    /* JADX INFO: renamed from: Q */
    public boolean f1514Q;

    /* JADX INFO: renamed from: R */
    public boolean f1515R;

    /* JADX INFO: renamed from: S */
    public float f1516S;

    /* JADX INFO: renamed from: T */
    public int f1517T;

    /* JADX INFO: renamed from: U */
    public int f1518U;

    /* JADX INFO: renamed from: V */
    public int f1519V;

    /* JADX INFO: renamed from: W */
    public List f1520W;

    /* JADX INFO: renamed from: a0 */
    public ArrayList f1521a0;

    /* JADX INFO: renamed from: b0 */
    public final PointF f1522b0;

    /* JADX INFO: renamed from: c0 */
    public final PointF f1523c0;

    /* JADX INFO: renamed from: d0 */
    public final PointF f1524d0;

    /* JADX INFO: renamed from: e0 */
    public final Path f1525e0;

    /* JADX INFO: renamed from: f0 */
    public final Path f1526f0;

    /* JADX INFO: renamed from: g0 */
    public final Path f1527g0;

    /* JADX INFO: renamed from: h0 */
    public final Path f1528h0;

    /* JADX INFO: renamed from: i */
    public final float f1529i;

    /* JADX INFO: renamed from: i0 */
    public final Path[] f1530i0;

    /* JADX INFO: renamed from: j */
    public float f1531j;

    /* JADX INFO: renamed from: j0 */
    public final RectF f1532j0;

    /* JADX INFO: renamed from: k */
    public final float f1533k;

    /* JADX INFO: renamed from: k0 */
    public final RectF f1534k0;

    /* JADX INFO: renamed from: l */
    public int f1535l;

    /* JADX INFO: renamed from: l0 */
    public final LinkedHashMap f1536l0;

    /* JADX INFO: renamed from: m */
    public float f1537m;

    /* JADX INFO: renamed from: m0 */
    public String f1538m0;

    /* JADX INFO: renamed from: n */
    public float f1539n;

    /* JADX INFO: renamed from: n0 */
    public List f1540n0;

    /* JADX INFO: renamed from: o */
    public final float f1541o;

    /* JADX INFO: renamed from: o0 */
    public String f1542o0;

    /* JADX INFO: renamed from: p */
    public final float f1543p;

    /* JADX INFO: renamed from: p0 */
    public String f1544p0;

    /* JADX INFO: renamed from: q */
    public final OverScroller f1545q;

    /* JADX INFO: renamed from: q0 */
    public float f1546q0;

    /* JADX INFO: renamed from: r */
    public final PathInterpolator f1547r;

    /* JADX INFO: renamed from: r0 */
    public float f1548r0;

    /* JADX INFO: renamed from: s */
    public final PathInterpolator f1549s;

    /* JADX INFO: renamed from: s0 */
    public int f1550s0;

    /* JADX INFO: renamed from: t */
    public final Paint f1551t;

    /* JADX INFO: renamed from: t0 */
    public Bitmap f1552t0;

    /* JADX INFO: renamed from: u */
    public final Paint f1553u;

    /* JADX INFO: renamed from: u0 */
    public Float f1554u0;

    /* JADX INFO: renamed from: v */
    public final Paint f1555v;

    /* JADX INFO: renamed from: v0 */
    public Float f1556v0;

    /* JADX INFO: renamed from: w */
    public final Paint f1557w;

    /* JADX INFO: renamed from: w0 */
    public Float f1558w0;

    /* JADX INFO: renamed from: x */
    public final Typeface f1559x;

    /* JADX INFO: renamed from: x0 */
    public Float f1560x0;

    /* JADX INFO: renamed from: y */
    public boolean f1561y;

    /* JADX INFO: renamed from: y0 */
    public String f1562y0;

    /* JADX INFO: renamed from: z */
    public boolean f1563z;

    /* JADX INFO: renamed from: z0 */
    public String f1564z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0335p(C0340q c0340q, GestureDetectionService gestureDetectionService) {
        Typeface typefaceCreateFromAsset;
        super(gestureDetectionService);
        this.f1503F0 = c0340q;
        float f = getResources().getDisplayMetrics().density;
        this.f1529i = f;
        float fM6058o = AbstractC3457a.m6058o(m706B("feature_config_action_orb_size", 58.0f), 36.0f, 72.0f) * f;
        this.f1531j = fM6058o;
        float f4 = 9.0f * f;
        this.f1533k = f4;
        this.f1535l = (int) ((f4 * 2.0f) + fM6058o);
        float fM6058o2 = AbstractC3457a.m6058o(m706B("feature_config_action_orb_menu_radius", 112.0f), 80.0f, 200.0f) * f;
        this.f1537m = fM6058o2;
        this.f1539n = fM6058o2;
        this.f1541o = (54.0f * f) / 2.0f;
        this.f1543p = ViewConfiguration.get(gestureDetectionService).getScaledTouchSlop();
        this.f1545q = new OverScroller(gestureDetectionService);
        this.f1547r = new PathInterpolator(0.18f, 0.9f, 0.2f, 1.0f);
        this.f1549s = new PathInterpolator(0.4f, 0.0f, 0.8f, 0.2f);
        this.f1551t = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f * 1.0f);
        this.f1553u = paint;
        Paint paint2 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        paint2.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.f1555v = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(align);
        this.f1557w = paint3;
        try {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(gestureDetectionService.getAssets(), "flutter_assets/fonts/MaterialIcons-Regular.otf");
            } catch (Exception unused) {
                typefaceCreateFromAsset = null;
            }
        } catch (Exception unused2) {
            typefaceCreateFromAsset = Typeface.createFromAsset(gestureDetectionService.getAssets(), "flutter_assets/MaterialIcons-Regular.otf");
        }
        this.f1559x = typefaceCreateFromAsset;
        this.f1510M = -1;
        this.f1516S = 1.0f;
        this.f1519V = m732y();
        this.f1522b0 = new PointF();
        this.f1523c0 = new PointF();
        this.f1524d0 = new PointF();
        this.f1525e0 = new Path();
        this.f1526f0 = new Path();
        this.f1527g0 = new Path();
        this.f1528h0 = new Path();
        Path[] pathArr = new Path[18];
        for (int i4 = 0; i4 < 18; i4++) {
            pathArr[i4] = new Path();
        }
        this.f1530i0 = pathArr;
        this.f1532j0 = new RectF();
        this.f1534k0 = new RectF();
        this.f1536l0 = new LinkedHashMap();
        String string = this.f1503F0.f1653d.getString("feature_config_action_orb_structure", "Pages");
        this.f1538m0 = string != null ? string : "Pages";
        this.f1540n0 = m728u(this.f1518U);
        String string2 = this.f1503F0.f1653d.getString("feature_config_action_orb_shape", "Circle");
        this.f1542o0 = string2 != null ? string2 : "Circle";
        String string3 = this.f1503F0.f1653d.getString("feature_config_action_orb_menu_shape", "Soft burst");
        this.f1544p0 = string3 != null ? string3 : "Soft burst";
        this.f1546q0 = 1.0f;
        this.f1548r0 = AbstractC3457a.m6058o(m706B("feature_config_action_orb_menu_opacity", m706B("feature_config_action_orb_opacity", 88.0f)) / 100.0f, 0.3f, 1.0f);
        this.f1550s0 = -1;
        this.f1497C0 = new RunnableC0300i(this, 0);
        setLayerType(2, null);
        setAlpha(this.f1546q0);
        setClickable(true);
        m705A();
        this.f1499D0 = -1;
        this.f1501E0 = new RunnableC0300i(this, 1);
    }

    /* JADX INFO: renamed from: D */
    public static void m701D(Path path, String str, float f, float f4, float f5, float f6, boolean z4) {
        C2239f c2239f;
        path.reset();
        if (AbstractC3284h.m5894a(str, "Circle")) {
            path.addCircle(f, f4, f5, Path.Direction.CW);
            return;
        }
        if (AbstractC3284h.m5894a(str, "Soft square")) {
            float f7 = f5 * (z4 ? 0.3f : 0.42f);
            path.addRoundRect(f - f5, f4 - f5, f + f5, f4 + f5, f7, f7, Path.Direction.CW);
            return;
        }
        if (AbstractC3284h.m5894a(str, "Star")) {
            c2239f = new C2239f(5, Float.valueOf(z4 ? 0.82f : 0.66f));
        } else if (AbstractC3284h.m5894a(str, "Flower")) {
            c2239f = new C2239f(8, Float.valueOf(z4 ? 0.87f : 0.73f));
        } else {
            c2239f = new C2239f(12, Float.valueOf(z4 ? 0.91f : 0.79f));
        }
        int iIntValue = ((Number) c2239f.f7683i).intValue();
        float fFloatValue = ((Number) c2239f.f7684j).floatValue();
        int i4 = iIntValue * 2;
        path.reset();
        int i5 = i4 - 1;
        float f8 = i5 % 2 == 0 ? f5 : f5 * fFloatValue;
        float f9 = 360.0f;
        float f10 = i4;
        double radians = Math.toRadians(((i5 * 360.0f) / f10) + f6);
        float fCos = (((float) Math.cos(radians)) * f8) + f;
        float fSin = (((float) Math.sin(radians)) * f8) + f4;
        double radians2 = Math.toRadians(f6);
        float f11 = 2.0f;
        path.moveTo((fCos + ((((float) Math.cos(radians2)) * f5) + f)) / 2.0f, (fSin + ((((float) Math.sin(radians2)) * f5) + f4)) / 2.0f);
        int i6 = 0;
        while (i6 < i4) {
            float f12 = i6 % 2 == 0 ? f5 : f5 * fFloatValue;
            double radians3 = Math.toRadians(((i6 * f9) / f10) + f6);
            float fCos2 = (((float) Math.cos(radians3)) * f12) + f;
            float fSin2 = (((float) Math.sin(radians3)) * f12) + f4;
            i6++;
            int i7 = i6 % i4;
            float f13 = i7 % 2 == 0 ? f5 : f5 * fFloatValue;
            double radians4 = Math.toRadians(((i7 * f9) / f10) + f6);
            float f14 = f11;
            path.quadTo(fCos2, fSin2, (((((float) Math.cos(radians4)) * f13) + f) + fCos2) / f14, (((((float) Math.sin(radians4)) * f13) + f4) + fSin2) / f14);
            f11 = f14;
            f9 = 360.0f;
        }
        path.close();
    }

    /* JADX INFO: renamed from: G */
    public static int m702G(int i4, int i5) {
        return Color.argb(AbstractC3457a.m6059p(i5, 0, 255), Color.red(i4), Color.green(i4), Color.blue(i4));
    }

    /* JADX INFO: renamed from: e */
    public static int m703e(float f, int i4, int i5) {
        float fM6058o = AbstractC3457a.m6058o(f, 0.0f, 1.0f);
        return Color.rgb((int) m704t(Color.red(i4), Color.red(i5), fM6058o), (int) m704t(Color.green(i4), Color.green(i5), fM6058o), (int) m704t(Color.blue(i4), Color.blue(i5), fM6058o));
    }

    /* JADX INFO: renamed from: t */
    public static float m704t(float f, float f4, float f5) {
        return AbstractC1489d.m2672v(f4, f, f5, f);
    }

    /* JADX INFO: renamed from: A */
    public final void m705A() {
        int iIntValue;
        C0340q c0340q = this.f1503F0;
        int i4 = c0340q.f1662m;
        String strM46h = i4 > 1 ? AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_";
        Object obj = c0340q.f1653d.getAll().get(strM46h + "image_revision");
        Bitmap bitmapDecodeFile = null;
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            Object obj2 = c0340q.f1653d.getAll().get("feature_config_action_orb_image_revision");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            iIntValue = number2 != null ? number2.intValue() : 0;
        }
        boolean zM5894a = AbstractC3284h.m5894a(c0340q.f1653d.getString(AbstractC0025a.m47i(strM46h, "background_source"), c0340q.f1653d.getString("feature_config_action_orb_background_source", "color")), "image");
        if (iIntValue == this.f1550s0) {
            if ((this.f1552t0 != null) == zM5894a && this.f1499D0 == c0340q.f1662m) {
                return;
            }
        }
        this.f1550s0 = iIntValue;
        this.f1499D0 = c0340q.f1662m;
        Bitmap bitmap = this.f1552t0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (zM5894a) {
            Context context = getContext();
            AbstractC3284h.m5897d(context, "getContext(...)");
            int i5 = c0340q.f1662m;
            File file = new File(context.getFilesDir(), i5 <= 1 ? "action_orb_background.jpg" : AbstractC0025a.m46h(i5, "action_orb_background_profile_", ".jpg"));
            if (file.isFile()) {
                bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
            }
        }
        this.f1552t0 = bitmapDecodeFile;
    }

    /* JADX INFO: renamed from: B */
    public final float m706B(String str, float f) {
        Float fM1030X;
        C0340q c0340q = this.f1503F0;
        try {
            return c0340q.f1653d.getFloat(str, f);
        } catch (ClassCastException unused) {
            String string = c0340q.f1653d.getString(str, null);
            return (string == null || (fM1030X = AbstractC0443m.m1030X(string)) == null) ? f : fM1030X.floatValue();
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m707C() {
        C0340q c0340q = this.f1503F0;
        Handler handler = c0340q.f1652c;
        if (this.f1494B) {
            return;
        }
        RunnableC0300i runnableC0300i = this.f1501E0;
        handler.removeCallbacks(runnableC0300i);
        if (!c0340q.f1653d.getBoolean("feature_config_action_orb_auto_fade", true) || this.f1561y) {
            return;
        }
        handler.postDelayed(runnableC0300i, 2200L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r2.equals("Crimson velocity") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0097, code lost:
    
        if (r2.equals("Abyss") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00be, code lost:
    
        if (r2.equals("Deep abyss") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c5, code lost:
    
        return android.graphics.Color.rgb(0, 220, 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ec, code lost:
    
        if (r2.equals("Crimson") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ff, code lost:
    
        return android.graphics.Color.rgb(255, 45, 75);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m708E() {
        String string = this.f1503F0.f1653d.getString("feature_config_action_orb_menu_color", "Graphite");
        String str = string != null ? string : "Graphite";
        switch (str.hashCode()) {
            case -1597708609:
                break;
            case -1351668640:
                if (str.equals("Nebula violet")) {
                    return Color.rgb(180, 80, 255);
                }
                return Color.rgb(173, 198, 255);
            case -1301352427:
                if (str.equals("Synthwave")) {
                    return Color.rgb(255, 60, 180);
                }
                return Color.rgb(173, 198, 255);
            case -1087187772:
                break;
            case -632385989:
                if (str.equals("Cyberpunk")) {
                    return Color.rgb(0, 240, 255);
                }
                return Color.rgb(173, 198, 255);
            case -434094961:
                if (str.equals("Solar flare")) {
                    return Color.rgb(255, 185, 0);
                }
                return Color.rgb(173, 198, 255);
            case 63068344:
                break;
            case 83549193:
                if (str.equals("White")) {
                    return Color.rgb(180, 195, 220);
                }
                return Color.rgb(173, 198, 255);
            case 334573217:
                if (str.equals("Vaporwave")) {
                    return Color.rgb(220, 160, 255);
                }
                return Color.rgb(173, 198, 255);
            case 813503800:
                if (str.equals("Acid lime")) {
                    return Color.rgb(200, 255, 0);
                }
                return Color.rgb(173, 198, 255);
            case 968698367:
                if (str.equals("Emerald aura")) {
                    return Color.rgb(0, 255, 160);
                }
                return Color.rgb(173, 198, 255);
            case 1106074910:
                break;
            case 1972453248:
                if (str.equals("Aurora")) {
                    return Color.rgb(0, 240, 255);
                }
                return Color.rgb(173, 198, 255);
            case 2064273735:
                if (str.equals("Pearl glow")) {
                    return Color.rgb(140, 175, 225);
                }
                return Color.rgb(173, 198, 255);
            default:
                return Color.rgb(173, 198, 255);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m709F(WindowManager.LayoutParams layoutParams) {
        try {
            boolean z4 = this.f1561y;
            C0340q c0340q = this.f1503F0;
            if (!z4) {
                Object obj = c0340q.m797i().f7684j;
                C2239f c2239fM790b = c0340q.m790b();
                int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
                layoutParams.y = AbstractC3457a.m6059p(layoutParams.y, iIntValue, Math.max(iIntValue, (((Number) obj).intValue() - c0340q.m789a(((Number) obj).intValue(), ((Number) c2239fM790b.f7684j).intValue())) - this.f1535l));
            }
            c0340q.f1654e.updateViewLayout(this, layoutParams);
        } catch (Exception e2) {
            Log.w("DroidLab.ActionOrb", "Action Orb layout update failed", e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: a */
    public final int m710a(boolean z4) {
        if (z4) {
            return Color.rgb(12, 25, 48);
        }
        if (this.f1552t0 == null) {
            if (m725q()) {
                return Color.rgb(12, 25, 48);
            }
            return -1;
        }
        C0340q c0340q = this.f1503F0;
        int i4 = c0340q.f1662m;
        String strM46h = i4 > 1 ? AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_";
        String string = this.f1564z0;
        if (string == null && (string = c0340q.f1653d.getString(AbstractC0025a.m47i(strM46h, "image_content_color"), c0340q.f1653d.getString("feature_config_action_orb_image_content_color", "white"))) == null) {
            string = "white";
        }
        switch (string.hashCode()) {
            case -1640863024:
                if (string.equals("midnight")) {
                    return Color.parseColor("#FF0A182B");
                }
                return -1;
            case -1268786147:
                if (string.equals("forest")) {
                    return Color.parseColor("#FF173A30");
                }
                return -1;
            case -1184235822:
                if (string.equals("indigo")) {
                    return Color.parseColor("#FF24244D");
                }
                return -1;
            case 3075958:
                if (string.equals("dark")) {
                    return Color.rgb(18, 20, 26);
                }
                return -1;
            case 3351650:
                if (string.equals("mint")) {
                    return Color.rgb(94, 234, 212);
                }
                return -1;
            case 3444116:
                if (string.equals("plum")) {
                    return Color.parseColor("#FF452447");
                }
                return -1;
            case 3506511:
                if (string.equals("rose")) {
                    return Color.parseColor("#FF4A1F35");
                }
                return -1;
            case 3555932:
                if (string.equals("teal")) {
                    return Color.parseColor("#FF07343D");
                }
                return -1;
            case 92926179:
                if (string.equals("amber")) {
                    return Color.rgb(255, 209, 102);
                }
                return -1;
            case 93997959:
                if (string.equals("brand")) {
                    return Color.rgb(173, 198, 255);
                }
                return -1;
            case 113101865:
                string.equals("white");
                return -1;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m711b(float f) {
        ValueAnimator valueAnimator = this.f1500E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getAlpha(), f);
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.setInterpolator(this.f1547r);
        valueAnimatorOfFloat.addUpdateListener(new C0290g(this, 0));
        valueAnimatorOfFloat.start();
        this.f1500E = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: c */
    public final long m712c(long j4, long j5, long j6) {
        String string = this.f1503F0.f1653d.getString("feature_config_action_orb_animation_pace", "Relaxed");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1860185816) {
                if (iHashCode == 2182268 && string.equals("Fast")) {
                    return j6;
                }
            } else if (string.equals("Balanced")) {
                return j5;
            }
        }
        return j4;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v21 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v24 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v27 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v28 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v29 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v12 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v13 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v10 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v11 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r37v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r37v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r37v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r37v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v121 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v121 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v122 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v122 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v144 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v144 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v145 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v145 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v146 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v146 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v151 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v151 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v36 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v36 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v37 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v37 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v38 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v39 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v40 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v42 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v42 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v43 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v43 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v44 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v45 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v46 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v47 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v47 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v42 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v42 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v45 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v47 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v47 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v29 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v30 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v31 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v11 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v12 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v13 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v14 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v15 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v20 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v22 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v23 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v24 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v27 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v29 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v30 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v36 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: d */
    public final void m713d(android.graphics.Paint r35, float r36, float r37, float r38, int r39) {
        /*
            Method dump skipped, instruction units count: 1892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018D2.C0335p.m713d(android.graphics.Paint, float, float, float, int):void");
    }

    /* JADX INFO: renamed from: f */
    public final void m714f(C0295h c0295h) {
        if (this.f1561y) {
            this.f1563z = true;
            this.f1492A = true;
            ValueAnimator valueAnimator = this.f1498D;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f1496C, 0.0f);
            valueAnimatorOfFloat.setDuration(m712c(480L, 350L, 240L));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new C0290g(this, 2));
            valueAnimatorOfFloat.addListener(new C0315l(this, this.f1503F0, c0295h, 0));
            valueAnimatorOfFloat.start();
            this.f1498D = valueAnimatorOfFloat;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m715g() {
        Handler handler = this.f1503F0.f1652c;
        if (this.f1494B) {
            return;
        }
        this.f1494B = true;
        handler.removeCallbacks(this.f1501E0);
        handler.removeCallbacks(this.f1497C0);
        ValueAnimator valueAnimator = this.f1498D;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f1500E;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.f1502F;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        VelocityTracker velocityTracker = this.f1504G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f1504G = null;
        this.f1545q.abortAnimation();
        Bitmap bitmap = this.f1552t0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f1552t0 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e2  */
    /* JADX INFO: renamed from: h */
    public final void m716h(Canvas canvas, float f, float f4, float f5) {
        int iRgb;
        int iRgb2;
        int iRgb3;
        float f6 = (this.f1531j / 2.0f) * f5;
        String string = this.f1503F0.f1653d.getString("feature_config_action_orb_theme", "OLED");
        if (string == null) {
            string = "OLED";
        }
        switch (string) {
            case "System accent":
                iRgb = Color.rgb(43, 75, 127);
                break;
            case "Nebula violet":
                iRgb = Color.rgb(90, 35, 130);
                break;
            case "Cyberpunk":
                iRgb = Color.rgb(180, 20, 110);
                break;
            case "Solar flare":
                iRgb = Color.rgb(215, 100, 15);
                break;
            case "Emerald aura":
                iRgb = Color.rgb(16, 95, 65);
                break;
            case "Frosted":
                iRgb = Color.rgb(43, 49, 60);
                break;
            case "Pearl glow":
                iRgb = Color.rgb(190, 200, 215);
                break;
            default:
                iRgb = Color.rgb(8, 11, 17);
                break;
        }
        int i4 = iRgb;
        switch (string) {
            case "System accent":
                iRgb2 = Color.rgb(11, 27, 53);
                break;
            case "Nebula violet":
                iRgb2 = Color.rgb(30, 10, 50);
                break;
            case "Cyberpunk":
                iRgb2 = Color.rgb(15, 60, 95);
                break;
            case "Solar flare":
                iRgb2 = Color.rgb(85, 15, 10);
                break;
            case "Emerald aura":
                iRgb2 = Color.rgb(5, 32, 22);
                break;
            case "Frosted":
                iRgb2 = Color.rgb(19, 22, 29);
                break;
            case "Pearl glow":
                iRgb2 = Color.rgb(35, 40, 50);
                break;
            default:
                iRgb2 = Color.rgb(1, 2, 5);
                break;
        }
        int i5 = iRgb2;
        String str = this.f1542o0;
        Path path = this.f1527g0;
        m701D(path, str, f, f4, f6, 0.0f, false);
        Paint paint = this.f1551t;
        paint.setColor(i5);
        canvas.drawPath(path, paint);
        Path path2 = this.f1528h0;
        m701D(path2, this.f1542o0, f, f4, f6 * 0.9f, 0.0f, false);
        paint.setColor(i4);
        canvas.drawPath(path2, paint);
        Typeface typeface = this.f1559x;
        if (typeface != null) {
            Paint paint2 = this.f1557w;
            paint2.setTypeface(typeface);
            paint2.setTextSize(f6 * 1.12f);
            switch (string) {
                case "Nebula violet":
                    iRgb3 = Color.rgb(220, 180, 255);
                    break;
                case "Cyberpunk":
                    iRgb3 = Color.rgb(0, 240, 255);
                    break;
                case "Solar flare":
                    iRgb3 = Color.rgb(255, 225, 140);
                    break;
                case "Emerald aura":
                    iRgb3 = Color.rgb(160, 255, 210);
                    break;
                case "Pearl glow":
                    iRgb3 = Color.rgb(20, 25, 35);
                    break;
                default:
                    iRgb3 = Color.rgb(194, 211, 255);
                    break;
            }
            paint2.setColor(iRgb3);
            LinkedHashMap linkedHashMap = this.f1536l0;
            Object str2 = linkedHashMap.get(62918);
            if (str2 == null) {
                char[] chars = Character.toChars(62918);
                AbstractC3284h.m5897d(chars, "toChars(...)");
                str2 = new String(chars);
                linkedHashMap.put(62918, str2);
            }
            canvas.drawText((String) str2, f, f4 - ((paint2.descent() + paint2.ascent()) / 2.0f), paint2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:107:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:114:0x0307  */
    /* JADX WARN: Code duplicated, block: B:115:0x030d A[PHI: r6 r14
      0x030d: PHI (r6v44 java.lang.Object) = (r6v18 java.lang.Object), (r6v45 java.lang.Object) binds: [B:158:0x03af, B:114:0x0307] A[DONT_GENERATE, DONT_INLINE]
      0x030d: PHI (r14v13 java.lang.Object) = (r14v7 java.lang.Object), (r14v14 java.lang.Object) binds: [B:158:0x03af, B:114:0x0307] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0311  */
    /* JADX WARN: Code duplicated, block: B:119:0x0318  */
    /* JADX WARN: Code duplicated, block: B:120:0x0321  */
    /* JADX WARN: Code duplicated, block: B:123:0x0328  */
    /* JADX WARN: Code duplicated, block: B:125:0x0332  */
    /* JADX WARN: Code duplicated, block: B:128:0x0339  */
    /* JADX WARN: Code duplicated, block: B:129:0x0340  */
    /* JADX WARN: Code duplicated, block: B:132:0x0347  */
    /* JADX WARN: Code duplicated, block: B:133:0x034c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0353  */
    /* JADX WARN: Code duplicated, block: B:137:0x0358  */
    /* JADX WARN: Code duplicated, block: B:140:0x035f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0364  */
    /* JADX WARN: Code duplicated, block: B:144:0x036b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0372  */
    /* JADX WARN: Code duplicated, block: B:148:0x0379  */
    /* JADX WARN: Code duplicated, block: B:149:0x037e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0385  */
    /* JADX WARN: Code duplicated, block: B:153:0x038a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0392  */
    /* JADX WARN: Code duplicated, block: B:156:0x0399  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:162:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:164:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x03cf A[PHI: r6 r14 r26 r27
      0x03cf: PHI (r6v43 java.lang.Object) = (r6v17 java.lang.Object), (r6v19 java.lang.Object), (r6v44 java.lang.Object) binds: [B:163:0x03ca, B:155:0x0392, B:115:0x030d] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r14v12 java.lang.Object) = (r14v6 java.lang.Object), (r14v9 java.lang.Object), (r14v13 java.lang.Object) binds: [B:163:0x03ca, B:155:0x0392, B:115:0x030d] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r26v10 java.lang.String) = (r26v3 java.lang.String), (r26v6 java.lang.String), (r14v5 java.lang.String) binds: [B:163:0x03ca, B:155:0x0392, B:115:0x030d] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r27v7 java.lang.Object) = (r27v2 java.lang.Object), (r27v5 java.lang.Object), (r27v8 java.lang.Object) binds: [B:163:0x03ca, B:155:0x0392, B:115:0x030d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:169:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:179:0x0415  */
    /* JADX WARN: Code duplicated, block: B:181:0x041a  */
    /* JADX WARN: Code duplicated, block: B:184:0x042c  */
    /* JADX WARN: Code duplicated, block: B:185:0x042f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0435  */
    /* JADX WARN: Code duplicated, block: B:189:0x043b  */
    /* JADX WARN: Code duplicated, block: B:198:0x047d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0574  */
    /* JADX WARN: Code duplicated, block: B:213:0x0582  */
    /* JADX WARN: Code duplicated, block: B:222:0x05be  */
    /* JADX WARN: Code duplicated, block: B:223:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:227:0x05db  */
    /* JADX WARN: Code duplicated, block: B:230:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x060b  */
    /* JADX WARN: Code duplicated, block: B:241:0x0613  */
    /* JADX WARN: Code duplicated, block: B:242:0x0617  */
    /* JADX WARN: Code duplicated, block: B:245:0x061f  */
    /* JADX WARN: Code duplicated, block: B:246:0x062b  */
    /* JADX WARN: Code duplicated, block: B:249:0x0637  */
    /* JADX WARN: Code duplicated, block: B:250:0x0641  */
    /* JADX WARN: Code duplicated, block: B:253:0x064b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0651  */
    /* JADX WARN: Code duplicated, block: B:257:0x065b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0661  */
    /* JADX WARN: Code duplicated, block: B:261:0x066a  */
    /* JADX WARN: Code duplicated, block: B:262:0x0670  */
    /* JADX WARN: Code duplicated, block: B:265:0x0679  */
    /* JADX WARN: Code duplicated, block: B:266:0x0684  */
    /* JADX WARN: Code duplicated, block: B:269:0x068d  */
    /* JADX WARN: Code duplicated, block: B:270:0x0698  */
    /* JADX WARN: Code duplicated, block: B:273:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:274:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:277:0x06af  */
    /* JADX WARN: Code duplicated, block: B:278:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:280:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:281:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:282:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:284:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:285:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:289:0x06f3  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    public final void m717i(Canvas canvas, List list, float f, float f4, float f5, float f6) {
        float fM2672v;
        C0340q c0340q;
        float f7;
        int[] iArr;
        int i4;
        boolean z4;
        String str;
        int i5;
        Object obj;
        Paint paint;
        int i6;
        Object obj2;
        char c2;
        Object obj3;
        int i7;
        float f8;
        int iM703e;
        String string;
        String str2;
        int color;
        int iM708E;
        float f9;
        Object obj4;
        float f10;
        Object obj5;
        float f11;
        int iM702G;
        float f12;
        String str3;
        String str4;
        Bitmap bitmap;
        boolean zEquals;
        Paint paint2;
        Object obj6;
        String str5;
        float f13;
        Object obj7;
        Object obj8;
        Object obj9;
        String str6;
        C0335p c0335p;
        Canvas canvas2;
        float f14;
        float f15;
        float f16;
        float f17;
        int iRgb;
        String string2;
        String string3;
        String upperCase;
        int[] iArr2;
        C0335p c0335p2 = this;
        C0340q c0340q2 = c0335p2.f1503F0;
        C2239f c2239fM797i = c0340q2.m797i();
        Iterator it = list.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC2350m.m4568F();
                throw null;
            }
            C0285f c0285f = (C0285f) next;
            int i10 = c0335p2.f1519V;
            float f18 = c0335p2.f1539n;
            ((Number) c2239fM797i.f7683i).intValue();
            ((Number) c2239fM797i.f7684j).intValue();
            C2239f c2239fM721m = c0335p2.m721m(f18, i8, i10);
            double dDoubleValue = ((Number) c2239fM721m.f7683i).doubleValue();
            float fFloatValue = ((Number) c2239fM721m.f7684j).floatValue();
            float f19 = i8;
            float interpolation = c0335p2.f1492A ? f5 : c0335p2.f1547r.getInterpolation(AbstractC3457a.m6058o((c0335p2.f1496C - (0.018f * f19)) / 0.88f, 0.0f, 1.0f));
            float fSin = (((float) Math.sin(((double) interpolation) * 3.141592653589793d)) * 0.055f) + interpolation;
            if (fSin > 1.08f) {
                fSin = 1.08f;
            }
            C2239f c2239f = c2239fM797i;
            Iterator it2 = it;
            float fM39a = AbstractC0025a.m39a((float) Math.cos(dDoubleValue), fFloatValue, interpolation, f + f6);
            float fM39a2 = AbstractC0025a.m39a((float) Math.sin(dDoubleValue), fFloatValue, interpolation, f4);
            if (fSin <= 0.02f) {
                c0335p = c0335p2;
                c0340q = c0340q2;
                i4 = i9;
            } else {
                boolean z5 = c0335p2.f1510M == i8;
                float f20 = (!AbstractC3284h.m5894a(c0335p2.f1538m0, "Rings") || c0335p2.f1519V <= 1) ? 1.0f : 0.76f;
                float f21 = c0335p2.f1541o * f20 * fSin * (z5 ? 1.12f : 1.0f);
                Path path = c0335p2.f1530i0[i8];
                String str7 = c0335p2.f1544p0;
                if (!AbstractC3284h.m5894a(c0335p2.f1538m0, "Rings") || c0335p2.f1519V <= 1) {
                    fM2672v = AbstractC1489d.m2672v(1.0f, fSin > 1.0f ? 1.0f : fSin, -22.0f, f19 * 18.0f);
                } else {
                    fM2672v = 0.0f;
                }
                m701D(path, str7, fM39a, fM39a2, f21, fM2672v, false);
                int i11 = c0340q2.f1662m;
                SharedPreferences sharedPreferences = c0340q2.f1653d;
                String strM46h = i11 > 1 ? AbstractC0025a.m46h(i11, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_";
                int iRgb2 = c0335p2.m726r() ? Color.rgb(24, 28, 36) : c0335p2.m731x();
                c0340q = c0340q2;
                if (c0335p2.f1552t0 != null) {
                    String string4 = c0335p2.f1562y0;
                    if (string4 == null) {
                        f7 = fSin;
                        string4 = sharedPreferences.getString(AbstractC0025a.m47i(strM46h, "image_element_bg"), sharedPreferences.getString("feature_config_action_orb_image_element_bg", "dark"));
                        if (string4 == null) {
                            string4 = "dark";
                        }
                    } else {
                        f7 = fSin;
                    }
                    switch (string4.hashCode()) {
                        case -1634062812:
                            if (string4.equals("emerald")) {
                                iArr2 = new int[]{Color.parseColor("#FF00FF96"), Color.parseColor("#FF007846")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case -1409594116:
                            if (string4.equals("arctic")) {
                                iArr2 = new int[]{Color.parseColor("#FF00E5FF"), Color.parseColor("#FF0052CC")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case -1285485481:
                            if (string4.equals("gold_rush")) {
                                iArr2 = new int[]{Color.parseColor("#FFFFD700"), Color.parseColor("#FFB8860B")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case -1049449665:
                            if (string4.equals("nebula")) {
                                iArr2 = new int[]{Color.parseColor("#FFAF37FF"), Color.parseColor("#FF4B0A82")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case -298327088:
                            if (string4.equals("solar_flare")) {
                                iArr2 = new int[]{Color.parseColor("#FFFF9F00"), Color.parseColor("#FFC82800")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case 106540102:
                            if (string4.equals("pearl")) {
                                iArr2 = new int[]{Color.parseColor("#FFFFFFFF"), Color.parseColor("#FFBECDE6")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case 1087517656:
                            if (string4.equals("rose_velvet")) {
                                iArr2 = new int[]{Color.parseColor("#FFFF5376"), Color.parseColor("#FF8B104E")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                        case 1658613339:
                            if (string4.equals("cyberpunk")) {
                                iArr2 = new int[]{Color.parseColor("#FFFF0080"), Color.parseColor("#FF6E0F8C")};
                                iArr = iArr2;
                                break;
                            }
                            break;
                    }
                    i4 = i9;
                    float f22 = f20;
                    z4 = z5;
                    str = "brand";
                    i5 = iRgb2;
                    obj = "midnight";
                    paint = c0335p2.f1551t;
                    if (!z4 || iArr == null) {
                        i6 = -1;
                        obj2 = "forest";
                        paint.setShader(null);
                        if (z4) {
                            iM703e = Color.rgb(183, 204, 255);
                            c2 = 255;
                        } else {
                            c2 = 255;
                            if (c0335p2.f1552t0 != null) {
                                string = c0335p2.f1562y0;
                                if (string == null && (string = sharedPreferences.getString(AbstractC0025a.m47i(strM46h, "image_element_bg"), sharedPreferences.getString("feature_config_action_orb_image_element_bg", "dark"))) == null) {
                                    string = "dark";
                                }
                                str2 = "#FF1E2128";
                                switch (string.hashCode()) {
                                    case -1726194350:
                                        str2 = "#FF1E2128";
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        if (string.equals("transparent")) {
                                            iM703e = 0;
                                        } else {
                                            iM703e = Color.parseColor(str2);
                                        }
                                        str = "brand";
                                        break;
                                    case -1640863024:
                                        obj2 = obj2;
                                        obj = obj;
                                        if (string.equals(obj)) {
                                            iM703e = Color.parseColor("#FF0A182B");
                                            obj3 = "amber";
                                        } else {
                                            obj3 = "amber";
                                            iM703e = Color.parseColor(str2);
                                        }
                                        str = "brand";
                                        break;
                                    case -1268786147:
                                        obj2 = obj2;
                                        if (!string.equals(obj2)) {
                                            obj3 = "amber";
                                            str2 = "#FF1E2128";
                                            obj = obj;
                                            iM703e = Color.parseColor(str2);
                                            str = "brand";
                                        } else {
                                            iM703e = Color.parseColor("#FF173A30");
                                            obj3 = "amber";
                                            str = "brand";
                                            obj = obj;
                                        }
                                        break;
                                    case -1184235822:
                                        if (string.equals("indigo")) {
                                            color = Color.parseColor("#FF24244D");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 3075958:
                                        if (string.equals("dark")) {
                                            color = Color.parseColor("#FF1E2128");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 3351650:
                                        if (string.equals("mint")) {
                                            color = Color.parseColor("#FF5EEAD4");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 3444116:
                                        if (string.equals("plum")) {
                                            color = Color.parseColor("#FF452447");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 3506511:
                                        if (string.equals("rose")) {
                                            color = Color.parseColor("#FF4A1F35");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 3555932:
                                        if (string.equals("teal")) {
                                            color = Color.parseColor("#FF07343D");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 92926179:
                                        if (string.equals("amber")) {
                                            color = Color.parseColor("#FFFFD166");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 93997959:
                                        if (string.equals("brand")) {
                                            color = Color.parseColor("#FFADC6FF");
                                            iM703e = color;
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    case 113101865:
                                        if (string.equals("white")) {
                                            str = "brand";
                                            iM703e = -1;
                                            obj3 = "amber";
                                        }
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                    default:
                                        obj2 = obj2;
                                        obj = obj;
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                        break;
                                }
                            } else {
                                obj2 = obj2;
                                obj = obj;
                                obj3 = "amber";
                                if (c0335p2.m725q()) {
                                    i7 = -16777216;
                                } else {
                                    i7 = -1;
                                }
                                if (c0335p2.m725q()) {
                                    f8 = 0.075f;
                                } else {
                                    f8 = 0.105f;
                                }
                                str = "brand";
                                iM703e = m703e(f8, i5, i7);
                            }
                            paint.setColor(iM703e);
                        }
                        obj3 = "amber";
                        paint.setColor(iM703e);
                    } else {
                        paint.setShader(new LinearGradient(fM39a - f21, fM39a2 - f21, fM39a + f21, fM39a2 + f21, iArr, (float[]) null, Shader.TileMode.CLAMP));
                        paint.setColor(-1);
                        obj3 = "amber";
                        str = "brand";
                        i6 = -1;
                        obj2 = "forest";
                        obj = obj;
                        c2 = 255;
                    }
                    canvas.drawPath(r44, paint);
                    paint.setShader(null);
                    iM708E = c0335p2.m708E();
                    if (z4) {
                        f9 = 2.0f;
                    } else {
                        f9 = 1.0f;
                    }
                    obj4 = obj;
                    f10 = c0335p2.f1529i;
                    float f23 = f9 * f10;
                    obj5 = obj2;
                    Paint paint3 = c0335p2.f1553u;
                    paint3.setStrokeWidth(f23);
                    if (z4) {
                        iM702G = i6;
                    } else {
                        if (c0335p2.m726r()) {
                            f11 = 140.0f;
                        } else {
                            f11 = 55.0f;
                        }
                        iM702G = m702G(iM708E, (int) (f11 * f7));
                    }
                    paint3.setColor(iM702G);
                    canvas.drawPath(path, paint3);
                    f12 = f7 * f22;
                    str3 = c0285f.f1143a;
                    String str8 = c0285f.f1144b;
                    str4 = c0285f.f1145c;
                    bitmap = c0285f.f1147e;
                    zEquals = str3.equals("app");
                    paint2 = c0335p2.f1555v;
                    if (!zEquals || (str3.equals("tool") && str8.equals("CALMSCREEN_FILTER") && bitmap != null)) {
                        String str9 = str;
                        obj6 = "plum";
                        str5 = str9;
                        f13 = fM39a2;
                        obj7 = obj5;
                        obj8 = "dark";
                        obj9 = "mint";
                        str6 = "white";
                        if (bitmap == null) {
                            f16 = fM39a;
                            m718j(canvas, "LAUNCH_APP", f16, f13, f12, false);
                            canvas2 = canvas;
                            c0335p = this;
                            f15 = f16;
                            f14 = f13;
                        } else {
                            c0335p = this;
                            canvas2 = canvas;
                            float f24 = ((31.0f * f10) * f12) / 2.0f;
                            f14 = f13;
                            f15 = fM39a;
                            RectF rectF = c0335p.f1534k0;
                            rectF.set(fM39a - f24, f13 - f24, fM39a + f24, f14 + f24);
                            canvas2.drawBitmap(bitmap, (Rect) null, rectF, paint);
                        }
                    } else if (str3.equals("contact")) {
                        paint2.setTextSize(19.0f * f10 * f12);
                        paint2.setColor(c0335p2.m710a(z4));
                        Character chM1012k0 = AbstractC0437g.m1012k0(AbstractC0437g.m1008E0(str4).toString());
                        if (chM1012k0 != null) {
                            String strValueOf = String.valueOf(chM1012k0.charValue());
                            AbstractC3284h.m5896c(strValueOf, "null cannot be cast to non-null type java.lang.String");
                            upperCase = strValueOf.toUpperCase(Locale.ROOT);
                            AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                        } else {
                            upperCase = "?";
                        }
                        canvas.drawText(upperCase, fM39a, fM39a2 - ((paint2.descent() + paint2.ascent()) / 2.0f), paint2);
                        String str10 = str;
                        obj6 = "plum";
                        str5 = str10;
                        canvas2 = canvas;
                        obj8 = "dark";
                        f14 = fM39a2;
                        obj7 = obj5;
                        str6 = "white";
                        c0335p = c0335p2;
                        obj9 = "mint";
                        f15 = fM39a;
                    } else if (str3.equals("empty")) {
                        paint3.setColor(c0335p2.m710a(z4));
                        paint3.setStrokeWidth(2.4f * f10 * f12);
                        paint3.setStrokeCap(Paint.Cap.ROUND);
                        float f25 = 8.0f * f10 * f12;
                        String str11 = str;
                        obj6 = "plum";
                        str5 = str11;
                        obj8 = "dark";
                        obj7 = obj5;
                        str6 = "white";
                        obj9 = "mint";
                        canvas.drawLine(fM39a - f25, fM39a2, fM39a + f25, fM39a2, paint3);
                        f14 = fM39a2;
                        canvas.drawLine(fM39a, f14 - f25, fM39a, f14 + f25, paint3);
                        paint3.setStrokeCap(Paint.Cap.BUTT);
                        canvas2 = canvas;
                        c0335p = c0335p2;
                        f15 = fM39a;
                    } else {
                        String str12 = str;
                        obj6 = "plum";
                        str5 = str12;
                        obj8 = "dark";
                        f16 = fM39a;
                        f13 = fM39a2;
                        obj7 = obj5;
                        str6 = "white";
                        obj9 = "mint";
                        c0335p2.m718j(canvas, str8, f16, f13, f12, z4);
                        c0335p = this;
                        canvas2 = canvas;
                        f15 = f16;
                        f14 = f13;
                    }
                    if (!str3.equals("empty") || sharedPreferences.getBoolean("feature_config_action_orb_show_names", false)) {
                        if (f7 > 1.0f) {
                            f17 = 1.0f;
                        } else {
                            f17 = f7;
                        }
                        int iM6059p = AbstractC3457a.m6059p((int) (f17 * 235.0f), 0, 235);
                        paint2.setTextSize(9.2f * f10 * (f22 >= 0.85f ? f22 : 0.85f));
                        if (c0335p.f1552t0 != null) {
                            string3 = c0335p.f1564z0;
                            if (string3 == null && (string3 = sharedPreferences.getString(AbstractC0025a.m47i(strM46h, "image_content_color"), sharedPreferences.getString("feature_config_action_orb_image_content_color", str6))) == null) {
                                string3 = str6;
                            }
                            switch (string3.hashCode()) {
                                case -1640863024:
                                    if (string3.equals(obj4)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.parseColor("#FF0A182B");
                                    }
                                    break;
                                case -1268786147:
                                    if (string3.equals(obj7)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.parseColor("#FF173A30");
                                    }
                                    break;
                                case -1184235822:
                                    if (string3.equals("indigo")) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.parseColor("#FF24244D");
                                    }
                                    break;
                                case 3075958:
                                    if (string3.equals(obj8)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.rgb(18, 20, 26);
                                    }
                                    break;
                                case 3351650:
                                    if (string3.equals(obj9)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.rgb(94, 234, 212);
                                    }
                                    break;
                                case 3444116:
                                    if (string3.equals(obj6)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.parseColor("#FF452447");
                                    }
                                    break;
                                case 3506511:
                                    if (string3.equals("rose")) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.parseColor("#FF4A1F35");
                                    }
                                    break;
                                case 3555932:
                                    if (string3.equals("teal")) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.parseColor("#FF07343D");
                                    }
                                    break;
                                case 92926179:
                                    if (string3.equals(obj3)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.rgb(255, 209, 102);
                                    }
                                    break;
                                case 93997959:
                                    if (string3.equals(str5)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = Color.rgb(173, 198, 255);
                                    }
                                    break;
                                case 113101865:
                                    if (string3.equals(str6)) {
                                        iRgb = Color.rgb(238, 241, 247);
                                    } else {
                                        iRgb = i6;
                                    }
                                    break;
                                default:
                                    iRgb = Color.rgb(238, 241, 247);
                                    break;
                            }
                        } else if (c0335p.m725q()) {
                            iRgb = Color.rgb(27, 30, 36);
                        } else {
                            iRgb = Color.rgb(238, 241, 247);
                        }
                        paint2.setColor(m702G(iRgb, iM6059p));
                        string2 = AbstractC0437g.m1008E0(str4).toString();
                        if (string2.length() > 13) {
                            string2 = AbstractC0437g.m1007D0(12, string2).concat("…");
                        }
                        canvas2.drawText(string2, f15, AbstractC0025a.m39a(14.0f, f10, f22, f14 + f21), paint2);
                    }
                    c0335p2 = c0335p;
                    c2239fM797i = c2239f;
                    it = it2;
                    c0340q2 = c0340q;
                    i8 = i4;
                } else {
                    f7 = fSin;
                }
                iArr = null;
                i4 = i9;
                float f26 = f20;
                z4 = z5;
                str = "brand";
                i5 = iRgb2;
                obj = "midnight";
                paint = c0335p2.f1551t;
                if (z4) {
                    i6 = -1;
                    obj2 = "forest";
                    paint.setShader(null);
                    if (z4) {
                        iM703e = Color.rgb(183, 204, 255);
                        c2 = 255;
                    } else {
                        c2 = 255;
                        if (c0335p2.f1552t0 != null) {
                            string = c0335p2.f1562y0;
                            if (string == null) {
                                string = "dark";
                            }
                            str2 = "#FF1E2128";
                            switch (string.hashCode()) {
                                case -1726194350:
                                    str2 = "#FF1E2128";
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    if (string.equals("transparent")) {
                                        iM703e = 0;
                                    } else {
                                        iM703e = Color.parseColor(str2);
                                    }
                                    str = "brand";
                                    break;
                                case -1640863024:
                                    obj2 = obj2;
                                    obj = obj;
                                    if (string.equals(obj)) {
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                    } else {
                                        iM703e = Color.parseColor("#FF0A182B");
                                        obj3 = "amber";
                                    }
                                    str = "brand";
                                    break;
                                case -1268786147:
                                    obj2 = obj2;
                                    if (!string.equals(obj2)) {
                                        iM703e = Color.parseColor("#FF173A30");
                                        obj3 = "amber";
                                        str = "brand";
                                        obj = obj;
                                    } else {
                                        obj3 = "amber";
                                        str2 = "#FF1E2128";
                                        obj = obj;
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                    }
                                    break;
                                case -1184235822:
                                    if (string.equals("indigo")) {
                                        color = Color.parseColor("#FF24244D");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3075958:
                                    if (string.equals("dark")) {
                                        color = Color.parseColor("#FF1E2128");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3351650:
                                    if (string.equals("mint")) {
                                        color = Color.parseColor("#FF5EEAD4");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3444116:
                                    if (string.equals("plum")) {
                                        color = Color.parseColor("#FF452447");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3506511:
                                    if (string.equals("rose")) {
                                        color = Color.parseColor("#FF4A1F35");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3555932:
                                    if (string.equals("teal")) {
                                        color = Color.parseColor("#FF07343D");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 92926179:
                                    if (string.equals("amber")) {
                                        color = Color.parseColor("#FFFFD166");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 93997959:
                                    if (string.equals("brand")) {
                                        color = Color.parseColor("#FFADC6FF");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 113101865:
                                    if (string.equals("white")) {
                                        str = "brand";
                                        iM703e = -1;
                                        obj3 = "amber";
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                default:
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                            }
                        } else {
                            obj2 = obj2;
                            obj = obj;
                            obj3 = "amber";
                            if (c0335p2.m725q()) {
                                i7 = -16777216;
                            } else {
                                i7 = -1;
                            }
                            if (c0335p2.m725q()) {
                                f8 = 0.075f;
                            } else {
                                f8 = 0.105f;
                            }
                            str = "brand";
                            iM703e = m703e(f8, i5, i7);
                        }
                        paint.setColor(iM703e);
                    }
                    obj3 = "amber";
                    paint.setColor(iM703e);
                } else {
                    i6 = -1;
                    obj2 = "forest";
                    paint.setShader(null);
                    if (z4) {
                        iM703e = Color.rgb(183, 204, 255);
                        c2 = 255;
                    } else {
                        c2 = 255;
                        if (c0335p2.f1552t0 != null) {
                            string = c0335p2.f1562y0;
                            if (string == null) {
                                string = "dark";
                            }
                            str2 = "#FF1E2128";
                            switch (string.hashCode()) {
                                case -1726194350:
                                    str2 = "#FF1E2128";
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    if (string.equals("transparent")) {
                                        iM703e = 0;
                                    } else {
                                        iM703e = Color.parseColor(str2);
                                    }
                                    str = "brand";
                                    break;
                                case -1640863024:
                                    obj2 = obj2;
                                    obj = obj;
                                    if (string.equals(obj)) {
                                        obj3 = "amber";
                                        iM703e = Color.parseColor(str2);
                                    } else {
                                        iM703e = Color.parseColor("#FF0A182B");
                                        obj3 = "amber";
                                    }
                                    str = "brand";
                                    break;
                                case -1268786147:
                                    obj2 = obj2;
                                    if (!string.equals(obj2)) {
                                        iM703e = Color.parseColor("#FF173A30");
                                        obj3 = "amber";
                                        str = "brand";
                                        obj = obj;
                                    } else {
                                        obj3 = "amber";
                                        str2 = "#FF1E2128";
                                        obj = obj;
                                        iM703e = Color.parseColor(str2);
                                        str = "brand";
                                    }
                                    break;
                                case -1184235822:
                                    if (string.equals("indigo")) {
                                        color = Color.parseColor("#FF24244D");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3075958:
                                    if (string.equals("dark")) {
                                        color = Color.parseColor("#FF1E2128");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3351650:
                                    if (string.equals("mint")) {
                                        color = Color.parseColor("#FF5EEAD4");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3444116:
                                    if (string.equals("plum")) {
                                        color = Color.parseColor("#FF452447");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3506511:
                                    if (string.equals("rose")) {
                                        color = Color.parseColor("#FF4A1F35");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 3555932:
                                    if (string.equals("teal")) {
                                        color = Color.parseColor("#FF07343D");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 92926179:
                                    if (string.equals("amber")) {
                                        color = Color.parseColor("#FFFFD166");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 93997959:
                                    if (string.equals("brand")) {
                                        color = Color.parseColor("#FFADC6FF");
                                        iM703e = color;
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                case 113101865:
                                    if (string.equals("white")) {
                                        str = "brand";
                                        iM703e = -1;
                                        obj3 = "amber";
                                    }
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                                default:
                                    obj2 = obj2;
                                    obj = obj;
                                    obj3 = "amber";
                                    iM703e = Color.parseColor(str2);
                                    str = "brand";
                                    break;
                            }
                        } else {
                            obj2 = obj2;
                            obj = obj;
                            obj3 = "amber";
                            if (c0335p2.m725q()) {
                                i7 = -16777216;
                            } else {
                                i7 = -1;
                            }
                            if (c0335p2.m725q()) {
                                f8 = 0.075f;
                            } else {
                                f8 = 0.105f;
                            }
                            str = "brand";
                            iM703e = m703e(f8, i5, i7);
                        }
                        paint.setColor(iM703e);
                    }
                    obj3 = "amber";
                    paint.setColor(iM703e);
                }
                canvas.drawPath(r44, paint);
                paint.setShader(null);
                iM708E = c0335p2.m708E();
                if (z4) {
                    f9 = 2.0f;
                } else {
                    f9 = 1.0f;
                }
                obj4 = obj;
                f10 = c0335p2.f1529i;
                float f27 = f9 * f10;
                obj5 = obj2;
                Paint paint4 = c0335p2.f1553u;
                paint4.setStrokeWidth(f27);
                if (z4) {
                    iM702G = i6;
                } else {
                    if (c0335p2.m726r()) {
                        f11 = 140.0f;
                    } else {
                        f11 = 55.0f;
                    }
                    iM702G = m702G(iM708E, (int) (f11 * f7));
                }
                paint4.setColor(iM702G);
                canvas.drawPath(path, paint4);
                f12 = f7 * f26;
                str3 = c0285f.f1143a;
                String str13 = c0285f.f1144b;
                str4 = c0285f.f1145c;
                bitmap = c0285f.f1147e;
                zEquals = str3.equals("app");
                paint2 = c0335p2.f1555v;
                if (zEquals) {
                    String str14 = str;
                    obj6 = "plum";
                    str5 = str14;
                    f13 = fM39a2;
                    obj7 = obj5;
                    obj8 = "dark";
                    obj9 = "mint";
                    str6 = "white";
                    if (bitmap == null) {
                        f16 = fM39a;
                        m718j(canvas, "LAUNCH_APP", f16, f13, f12, false);
                        canvas2 = canvas;
                        c0335p = this;
                        f15 = f16;
                        f14 = f13;
                    } else {
                        c0335p = this;
                        canvas2 = canvas;
                        float f28 = ((31.0f * f10) * f12) / 2.0f;
                        f14 = f13;
                        f15 = fM39a;
                        RectF rectF2 = c0335p.f1534k0;
                        rectF2.set(fM39a - f28, f13 - f28, fM39a + f28, f14 + f28);
                        canvas2.drawBitmap(bitmap, (Rect) null, rectF2, paint);
                    }
                } else {
                    String str15 = str;
                    obj6 = "plum";
                    str5 = str15;
                    f13 = fM39a2;
                    obj7 = obj5;
                    obj8 = "dark";
                    obj9 = "mint";
                    str6 = "white";
                    if (bitmap == null) {
                        f16 = fM39a;
                        m718j(canvas, "LAUNCH_APP", f16, f13, f12, false);
                        canvas2 = canvas;
                        c0335p = this;
                        f15 = f16;
                        f14 = f13;
                    } else {
                        c0335p = this;
                        canvas2 = canvas;
                        float f29 = ((31.0f * f10) * f12) / 2.0f;
                        f14 = f13;
                        f15 = fM39a;
                        RectF rectF3 = c0335p.f1534k0;
                        rectF3.set(fM39a - f29, f13 - f29, fM39a + f29, f14 + f29);
                        canvas2.drawBitmap(bitmap, (Rect) null, rectF3, paint);
                    }
                }
                if (!str3.equals("empty")) {
                }
                if (f7 > 1.0f) {
                    f17 = 1.0f;
                } else {
                    f17 = f7;
                }
                int iM6059p2 = AbstractC3457a.m6059p((int) (f17 * 235.0f), 0, 235);
                paint2.setTextSize(9.2f * f10 * (f26 >= 0.85f ? f26 : 0.85f));
                if (c0335p.f1552t0 != null) {
                    string3 = c0335p.f1564z0;
                    if (string3 == null) {
                        string3 = str6;
                    }
                    switch (string3.hashCode()) {
                        case -1640863024:
                            if (string3.equals(obj4)) {
                                iRgb = Color.parseColor("#FF0A182B");
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case -1268786147:
                            if (string3.equals(obj7)) {
                                iRgb = Color.parseColor("#FF173A30");
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case -1184235822:
                            if (string3.equals("indigo")) {
                                iRgb = Color.parseColor("#FF24244D");
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 3075958:
                            if (string3.equals(obj8)) {
                                iRgb = Color.rgb(18, 20, 26);
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 3351650:
                            if (string3.equals(obj9)) {
                                iRgb = Color.rgb(94, 234, 212);
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 3444116:
                            if (string3.equals(obj6)) {
                                iRgb = Color.parseColor("#FF452447");
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 3506511:
                            if (string3.equals("rose")) {
                                iRgb = Color.parseColor("#FF4A1F35");
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 3555932:
                            if (string3.equals("teal")) {
                                iRgb = Color.parseColor("#FF07343D");
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 92926179:
                            if (string3.equals(obj3)) {
                                iRgb = Color.rgb(255, 209, 102);
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 93997959:
                            if (string3.equals(str5)) {
                                iRgb = Color.rgb(173, 198, 255);
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        case 113101865:
                            if (string3.equals(str6)) {
                                iRgb = i6;
                            } else {
                                iRgb = Color.rgb(238, 241, 247);
                            }
                            break;
                        default:
                            iRgb = Color.rgb(238, 241, 247);
                            break;
                    }
                } else if (c0335p.m725q()) {
                    iRgb = Color.rgb(27, 30, 36);
                } else {
                    iRgb = Color.rgb(238, 241, 247);
                }
                paint2.setColor(m702G(iRgb, iM6059p2));
                string2 = AbstractC0437g.m1008E0(str4).toString();
                if (string2.length() > 13) {
                    string2 = AbstractC0437g.m1007D0(12, string2).concat("…");
                }
                canvas2.drawText(string2, f15, AbstractC0025a.m39a(14.0f, f10, f26, f14 + f21), paint2);
                c0335p2 = c0335p;
                c2239fM797i = c2239f;
                it = it2;
                c0340q2 = c0340q;
                i8 = i4;
            }
            c0335p2 = c0335p;
            c2239fM797i = c2239f;
            it = it2;
            c0340q2 = c0340q;
            i8 = i4;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:229:0x0416  */
    /* JADX WARN: Code duplicated, block: B:257:0x049b  */
    /* JADX WARN: Code duplicated, block: B:288:0x052a  */
    /* JADX WARN: Code duplicated, block: B:328:0x05df  */
    /* JADX WARN: Code duplicated, block: B:331:0x05ef  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    public final void m718j(Canvas canvas, String str, float f, float f4, float f5, boolean z4) {
        Integer num = 983706;
        switch (str.hashCode()) {
            case -2100835548:
                if (!str.equals("QUICK_NOTE")) {
                    num = null;
                } else {
                    num = 983072;
                }
                break;
            case -2031188609:
                if (!str.equals("TOGGLE_TOUCHPAD")) {
                    num = null;
                } else {
                    num = 983171;
                }
                break;
            case -1979405184:
                if (!str.equals("TRIGGER_FLOATPIN")) {
                    num = null;
                } else {
                    num = 983195;
                }
                break;
            case -1877875145:
                if (!str.equals("SWIPE_DOWN_OR_NEXT")) {
                    num = null;
                } else {
                    num = 983878;
                }
                break;
            case -1840644466:
                if (!str.equals("MEDIA_NEXT")) {
                    num = null;
                } else {
                    num = 983442;
                }
                break;
            case -1840572978:
                if (!str.equals("MEDIA_PREV")) {
                    num = null;
                } else {
                    num = 983443;
                }
                break;
            case -1757701583:
                if (!str.equals("TRIGGER_MULTI_FINGER_SWIPE")) {
                    num = null;
                } else {
                    num = 983550;
                }
                break;
            case -1710428988:
                if (!str.equals("TOGGLE_HOTSPOT")) {
                    num = null;
                } else {
                    num = 983746;
                }
                break;
            case -1703471444:
                if (!str.equals("CALMSCREEN_FILTER")) {
                    num = null;
                } else {
                    num = 58796;
                }
                break;
            case -1658244879:
                if (!str.equals("TOGGLE_FLASHLIGHT")) {
                    num = null;
                } else {
                    num = 63343;
                }
                break;
            case -1624202410:
                if (!str.equals("COPY_SCREEN_TEXT")) {
                    num = null;
                } else {
                    num = 63084;
                }
                break;
            case -1624137564:
                if (!str.equals("TRIGGER_FLOATING_APPS")) {
                    num = null;
                } else {
                    num = 62960;
                }
                break;
            case -1605921642:
                if (!str.equals("LAUNCH_APP_BUBBLE")) {
                    num = null;
                } else {
                    num = 62960;
                }
                break;
            case -1572859090:
                if (!str.equals("TRIGGER_BACK")) {
                    num = null;
                } else {
                    num = 62834;
                }
                break;
            case -1572666586:
                if (!str.equals("TRIGGER_HOME")) {
                    num = null;
                } else {
                    num = 63477;
                }
                break;
            case -1558931222:
                if (!str.equals("OPEN_QUICK_SETTINGS")) {
                    num = null;
                } else {
                    num = 983396;
                }
                break;
            case -1356651095:
                if (!str.equals("EMERGENCY_SOS")) {
                    num = null;
                } else {
                    num = 985079;
                }
                break;
            case -1251966967:
                if (!str.equals("TOGGLE_ROTATION")) {
                    num = null;
                } else {
                    num = 983348;
                }
                break;
            case -1233034397:
                if (!str.equals("TOGGLE_BLUETOOTH")) {
                    num = null;
                } else {
                    num = 62916;
                }
                break;
            case -1231558454:
                if (!str.equals("TRIGGER_FLOAT_WEB")) {
                    num = null;
                } else {
                    num = 63551;
                }
                break;
            case -1162275248:
                if (!str.equals("LAUNCH_SELFIE_CAMERA")) {
                    num = null;
                } else {
                    num = 62989;
                }
                break;
            case -1106567887:
                if (!str.equals("LAUNCH_CAMERA")) {
                    num = null;
                } else {
                    num = 983181;
                }
                break;
            case -1085067351:
                if (!str.equals("PREV_RECENT_APP")) {
                    num = null;
                } else {
                    num = 983879;
                }
                break;
            case -1038388132:
                if (!str.equals("TRIGGER_AUDIO_SCREEN")) {
                    num = null;
                } else {
                    num = 57777;
                }
                break;
            case -1000385793:
                if (!str.equals("VOICE_NOTE")) {
                    num = null;
                } else {
                    num = 63677;
                }
                break;
            case -984299096:
                if (!str.equals("MINIMIZE_FLOAT_WIDGET")) {
                    num = null;
                } else {
                    num = 63546;
                }
                break;
            case -940878678:
                if (!str.equals("TRIGGER_SIDE_DECK")) {
                    num = null;
                } else {
                    num = 983693;
                }
                break;
            case -898127694:
                if (!str.equals("TOGGLE_FLOAT_WIDGET")) {
                    num = null;
                } else {
                    num = 983688;
                }
                break;
            case -726325402:
                if (!str.equals("TOGGLE_SIDE_DECK")) {
                    num = null;
                } else {
                    num = 983693;
                }
                break;
            case -721900657:
                if (!str.equals("TRIGGER_CLIPBOARD")) {
                    num = null;
                } else {
                    num = 63087;
                }
                break;
            case -668172075:
                if (!str.equals("SWITCH_AUDIO_OUTPUT")) {
                    num = null;
                }
                break;
            case -514089029:
                if (!str.equals("TRIGGER_TOUCHPAD")) {
                    num = null;
                } else {
                    num = 983171;
                }
                break;
            case -452591987:
                if (!str.equals("OPEN_MOST_USED_APPS")) {
                    num = null;
                } else {
                    num = 63428;
                }
                break;
            case -438784096:
                if (!str.equals("TOGGLE_SILENT")) {
                    num = null;
                } else {
                    num = 983705;
                }
                break;
            case -366076529:
                if (!str.equals("TOGGLE_DND")) {
                    num = null;
                } else {
                    num = 63176;
                }
                break;
            case -366068036:
                if (!str.equals("TOGGLE_MIC")) {
                    num = null;
                } else {
                    num = 63676;
                }
                break;
            case -366067168:
                if (!str.equals("TOGGLE_NFC")) {
                    num = null;
                } else {
                    num = 983043;
                }
                break;
            case -177475113:
                if (!str.equals("AI_TRANSLATE")) {
                    num = null;
                } else {
                    num = 983632;
                }
                break;
            case -114980043:
                if (!str.equals("READ_SCREEN")) {
                    num = null;
                } else {
                    num = 983269;
                }
                break;
            case -68272634:
                if (!str.equals("SWIPE_TO_TOP_OR_PREV")) {
                    num = null;
                } else {
                    num = 983881;
                }
                break;
            case -41460915:
                if (!str.equals("TRIGGER_SPOTLIGHT")) {
                    num = null;
                } else {
                    num = 983357;
                }
                break;
            case -4880828:
                if (!str.equals("TOGGLE_POWER_MENU")) {
                    num = null;
                } else {
                    num = 983224;
                }
                break;
            case 2511358:
                if (!str.equals("REDO")) {
                    num = null;
                } else {
                    num = 983271;
                }
                break;
            case 2609380:
                if (!str.equals("UNDO")) {
                    num = null;
                } else {
                    num = 983649;
                }
                break;
            case 67303276:
                if (!str.equals("OPEN_MAPS")) {
                    num = null;
                } else {
                    num = 63648;
                }
                break;
            case 106487296:
                if (!str.equals("LOCK_SCREEN")) {
                    num = null;
                } else {
                    num = 63624;
                }
                break;
            case 190161534:
                if (!str.equals("TIMER_TRIGGER")) {
                    num = null;
                } else {
                    num = 983612;
                }
                break;
            case 190946327:
                if (!str.equals("OPEN_CALCULATOR")) {
                    num = null;
                } else {
                    num = 62973;
                }
                break;
            case 227102750:
                if (!str.equals("TAKE_SCREENSHOT")) {
                    num = null;
                } else {
                    num = 983351;
                }
                break;
            case 241236070:
                if (!str.equals("MEDIA_PLAY_PAUSE")) {
                    num = null;
                } else {
                    num = 983200;
                }
                break;
            case 288011789:
                if (!str.equals("READ_CLIPBOARD")) {
                    num = null;
                } else {
                    num = 62853;
                }
                break;
            case 335962614:
                if (!str.equals("TOGGLE_AUTO_BRIGHTNESS")) {
                    num = null;
                } else {
                    num = 62952;
                }
                break;
            case 462903711:
                if (!str.equals("OPEN_APP_BUBBLE")) {
                    num = null;
                } else {
                    num = 62960;
                }
                break;
            case 540106638:
                if (!str.equals("OPEN_WALLET")) {
                    num = null;
                } else {
                    num = 985132;
                }
                break;
            case 565305185:
                if (!str.equals("OPEN_RECENT_APPS")) {
                    num = null;
                } else {
                    num = 63352;
                }
                break;
            case 602029253:
                if (!str.equals("TOGGLE_AIRPLANE_MODE")) {
                    num = null;
                } else {
                    num = 62796;
                }
                break;
            case 616482517:
                if (!str.equals("OPEN_QR_SCANNER")) {
                    num = null;
                } else {
                    num = 983244;
                }
                break;
            case 658343392:
                if (!str.equals("VOLUME_UP")) {
                    num = null;
                }
                break;
            case 689377344:
                if (!str.equals("TOGGLE_LOCATION")) {
                    num = null;
                } else {
                    num = 63620;
                }
                break;
            case 776109644:
                if (!str.equals("KEEP_SCREEN_AWAKE")) {
                    num = null;
                } else {
                    num = 983346;
                }
                break;
            case 781672854:
                if (!str.equals("MEDIA_REWIND")) {
                    num = null;
                } else {
                    num = 983214;
                }
                break;
            case 800050478:
                if (!str.equals("CREATE_ALARM")) {
                    num = null;
                } else {
                    num = 62800;
                }
                break;
            case 909493426:
                if (!str.equals("TASKER_TASK")) {
                    num = null;
                } else {
                    num = 983201;
                }
                break;
            case 934235881:
                if (!str.equals("NEXT_RECENT_APP")) {
                    num = null;
                } else {
                    num = 983876;
                }
                break;
            case 950975958:
                if (!str.equals("OPEN_FLOATING_APPS")) {
                    num = null;
                } else {
                    num = 62960;
                }
                break;
            case 978991402:
                if (!str.equals("MEDIA_FORWARD")) {
                    num = null;
                } else {
                    num = 983213;
                }
                break;
            case 1011192647:
                if (!str.equals("TOGGLE_VIBRATION")) {
                    num = null;
                } else {
                    num = 59041;
                }
                break;
            case 1032794997:
                if (!str.equals("LAUNCH_APP")) {
                    num = null;
                } else {
                    num = 983922;
                }
                break;
            case 1077240924:
                if (!str.equals("TOGGLE_SPLIT_SCREEN")) {
                    num = null;
                } else {
                    num = 983479;
                }
                break;
            case 1126473453:
                if (!str.equals("RECORD_VIDEO")) {
                    num = null;
                } else {
                    num = 983678;
                }
                break;
            case 1164861628:
                if (!str.equals("TOGGLE_MOBILE_DATA")) {
                    num = null;
                } else {
                    num = 63739;
                }
                break;
            case 1270909727:
                if (!str.equals("CALL_CONTACT")) {
                    num = null;
                } else {
                    num = 62984;
                }
                break;
            case 1307302567:
                if (!str.equals("VOLUME_DOWN")) {
                    num = null;
                } else {
                    num = 983703;
                }
                break;
            case 1318470916:
                if (!str.equals("STROBE_FLASHLIGHT")) {
                    num = null;
                } else {
                    num = 983713;
                }
                break;
            case 1334167305:
                if (!str.equals("OPEN_ASSISTANT")) {
                    num = null;
                } else {
                    num = 62859;
                }
                break;
            case 1368105948:
                if (!str.equals("CREATE_CALENDAR_EVENT")) {
                    num = null;
                } else {
                    num = 62921;
                }
                break;
            case 1494044543:
                if (!str.equals("TOGGLE_MEDIA_MUTE")) {
                    num = null;
                } else {
                    num = 983704;
                }
                break;
            case 1537090848:
                if (!str.equals("TOGGLE_WIFI")) {
                    num = null;
                } else {
                    num = 983743;
                }
                break;
            case 1547167617:
                if (!str.equals("MAGNIFY")) {
                    num = null;
                } else {
                    num = 983758;
                }
                break;
            case 1894100785:
                if (!str.equals("TOGGLE_OUTDOOR_MODE")) {
                    num = null;
                } else {
                    num = 58416;
                }
                break;
            case 1917042361:
                if (!str.equals("TRIGGER_LIVE_TEXT")) {
                    num = null;
                } else {
                    num = 983582;
                }
                break;
            case 1917104181:
                if (!str.equals("SHARE_LOCATION")) {
                    num = null;
                } else {
                    num = 983401;
                }
                break;
            case 2038741987:
                if (!str.equals("EXPAND_NOTIFICATIONS")) {
                    num = null;
                } else {
                    num = 983082;
                }
                break;
            case 2089250556:
                if (!str.equals("OPEN_FLOAT_WEB")) {
                    num = null;
                } else {
                    num = 63551;
                }
                break;
            default:
                num = null;
                break;
        }
        float f6 = this.f1529i;
        Typeface typeface = this.f1559x;
        if (typeface == null || num == null) {
            int iM710a = m710a(z4);
            Paint paint = this.f1551t;
            paint.setColor(iM710a);
            canvas.drawCircle(f, f4, 4.5f * f6 * f5, paint);
            return;
        }
        Paint paint2 = this.f1557w;
        paint2.setTypeface(typeface);
        paint2.setTextSize(23.0f * f6 * f5);
        paint2.setColor(m710a(z4));
        LinkedHashMap linkedHashMap = this.f1536l0;
        Object obj = linkedHashMap.get(num);
        if (obj == null) {
            char[] chars = Character.toChars(num.intValue());
            AbstractC3284h.m5897d(chars, "toChars(...)");
            String str2 = new String(chars);
            linkedHashMap.put(num, str2);
            obj = str2;
        }
        canvas.drawText((String) obj, f, f4 - ((paint2.descent() + paint2.ascent()) / 2.0f), paint2);
    }

    /* JADX INFO: renamed from: k */
    public final void m719k(boolean z4) {
        C0340q c0340q = this.f1503F0;
        c0340q.m795g();
        WindowManager.LayoutParams layoutParams = c0340q.f1656g;
        if (layoutParams == null) {
            return;
        }
        C2239f c2239fM797i = c0340q.m797i();
        Object obj = c2239fM797i.f7684j;
        Object obj2 = c2239fM797i.f7683i;
        this.f1519V = m732y();
        this.f1518U = 0;
        this.f1540n0 = m728u(0);
        this.f1524d0.set(layoutParams.x, layoutParams.y);
        float f = layoutParams.x;
        float f4 = this.f1535l / 2.0f;
        float f5 = f + f4;
        float f6 = f4 + layoutParams.y;
        PointF pointF = this.f1522b0;
        pointF.set(f5, f6);
        C2239f c2239fM790b = c0340q.m790b();
        int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
        int iIntValue2 = ((Number) c2239fM790b.f7684j).intValue();
        float f7 = this.f1529i;
        float f8 = (16.0f * f7) + this.f1541o;
        if (!AbstractC3284h.m5894a(this.f1538m0, "Rings") || this.f1519V <= 1) {
            float fMin = Math.min(this.f1537m, Math.min((((Number) obj2).floatValue() / 2.0f) - f8, ((((((Number) obj).intValue() - iIntValue) - iIntValue2) / 2.0f) - f8) - (8.0f * f7)));
            float f9 = 72.0f * f7;
            if (fMin < f9) {
                fMin = f9;
            }
            this.f1539n = fMin;
        } else {
            this.f1539n = AbstractC3457a.m6058o(this.f1537m, 80.0f * f7, 200.0f * f7);
        }
        int i4 = this.f1519V;
        float f10 = this.f1539n;
        Number number = (Number) obj2;
        number.intValue();
        Number number2 = (Number) obj;
        number2.intValue();
        float fM722n = m722n(f10, i4) + f8;
        float fMin2 = Math.min(fM722n, number.floatValue() / 2.0f);
        float fMax = Math.max(fMin2, number.floatValue() - fM722n);
        float fMin3 = Math.min(iIntValue + fM722n, number2.floatValue() / 2.0f);
        this.f1523c0.set(AbstractC3457a.m6058o(pointF.x, fMin2, fMax), AbstractC3457a.m6058o(pointF.y, fMin3, Math.max(fMin3, (number2.floatValue() - fM722n) - iIntValue2)));
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.x = 0;
        layoutParams.y = 0;
        this.f1561y = true;
        this.f1563z = true;
        this.f1492A = false;
        m709F(layoutParams);
        if (!z4) {
            m723o(15L, 70);
        }
        ValueAnimator valueAnimator = this.f1500E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setAlpha(1.0f);
        ValueAnimator valueAnimator2 = this.f1498D;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(m712c(650L, 480L, 340L));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C0290g(this, 1));
        valueAnimatorOfFloat.addListener(new C0325n(0, this));
        valueAnimatorOfFloat.start();
        this.f1498D = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: l */
    public final int m720l(float f, float f4) {
        boolean z4 = this.f1492A;
        PathInterpolator pathInterpolator = this.f1547r;
        float interpolation = z4 ? this.f1549s.getInterpolation(this.f1496C) : pathInterpolator.getInterpolation(this.f1496C);
        PointF pointF = this.f1522b0;
        float f5 = pointF.x;
        PointF pointF2 = this.f1523c0;
        float fM704t = m704t(f5, pointF2.x, interpolation);
        float fM704t2 = m704t(pointF.y, pointF2.y, interpolation);
        C2239f c2239fM797i = this.f1503F0.m797i();
        Object obj = c2239fM797i.f7684j;
        Object obj2 = c2239fM797i.f7683i;
        boolean z5 = this.f1511N;
        float f6 = this.f1541o;
        float f7 = 1.0f;
        float f8 = 0.0f;
        if (!z5) {
            Iterator it = AbstractC2350m.m4587p(this.f1540n0).iterator();
            int i4 = -1;
            float f9 = Float.MAX_VALUE;
            while (((C0043c) it).f112k) {
                int iNextInt = ((C0043c) it).nextInt();
                int i5 = this.f1519V;
                float f10 = this.f1539n;
                ((Number) obj2).intValue();
                ((Number) obj).intValue();
                C2239f c2239fM721m = m721m(f10, iNextInt, i5);
                double dDoubleValue = ((Number) c2239fM721m.f7683i).doubleValue();
                float fFloatValue = ((Number) c2239fM721m.f7684j).floatValue();
                float f11 = interpolation;
                float interpolation2 = this.f1492A ? f11 : pathInterpolator.getInterpolation(AbstractC3457a.m6058o((this.f1496C - (iNextInt * 0.018f)) / 0.88f, 0.0f, 1.0f));
                Iterator it2 = it;
                float fHypot = (float) Math.hypot(f - AbstractC0025a.m39a((float) Math.cos(dDoubleValue), fFloatValue, interpolation2, fM704t), f4 - AbstractC0025a.m39a((float) Math.sin(dDoubleValue), fFloatValue, interpolation2, fM704t2));
                if (fHypot <= ((!AbstractC3284h.m5894a(this.f1538m0, "Rings") || this.f1519V <= 1) ? 1.0f : 0.76f) * f6 * 1.35f && fHypot < f9) {
                    f9 = fHypot;
                    i4 = iNextInt;
                }
                it = it2;
                interpolation = f11;
            }
            return i4;
        }
        if (((float) Math.hypot(f - fM704t, f4 - fM704t2)) < f6 * 0.72f) {
            return -1;
        }
        Iterator it3 = AbstractC2350m.m4587p(this.f1540n0).iterator();
        int i6 = -1;
        float f12 = Float.MAX_VALUE;
        while (((C0043c) it3).f112k) {
            int iNextInt2 = ((C0043c) it3).nextInt();
            int i7 = this.f1519V;
            float f13 = this.f1539n;
            ((Number) obj2).intValue();
            ((Number) obj).intValue();
            C2239f c2239fM721m2 = m721m(f13, iNextInt2, i7);
            double dDoubleValue2 = ((Number) c2239fM721m2.f7683i).doubleValue();
            float fFloatValue2 = ((Number) c2239fM721m2.f7684j).floatValue();
            float interpolation3 = this.f1492A ? interpolation : pathInterpolator.getInterpolation(AbstractC3457a.m6058o((this.f1496C - (iNextInt2 * 0.018f)) / 0.88f, f8, f7));
            Object obj3 = obj2;
            Object obj4 = obj;
            float fHypot2 = (float) Math.hypot(f - AbstractC0025a.m39a((float) Math.cos(dDoubleValue2), fFloatValue2, interpolation3, fM704t), f4 - AbstractC0025a.m39a((float) Math.sin(dDoubleValue2), fFloatValue2, interpolation3, fM704t2));
            if (fHypot2 < f12) {
                f12 = fHypot2;
                i6 = iNextInt2;
            }
            obj = obj4;
            obj2 = obj3;
            f7 = 1.0f;
            f8 = 0.0f;
        }
        return i6;
    }

    /* JADX INFO: renamed from: m */
    public final C2239f m721m(float f, int i4, int i5) {
        if (!AbstractC3284h.m5894a(this.f1538m0, "Rings") || i5 <= 1) {
            return new C2239f(Double.valueOf((((double) (i4 % 6)) * 1.0471975511965976d) - 1.5707963267948966d), Float.valueOf(f * (i5 <= 1 ? 0.7f : 0.86f)));
        }
        float f4 = 0.46875f * f;
        float f5 = f * 0.8125f;
        int i6 = i4 % 6;
        if (i4 / 6 == 0) {
            return new C2239f(Double.valueOf((((double) i6) * 1.0471975511965976d) - 1.5707963267948966d), Float.valueOf(f4));
        }
        int i7 = i4 - 6;
        return new C2239f(Double.valueOf(i5 >= 3 ? (((double) i7) * 0.5235987755982988d) - 1.5707963267948966d : (((double) i7) * 1.0471975511965976d) - 1.0471975511965979d), Float.valueOf(f5));
    }

    /* JADX INFO: renamed from: n */
    public final float m722n(float f, int i4) {
        if (!AbstractC3284h.m5894a(this.f1538m0, "Rings") || i4 <= 1) {
            return f * (i4 <= 1 ? 0.7f : 0.86f);
        }
        return f * 0.8125f;
    }

    /* JADX INFO: renamed from: o */
    public final void m723o(long j4, int i4) {
        Vibrator defaultVibrator;
        if (this.f1503F0.f1653d.getBoolean("feature_config_action_orb_haptics", true)) {
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    Object systemService = getContext().getSystemService("vibrator_manager");
                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                    defaultVibrator = AbstractC0100a.m187b(systemService).getDefaultVibrator();
                } else {
                    Object systemService2 = getContext().getSystemService("vibrator");
                    AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                    defaultVibrator = (Vibrator) systemService2;
                }
                AbstractC3284h.m5895b(defaultVibrator);
                defaultVibrator.vibrate(VibrationEffect.createOneShot(j4, AbstractC3457a.m6059p(i4, 1, 255)));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:149:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:180:0x0692  */
    /* JADX WARN: Code duplicated, block: B:182:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:184:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:188:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:190:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:191:0x0727  */
    /* JADX WARN: Code duplicated, block: B:192:0x0730  */
    /* JADX WARN: Code duplicated, block: B:81:0x03a5  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f4;
        Path path;
        float f5;
        float fM2674x;
        C0335p c0335p;
        float f6;
        float f7;
        Paint paint;
        Canvas canvas2;
        Object obj;
        int i4;
        int iM6059p;
        Paint paint2;
        int iM6059p2;
        Canvas canvas3;
        C0335p c0335p2;
        float f8;
        float f9;
        float f10;
        int i5;
        int i6;
        int iM6059p3;
        float interpolation;
        float f11;
        List list;
        Canvas canvas4;
        float f12;
        ArrayList arrayList;
        float fM6058o;
        float fM6058o2;
        AbstractC3284h.m5898e(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f1561y && !this.f1563z) {
            int width = getWidth();
            int i7 = this.f1535l;
            float width2 = (width > i7 * 2 ? i7 : getWidth()) / 2.0f;
            int height = getHeight();
            int i8 = this.f1535l;
            m716h(canvas, width2, (height > i8 * 2 ? i8 : getHeight()) / 2.0f, 1.0f);
            return;
        }
        boolean z4 = this.f1492A;
        PathInterpolator pathInterpolator = this.f1547r;
        float interpolation2 = z4 ? this.f1549s.getInterpolation(this.f1496C) : pathInterpolator.getInterpolation(this.f1496C);
        int iArgb = Color.argb((int) (168.0f * interpolation2 * this.f1548r0), 0, 0, 0);
        Paint paint3 = this.f1551t;
        paint3.setColor(iArgb);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint3);
        Paint paint4 = paint3;
        PointF pointF = this.f1522b0;
        float f13 = pointF.x;
        PointF pointF2 = this.f1523c0;
        float fM704t = m704t(f13, pointF2.x, interpolation2);
        float fM704t2 = m704t(pointF.y, pointF2.y, interpolation2);
        float f14 = this.f1529i;
        if (interpolation2 > 0.01f) {
            C0340q c0340q = this.f1503F0;
            C2239f c2239fM797i = c0340q.m797i();
            f = 2.0f;
            SharedPreferences sharedPreferences = c0340q.f1653d;
            Object obj2 = c2239fM797i.f7684j;
            Object obj3 = c2239fM797i.f7683i;
            boolean zM726r = m726r();
            float f15 = this.f1541o;
            RectF rectF = this.f1532j0;
            if (zM726r) {
                int size = this.f1540n0.size();
                int i9 = this.f1510M;
                if (i9 < 0 || i9 >= size) {
                    iM6059p2 = -1;
                } else {
                    int i10 = this.f1519V;
                    float f16 = this.f1539n;
                    ((Number) obj3).intValue();
                    ((Number) obj2).intValue();
                    iM6059p2 = AbstractC3457a.m6059p((int) (((((((Math.toDegrees(((Number) m721m(f16, i9, i10).f7683i).doubleValue()) % 360.0d) + 360.0d) % 360.0d) - 240.0d) + 360.0d) % 360.0d) / 60.0d), 0, 5);
                }
                if (iM6059p2 >= 0) {
                    int i11 = this.f1519V;
                    float f17 = this.f1539n;
                    ((Number) obj3).intValue();
                    ((Number) obj2).intValue();
                    float fM722n = (18.0f * f14) + m722n(f17, i11) + f15;
                    rectF.set(fM704t - fM722n, fM704t2 - fM722n, fM704t + fM722n, fM722n + fM704t2);
                    paint4.setColor(m702G(Color.rgb(173, 198, 255), AbstractC3457a.m6059p((int) (65.0f * interpolation2 * this.f1548r0), 0, 110)));
                    paint4.setShader(null);
                    canvas.drawArc(rectF, (iM6059p2 * 60.0f) - 120.0f, 60.0f, true, paint4);
                    paint4 = paint4;
                }
            } else {
                Canvas canvas5 = canvas;
                boolean z5 = AbstractC3284h.m5894a(this.f1538m0, "Rings") && this.f1519V > 1;
                String string = sharedPreferences.getString("feature_config_action_orb_menu_color", "Graphite");
                boolean zContains = AbstractC2361x.m4629p("Cyberpunk", "Solar flare", "Emerald aura", "Nebula violet", "Aurora", "Synthwave", "Crimson velocity", "Crimson", "Deep abyss", "Abyss", "Acid lime", "Vaporwave", "Pearl glow", "Gold rush", "Arctic breeze", "Rose velvet").contains(string != null ? string : "Graphite");
                if (AbstractC3284h.m5894a(this.f1538m0, "Rings")) {
                    int i12 = this.f1519V;
                }
                float f18 = (0.24f * interpolation2) + 0.76f;
                int iM708E = m708E();
                f4 = interpolation2;
                int iM731x = m731x();
                boolean z6 = z5;
                int iM6059p4 = AbstractC3457a.m6059p((int) (this.f1548r0 * 255.0f * f4), 0, 255);
                Path path2 = this.f1525e0;
                Paint paint5 = this.f1553u;
                if (z6) {
                    float f19 = this.f1539n;
                    float f20 = f19 * f18;
                    m701D(path2, this.f1544p0, fM704t, fM704t2, f20, -90.0f, true);
                    String str = this.f1544p0;
                    Path path3 = this.f1526f0;
                    m701D(path3, str, fM704t, fM704t2, f19 * 0.625f * f18, -90.0f, true);
                    int iM6059p5 = AbstractC3457a.m6059p((int) (iM6059p4 * 0.88f), 0, 255);
                    Paint paint6 = paint4;
                    m713d(paint6, fM704t, fM704t2, f20, iM6059p5);
                    canvas5.drawPath(path2, paint6);
                    paint6.setShader(null);
                    paint6.setColorFilter(null);
                    paint6.setAlpha(255);
                    if (zContains) {
                        paint2 = paint5;
                        paint2.setStrokeWidth(1.0f * f14);
                        paint2.setColor(m702G(iM708E, (int) (f4 * 55.0f * this.f1548r0)));
                        canvas5.drawPath(path2, paint2);
                        paint6 = paint6;
                    } else {
                        paint2 = paint5;
                    }
                    m713d(paint6, fM704t, fM704t2, f20, iM6059p4);
                    Paint paint7 = paint6;
                    canvas5.drawPath(path3, paint7);
                    paint7.setShader(null);
                    paint7.setColorFilter(null);
                    paint7.setAlpha(255);
                    if (zContains) {
                        paint2.setStrokeWidth(1.4f * f14);
                        paint2.setColor(m702G(iM708E, (int) (f4 * 95.0f * this.f1548r0)));
                        canvas5.drawPath(path3, paint2);
                    }
                    f7 = fM704t2;
                    f6 = fM704t;
                    fM2674x = f20;
                    obj = "Rings";
                    path = path2;
                    f5 = f14;
                    c0335p = this;
                    canvas2 = canvas5;
                    paint = paint7;
                } else {
                    path = path2;
                    f5 = f14;
                    fM2674x = AbstractC1489d.m2674x(18.0f, f14, (this.f1539n * 0.86f) + f15, f18);
                    m701D(path, this.f1544p0, fM704t, fM704t2, fM2674x, (6.0f * f4) - 90.0f, true);
                    Object obj4 = "Rings";
                    m713d(paint4, fM704t, fM704t2, fM2674x, iM6059p4);
                    c0335p = this;
                    Paint paint8 = paint4;
                    f6 = fM704t;
                    f7 = fM704t2;
                    canvas5.drawPath(path, paint8);
                    paint8.setShader(null);
                    paint8.setColorFilter(null);
                    paint8.setAlpha(255);
                    if (c0335p.f1552t0 == null) {
                        paint = paint8;
                        canvas2 = canvas5;
                        obj = obj4;
                    } else {
                        int i13 = c0340q.f1662m;
                        String strM46h = i13 > 1 ? AbstractC0025a.m46h(i13, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_";
                        String string2 = c0335p.f1493A0;
                        if (string2 == null && (string2 = sharedPreferences.getString(AbstractC0025a.m47i(strM46h, "image_effect"), sharedPreferences.getString("feature_config_action_orb_image_effect", "clean"))) == null) {
                            string2 = "clean";
                        }
                        Float f21 = c0335p.f1495B0;
                        float fFloatValue = f21 != null ? f21.floatValue() : c0335p.m706B(AbstractC0025a.m47i(strM46h, "image_effect_intensity"), c0335p.m706B("feature_config_action_orb_image_effect_intensity", 100.0f));
                        RectF rectF2 = new RectF(f6 - fM2674x, f7 - fM2674x, f6 + fM2674x, f7 + fM2674x);
                        float f22 = c0335p.f1548r0 * f4;
                        float fM6058o3 = AbstractC3457a.m6058o(fFloatValue / 100.0f, 0.0f, 1.0f);
                        if (fM6058o3 <= 0.0f) {
                            paint = paint8;
                            canvas2 = canvas5;
                            obj = obj4;
                        } else {
                            int iSave = canvas5.save();
                            canvas5.clipPath(path);
                            Paint paint9 = new Paint(1);
                            switch (string2.hashCode()) {
                                case -143044020:
                                    paint = paint8;
                                    canvas2 = canvas5;
                                    obj = obj4;
                                    i4 = iSave;
                                    if (string2.equals("pixelate")) {
                                        paint9.setStyle(Paint.Style.STROKE);
                                        paint9.setStrokeWidth(1.2f * f5);
                                        paint9.setColor(Color.argb((int) (fM6058o3 * 60.0f * f22), 0, 0, 0));
                                        float f23 = 14.0f * f5;
                                        float f24 = rectF2.left;
                                        while (f24 < rectF2.right) {
                                            canvas2.drawLine(f24, rectF2.top, f24, rectF2.bottom, paint9);
                                            f24 += f23;
                                            canvas2 = canvas;
                                        }
                                        for (float f25 = rectF2.top; f25 < rectF2.bottom; f25 += f23) {
                                            canvas.drawLine(rectF2.left, f25, rectF2.right, f25, paint9);
                                        }
                                        canvas2 = canvas;
                                    }
                                    break;
                                case -53094363:
                                    paint = paint8;
                                    canvas2 = canvas5;
                                    obj = obj4;
                                    i4 = iSave;
                                    if (string2.equals("halftone")) {
                                        paint9.setStyle(Paint.Style.FILL);
                                        paint9.setColor(Color.argb((int) (fM6058o3 * 100.0f * f22), 0, 0, 0));
                                        float f26 = 12.0f * f5;
                                        float f27 = f26 / 2.0f;
                                        float f28 = rectF2.top + f27;
                                        int i14 = 0;
                                        while (f28 < rectF2.bottom) {
                                            float f29 = f26;
                                            for (float f30 = rectF2.left + (i14 % 2 == 0 ? 0.0f : f27) + f27; f30 < rectF2.right; f30 += f29) {
                                                canvas2.drawCircle(f30, f28, 2.2f * f5 * fM6058o3, paint9);
                                            }
                                            f28 += f29;
                                            i14++;
                                            f26 = f29;
                                        }
                                    }
                                    break;
                                case 98436988:
                                    paint = paint8;
                                    canvas2 = canvas5;
                                    i4 = iSave;
                                    if (string2.equals("glass")) {
                                        paint9.setStyle(Paint.Style.FILL);
                                        float f31 = 14.0f * f5;
                                        float f32 = rectF2.left;
                                        while (f32 < rectF2.right) {
                                            float f33 = f22;
                                            float f34 = f32 + f31;
                                            Object obj5 = obj4;
                                            RectF rectF3 = new RectF(f32, rectF2.top, f34, rectF2.bottom);
                                            int i15 = (int) (35.0f * fM6058o3 * f33);
                                            paint9.setShader(new LinearGradient(rectF3.left, 0.0f, rectF3.right, 0.0f, new int[]{Color.argb(i15, 255, 255, 255), Color.argb((int) (fM6058o3 * 55.0f * f33), 0, 0, 0), Color.argb(i15, 255, 255, 255)}, (float[]) null, Shader.TileMode.CLAMP));
                                            canvas2.drawRect(rectF3, paint9);
                                            f32 = f34;
                                            f22 = f33;
                                            obj4 = obj5;
                                        }
                                    }
                                    obj = obj4;
                                    break;
                                case 694303607:
                                    paint = paint8;
                                    canvas2 = canvas5;
                                    i4 = iSave;
                                    if (string2.equals("dot_matrix")) {
                                        paint9.setStyle(Paint.Style.FILL);
                                        paint9.setColor(Color.argb((int) (95.0f * fM6058o3 * f22), 0, 0, 0));
                                        float f35 = 10.0f * f5;
                                        float f36 = rectF2.top + (f35 / 2.0f);
                                        while (f36 < rectF2.bottom) {
                                            float f37 = f35;
                                            for (float f38 = rectF2.left + r4; f38 < rectF2.right; f38 += f37) {
                                                canvas2.drawCircle(f38, f36, 1.8f * f5 * fM6058o3, paint9);
                                            }
                                            f36 += f37;
                                            f35 = f37;
                                        }
                                    }
                                    obj = obj4;
                                    break;
                                case 1666505986:
                                    if (string2.equals("mono_dither")) {
                                        paint9.setStyle(Paint.Style.FILL);
                                        paint9.setColor(Color.argb((int) (fM6058o3 * 110.0f * f22), 0, 0, 0));
                                        float f39 = 8.0f * f5;
                                        float f40 = 3.0f * f5;
                                        float f41 = f40 + rectF2.top;
                                        int i16 = 0;
                                        while (f41 < rectF2.bottom) {
                                            float f42 = rectF2.left + (i16 % 2 == 0 ? 0.0f : 4.0f * f5) + f40;
                                            while (f42 < rectF2.right) {
                                                float f43 = 2.0f * f5;
                                                float f44 = f39;
                                                Paint paint10 = paint8;
                                                Canvas canvas6 = canvas5;
                                                canvas6.drawRect(f42, f41, f43 + f42, f43 + f41, paint9);
                                                f42 += f44;
                                                iSave = iSave;
                                                canvas5 = canvas6;
                                                paint8 = paint10;
                                                f39 = f44;
                                            }
                                            float f45 = f39;
                                            f41 += f45;
                                            i16++;
                                            canvas5 = canvas5;
                                            paint8 = paint8;
                                            f39 = f45;
                                        }
                                        paint = paint8;
                                        canvas2 = canvas5;
                                        i4 = iSave;
                                        obj = obj4;
                                    } else {
                                        paint = paint8;
                                        canvas2 = canvas5;
                                        obj = obj4;
                                        i4 = iSave;
                                    }
                                    break;
                                case 2011742320:
                                    if (string2.equals("duotone")) {
                                        paint9.setStyle(Paint.Style.FILL);
                                        paint9.setColor(Color.argb((int) (fM6058o3 * 95.0f * f22), 173, 198, 255));
                                        canvas5.drawRect(rectF2, paint9);
                                    }
                                    paint = paint8;
                                    canvas2 = canvas5;
                                    obj = obj4;
                                    i4 = iSave;
                                    break;
                                default:
                                    paint = paint8;
                                    canvas2 = canvas5;
                                    obj = obj4;
                                    i4 = iSave;
                                    break;
                            }
                            canvas2.restoreToCount(i4);
                        }
                    }
                    if (zContains) {
                        paint5.setStrokeWidth(1.2f * f5);
                        paint5.setColor(m702G(iM708E, (int) (75.0f * f4 * c0335p.f1548r0)));
                        canvas2.drawPath(path, paint5);
                    }
                }
                if (c0335p.f1552t0 == null) {
                    RectF rectF4 = rectF;
                    rectF4.set(f6 - fM2674x, f7 - fM2674x, f6 + fM2674x, f7 + fM2674x);
                    canvas2.save();
                    canvas2.clipPath(path);
                    int size2 = c0335p.f1540n0.size();
                    int i17 = c0335p.f1510M;
                    if (i17 < 0 || i17 >= size2) {
                        iM6059p = -1;
                    } else {
                        int i18 = c0335p.f1519V;
                        float f46 = c0335p.f1539n;
                        ((Number) obj3).intValue();
                        ((Number) obj2).intValue();
                        iM6059p = AbstractC3457a.m6059p((int) (((((((Math.toDegrees(((Number) c0335p.m721m(f46, i17, i18).f7683i).doubleValue()) % 360.0d) + 360.0d) % 360.0d) - 240.0d) + 360.0d) % 360.0d) / 60.0d), 0, 5);
                    }
                    int i19 = 0;
                    while (i19 < 6) {
                        boolean z7 = iM6059p == i19;
                        paint.setColor(m702G(m703e(z7 ? 0.32f : i19 % 2 == 0 ? 0.055f : 0.018f, iM731x, Color.rgb(173, 198, 255)), AbstractC3457a.m6059p((int) ((z7 ? 190.0f : 115.0f) * f4 * c0335p.f1548r0), 0, 210)));
                        RectF rectF5 = rectF4;
                        canvas2.drawArc(rectF5, (i19 * 60.0f) - 120.0f, 60.0f, true, paint);
                        i19++;
                        canvas2 = canvas;
                        rectF4 = rectF5;
                    }
                    canvas.restore();
                }
            }
            if (c0335p.f1515R) {
                interpolation = pathInterpolator.getInterpolation(c0335p.f1516S);
                f11 = c0335p.f1539n * 2.1f;
                list = c0335p.f1520W;
                if (list != null) {
                    fM6058o2 = AbstractC3457a.m6058o(1.0f - interpolation, 0.0f, 1.0f);
                    if (fM6058o2 > 0.01f) {
                        int iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, c0335p.getWidth(), c0335p.getHeight(), (int) (255 * fM6058o2));
                        float f47 = f7;
                        c0335p.m717i(canvas, list, f6, f47, f4, (-c0335p.f1517T) * f11 * interpolation);
                        canvas4 = canvas;
                        f12 = f47;
                        canvas4.restoreToCount(iSaveLayerAlpha);
                    } else {
                        canvas4 = canvas;
                        f12 = f7;
                    }
                } else {
                    canvas4 = canvas;
                    f12 = f7;
                }
                arrayList = c0335p.f1521a0;
                if (arrayList != null) {
                    fM6058o = AbstractC3457a.m6058o(interpolation, 0.0f, 1.0f);
                    if (fM6058o > 0.01f) {
                        int iSaveLayerAlpha2 = canvas4.saveLayerAlpha(0.0f, 0.0f, c0335p.getWidth(), c0335p.getHeight(), (int) (255 * fM6058o));
                        canvas3 = canvas;
                        c0335p2 = c0335p;
                        float f48 = f12;
                        float f49 = f6;
                        f9 = f4;
                        c0335p2.m717i(canvas3, arrayList, f49, f48, f9, (1.0f - interpolation) * c0335p.f1517T * f11);
                        f10 = f49;
                        f8 = f48;
                        canvas3.restoreToCount(iSaveLayerAlpha2);
                    } else {
                        canvas3 = canvas4;
                        c0335p2 = c0335p;
                        f8 = f12;
                        f10 = f6;
                        f9 = f4;
                    }
                } else {
                    canvas3 = canvas4;
                    c0335p2 = c0335p;
                    f8 = f12;
                    f10 = f6;
                    f9 = f4;
                }
            } else {
                canvas3 = canvas;
                c0335p2 = c0335p;
                float f50 = f6;
                f8 = f7;
                f9 = f4;
                c0335p2.m717i(canvas3, c0335p2.f1540n0, f50, f8, f9, 0.0f);
                f10 = f50;
            }
            c0335p2.m716h(canvas3, f10, f8, (f9 * 0.16f) + 0.84f);
            if (!AbstractC3284h.m5894a(c0335p2.f1538m0, obj) || (i5 = c0335p2.f1519V) <= 1 || f9 <= 0.05f) {
                return;
            }
            if (!c0335p2.f1515R || c0335p2.f1516S < 0.5f) {
                i6 = 0;
                iM6059p3 = c0335p2.f1518U;
            } else {
                i6 = 0;
                iM6059p3 = AbstractC3457a.m6059p(c0335p2.f1518U + c0335p2.f1517T, 0, i5 - 1);
            }
            float f51 = 9.0f * f5;
            int i20 = c0335p2.f1519V;
            float f52 = f10 - (((i20 - 1) * f51) / f);
            float f53 = (c0335p2.f1531j * 0.67f) + f8;
            int i21 = i6;
            while (i21 < i20) {
                paint.setColor(i21 == iM6059p3 ? m702G(Color.rgb(194, 211, 255), (int) (f9 * 235.0f)) : m702G(-1, (int) (f9 * 72.0f)));
                canvas3.drawCircle((i21 * f51) + f52, f53, (i21 == iM6059p3 ? 2.2f : 1.55f) * f5, paint);
                i21++;
            }
            return;
        }
        f = 2.0f;
        f4 = interpolation2;
        obj = "Rings";
        f5 = f14;
        f6 = fM704t;
        f7 = fM704t2;
        c0335p = this;
        paint = paint4;
        if (c0335p.f1515R) {
            interpolation = pathInterpolator.getInterpolation(c0335p.f1516S);
            f11 = c0335p.f1539n * 2.1f;
            list = c0335p.f1520W;
            if (list != null) {
                fM6058o2 = AbstractC3457a.m6058o(1.0f - interpolation, 0.0f, 1.0f);
                if (fM6058o2 > 0.01f) {
                    int iSaveLayerAlpha3 = canvas.saveLayerAlpha(0.0f, 0.0f, c0335p.getWidth(), c0335p.getHeight(), (int) (255 * fM6058o2));
                    float f410 = f7;
                    c0335p.m717i(canvas, list, f6, f410, f4, (-c0335p.f1517T) * f11 * interpolation);
                    canvas4 = canvas;
                    f12 = f410;
                    canvas4.restoreToCount(iSaveLayerAlpha3);
                } else {
                    canvas4 = canvas;
                    f12 = f7;
                }
            } else {
                canvas4 = canvas;
                f12 = f7;
            }
            arrayList = c0335p.f1521a0;
            if (arrayList != null) {
                fM6058o = AbstractC3457a.m6058o(interpolation, 0.0f, 1.0f);
                if (fM6058o > 0.01f) {
                    int iSaveLayerAlpha4 = canvas4.saveLayerAlpha(0.0f, 0.0f, c0335p.getWidth(), c0335p.getHeight(), (int) (255 * fM6058o));
                    canvas3 = canvas;
                    c0335p2 = c0335p;
                    float f411 = f12;
                    float f412 = f6;
                    f9 = f4;
                    c0335p2.m717i(canvas3, arrayList, f412, f411, f9, (1.0f - interpolation) * c0335p.f1517T * f11);
                    f10 = f412;
                    f8 = f411;
                    canvas3.restoreToCount(iSaveLayerAlpha4);
                } else {
                    canvas3 = canvas4;
                    c0335p2 = c0335p;
                    f8 = f12;
                    f10 = f6;
                    f9 = f4;
                }
            } else {
                canvas3 = canvas4;
                c0335p2 = c0335p;
                f8 = f12;
                f10 = f6;
                f9 = f4;
            }
        } else {
            canvas3 = canvas;
            c0335p2 = c0335p;
            float f54 = f6;
            f8 = f7;
            f9 = f4;
            c0335p2.m717i(canvas3, c0335p2.f1540n0, f54, f8, f9, 0.0f);
            f10 = f54;
        }
        c0335p2.m716h(canvas3, f10, f8, (f9 * 0.16f) + 0.84f);
        if (AbstractC3284h.m5894a(c0335p2.f1538m0, obj)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0144  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int iM720l;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        VelocityTracker velocityTracker3;
        float xVelocity;
        VelocityTracker velocityTracker4;
        float yVelocity;
        VelocityTracker velocityTracker5;
        WindowManager.LayoutParams layoutParams;
        AbstractC3284h.m5898e(motionEvent, "event");
        int i4 = 0;
        if (!this.f1494B) {
            C0340q c0340q = this.f1503F0;
            Intent intent = null;
            if (!c0340q.m793e()) {
                m711b(1.0f);
                boolean z4 = this.f1561y;
                float f = this.f1543p;
                if (z4 || this.f1563z) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked == 3) {
                                    this.f1510M = -1;
                                    if (!this.f1514Q && !this.f1515R) {
                                        this.f1511N = false;
                                        invalidate();
                                        return true;
                                    }
                                    this.f1514Q = false;
                                    this.f1511N = false;
                                    invalidate();
                                    return true;
                                }
                            } else if (!this.f1515R) {
                                float rawX = motionEvent.getRawX() - this.f1512O;
                                float rawY = motionEvent.getRawY() - this.f1513P;
                                if (this.f1519V > 1 && AbstractC3284h.m5894a(this.f1538m0, "Pages") && !this.f1514Q && Math.abs(rawX) > f * 2.0f && Math.abs(rawX) > Math.abs(rawY) * 1.2f) {
                                    this.f1514Q = true;
                                    this.f1511N = false;
                                    this.f1510M = -1;
                                    m723o(8L, 35);
                                    invalidate();
                                }
                                if (!this.f1514Q && (iM720l = m720l(motionEvent.getRawX(), motionEvent.getRawY())) != this.f1510M) {
                                    this.f1510M = iM720l;
                                    if (iM720l >= 0) {
                                        m723o(10L, 45);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        } else {
                            if (this.f1514Q) {
                                float rawX2 = motionEvent.getRawX() - this.f1512O;
                                this.f1514Q = false;
                                this.f1511N = false;
                                this.f1510M = -1;
                                if (Math.abs(rawX2) < 44.0f * this.f1529i) {
                                    invalidate();
                                    return true;
                                }
                                int i5 = rawX2 < 0.0f ? 1 : -1;
                                int i6 = this.f1518U + i5;
                                if (i5 == 0 || i6 < 0 || i6 >= this.f1519V || this.f1515R) {
                                    invalidate();
                                    return true;
                                }
                                ValueAnimator valueAnimator = this.f1502F;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                this.f1515R = true;
                                this.f1517T = i5;
                                this.f1516S = 0.0f;
                                this.f1520W = this.f1540n0;
                                this.f1521a0 = m730w(i6);
                                this.f1510M = -1;
                                m723o(12L, 55);
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(m712c(390L, 310L, 240L));
                                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                valueAnimatorOfFloat.addUpdateListener(new C0290g(this, 3));
                                valueAnimatorOfFloat.addListener(new C0310k(this, i6));
                                valueAnimatorOfFloat.start();
                                this.f1502F = valueAnimatorOfFloat;
                                return true;
                            }
                            if (!this.f1515R) {
                                int iM720l2 = m720l(motionEvent.getRawX(), motionEvent.getRawY());
                                this.f1511N = false;
                                if (iM720l2 >= 0) {
                                    C0285f c0285f = (C0285f) this.f1540n0.get(iM720l2);
                                    m723o(18L, 90);
                                    m714f(new C0295h(c0285f, c0340q, this, i4));
                                } else {
                                    m714f(null);
                                }
                                this.f1510M = -1;
                                return true;
                            }
                        }
                    } else if (!this.f1515R) {
                        this.f1511N = false;
                        this.f1514Q = false;
                        this.f1512O = motionEvent.getRawX();
                        this.f1513P = motionEvent.getRawY();
                        int iM720l3 = m720l(motionEvent.getRawX(), motionEvent.getRawY());
                        if (iM720l3 != this.f1510M) {
                            this.f1510M = iM720l3;
                            invalidate();
                        }
                    }
                } else {
                    WindowManager.LayoutParams layoutParams2 = c0340q.f1656g;
                    Handler handler = c0340q.f1652c;
                    if (layoutParams2 != null) {
                        int actionMasked2 = motionEvent.getActionMasked();
                        OverScroller overScroller = this.f1545q;
                        RunnableC0300i runnableC0300i = this.f1497C0;
                        if (actionMasked2 == 0) {
                            overScroller.abortAnimation();
                            handler.removeCallbacks(this.f1501E0);
                            handler.removeCallbacks(runnableC0300i);
                            VelocityTracker velocityTracker6 = this.f1504G;
                            if (velocityTracker6 != null) {
                                velocityTracker6.recycle();
                            }
                            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                            velocityTrackerObtain.addMovement(motionEvent);
                            this.f1504G = velocityTrackerObtain;
                            this.f1505H = motionEvent.getRawX();
                            this.f1506I = motionEvent.getRawY();
                            this.f1507J = layoutParams2.x;
                            this.f1508K = layoutParams2.y;
                            this.f1509L = false;
                            this.f1511N = false;
                            handler.postDelayed(runnableC0300i, 175L);
                            m723o(8L, 35);
                            return true;
                        }
                        if (actionMasked2 == 1) {
                            handler.removeCallbacks(runnableC0300i);
                            velocityTracker = this.f1504G;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            velocityTracker2 = this.f1504G;
                            if (velocityTracker2 != null) {
                                velocityTracker2.computeCurrentVelocity(1000);
                            }
                            velocityTracker3 = this.f1504G;
                            if (velocityTracker3 != null) {
                                xVelocity = velocityTracker3.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            velocityTracker4 = this.f1504G;
                            if (velocityTracker4 != null) {
                                yVelocity = velocityTracker4.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            velocityTracker5 = this.f1504G;
                            if (velocityTracker5 != null) {
                                velocityTracker5.recycle();
                            }
                            this.f1504G = null;
                            if (motionEvent.getActionMasked() != 1 && !this.f1509L) {
                                this.f1511N = false;
                                super.performClick();
                                post(new RunnableC0300i(this, 2));
                                return true;
                            }
                            if (this.f1509L) {
                                m707C();
                                return true;
                            }
                            layoutParams = c0340q.f1656g;
                            if (layoutParams != null) {
                                C2239f c2239fM797i = c0340q.m797i();
                                Object obj = c2239fM797i.f7684j;
                                int iMax = Math.max(0, ((Number) c2239fM797i.f7683i).intValue() - this.f1535l);
                                C2239f c2239fM790b = c0340q.m790b();
                                int iIntValue = ((Number) c2239fM790b.f7683i).intValue();
                                Number number = (Number) obj;
                                int iMax2 = Math.max(iIntValue, (number.intValue() - c0340q.m789a(number.intValue(), ((Number) c2239fM790b.f7684j).intValue())) - this.f1535l);
                                int i7 = this.f1535l / 5;
                                overScroller.fling(layoutParams.x, layoutParams.y, (int) xVelocity, (int) yVelocity, 0, iMax, iIntValue, iMax2, i7, i7);
                                postOnAnimation(new RunnableC0330o(c0340q, this, c2239fM797i, iMax));
                                return true;
                            }
                        } else if (actionMasked2 != 2) {
                            if (actionMasked2 != 3) {
                                return super.onTouchEvent(motionEvent);
                            }
                            handler.removeCallbacks(runnableC0300i);
                            velocityTracker = this.f1504G;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            velocityTracker2 = this.f1504G;
                            if (velocityTracker2 != null) {
                                velocityTracker2.computeCurrentVelocity(1000);
                            }
                            velocityTracker3 = this.f1504G;
                            if (velocityTracker3 != null) {
                                xVelocity = velocityTracker3.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            velocityTracker4 = this.f1504G;
                            if (velocityTracker4 != null) {
                                yVelocity = velocityTracker4.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            velocityTracker5 = this.f1504G;
                            if (velocityTracker5 != null) {
                                velocityTracker5.recycle();
                            }
                            this.f1504G = null;
                            if (motionEvent.getActionMasked() != 1) {
                            }
                            if (this.f1509L) {
                                m707C();
                                return true;
                            }
                            layoutParams = c0340q.f1656g;
                            if (layoutParams != null) {
                                C2239f c2239fM797i2 = c0340q.m797i();
                                Object obj2 = c2239fM797i2.f7684j;
                                int iMax3 = Math.max(0, ((Number) c2239fM797i2.f7683i).intValue() - this.f1535l);
                                C2239f c2239fM790b2 = c0340q.m790b();
                                int iIntValue2 = ((Number) c2239fM790b2.f7683i).intValue();
                                Number number2 = (Number) obj2;
                                int iMax4 = Math.max(iIntValue2, (number2.intValue() - c0340q.m789a(number2.intValue(), ((Number) c2239fM790b2.f7684j).intValue())) - this.f1535l);
                                int i8 = this.f1535l / 5;
                                overScroller.fling(layoutParams.x, layoutParams.y, (int) xVelocity, (int) yVelocity, 0, iMax3, iIntValue2, iMax4, i8, i8);
                                postOnAnimation(new RunnableC0330o(c0340q, this, c2239fM797i2, iMax3));
                                return true;
                            }
                        } else {
                            VelocityTracker velocityTracker7 = this.f1504G;
                            if (velocityTracker7 != null) {
                                velocityTracker7.addMovement(motionEvent);
                            }
                            float rawX3 = motionEvent.getRawX() - this.f1505H;
                            float rawY2 = motionEvent.getRawY() - this.f1506I;
                            if (!this.f1509L && Math.hypot(rawX3, rawY2) > f) {
                                this.f1509L = true;
                                handler.removeCallbacks(runnableC0300i);
                            }
                            if (this.f1509L) {
                                C2239f c2239fM797i3 = c0340q.m797i();
                                Object obj3 = c2239fM797i3.f7684j;
                                C2239f c2239fM790b3 = c0340q.m790b();
                                int iIntValue3 = ((Number) c2239fM790b3.f7683i).intValue();
                                Number number3 = (Number) obj3;
                                int iMax5 = Math.max(iIntValue3, (number3.intValue() - c0340q.m789a(number3.intValue(), ((Number) c2239fM790b3.f7684j).intValue())) - this.f1535l);
                                layoutParams2.x = AbstractC3457a.m6059p(this.f1507J + ((int) rawX3), 0, Math.max(0, ((Number) c2239fM797i3.f7683i).intValue() - this.f1535l));
                                layoutParams2.y = AbstractC3457a.m6059p(this.f1508K + ((int) rawY2), iIntValue3, iMax5);
                                m709F(layoutParams2);
                                return true;
                            }
                        }
                    }
                }
                return true;
            }
            c0340q.m792d();
            GestureDetectionService gestureDetectionService = c0340q.f1650a;
            Intent launchIntentForPackage = gestureDetectionService.getPackageManager().getLaunchIntentForPackage(gestureDetectionService.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(872415232);
                launchIntentForPackage.putExtra("open_billing", true);
                intent = launchIntentForPackage;
            }
            if (intent != null) {
                gestureDetectionService.startActivity(intent);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m724p() {
        return this.f1561y || this.f1563z;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m725q() {
        if (this.f1552t0 != null) {
            return false;
        }
        C0340q c0340q = this.f1503F0;
        int i4 = c0340q.f1662m;
        String string = c0340q.f1653d.getString(AbstractC0025a.m47i(i4 > 1 ? AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_", "menu_color"), c0340q.f1653d.getString("feature_config_action_orb_menu_color", "Graphite"));
        return AbstractC3284h.m5894a(string, "White") || AbstractC3284h.m5894a(string, "Pearl glow");
    }

    /* JADX INFO: renamed from: r */
    public final boolean m726r() {
        if (this.f1552t0 != null) {
            return false;
        }
        C0340q c0340q = this.f1503F0;
        int i4 = c0340q.f1662m;
        String string = c0340q.f1653d.getString(AbstractC0025a.m47i(i4 > 1 ? AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_", "menu_color"), c0340q.f1653d.getString("feature_config_action_orb_menu_color", "Graphite"));
        return AbstractC3284h.m5894a(string, "Transparent") || AbstractC3284h.m5894a(string, "Dark frost");
    }

    /* JADX INFO: renamed from: s */
    public final void m727s() {
        try {
            Intent launchIntentForPackage = getContext().getPackageManager().getLaunchIntentForPackage(getContext().getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(872415232);
                launchIntentForPackage.putExtra("open_feature", "action_orb");
            } else {
                launchIntentForPackage = null;
            }
            if (launchIntentForPackage != null) {
                getContext().startActivity(launchIntentForPackage);
            }
        } catch (Exception e2) {
            Log.w("DroidLab.ActionOrb", "Unable to open Action Orb feature settings", e2);
        }
    }

    /* JADX INFO: renamed from: u */
    public final ArrayList m728u(int i4) {
        if (!AbstractC3284h.m5894a(this.f1538m0, "Rings")) {
            return m730w(i4);
        }
        C0044d c0044dM6028W = AbstractC3457a.m6028W(0, this.f1519V);
        ArrayList arrayList = new ArrayList();
        Iterator it = c0044dM6028W.iterator();
        while (((C0043c) it).f112k) {
            AbstractC2355r.m4600L(m730w(((C0043c) it).nextInt()), arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public final Bitmap m729v(String str) {
        String string = this.f1503F0.f1653d.getString("feature_config_action_orb_icon_pack", "");
        String str2 = string != null ? string : "";
        try {
            C2148g c2148g = C0346r1.f1742d;
            Context context = getContext();
            AbstractC3284h.m5897d(context, "getContext(...)");
            return c2148g.m4369x(context).m837b((int) (38.0f * this.f1529i), str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public final ArrayList m730w(int i4) {
        String strM50l;
        boolean z4;
        int i5;
        Bitmap bitmap;
        Bitmap bitmapM729v;
        String str;
        String packageName;
        Bitmap bitmapDecodeResource;
        InputStream inputStreamOpen;
        int i6 = 1;
        int i7 = i4 + 1;
        C0340q c0340q = this.f1503F0;
        int i8 = c0340q.f1662m;
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("FlutterSharedPreferences", 0);
        C0044d c0044d = new C0044d(1, 6, 1);
        ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0044d));
        Iterator it = c0044d.iterator();
        while (((C0043c) it).f112k) {
            int iNextInt = ((C0043c) it).nextInt();
            if (i8 == i6) {
                if (i7 == i6) {
                    strM50l = AbstractC0025a.m46h(iNextInt, "feature_config_action_orb_slot_", "_");
                } else {
                    strM50l = "feature_config_action_orb_page_" + i7 + "_slot_" + iNextInt + "_";
                }
            } else if (i7 == i6) {
                strM50l = "feature_config_action_orb_profile_" + i8 + "_slot_" + iNextInt + "_";
            } else {
                StringBuilder sb = new StringBuilder("feature_config_action_orb_profile_");
                sb.append(i8);
                sb.append("_page_");
                sb.append(i7);
                sb.append("_slot_");
                strM50l = AbstractC0025a.m50l(sb, iNextInt, "_");
            }
            String strConcat = "flutter.".concat(AbstractC0437g.m1021t0(strM50l, "feature_config_"));
            String string = sharedPreferences.getString(strConcat + "type", null);
            if (string == null) {
                string = "empty";
                if (i8 == i6 && i7 == i6 && iNextInt == i6) {
                    string = "tool";
                }
            }
            String string2 = sharedPreferences.getString(strConcat + "value", null);
            if (string2 == null) {
                string2 = "";
                if (i8 == 1 && i7 == 1 && iNextInt == 1) {
                    string2 = "TOGGLE_FLASHLIGHT";
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strConcat);
            Iterator it2 = it;
            sb2.append("label");
            ArrayList arrayList2 = arrayList;
            String string3 = sharedPreferences.getString(sb2.toString(), null);
            if (string3 == null) {
                string3 = "Add Item";
                if (i8 == 1 && i7 == 1 && iNextInt == 1) {
                    string3 = "Flashlight";
                }
            }
            String string4 = sharedPreferences.getString(strConcat + "extra", null);
            SharedPreferences sharedPreferences2 = c0340q.f1653d;
            String string5 = sharedPreferences2.getString(strM50l.concat("type"), string);
            if (string5 != null) {
                string = string5;
            }
            String string6 = sharedPreferences2.getString(strM50l.concat("value"), string2);
            if (string6 != null) {
                string2 = string6;
            }
            String string7 = sharedPreferences2.getString(strM50l.concat("label"), string3);
            String str2 = string7 == null ? string3 : string7;
            String string8 = sharedPreferences2.getString(strM50l.concat("extra"), string4);
            if (string8 != null) {
                string4 = string8;
            }
            if (string.equals("app")) {
                bitmapDecodeResource = m729v(string2);
            } else {
                if (string.equals("tool") && string2.equals("CALMSCREEN_FILTER")) {
                    try {
                        try {
                            inputStreamOpen = getContext().getAssets().open("flutter_assets/assets/calmscreen_logo.png");
                        } catch (Exception unused) {
                            inputStreamOpen = getContext().getAssets().open("assets/calmscreen_logo.png");
                        }
                        try {
                            AbstractC3284h.m5895b(inputStreamOpen);
                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                            inputStreamOpen.close();
                            bitmapDecodeResource = bitmapDecodeStream;
                        } catch (Exception unused2) {
                            int identifier = getContext().getResources().getIdentifier("ic_calmscreen", "drawable", getContext().getPackageName());
                            bitmapDecodeResource = identifier != 0 ? BitmapFactory.decodeResource(getContext().getResources(), identifier) : null;
                        }
                    } catch (Exception unused3) {
                    }
                } else if (string.equals("tool") && string2.equals("LAUNCH_SHORTCUT")) {
                    if (string4 == null || string4.length() == 0) {
                        z4 = false;
                    } else {
                        z4 = false;
                        try {
                            if (AbstractC0437g.m1009h0(string4, "|", false)) {
                                i5 = 1;
                                try {
                                    str = (String) AbstractC0437g.m1026y0(string4, new String[]{"|"}, 2).get(1);
                                } catch (Exception unused4) {
                                }
                            } else {
                                i5 = 1;
                                str = string4;
                            }
                            Intent uri = Intent.parseUri(str, i5);
                            String str3 = uri.getPackage();
                            if (str3 == null) {
                                ComponentName component = uri.getComponent();
                                packageName = component != null ? component.getPackageName() : null;
                            } else {
                                packageName = str3;
                            }
                            bitmapM729v = packageName != null ? m729v(packageName) : null;
                        } catch (Exception unused5) {
                            i5 = 1;
                        }
                        bitmap = bitmapM729v;
                    }
                    i5 = 1;
                    bitmap = bitmapM729v;
                } else {
                    z4 = false;
                    i5 = 1;
                    bitmap = null;
                }
                arrayList2.add(new C0285f(string, string2, str2, string4, bitmap));
                arrayList = arrayList2;
                i6 = i5;
                it = it2;
            }
            bitmap = bitmapDecodeResource;
            z4 = false;
            i5 = 1;
            arrayList2.add(new C0285f(string, string2, str2, string4, bitmap));
            arrayList = arrayList2;
            i6 = i5;
            it = it2;
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0184, code lost:
    
        return android.graphics.Color.rgb(6, 20, 40);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01af, code lost:
    
        if (r1.equals("Dark frost") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01bc, code lost:
    
        return android.graphics.Color.rgb(43, 49, 60);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01d7, code lost:
    
        if (r1.equals("Crimson") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01de, code lost:
    
        return android.graphics.Color.rgb(35, 8, 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (r1.equals("Crimson velocity") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        if (r1.equals("Frosted") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ef, code lost:
    
        if (r1.equals("Black") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f9, code lost:
    
        if (r1.equals("Abyss") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0143, code lost:
    
        if (r1.equals("OLED") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014b, code lost:
    
        return android.graphics.Color.rgb(5, 5, 5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0152, code lost:
    
        if (r1.equals("Transparent") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017c, code lost:
    
        if (r1.equals("Deep abyss") == false) goto L142;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m731x() {
        C0340q c0340q = this.f1503F0;
        int i4 = c0340q.f1662m;
        String string = c0340q.f1653d.getString(AbstractC0025a.m47i(i4 > 1 ? AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_") : "feature_config_action_orb_", "menu_color"), c0340q.f1653d.getString("feature_config_action_orb_menu_color", "Graphite"));
        if (string != null) {
            switch (string.hashCode()) {
                case -2100368654:
                    if (string.equals("Indigo")) {
                        return Color.rgb(36, 36, 77);
                    }
                    break;
                case -2001285217:
                    if (string.equals("Arctic breeze")) {
                        return Color.rgb(5, 18, 38);
                    }
                    break;
                case -1617738055:
                    if (string.equals("Rose velvet")) {
                        return Color.rgb(35, 8, 20);
                    }
                    break;
                case -1597708609:
                    break;
                case -1576218896:
                    if (string.equals("Midnight")) {
                        return Color.rgb(10, 24, 43);
                    }
                    break;
                case -1403073094:
                    break;
                case -1351668640:
                    if (string.equals("Nebula violet")) {
                        return Color.rgb(25, 10, 40);
                    }
                    break;
                case -1301352427:
                    if (string.equals("Synthwave")) {
                        return Color.rgb(35, 10, 45);
                    }
                    break;
                case -1087187772:
                    break;
                case -632385989:
                    if (string.equals("Cyberpunk")) {
                        return Color.rgb(15, 20, 35);
                    }
                    break;
                case -434094961:
                    if (string.equals("Solar flare")) {
                        return Color.rgb(35, 10, 8);
                    }
                    break;
                case -58325710:
                    break;
                case 2428732:
                    break;
                case 2490804:
                    if (string.equals("Plum")) {
                        return Color.rgb(69, 36, 71);
                    }
                    break;
                case 2553199:
                    if (string.equals("Rose")) {
                        return Color.rgb(74, 31, 53);
                    }
                    break;
                case 2602620:
                    if (string.equals("Teal")) {
                        return Color.rgb(7, 52, 61);
                    }
                    break;
                case 63068344:
                    break;
                case 64266207:
                    break;
                case 83549193:
                    if (string.equals("White")) {
                        return Color.rgb(244, 244, 247);
                    }
                    break;
                case 334573217:
                    if (string.equals("Vaporwave")) {
                        return Color.rgb(28, 12, 45);
                    }
                    break;
                case 660300664:
                    if (string.equals("Gold rush")) {
                        return Color.rgb(35, 25, 5);
                    }
                    break;
                case 813503800:
                    if (string.equals("Acid lime")) {
                        return Color.rgb(15, 28, 5);
                    }
                    break;
                case 968698367:
                    if (string.equals("Emerald aura")) {
                        return Color.rgb(6, 30, 20);
                    }
                    break;
                case 1070522947:
                    break;
                case 1106074910:
                    break;
                case 1972453248:
                    if (string.equals("Aurora")) {
                        return Color.rgb(8, 35, 38);
                    }
                    break;
                case 2064273735:
                    if (string.equals("Pearl glow")) {
                        return Color.rgb(215, 222, 235);
                    }
                    break;
                case 2110048317:
                    if (string.equals("Forest")) {
                        return Color.rgb(23, 58, 48);
                    }
                    break;
            }
        }
        return Color.rgb(27, 30, 36);
    }

    /* JADX INFO: renamed from: y */
    public final int m732y() {
        int iIntValue;
        Integer numM1038f0;
        C0340q c0340q = this.f1503F0;
        int i4 = c0340q.f1662m;
        String strM46h = i4 == 1 ? "feature_config_action_orb_added_page_count" : AbstractC0025a.m46h(i4, "feature_config_action_orb_profile_", "_added_page_count");
        try {
            try {
                iIntValue = c0340q.f1653d.getInt(strM46h, 0);
            } catch (ClassCastException unused) {
                String string = c0340q.f1653d.getString(strM46h, null);
                iIntValue = (string == null || (numM1038f0 = AbstractC0444n.m1038f0(string)) == null) ? 0 : numM1038f0.intValue();
            }
        } catch (ClassCastException unused2) {
            iIntValue = (int) c0340q.f1653d.getFloat(strM46h, 0);
        }
        return AbstractC3457a.m6059p(iIntValue, 0, 2) + 1;
    }

    /* JADX INFO: renamed from: z */
    public final void m733z() {
        WindowManager.LayoutParams layoutParams;
        C0340q c0340q = this.f1503F0;
        SharedPreferences sharedPreferences = c0340q.f1653d;
        if (this.f1494B) {
            return;
        }
        ValueAnimator valueAnimator = this.f1502F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f1515R = false;
        this.f1520W = null;
        this.f1521a0 = null;
        float fM6058o = AbstractC3457a.m6058o(m706B("feature_config_action_orb_size", 58.0f), 36.0f, 72.0f);
        float f = this.f1529i;
        float f4 = fM6058o * f;
        this.f1531j = f4;
        this.f1535l = (int) ((this.f1533k * 2.0f) + f4);
        float fM6058o2 = AbstractC3457a.m6058o(m706B("feature_config_action_orb_menu_radius", 112.0f), 80.0f, 200.0f) * f;
        this.f1537m = fM6058o2;
        if (!this.f1561y && !this.f1563z) {
            this.f1539n = fM6058o2;
        }
        this.f1546q0 = AbstractC3457a.m6058o(m706B("feature_config_action_orb_idle_opacity", 40.0f) / 100.0f, 0.05f, 1.0f);
        this.f1548r0 = AbstractC3457a.m6058o(m706B("feature_config_action_orb_menu_opacity", m706B("feature_config_action_orb_opacity", 88.0f)) / 100.0f, 0.3f, 1.0f);
        m705A();
        String string = sharedPreferences.getString("feature_config_action_orb_shape", "Circle");
        this.f1542o0 = string != null ? string : "Circle";
        String string2 = sharedPreferences.getString("feature_config_action_orb_menu_shape", "Soft burst");
        this.f1544p0 = string2 != null ? string2 : "Soft burst";
        String string3 = sharedPreferences.getString("feature_config_action_orb_structure", "Pages");
        this.f1538m0 = string3 != null ? string3 : "Pages";
        int iM732y = m732y();
        this.f1519V = iM732y;
        if (this.f1561y || this.f1563z) {
            int iM6059p = AbstractC3457a.m6059p(this.f1518U, 0, iM732y - 1);
            this.f1518U = iM6059p;
            this.f1540n0 = m728u(iM6059p);
        } else {
            this.f1518U = 0;
            this.f1540n0 = m728u(0);
        }
        if (this.f1561y && (layoutParams = c0340q.f1656g) != null) {
            m709F(layoutParams);
        }
        if (!this.f1561y && !this.f1563z) {
            setAlpha(this.f1546q0);
        }
        invalidate();
    }
}
