package p162l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import androidx.lifecycle.C1758W;
import androidx.lifecycle.InterfaceC1757V;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;
import p006B0.C0030b;
import p013C2.RunnableC0095V;
import p023E2.C0417j;
import p035H.C0713d;
import p053K3.C1000t;
import p068O1.C1125D;
import p072P0.AbstractC1223s;
import p080R0.AbstractC1312d;
import p084S0.AbstractC1325g;
import p084S0.InterfaceC1320b;
import p088T0.AbstractC1370d;
import p088T0.AbstractC1371e;
import p088T0.AbstractC1373g;
import p143h.AbstractC2135a;
import p155j2.C2316a;
import p158k0.C2396o;
import p159k1.C2412i;
import p169m1.ChoreographerFrameCallbackC2532a;
import p173n1.C2559d;
import p173n1.C2571p;
import p173n1.C2572q;
import p173n1.InterfaceC2562g;
import p173n1.InterfaceC2568m;
import p176o.C2606o;
import p177o0.C2631N;
import p178o1.C2661a;
import p186q0.C2736A;
import p186q0.InterfaceC2772f0;
import p191r0.C2974r;
import p199t.C3143y0;
import p216w3.AbstractC3284h;
import p217x.C3321n;
import p217x.InterfaceC3305G;
import p224y1.AbstractC3424a;

/* JADX INFO: renamed from: l.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2488j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8626a;

    /* JADX INFO: renamed from: b */
    public Object f8627b;

    /* JADX INFO: renamed from: c */
    public Object f8628c;

    /* JADX INFO: renamed from: d */
    public Object f8629d;

    public /* synthetic */ C2488j0() {
        this.f8626a = 4;
    }

    /* JADX INFO: renamed from: k */
    public static C2488j0 m4819k(Context context, AttributeSet attributeSet, int[] iArr, int i4) {
        return new C2488j0(context, context.obtainStyledAttributes(attributeSet, iArr, i4, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m4820a() {
        ((ArrayList) this.f8628c).clear();
        this.f8629d = this.f8627b;
        ((C2736A) this.f8627b).m5234J();
    }

    /* JADX INFO: renamed from: b */
    public void m4821b(Object obj) {
        ((ArrayList) this.f8628c).add(this.f8629d);
        this.f8629d = obj;
    }

    /* JADX INFO: renamed from: c */
    public int m4822c(int i4, int i5) {
        ArrayList arrayList = (ArrayList) this.f8629d;
        int size = arrayList.size();
        while (i5 < size) {
            ((AbstractC3424a) arrayList.get(i5)).getClass();
            i5++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: d */
    public ColorStateList m4823d(int i4) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f8628c;
        if (typedArray.hasValue(i4) && (resourceId = typedArray.getResourceId(i4, 0)) != 0) {
            Context context = (Context) this.f8627b;
            Object obj = AbstractC2135a.f7394a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i4);
    }

    /* JADX INFO: renamed from: e */
    public Object m4824e() {
        return this.f8629d;
    }

    /* JADX INFO: renamed from: f */
    public Drawable m4825f(int i4) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f8628c;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0) ? typedArray.getDrawable(i4) : AbstractC2135a.m4324a((Context) this.f8627b, resourceId);
    }

    /* JADX INFO: renamed from: g */
    public Typeface m4826g(int i4, int i5, C2501q c2501q) {
        int resourceId = ((TypedArray) this.f8628c).getResourceId(i4, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.f8629d) == null) {
                this.f8629d = new TypedValue();
            }
            Context context = (Context) this.f8627b;
            TypedValue typedValue = (TypedValue) this.f8629d;
            Object obj = AbstractC1325g.f4791a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    c2501q.m4847b(-3);
                    return null;
                }
                int i6 = typedValue.assetCookie;
                C2606o c2606o = AbstractC1373g.f4926b;
                Typeface typeface = (Typeface) c2606o.m5027a(AbstractC1373g.m2441b(resources, resourceId, string, i6, i5));
                int i7 = 24;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0095V(c2501q, i7, typeface));
                    return typeface;
                }
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        InterfaceC1320b interfaceC1320bM2358D = AbstractC1312d.m2358D(resources.getXml(resourceId), resources);
                        if (interfaceC1320bM2358D != null) {
                            return AbstractC1373g.m2440a(context, interfaceC1320bM2358D, resources, resourceId, string, typedValue.assetCookie, i5, c2501q, true);
                        }
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        c2501q.m4847b(-3);
                        return null;
                    }
                    int i8 = typedValue.assetCookie;
                    Typeface typefaceMo2399m = AbstractC1373g.f4925a.mo2399m(context, resources, resourceId, string, i5);
                    if (typefaceMo2399m != null) {
                        c2606o.m5028b(AbstractC1373g.m2441b(resources, resourceId, string, i8, i5), typefaceMo2399m);
                    }
                    if (typefaceMo2399m != null) {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0095V(c2501q, i7, typefaceMo2399m));
                    } else {
                        c2501q.m4847b(-3);
                    }
                    return typefaceMo2399m;
                } catch (IOException e2) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e2);
                    c2501q.m4847b(-3);
                    return null;
                } catch (XmlPullParserException e4) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e4);
                    c2501q.m4847b(-3);
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public View m4827h(int i4) {
        return ((RecyclerView) ((C2396o) this.f8627b).f8324j).getChildAt(i4);
    }

    /* JADX INFO: renamed from: i */
    public int m4828i() {
        return ((RecyclerView) ((C2396o) this.f8627b).f8324j).getChildCount();
    }

    /* JADX INFO: renamed from: j */
    public boolean m4829j(CharSequence charSequence, int i4, int i5, C2572q c2572q) {
        if ((c2572q.f8837c & 3) == 0) {
            InterfaceC2562g interfaceC2562g = (InterfaceC2562g) this.f8629d;
            C2661a c2661aM4972b = c2572q.m4972b();
            int iM5124a = c2661aM4972b.m5124a(8);
            if (iM5124a != 0) {
                c2661aM4972b.f9064b.getShort(iM5124a + c2661aM4972b.f9063a);
            }
            C2559d c2559d = (C2559d) interfaceC2562g;
            c2559d.getClass();
            ThreadLocal threadLocal = C2559d.f8800b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i4 < i5) {
                sb.append(charSequence.charAt(i4));
                i4++;
            }
            TextPaint textPaint = c2559d.f8801a;
            String string = sb.toString();
            int i6 = AbstractC1371e.f4922a;
            boolean zM2437a = AbstractC1370d.m2437a(textPaint, string);
            int i7 = c2572q.f8837c & 4;
            c2572q.f8837c = zM2437a ? i7 | 2 : i7 | 1;
        }
        return (c2572q.f8837c & 3) == 2;
    }

    /* JADX INFO: renamed from: l */
    public void m4830l() {
        InterfaceC2772f0 interfaceC2772f0 = ((C2736A) this.f8627b).f9328q;
        if (interfaceC2772f0 != null) {
            ((C2974r) interfaceC2772f0).m5676v();
        }
    }

    /* JADX INFO: renamed from: m */
    public Object m4831m(CharSequence charSequence, int i4, int i5, int i6, boolean z4, InterfaceC2568m interfaceC2568m) {
        int i7;
        char c2;
        C0030b c0030b = new C0030b((C2571p) ((C0417j) this.f8628c).f2045k);
        int iCodePointAt = Character.codePointAt(charSequence, i4);
        int i8 = 0;
        boolean zMo1817q = true;
        int iCharCount = i4;
        loop0: while (true) {
            i7 = iCharCount;
            while (true) {
                if (iCharCount < i5 && i8 < i6 && zMo1817q) {
                    SparseArray sparseArray = ((C2571p) c0030b.f76f).f8832a;
                    C2571p c2571p = sparseArray == null ? null : (C2571p) sparseArray.get(iCodePointAt);
                    if (c0030b.f72b == 2) {
                        if (c2571p != null) {
                            c0030b.f76f = c2571p;
                            c0030b.f74d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                c0030b.m68c();
                            } else if (iCodePointAt != 65039) {
                                C2571p c2571p2 = (C2571p) c0030b.f76f;
                                if (c2571p2.f8833b != null) {
                                    if (c0030b.f74d != 1) {
                                        c0030b.f77g = c2571p2;
                                        c0030b.m68c();
                                    } else if (c0030b.m69d()) {
                                        c0030b.f77g = (C2571p) c0030b.f76f;
                                        c0030b.m68c();
                                    } else {
                                        c0030b.m68c();
                                    }
                                    c2 = 3;
                                } else {
                                    c0030b.m68c();
                                }
                            }
                            c2 = 1;
                        }
                        c2 = 2;
                    } else if (c2571p == null) {
                        c0030b.m68c();
                        c2 = 1;
                    } else {
                        c0030b.f72b = 2;
                        c0030b.f76f = c2571p;
                        c0030b.f74d = 1;
                        c2 = 2;
                    }
                    c0030b.f73c = iCodePointAt;
                    if (c2 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i7)) + i7;
                        if (iCharCount >= i5) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c2 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i5) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c2 == 3) {
                        if (!z4 && m4829j(charSequence, i7, iCharCount, ((C2571p) c0030b.f77g).f8833b)) {
                            break;
                        }
                        zMo1817q = interfaceC2568m.mo1817q(charSequence, i7, iCharCount, ((C2571p) c0030b.f77g).f8833b);
                        i8++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (c0030b.f72b == 2 && ((C2571p) c0030b.f76f).f8833b != null && ((c0030b.f74d > 1 || c0030b.m69d()) && i8 < i6 && zMo1817q && (z4 || !m4829j(charSequence, i7, iCharCount, ((C2571p) c0030b.f76f).f8833b)))) {
            interfaceC2568m.mo1817q(charSequence, i7, iCharCount, ((C2571p) c0030b.f76f).f8833b);
        }
        return interfaceC2568m.mo1816a();
    }

    /* JADX INFO: renamed from: n */
    public void m4832n() {
        ((TypedArray) this.f8628c).recycle();
    }

    /* JADX INFO: renamed from: o */
    public void m4833o(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC3424a abstractC3424a = (AbstractC3424a) arrayList.get(i4);
            abstractC3424a.getClass();
            C1125D c1125d = (C1125D) this.f8627b;
            Object[] objArr = (Object[]) c1125d.f4149b;
            AbstractC3284h.m5898e(abstractC3424a, "instance");
            int i5 = c1125d.f4148a;
            for (int i6 = 0; i6 < i5; i6++) {
                if (objArr[i6] == abstractC3424a) {
                    throw new IllegalStateException("Already in the pool!");
                }
            }
            int i7 = c1125d.f4148a;
            if (i7 < objArr.length) {
                objArr[i7] = abstractC3424a;
                c1125d.f4148a = i7 + 1;
            }
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: p */
    public void m4834p() {
        ArrayList arrayList = (ArrayList) this.f8628c;
        if (arrayList.isEmpty()) {
            C0713d.m1378P("empty stack");
            throw null;
        }
        this.f8629d = arrayList.remove(arrayList.size() - 1);
    }

    public String toString() {
        switch (this.f8626a) {
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return ((C3143y0) this.f8628c).toString() + ", hidden list:" + ((ArrayList) this.f8629d).size();
            default:
                return super.toString();
        }
    }

    public C2488j0(C1758W c1758w, InterfaceC1757V interfaceC1757V, AbstractC1223s abstractC1223s) {
        this.f8626a = 5;
        AbstractC3284h.m5898e(c1758w, "store");
        AbstractC3284h.m5898e(abstractC1223s, "extras");
        this.f8627b = c1758w;
        this.f8628c = interfaceC1757V;
        this.f8629d = abstractC1223s;
    }

    public C2488j0(C2396o c2396o, char c2) {
        this.f8626a = 8;
        this.f8627b = c2396o;
        this.f8628c = new C3143y0();
        this.f8629d = new ArrayList();
    }

    public C2488j0(Context context, TypedArray typedArray) {
        this.f8626a = 0;
        this.f8627b = context;
        this.f8628c = typedArray;
    }

    public C2488j0(C2316a c2316a) {
        this.f8626a = 7;
        this.f8627b = new C1125D(30);
        this.f8628c = new ArrayList();
        this.f8629d = new ArrayList();
        new C2316a(18, this);
    }

    public C2488j0(C0417j c0417j, C2316a c2316a, C2559d c2559d, Set set) {
        this.f8626a = 2;
        this.f8627b = c2316a;
        this.f8628c = c0417j;
        this.f8629d = c2559d;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m4831m(str, 0, str.length(), 1, true, new C1000t(3, str));
        }
    }

    public C2488j0(C2736A c2736a) {
        this.f8626a = 3;
        this.f8627b = c2736a;
        this.f8628c = new ArrayList();
        this.f8629d = c2736a;
    }

    public C2488j0(C2396o c2396o) {
        this.f8626a = 1;
        this.f8626a = 1;
        this.f8627b = c2396o;
        this.f8628c = Choreographer.getInstance();
        this.f8629d = new ChoreographerFrameCallbackC2532a(this);
    }

    public C2488j0(C3321n c3321n, C2631N c2631n, InterfaceC3305G interfaceC3305G) {
        this.f8626a = 6;
        this.f8627b = c3321n;
        this.f8628c = c2631n;
        this.f8629d = interfaceC3305G;
    }
}
