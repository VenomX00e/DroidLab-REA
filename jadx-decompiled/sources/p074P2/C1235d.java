package p074P2;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import com.lightsourcelabs.droidlab.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p005B.AbstractC0025a;
import p035H.C0732l0;
import p088T0.AbstractC1367a;
import p089T1.C1384h;
import p089T1.C1389m;
import p100W2.InterfaceC1444b;
import p106Y2.C1497l;
import p125c3.C1855a;
import p143h.AbstractC2135a;
import p162l.AbstractC2480f0;
import p162l.AbstractC2511x;
import p162l.C2457N;
import p162l.C2493m;
import p210v2.C3200a;
import p213w0.C3257r;

/* JADX INFO: renamed from: P2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1235d implements InterfaceC1444b {

    /* JADX INFO: renamed from: a */
    public Object f4534a;

    /* JADX INFO: renamed from: b */
    public Object f4535b;

    /* JADX INFO: renamed from: c */
    public Object f4536c;

    /* JADX INFO: renamed from: d */
    public Object f4537d;

    /* JADX INFO: renamed from: e */
    public Object f4538e;

    /* JADX INFO: renamed from: f */
    public Object f4539f;

    public C1235d(Set set, String str, String str2) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f4534a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f4536c = str;
        this.f4537d = str2;
        this.f4538e = C3200a.f10923b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f4535b = Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2234b(int[] iArr, int i4) {
        for (int i5 : iArr) {
            if (i5 == i4) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m2235d(Context context, int i4) {
        int iM4813b = AbstractC2480f0.m4813b(context, R.attr.colorControlHighlight);
        int iM4812a = AbstractC2480f0.m4812a(context, R.attr.colorButtonNormal);
        int[] iArr = AbstractC2480f0.f8587b;
        int[] iArr2 = AbstractC2480f0.f8589d;
        int iM2431a = AbstractC1367a.m2431a(iM4813b, i4);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC2480f0.f8588c, AbstractC2480f0.f8591f}, new int[]{iM4812a, iM2431a, AbstractC1367a.m2431a(iM4813b, i4), i4});
    }

    /* JADX INFO: renamed from: i */
    public static void m2236i(Drawable drawable, int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM4801e;
        if (AbstractC2511x.m4895a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = C2493m.f8644b;
        }
        PorterDuff.Mode mode2 = C2493m.f8644b;
        synchronized (C2493m.class) {
            porterDuffColorFilterM4801e = C2457N.m4801e(i4, mode);
        }
        drawable.setColorFilter(porterDuffColorFilterM4801e);
    }

    /* JADX INFO: renamed from: a */
    public void m2237a(String str, String str2) {
        HashMap map = (HashMap) this.f4539f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public C1384h m2238c() {
        String strM47i = ((String) this.f4534a) == null ? " transportName" : "";
        if (((C1389m) this.f4536c) == null) {
            strM47i = strM47i.concat(" encodedPayload");
        }
        if (((Long) this.f4537d) == null) {
            strM47i = AbstractC0025a.m47i(strM47i, " eventMillis");
        }
        if (((Long) this.f4538e) == null) {
            strM47i = AbstractC0025a.m47i(strM47i, " uptimeMillis");
        }
        if (((HashMap) this.f4539f) == null) {
            strM47i = AbstractC0025a.m47i(strM47i, " autoMetadata");
        }
        if (strM47i.isEmpty()) {
            return new C1384h((String) this.f4534a, (Integer) this.f4535b, (C1389m) this.f4536c, ((Long) this.f4537d).longValue(), ((Long) this.f4538e).longValue(), (HashMap) this.f4539f);
        }
        throw new IllegalStateException("Missing required properties:".concat(strM47i));
    }

    /* JADX INFO: renamed from: e */
    public float m2239e(float f) {
        return ((Number) ((C3257r) this.f4534a).mo64h(Float.valueOf(f))).floatValue();
    }

    /* JADX INFO: renamed from: f */
    public ColorStateList m2240f(Context context, int i4) {
        if (i4 == R.drawable.abc_edit_text_material) {
            Object obj = AbstractC2135a.f7394a;
            return context.getColorStateList(R.color.abc_tint_edittext);
        }
        if (i4 == R.drawable.abc_switch_track_mtrl_alpha) {
            Object obj2 = AbstractC2135a.f7394a;
            return context.getColorStateList(R.color.abc_tint_switch_track);
        }
        if (i4 == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM4814c = AbstractC2480f0.m4814c(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListM4814c == null || !colorStateListM4814c.isStateful()) {
                iArr[0] = AbstractC2480f0.f8587b;
                iArr2[0] = AbstractC2480f0.m4812a(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = AbstractC2480f0.f8590e;
                iArr2[1] = AbstractC2480f0.m4813b(context, R.attr.colorControlActivated);
                iArr[2] = AbstractC2480f0.f8591f;
                iArr2[2] = AbstractC2480f0.m4813b(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = AbstractC2480f0.f8587b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM4814c.getColorForState(iArr3, 0);
                iArr[1] = AbstractC2480f0.f8590e;
                iArr2[1] = AbstractC2480f0.m4813b(context, R.attr.colorControlActivated);
                iArr[2] = AbstractC2480f0.f8591f;
                iArr2[2] = colorStateListM4814c.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i4 == R.drawable.abc_btn_default_mtrl_shape) {
            return m2235d(context, AbstractC2480f0.m4813b(context, R.attr.colorButtonNormal));
        }
        if (i4 == R.drawable.abc_btn_borderless_material) {
            return m2235d(context, 0);
        }
        if (i4 == R.drawable.abc_btn_colored_material) {
            return m2235d(context, AbstractC2480f0.m4813b(context, R.attr.colorAccent));
        }
        if (i4 == R.drawable.abc_spinner_mtrl_am_alpha || i4 == R.drawable.abc_spinner_textfield_background_material) {
            Object obj3 = AbstractC2135a.f7394a;
            return context.getColorStateList(R.color.abc_tint_spinner);
        }
        if (m2234b((int[]) this.f4535b, i4)) {
            return AbstractC2480f0.m4814c(context, R.attr.colorControlNormal);
        }
        if (m2234b((int[]) this.f4538e, i4)) {
            Object obj4 = AbstractC2135a.f7394a;
            return context.getColorStateList(R.color.abc_tint_default);
        }
        if (m2234b((int[]) this.f4539f, i4)) {
            Object obj5 = AbstractC2135a.f7394a;
            return context.getColorStateList(R.color.abc_tint_btn_checkable);
        }
        if (i4 != R.drawable.abc_seekbar_thumb_material) {
            return null;
        }
        Object obj6 = AbstractC2135a.f7394a;
        return context.getColorStateList(R.color.abc_tint_seek_thumb);
    }

    /* JADX INFO: renamed from: g */
    public boolean m2241g() {
        return ((Boolean) ((C0732l0) this.f4537d).getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: h */
    public boolean m2242h(int i4, int i5, Intent intent) {
        Iterator it = new HashSet((HashSet) this.f4536c).iterator();
        while (true) {
            boolean z4 = false;
            while (it.hasNext()) {
                HashMap map = ((C1855a) it.next()).f6432l;
                if (map.containsKey(Integer.valueOf(i4))) {
                    ((C1497l) map.remove(Integer.valueOf(i4))).m2709d(i5 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
                } else if (z4) {
                }
                z4 = true;
            }
            return z4;
        }
    }
}
