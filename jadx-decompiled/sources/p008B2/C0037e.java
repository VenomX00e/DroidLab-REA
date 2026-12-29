package p008B2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p003A2.C0018a;
import p099W1.EnumC1438c;
import p225y2.C3451b;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;
import p225y2.InterfaceC3455f;

/* JADX INFO: renamed from: B2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0037e implements InterfaceC3454e {

    /* JADX INFO: renamed from: f */
    public static final Charset f85f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final C3452c f86g;

    /* JADX INFO: renamed from: h */
    public static final C3452c f87h;

    /* JADX INFO: renamed from: i */
    public static final C0018a f88i;

    /* JADX INFO: renamed from: a */
    public OutputStream f89a;

    /* JADX INFO: renamed from: b */
    public final HashMap f90b;

    /* JADX INFO: renamed from: c */
    public final HashMap f91c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3453d f92d;

    /* JADX INFO: renamed from: e */
    public final C0040h f93e = new C0040h(this);

    static {
        C0033a c0033a = new C0033a(1);
        HashMap map = new HashMap();
        map.put(InterfaceC0036d.class, c0033a);
        f86g = new C3452c("key", Collections.unmodifiableMap(new HashMap(map)));
        C0033a c0033a2 = new C0033a(2);
        HashMap map2 = new HashMap();
        map2.put(InterfaceC0036d.class, c0033a2);
        f87h = new C3452c("value", Collections.unmodifiableMap(new HashMap(map2)));
        f88i = new C0018a(1);
    }

    public C0037e(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, InterfaceC3453d interfaceC3453d) {
        this.f89a = byteArrayOutputStream;
        this.f90b = map;
        this.f91c = map2;
        this.f92d = interfaceC3453d;
    }

    /* JADX INFO: renamed from: f */
    public static int m76f(C3452c c3452c) {
        InterfaceC0036d interfaceC0036d = (InterfaceC0036d) ((Annotation) c3452c.f11731b.get(InterfaceC0036d.class));
        if (interfaceC0036d != null) {
            return ((C0033a) interfaceC0036d).f81a;
        }
        throw new C3451b("Field has no @Protobuf config");
    }

    @Override // p225y2.InterfaceC3454e
    /* JADX INFO: renamed from: a */
    public final InterfaceC3454e mo30a(C3452c c3452c, long j4) throws IOException {
        if (j4 == 0) {
            return this;
        }
        InterfaceC0036d interfaceC0036d = (InterfaceC0036d) ((Annotation) c3452c.f11731b.get(InterfaceC0036d.class));
        if (interfaceC0036d == null) {
            throw new C3451b("Field has no @Protobuf config");
        }
        m80g(((C0033a) interfaceC0036d).f81a << 3);
        m81h(j4);
        return this;
    }

    @Override // p225y2.InterfaceC3454e
    /* JADX INFO: renamed from: b */
    public final InterfaceC3454e mo31b(C3452c c3452c, Object obj) {
        m78d(c3452c, obj, true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m77c(C3452c c3452c, int i4, boolean z4) {
        if (z4 && i4 == 0) {
            return;
        }
        InterfaceC0036d interfaceC0036d = (InterfaceC0036d) ((Annotation) c3452c.f11731b.get(InterfaceC0036d.class));
        if (interfaceC0036d == null) {
            throw new C3451b("Field has no @Protobuf config");
        }
        m80g(((C0033a) interfaceC0036d).f81a << 3);
        m80g(i4);
    }

    /* JADX INFO: renamed from: d */
    public final void m78d(C3452c c3452c, Object obj, boolean z4) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z4 && charSequence.length() == 0) {
                return;
            }
            m80g((m76f(c3452c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f85f);
            m80g(bytes.length);
            this.f89a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m78d(c3452c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m79e(f88i, c3452c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z4 && dDoubleValue == 0.0d) {
                return;
            }
            m80g((m76f(c3452c) << 3) | 1);
            this.f89a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z4 && fFloatValue == 0.0f) {
                return;
            }
            m80g((m76f(c3452c) << 3) | 5);
            this.f89a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z4 && jLongValue == 0) {
                return;
            }
            InterfaceC0036d interfaceC0036d = (InterfaceC0036d) ((Annotation) c3452c.f11731b.get(InterfaceC0036d.class));
            if (interfaceC0036d == null) {
                throw new C3451b("Field has no @Protobuf config");
            }
            m80g(((C0033a) interfaceC0036d).f81a << 3);
            m81h(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            m77c(c3452c, ((Boolean) obj).booleanValue() ? 1 : 0, z4);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z4 && bArr.length == 0) {
                return;
            }
            m80g((m76f(c3452c) << 3) | 2);
            m80g(bArr.length);
            this.f89a.write(bArr);
            return;
        }
        InterfaceC3453d interfaceC3453d = (InterfaceC3453d) this.f90b.get(obj.getClass());
        if (interfaceC3453d != null) {
            m79e(interfaceC3453d, c3452c, obj, z4);
            return;
        }
        InterfaceC3455f interfaceC3455f = (InterfaceC3455f) this.f91c.get(obj.getClass());
        if (interfaceC3455f != null) {
            C0040h c0040h = this.f93e;
            c0040h.f101a = false;
            c0040h.f103c = c3452c;
            c0040h.f102b = z4;
            interfaceC3455f.mo11a(obj, c0040h);
            return;
        }
        if (obj instanceof EnumC1438c) {
            m77c(c3452c, ((EnumC1438c) obj).f5071i, true);
        } else if (obj instanceof Enum) {
            m77c(c3452c, ((Enum) obj).ordinal(), true);
        } else {
            m79e(this.f92d, c3452c, obj, z4);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m79e(InterfaceC3453d interfaceC3453d, C3452c c3452c, Object obj, boolean z4) throws IOException {
        C0034b c0034b = new C0034b();
        c0034b.f82i = 0L;
        try {
            OutputStream outputStream = this.f89a;
            this.f89a = c0034b;
            try {
                interfaceC3453d.mo11a(obj, this);
                this.f89a = outputStream;
                long j4 = c0034b.f82i;
                c0034b.close();
                if (z4 && j4 == 0) {
                    return;
                }
                m80g((m76f(c3452c) << 3) | 2);
                m81h(j4);
                interfaceC3453d.mo11a(obj, this);
            } catch (Throwable th) {
                this.f89a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c0034b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m80g(int i4) throws IOException {
        while ((i4 & (-128)) != 0) {
            this.f89a.write((i4 & 127) | 128);
            i4 >>>= 7;
        }
        this.f89a.write(i4 & 127);
    }

    /* JADX INFO: renamed from: h */
    public final void m81h(long j4) throws IOException {
        while (((-128) & j4) != 0) {
            this.f89a.write((((int) j4) & 127) | 128);
            j4 >>>= 7;
        }
        this.f89a.write(((int) j4) & 127);
    }
}
