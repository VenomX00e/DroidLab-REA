package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p005B.AbstractC0025a;
import p043I3.C0870Q;
import p043I3.InterfaceC0855B;
import p098W0.AbstractC1428a;
import p152i3.C2239f;
import p156j3.AbstractC2360w;
import p156j3.C2358u;
import p167m.C2528a;
import p172n.C2553d;
import p172n.C2555f;
import p216w3.AbstractC3284h;
import p229z1.InterfaceC3492d;

/* JADX INFO: renamed from: androidx.lifecycle.K */
/* JADX INFO: loaded from: classes.dex */
public final class C1747K {

    /* JADX INFO: renamed from: f */
    public static final Class[] f6077f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f6078a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f6079b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f6080c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f6081d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC3492d f6082e;

    public C1747K(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f6078a = linkedHashMap;
        this.f6079b = new LinkedHashMap();
        this.f6080c = new LinkedHashMap();
        this.f6081d = new LinkedHashMap();
        this.f6082e = new C1746J(0, this);
        linkedHashMap.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m3573a(C1747K c1747k) {
        Map mapSingletonMap;
        LinkedHashMap linkedHashMap = c1747k.f6078a;
        LinkedHashMap linkedHashMap2 = c1747k.f6079b;
        AbstractC3284h.m5898e(linkedHashMap2, "<this>");
        int size = linkedHashMap2.size();
        if (size == 0) {
            mapSingletonMap = C2358u.f8137i;
        } else if (size != 1) {
            mapSingletonMap = AbstractC2360w.m4619r(linkedHashMap2);
        } else {
            AbstractC3284h.m5898e(linkedHashMap2, "<this>");
            Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
            mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
            AbstractC3284h.m5897d(mapSingletonMap, "with(...)");
        }
        Iterator it = mapSingletonMap.entrySet().iterator();
        while (true) {
            int i4 = 0;
            if (!it.hasNext()) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                C2239f[] c2239fArr = {new C2239f("keys", arrayList), new C2239f("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i4 < 2) {
                    C2239f c2239f = c2239fArr[i4];
                    String str2 = (String) c2239f.f7683i;
                    Object obj = c2239f.f7684j;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        AbstractC3284h.m5895b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        AbstractC1428a.m2530a(bundle, str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        AbstractC1428a.m2531b(bundle, str2, (SizeF) obj);
                    }
                    i4++;
                }
                return bundle;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            String str3 = (String) entry2.getKey();
            Bundle bundleMo3572a = ((InterfaceC3492d) entry2.getValue()).mo3572a();
            AbstractC3284h.m5898e(str3, "key");
            if (bundleMo3572a != null) {
                Class[] clsArr = f6077f;
                while (true) {
                    if (i4 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + bundleMo3572a.getClass() + " into saved state");
                    }
                    Class cls = clsArr[i4];
                    AbstractC3284h.m5895b(cls);
                    if (cls.isInstance(bundleMo3572a)) {
                        break;
                    }
                    i4++;
                }
            }
            Object obj2 = c1747k.f6080c.get(str3);
            C1738B c1738b = obj2 instanceof C1738B ? (C1738B) obj2 : null;
            if (c1738b != null) {
                ((C2528a) C2528a.m4946o().f8744a).getClass();
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    throw new IllegalStateException(AbstractC0025a.m48j("Cannot invoke ", "setValue", " on a background thread"));
                }
                c1738b.f6061e++;
                c1738b.f6059c = bundleMo3572a;
                if (c1738b.f6062f) {
                    c1738b.f6063g = true;
                } else {
                    c1738b.f6062f = true;
                    do {
                        c1738b.f6063g = false;
                        C2555f c2555f = c1738b.f6058b;
                        c2555f.getClass();
                        C2553d c2553d = new C2553d(c2555f);
                        c2555f.f8797k.put(c2553d, Boolean.FALSE);
                        while (c2553d.hasNext()) {
                            c1738b.m3566a((AbstractC1737A) ((Map.Entry) c2553d.next()).getValue());
                            if (c1738b.f6063g) {
                                break;
                            }
                        }
                    } while (c1738b.f6063g);
                    c1738b.f6062f = false;
                }
            } else {
                linkedHashMap.put(str3, bundleMo3572a);
            }
            InterfaceC0855B interfaceC0855B = (InterfaceC0855B) c1747k.f6081d.get(str3);
            if (interfaceC0855B != null) {
                ((C0870Q) interfaceC0855B).m1670f(bundleMo3572a);
            }
        }
    }

    public C1747K() {
        this.f6078a = new LinkedHashMap();
        this.f6079b = new LinkedHashMap();
        this.f6080c = new LinkedHashMap();
        this.f6081d = new LinkedHashMap();
        this.f6082e = new C1746J(0, this);
    }
}
