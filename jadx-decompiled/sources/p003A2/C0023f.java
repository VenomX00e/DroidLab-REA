package p003A2;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p225y2.C3451b;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;
import p225y2.InterfaceC3455f;
import p225y2.InterfaceC3456g;

/* JADX INFO: renamed from: A2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0023f implements InterfaceC3454e, InterfaceC3456g {

    /* JADX INFO: renamed from: a */
    public final boolean f53a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f54b;

    /* JADX INFO: renamed from: c */
    public final Map f55c;

    /* JADX INFO: renamed from: d */
    public final Map f56d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC3453d f57e;

    /* JADX INFO: renamed from: f */
    public final boolean f58f;

    public C0023f(BufferedWriter bufferedWriter, HashMap map, HashMap map2, C0018a c0018a, boolean z4) {
        this.f54b = new JsonWriter(bufferedWriter);
        this.f55c = map;
        this.f56d = map2;
        this.f57e = c0018a;
        this.f58f = z4;
    }

    @Override // p225y2.InterfaceC3454e
    /* JADX INFO: renamed from: a */
    public final InterfaceC3454e mo30a(C3452c c3452c, long j4) throws IOException {
        String str = c3452c.f11730a;
        m36g();
        JsonWriter jsonWriter = this.f54b;
        jsonWriter.name(str);
        m36g();
        jsonWriter.value(j4);
        return this;
    }

    @Override // p225y2.InterfaceC3454e
    /* JADX INFO: renamed from: b */
    public final InterfaceC3454e mo31b(C3452c c3452c, Object obj) throws IOException {
        m35f(obj, c3452c.f11730a);
        return this;
    }

    @Override // p225y2.InterfaceC3456g
    /* JADX INFO: renamed from: c */
    public final InterfaceC3456g mo32c(String str) throws IOException {
        m36g();
        this.f54b.value(str);
        return this;
    }

    @Override // p225y2.InterfaceC3456g
    /* JADX INFO: renamed from: d */
    public final InterfaceC3456g mo33d(boolean z4) throws IOException {
        m36g();
        this.f54b.value(z4);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C0023f m34e(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f54b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m34e(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m35f(entry.getValue(), (String) key);
                    } catch (ClassCastException e2) {
                        throw new C3451b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e2);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            InterfaceC3453d interfaceC3453d = (InterfaceC3453d) this.f55c.get(obj.getClass());
            if (interfaceC3453d != null) {
                jsonWriter.beginObject();
                interfaceC3453d.mo11a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            InterfaceC3455f interfaceC3455f = (InterfaceC3455f) this.f56d.get(obj.getClass());
            if (interfaceC3455f != null) {
                interfaceC3455f.mo11a(obj, this);
                return this;
            }
            if (obj instanceof Enum) {
                String strName = ((Enum) obj).name();
                m36g();
                jsonWriter.value(strName);
                return this;
            }
            jsonWriter.beginObject();
            this.f57e.mo11a(obj, this);
            jsonWriter.endObject();
            return this;
        }
        if (obj instanceof byte[]) {
            m36g();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i4 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i4 < length) {
                jsonWriter.value(iArr[i4]);
                i4++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i4 < length2) {
                long j4 = jArr[i4];
                m36g();
                jsonWriter.value(j4);
                i4++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i4 < length3) {
                jsonWriter.value(dArr[i4]);
                i4++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i4 < length4) {
                jsonWriter.value(zArr[i4]);
                i4++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i4 < length5) {
                m34e(numberArr[i4]);
                i4++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i4 < length6) {
                m34e(objArr[i4]);
                i4++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C0023f m35f(Object obj, String str) throws IOException {
        boolean z4 = this.f58f;
        JsonWriter jsonWriter = this.f54b;
        if (z4) {
            if (obj == null) {
                return this;
            }
            m36g();
            jsonWriter.name(str);
            m34e(obj);
            return this;
        }
        m36g();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m34e(obj);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final void m36g() {
        if (!this.f53a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
