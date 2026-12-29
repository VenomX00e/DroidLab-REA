package p023E2;

import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.graphics.Rect;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p013C2.C0128o;
import p018D2.C0244W;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p080R0.AbstractC1312d;
import p183p2.AbstractC2686a;
import p184p3.C2688a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0424q {

    /* JADX INFO: renamed from: a */
    public final C0072s f2087a;

    /* JADX INFO: renamed from: b */
    public final float[] f2088b = {0.5f, 1.0f, 2.0f, 3.0f, 5.0f, 10.0f};

    /* JADX INFO: renamed from: c */
    public final C0870Q f2089c;

    /* JADX INFO: renamed from: d */
    public final C0870Q f2090d;

    /* JADX INFO: renamed from: e */
    public final C0870Q f2091e;

    /* JADX INFO: renamed from: f */
    public final C0870Q f2092f;

    /* JADX INFO: renamed from: g */
    public float f2093g;

    /* JADX INFO: renamed from: h */
    public float f2094h;

    /* JADX INFO: renamed from: i */
    public EnumC0425r f2095i;

    /* JADX INFO: renamed from: j */
    public float f2096j;

    /* JADX INFO: renamed from: k */
    public boolean f2097k;

    /* JADX INFO: renamed from: l */
    public float f2098l;

    public C0424q(C0072s c0072s) {
        this.f2087a = c0072s;
        C0870Q c0870qM1659a = AbstractC0860G.m1659a(null);
        this.f2089c = c0870qM1659a;
        this.f2090d = c0870qM1659a;
        C0870Q c0870qM1659a2 = AbstractC0860G.m1659a(new C0422o(false, EnumC0430w.f2117i, "", "", "", 0.0f));
        this.f2091e = c0870qM1659a2;
        this.f2092f = c0870qM1659a2;
        this.f2093g = 1.0f;
        this.f2095i = EnumC0425r.f2099j;
        this.f2096j = 1.0f;
    }

    /* JADX INFO: renamed from: c */
    public static String m993c(float f) {
        int i4 = (int) f;
        if (f != i4) {
            return String.format("%.1fx", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        }
        return i4 + "x";
    }

    /* JADX INFO: renamed from: a */
    public final void m994a() {
        this.f2089c.m1670f(null);
        C0870Q c0870q = this.f2091e;
        C0422o c0422o = (C0422o) c0870q.getValue();
        EnumC0430w enumC0430w = c0422o.f2081b;
        String str = c0422o.f2082c;
        String str2 = c0422o.f2083d;
        String str3 = c0422o.f2084e;
        float f = c0422o.f2085f;
        AbstractC3284h.m5898e(enumC0430w, "parameter");
        AbstractC3284h.m5898e(str2, "valueText");
        AbstractC3284h.m5898e(str3, "modeText");
        C0422o c0422o2 = new C0422o(false, enumC0430w, str, str2, str3, f);
        c0870q.getClass();
        c0870q.m1671g(null, c0422o2);
    }

    /* JADX INFO: renamed from: b */
    public final void m995b() {
        Rect rectM163s;
        C0072s c0072s = this.f2087a;
        C0244W c0244w = (C0244W) c0072s.f200j;
        C0072s c0072s2 = c0244w.f932f;
        if (c0072s2 == null) {
            AbstractC3284h.m5903j("dispatcher");
            throw null;
        }
        if (((AtomicBoolean) c0072s2.f201k).get()) {
            this.f2097k = true;
            return;
        }
        float f = this.f2093g / this.f2096j;
        if ((0.96f > f || f > 1.04f) && (rectM163s = c0072s.m163s()) != null) {
            this.f2097k = false;
            float f4 = this.f2093g;
            C0421n c0421n = new C0421n(this, f4, 0);
            C0072s c0072s3 = c0244w.f932f;
            if (c0072s3 == null) {
                AbstractC3284h.m5903j("dispatcher");
                throw null;
            }
            C0128o c0128o = new C0128o(2, c0421n);
            float fExactCenterX = rectM163s.exactCenterX();
            float fExactCenterY = rectM163s.exactCenterY();
            float fMin = Math.min(rectM163s.width(), rectM163s.height());
            float f5 = 0.18f * fMin;
            float fM6058o = AbstractC3457a.m6058o(f * f5, 0.05f * fMin, (fMin / 2.0f) - (0.06f * fMin));
            GestureDescription.Builder builder = new GestureDescription.Builder();
            Path path = new Path();
            path.moveTo(fExactCenterX, ((-1.0f) * f5) + fExactCenterY);
            path.lineTo(fExactCenterX, ((-1.0f) * fM6058o) + fExactCenterY);
            GestureDescription.Builder builderAddStroke = builder.addStroke(new GestureDescription.StrokeDescription(path, 0L, 320L));
            Path path2 = new Path();
            path2.moveTo(fExactCenterX, (f5 * 1.0f) + fExactCenterY);
            path2.lineTo(fExactCenterX, (1.0f * fM6058o) + fExactCenterY);
            GestureDescription gestureDescriptionBuild = builderAddStroke.addStroke(new GestureDescription.StrokeDescription(path2, 0L, 320L)).build();
            AbstractC3284h.m5895b(gestureDescriptionBuild);
            if (c0072s3.m158l(gestureDescriptionBuild, c0128o)) {
                this.f2096j = f4;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m996d() {
        C0422o c0422o;
        C0422o c0422o2;
        EnumC0430w enumC0430w = (EnumC0430w) this.f2089c.getValue();
        if (enumC0430w == null) {
            return;
        }
        int iOrdinal = enumC0430w.ordinal();
        C0870Q c0870q = this.f2091e;
        if (iOrdinal == 1) {
            String strM993c = m993c(this.f2093g);
            float[] fArr = this.f2088b;
            if (fArr.length == 0) {
                throw new NoSuchElementException();
            }
            float f = fArr[0];
            int length = fArr.length - 1;
            if (length != 0) {
                float fAbs = Math.abs(f - this.f2093g);
                if (1 <= length) {
                    int i4 = 1;
                    while (true) {
                        float f4 = fArr[i4];
                        float fAbs2 = Math.abs(f4 - this.f2093g);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f = f4;
                            fAbs = fAbs2;
                        }
                        if (i4 == length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            String strM47i = AbstractC0025a.m47i(m993c(f), " stop");
            if (fArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            float fLog = (float) Math.log(fArr[0]);
            if (fArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            c0422o = new C0422o(true, enumC0430w, "Zoom", strM993c, strM47i, AbstractC3457a.m6058o((((float) Math.log(this.f2093g)) - fLog) / (((float) Math.log(fArr[fArr.length - 1])) - fLog), 0.0f, 1.0f));
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    c0422o2 = (C0422o) c0870q.getValue();
                } else {
                    EnumC0425r enumC0425r = this.f2095i;
                    c0422o = new C0422o(true, enumC0430w, "Style", enumC0425r.f2102i, "Photographic Styles", enumC0425r.ordinal() / (EnumC0425r.f2101l.mo1002b() - 1.0f));
                }
                c0870q.m1670f(c0422o2);
            }
            c0422o = new C0422o(true, enumC0430w, "Exposure", String.format("%+.1f EV", Arrays.copyOf(new Object[]{Float.valueOf(this.f2094h)}, 1)), "Manual", (this.f2094h + 2.0f) / 4.0f);
        }
        c0422o2 = c0422o;
        c0870q.m1670f(c0422o2);
    }

    /* JADX INFO: renamed from: e */
    public final void m997e(EnumC0430w enumC0430w) {
        C0072s c0072s = this.f2087a;
        TapAccessibilityService tapAccessibilityService = (TapAccessibilityService) c0072s.f201k;
        C0244W c0244w = (C0244W) c0072s.f200j;
        int iOrdinal = enumC0430w.ordinal();
        C0870Q c0870q = this.f2091e;
        if (iOrdinal == 0) {
            C0417j c0417j = c0244w.f931e;
            C0416i c0416iM970f = C0417j.m970f(AbstractC1312d.m2366L(tapAccessibilityService), (List) c0417j.f2045k, (List) c0417j.f2046l, false);
            if (c0416iM970f != null) {
                c0072s.m162p(c0416iM970f);
            }
            C0422o c0422o = new C0422o(true, enumC0430w, "Camera", "Flip", "", 0.5f);
            c0870q.getClass();
            c0870q.m1671g(null, c0422o);
            return;
        }
        if (iOrdinal != 4) {
            C0870Q c0870q2 = this.f2089c;
            c0870q2.getClass();
            c0870q2.m1671g(null, enumC0430w);
            m996d();
            return;
        }
        C0417j c0417j2 = c0244w.f931e;
        C0416i c0416iM970f2 = C0417j.m970f(AbstractC1312d.m2366L(tapAccessibilityService), (List) c0417j2.f2043i, (List) c0417j2.f2044j, true);
        if (c0416iM970f2 == null || !c0072s.m162p(c0416iM970f2)) {
            Rect rectM5183O = AbstractC2686a.m5183O(tapAccessibilityService);
            boolean z4 = rectM5183O.height() >= rectM5183O.width();
            float fExactCenterX = z4 ? rectM5183O.exactCenterX() : rectM5183O.right - (rectM5183O.width() * 0.08f);
            float fHeight = z4 ? rectM5183O.bottom - (rectM5183O.height() * 0.1f) : rectM5183O.exactCenterY();
            C0072s c0072s2 = c0244w.f932f;
            if (c0072s2 == null) {
                AbstractC3284h.m5903j("dispatcher");
                throw null;
            }
            C0072s.m149r(c0072s2, fExactCenterX, fHeight);
        }
        C0422o c0422o2 = new C0422o(true, enumC0430w, "Capture", "", "", 0.5f);
        c0870q.getClass();
        c0870q.m1671g(null, c0422o2);
    }

    /* JADX INFO: renamed from: f */
    public final void m998f(boolean z4) {
        EnumC0425r enumC0425r;
        C2688a c2688a = EnumC0425r.f2101l;
        EnumC0425r enumC0425r2 = this.f2095i;
        if (z4) {
            enumC0425r = (EnumC0425r) c2688a.get((enumC0425r2.ordinal() + 1) % c2688a.mo1002b());
        } else {
            enumC0425r = (EnumC0425r) c2688a.get((c2688a.mo1002b() + (enumC0425r2.ordinal() - 1)) % c2688a.mo1002b());
        }
        this.f2095i = enumC0425r;
        C0072s c0072s = this.f2087a;
        Rect rectM163s = c0072s.m163s();
        if (rectM163s != null) {
            C0072s c0072s2 = ((C0244W) c0072s.f200j).f932f;
            if (c0072s2 == null) {
                AbstractC3284h.m5903j("dispatcher");
                throw null;
            }
            float fHeight = (rectM163s.height() * 0.78f) + rectM163s.top;
            float fWidth = rectM163s.width() * 0.3f;
            float fExactCenterX = rectM163s.exactCenterX();
            Path path = new Path();
            path.moveTo((z4 ? fWidth : -fWidth) + fExactCenterX, fHeight);
            if (z4) {
                fWidth = -fWidth;
            }
            path.lineTo(fExactCenterX + fWidth, fHeight);
            GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 200L)).build();
            AbstractC3284h.m5897d(gestureDescriptionBuild, "build(...)");
            c0072s2.m158l(gestureDescriptionBuild, null);
        }
    }
}
