package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.H0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1882H0 extends LinkedHashMap {

    /* JADX INFO: renamed from: j */
    public static final C1882H0 f6553j;

    /* JADX INFO: renamed from: i */
    public boolean f6554i = true;

    static {
        C1882H0 c1882h0 = new C1882H0();
        f6553j = c1882h0;
        c1882h0.f6554i = false;
    }

    /* JADX INFO: renamed from: a */
    public static int m3833a(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof EnumC1953k1) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = AbstractC1861A0.f6498a;
        int length = bArr.length;
        for (byte b4 : bArr) {
            length = (length * 31) + b4;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    public final void m3834b() {
        if (!this.f6554i) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m3834b();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM3833a = 0;
        for (Map.Entry entry : entrySet()) {
            iM3833a += m3833a(entry.getValue()) ^ m3833a(entry.getKey());
        }
        return iM3833a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m3834b();
        Charset charset = AbstractC1861A0.f6498a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m3834b();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC1861A0.f6498a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m3834b();
        return super.remove(obj);
    }
}
