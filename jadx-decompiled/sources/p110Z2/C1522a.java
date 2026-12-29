package p110Z2;

import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.compose.foundation.gestures.AbstractC1653a;
import com.google.android.gms.common.api.Status;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import io.flutter.plugin.platform.InterfaceC2275g;
import io.flutter.view.C2294i;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p023E2.C0417j;
import p029F3.AbstractC0624y;
import p031G0.C0629b;
import p035H.C0702Z;
import p035H.C0713d;
import p044J.C0902d;
import p068O1.C1143g;
import p069O2.C1186w;
import p074P2.C1240i;
import p078Q2.C1273g;
import p087T.AbstractC1363k;
import p090T2.C1395b;
import p095V1.InterfaceC1421b;
import p105Y1.C1485d;
import p106Y2.C1493h;
import p106Y2.C1494i;
import p106Y2.C1496k;
import p106Y2.C1497l;
import p106Y2.InterfaceC1495j;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p114a2.C1633a;
import p114a2.C1641i;
import p114a2.C1643k;
import p121b3.InterfaceC1845a;
import p132e1.AbstractC2030e;
import p138g.AbstractC2126a;
import p143h.AbstractC2135a;
import p146h2.C2145d;
import p147h3.InterfaceC2156a;
import p151i2.C2226d;
import p155j2.C2316a;
import p156j3.AbstractC2350m;
import p158k0.C2393l;
import p158k0.C2397p;
import p162l.AbstractC2511x;
import p162l.C2484h0;
import p162l.C2488j0;
import p162l.C2493m;
import p171m3.InterfaceC2542c;
import p173n1.C2572q;
import p173n1.C2573r;
import p173n1.C2575t;
import p173n1.InterfaceC2568m;
import p177o0.C2633P;
import p177o0.InterfaceC2634Q;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2744I;
import p186q0.C2768d0;
import p186q0.C2781k;
import p186q0.C2794q0;
import p186q0.InterfaceC2785m;
import p190r.C2887w;
import p191r0.AbstractC2905H;
import p191r0.InterfaceC2932V;
import p199t.C3086S;
import p199t.C3111i0;
import p199t.C3116l;
import p199t.InterfaceC3077I;
import p217x.C3321n;
import p220x2.C3337b;
import p220x2.InterfaceC3336a;
import p222y.C3359d;
import p222y.C3380y;
import p224y1.C3422L;

/* JADX INFO: renamed from: Z2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1522a implements InterfaceC1526e, InterfaceC1421b, InterfaceC2275g, InterfaceC1495j, InterfaceC3336a, InterfaceC2568m, InterfaceC2932V, InterfaceC3077I, InterfaceC2634Q {

    /* JADX INFO: renamed from: l */
    public static C1186w f5310l;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5311i;

    /* JADX INFO: renamed from: j */
    public Object f5312j;

    /* JADX INFO: renamed from: k */
    public Object f5313k;

    public /* synthetic */ C1522a(int i4, Object obj, Object obj2, boolean z4) {
        this.f5311i = i4;
        this.f5312j = obj;
        this.f5313k = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX INFO: renamed from: C */
    public static void m2746C(C2736A c2736a) {
        C2744I c2744i = c2736a.f9310D;
        int i4 = 0;
        if (c2744i.f9402c == 5 && !c2744i.f9404e && !c2744i.f9403d && !c2736a.f9317K && c2736a.m5228D()) {
            AbstractC1363k abstractC1363k = (AbstractC1363k) c2736a.f9309C.f3046f;
            if ((abstractC1363k.f4905l & 256) != 0) {
                while (abstractC1363k != null) {
                    if ((abstractC1363k.f4904k & 256) != 0) {
                        ?? M5282f = abstractC1363k;
                        ?? c0902d = 0;
                        while (M5282f != 0) {
                            if (M5282f instanceof InterfaceC2785m) {
                                InterfaceC2785m interfaceC2785m = (InterfaceC2785m) M5282f;
                                interfaceC2785m.mo5073x(AbstractC2739D.m5294r(interfaceC2785m, 256));
                            } else if ((M5282f.f4904k & 256) != 0 && (M5282f instanceof AbstractC2779j)) {
                                AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                                int i5 = 0;
                                M5282f = M5282f;
                                c0902d = c0902d;
                                while (abstractC1363k2 != null) {
                                    if ((abstractC1363k2.f4904k & 256) != 0) {
                                        i5++;
                                        c0902d = c0902d;
                                        if (i5 == 1) {
                                            M5282f = abstractC1363k2;
                                        } else {
                                            if (c0902d == 0) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (M5282f != 0) {
                                                c0902d.m1675c(M5282f);
                                                M5282f = 0;
                                            }
                                            c0902d.m1675c(abstractC1363k2);
                                        }
                                    }
                                    abstractC1363k2 = abstractC1363k2.f4907n;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                }
                                if (i5 == 1) {
                                }
                            }
                            M5282f = AbstractC2739D.m5282f(c0902d);
                        }
                    }
                    if ((abstractC1363k.f4905l & 256) == 0) {
                        break;
                    } else {
                        abstractC1363k = abstractC1363k.f4907n;
                    }
                }
            }
        }
        c2736a.f9316J = false;
        C0902d c0902dM5261u = c2736a.m5261u();
        int i6 = c0902dM5261u.f3519k;
        if (i6 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            do {
                m2746C((C2736A) objArr[i4]);
                i4++;
            } while (i4 < i6);
        }
    }

    /* JADX INFO: renamed from: A */
    public Object m2747A(String str) {
        Object obj = this.f5313k;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: B */
    public boolean m2748B(C2736A c2736a, boolean z4) {
        boolean zContains = ((C2794q0) ((C1522a) this.f5312j).f5313k).contains(c2736a);
        if (z4) {
            return zContains;
        }
        return zContains || ((C2794q0) ((C1522a) this.f5313k).f5313k).contains(c2736a);
    }

    /* JADX INFO: renamed from: D */
    public List m2749D() {
        ArrayList arrayList;
        if (((ArrayList) this.f5312j).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f5312j)) {
            arrayList = new ArrayList((ArrayList) this.f5312j);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E */
    public boolean m2750E() {
        return !(((C2794q0) ((C1522a) this.f5313k).f5313k).isEmpty() && ((C2794q0) ((C1522a) this.f5312j).f5313k).isEmpty());
    }

    /* JADX INFO: renamed from: F */
    public void m2751F(int i4) {
        int resourceId;
        ImageView imageView = (ImageView) this.f5312j;
        C2488j0 c2488j0M4819k = C2488j0.m4819k(imageView.getContext(), null, AbstractC2126a.f7365e, i4);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC2135a.m4324a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = AbstractC2511x.f8702a;
            }
            if (typedArray.hasValue(2)) {
                AbstractC2030e.m4271c(imageView, c2488j0M4819k.m4823d(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC2030e.m4272d(imageView, AbstractC2511x.m4897c(typedArray.getInt(3, -1), null));
            }
        } finally {
            c2488j0M4819k.m4832n();
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m2752G(C2736A c2736a) {
        if (c2736a.m5227C()) {
            return ((C2794q0) this.f5313k).remove(c2736a);
        }
        AbstractC2350m.m4566D("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public void m2753H(View view, float[] fArr) {
        float[] fArr2 = (float[]) this.f5312j;
        Object parent = view.getParent();
        if (parent instanceof View) {
            m2753H((View) parent, fArr);
            float f = -view.getScrollX();
            float f4 = -view.getScrollY();
            AbstractC1570n.m2971l(fArr2);
            AbstractC1570n.m2980u(fArr2, f, f4);
            AbstractC2905H.m5575q(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            AbstractC1570n.m2971l(fArr2);
            AbstractC1570n.m2980u(fArr2, left, top);
            AbstractC2905H.m5575q(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.f5313k;
            view.getLocationInWindow(iArr);
            float f5 = -view.getScrollX();
            float f6 = -view.getScrollY();
            AbstractC1570n.m2971l(fArr2);
            AbstractC1570n.m2980u(fArr2, f5, f6);
            AbstractC2905H.m5575q(fArr, fArr2);
            float f7 = iArr[0];
            float f8 = iArr[1];
            AbstractC1570n.m2971l(fArr2);
            AbstractC1570n.m2980u(fArr2, f7, f8);
            AbstractC2905H.m5575q(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        AbstractC1570n.m2972m(fArr2, matrix);
        AbstractC2905H.m5575q(fArr, fArr2);
    }

    /* JADX INFO: renamed from: I */
    public void m2754I(boolean z4, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f5312j)) {
            map = new HashMap((Map) this.f5312j);
        }
        synchronized (((Map) this.f5313k)) {
            map2 = new HashMap((Map) this.f5313k);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z4 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z4 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C3337b) entry2.getKey()).m5929b(new C2226d(status));
            }
        }
    }

    @Override // p173n1.InterfaceC2568m
    /* JADX INFO: renamed from: a */
    public Object mo1816a() {
        return (C2575t) this.f5312j;
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: b */
    public void mo2677b(boolean z4) {
        ((C2277i) ((C2277i) this.f5312j).f7823C.f5212j).f7840y = z4;
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: c */
    public void mo2755c(C2294i c2294i) {
        ((C2277i) this.f5312j).f7831p.f7799a = c2294i;
        ((C2276h) this.f5313k).f7813n.f7799a = c2294i;
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: d */
    public void mo2678d(int i4, double d3, double d4) {
        ((C2276h) this.f5313k).mo2759l(i4);
        ((C2277i) this.f5312j).f7823C.mo2678d(i4, d3, d4);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: e */
    public void mo2679e(int i4, int i5) {
        ((C2276h) this.f5313k).mo2759l(i4);
        ((C2277i) this.f5312j).f7823C.mo2679e(i4, i5);
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: f */
    public boolean mo2756f(int i4) {
        ((C2276h) this.f5313k).mo2759l(i4);
        return ((C2277i) this.f5312j).mo2756f(i4);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: g */
    public void mo2680g(C1494i c1494i, C1240i c1240i) {
        ((C2276h) this.f5313k).mo2759l(c1494i.f5208a);
        ((C2277i) this.f5312j).f7823C.mo2680g(c1494i, c1240i);
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        C1485d c1485d = new C1485d(14);
        C1485d c1485d2 = new C1485d(13);
        Object obj = ((InterfaceC2156a) this.f5312j).get();
        InterfaceC2156a interfaceC2156a = (InterfaceC2156a) this.f5313k;
        return new C1641i(c1485d, c1485d2, C1633a.f5484f, (C1643k) obj, interfaceC2156a);
    }

    @Override // p110Z2.InterfaceC1526e
    /* JADX INFO: renamed from: h */
    public void mo110h(ByteBuffer byteBuffer, C1273g c1273g) throws Throwable {
        switch (this.f5311i) {
            case 0:
                C0417j c0417j = (C0417j) this.f5313k;
                try {
                    ((InterfaceC1524c) this.f5312j).mo16d(((InterfaceC1534m) c0417j.f2045k).mo2775b(byteBuffer), new C3422L(this, c1273g));
                } catch (RuntimeException e2) {
                    Log.e("BasicMessageChannel#" + ((String) c0417j.f2044j), "Failed to handle message", e2);
                    c1273g.mo2127a(null);
                    return;
                }
                break;
            default:
                C1530i c1530i = (C1530i) this.f5313k;
                InterfaceC1536o interfaceC1536o = c1530i.f5321c;
                try {
                    ((InterfaceC1535n) this.f5312j).mo18f(interfaceC1536o.mo2779d(byteBuffer), new C1497l(this, 1, c1273g));
                } catch (RuntimeException e4) {
                    Log.e("MethodChannel#" + c1530i.f5320b, "Failed to handle method call", e4);
                    c1273g.mo2127a(interfaceC1536o.mo2777b(e4.getMessage(), Log.getStackTraceString(e4)));
                }
                break;
        }
    }

    @Override // p191r0.InterfaceC2932V
    /* JADX INFO: renamed from: i */
    public void mo2757i(View view, float[] fArr) {
        AbstractC1570n.m2971l(fArr);
        m2753H(view, fArr);
    }

    @Override // p220x2.InterfaceC3336a
    /* JADX INFO: renamed from: j */
    public void mo2758j(C1395b c1395b) {
        ((Map) ((C1522a) this.f5313k).f5313k).remove((C3337b) this.f5312j);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: k */
    public void mo2681k(C1493h c1493h) {
        ((C2276h) this.f5313k).mo2759l(c1493h.f5192a);
        ((C2277i) this.f5312j).f7823C.mo2681k(c1493h);
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: l */
    public void mo2759l(int i4) {
        ((C2276h) this.f5313k).mo2759l(i4);
        ((C2277i) this.f5312j).mo2759l(i4);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: m */
    public void mo2682m(int i4) {
        ((C2276h) this.f5313k).mo2759l(i4);
        ((C2277i) this.f5312j).f7823C.mo2682m(i4);
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: n */
    public void mo2760n() {
        ((C2277i) this.f5312j).mo2760n();
        ((C2276h) this.f5313k).mo2760n();
    }

    @Override // p199t.InterfaceC3077I
    /* JADX INFO: renamed from: o */
    public Object mo2761o(C3111i0 c3111i0, float f, InterfaceC2542c interfaceC2542c) {
        return AbstractC0624y.m1196A((C3086S) this.f5313k, new C3116l(f, this, c3111i0, null), interfaceC2542c);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: p */
    public void mo2683p(C1143g c1143g) {
        ((C2277i) this.f5312j).f7823C.mo2683p(c1143g);
        throw null;
    }

    @Override // p173n1.InterfaceC2568m
    /* JADX INFO: renamed from: q */
    public boolean mo1817q(CharSequence charSequence, int i4, int i5, C2572q c2572q) {
        if ((c2572q.f8837c & 4) > 0) {
            return true;
        }
        if (((C2575t) this.f5312j) == null) {
            this.f5312j = new C2575t(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C2316a) this.f5313k).getClass();
        ((C2575t) this.f5312j).setSpan(new C2573r(c2572q), i4, i5, 33);
        return true;
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: r */
    public void mo2684r(int i4) {
        ((C2276h) this.f5313k).mo2759l(i4);
        ((C2277i) this.f5312j).f7823C.mo2684r(i4);
    }

    @Override // p106Y2.InterfaceC1495j
    /* JADX INFO: renamed from: s */
    public long mo2685s(C1143g c1143g) {
        ((C2277i) this.f5312j).f7823C.mo2685s(c1143g);
        throw null;
    }

    @Override // p177o0.InterfaceC2634Q
    /* JADX INFO: renamed from: t */
    public boolean mo2762t(Object obj, Object obj2) {
        C3321n c3321n = (C3321n) this.f5312j;
        c3321n.m5925b(obj);
        c3321n.m5925b(obj2);
        return true;
    }

    public String toString() {
        switch (this.f5311i) {
            case 13:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f5313k.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f5312j;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    sb.append((String) arrayList.get(i4));
                    if (i4 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 18:
                return ((C2794q0) this.f5313k).toString();
            default:
                return super.toString();
        }
    }

    @Override // p177o0.InterfaceC2634Q
    /* JADX INFO: renamed from: u */
    public void mo2763u(C2633P c2633p) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f5313k;
        linkedHashMap.clear();
        Iterator it = c2633p.f9005i.iterator();
        while (it.hasNext()) {
            ((C3321n) this.f5312j).m5925b(it.next());
            Integer num = (Integer) linkedHashMap.get(null);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(null, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m2764v(long j4) {
        Object obj;
        List list = (List) ((C1522a) this.f5313k).f5312j;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (C2393l.m4709a(((C2397p) obj).f8325a, j4)) {
                break;
            }
            i4++;
        }
        C2397p c2397p = (C2397p) obj;
        if (c2397p != null) {
            return c2397p.f8332h;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public void m2765w(Object obj, String str) {
        ((ArrayList) this.f5312j).add(AbstractC0025a.m59u(str, "=", String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: x */
    public void m2766x(C2736A c2736a) {
        if (c2736a.m5227C()) {
            ((C2794q0) this.f5313k).add(c2736a);
        } else {
            AbstractC2350m.m4566D("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m2767y(C2736A c2736a, boolean z4) {
        C1522a c1522a = (C1522a) this.f5313k;
        C1522a c1522a2 = (C1522a) this.f5312j;
        if (z4) {
            c1522a2.m2766x(c2736a);
            c1522a.m2766x(c2736a);
        } else {
            if (((C2794q0) c1522a2.f5313k).contains(c2736a)) {
                return;
            }
            c1522a.m2766x(c2736a);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m2768z() {
        C2484h0 c2484h0;
        ImageView imageView = (ImageView) this.f5312j;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = AbstractC2511x.f8702a;
        }
        if (drawable == null || (c2484h0 = (C2484h0) this.f5313k) == null) {
            return;
        }
        C2493m.m4842c(drawable, c2484h0, imageView.getDrawableState());
    }

    public /* synthetic */ C1522a(int i4, boolean z4) {
        this.f5311i = i4;
    }

    public /* synthetic */ C1522a(Object obj, int i4, Object obj2) {
        this.f5311i = i4;
        this.f5313k = obj;
        this.f5312j = obj2;
    }

    public C1522a(int i4) {
        this.f5311i = i4;
        switch (i4) {
            case 14:
                C2145d c2145d = C2145d.f7412c;
                this.f5312j = new SparseIntArray();
                this.f5313k = c2145d;
                break;
            case 15:
            case 16:
            case 17:
            case 20:
            case 24:
            default:
                this.f5312j = Collections.synchronizedMap(new WeakHashMap());
                this.f5313k = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 18:
                this.f5312j = AbstractC2686a.m5178H(C2781k.f9545k);
                this.f5313k = new C2794q0(new C2768d0(1));
                break;
            case 19:
                this.f5312j = new C1522a(18);
                this.f5313k = new C1522a(18);
                break;
            case 21:
                this.f5312j = new C0902d(new C2736A[16]);
                break;
            case 22:
                this.f5312j = new ArrayList();
                this.f5313k = new HashMap();
                new HashMap();
                break;
            case 23:
                this.f5312j = C0713d.m1369G(Boolean.FALSE, C0702Z.f2914n);
                break;
            case 25:
                this.f5312j = new C0902d(new Reference[16]);
                this.f5313k = new ReferenceQueue();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1522a(int i4, Object obj) {
        this(23);
        this.f5311i = i4;
        switch (i4) {
            case 23:
                this.f5313k = C0713d.m1369G(obj, C0702Z.f2914n);
                C0713d.m1369G(obj, C0702Z.f2914n);
                break;
            default:
                this.f5313k = obj;
                this.f5312j = new ArrayList();
                break;
        }
    }

    public C1522a(String str, AbstractC1541a abstractC1541a, C1485d c1485d) {
        this.f5311i = 5;
        this.f5313k = str;
        this.f5312j = abstractC1541a;
    }

    public C1522a(InterfaceC1845a interfaceC1845a, C0020c c0020c) {
        this.f5311i = 4;
        this.f5312j = interfaceC1845a;
        this.f5313k = c0020c;
        c0020c.f43j = new C1496k(16, this);
    }

    public C1522a(View view, InputMethodManager inputMethodManager, C1496k c1496k) {
        this.f5311i = 6;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f5313k = view;
        this.f5312j = inputMethodManager;
        c1496k.f5212j = this;
    }

    public C1522a(C3359d c3359d, C0629b c0629b, C3380y c3380y) {
        this.f5311i = 27;
        this.f5312j = c3359d;
        this.f5313k = c0629b;
    }

    public C1522a(ImageView imageView) {
        this.f5311i = 15;
        this.f5312j = imageView;
    }

    public C1522a(C3321n c3321n) {
        this.f5311i = 28;
        this.f5312j = c3321n;
        this.f5313k = new LinkedHashMap();
    }

    public C1522a(C2887w c2887w) {
        this.f5311i = 26;
        this.f5312j = c2887w;
        this.f5313k = AbstractC1653a.f5770b;
    }

    public C1522a(float[] fArr) {
        this.f5311i = 24;
        this.f5312j = fArr;
        this.f5313k = new int[2];
    }
}
