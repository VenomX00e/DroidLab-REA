package p027F1;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p111a.AbstractC1541a;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p156j3.C2357t;
import p190r.AbstractC2864i;
import p195s.AbstractC3030Y;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0463f extends AbstractC1541a {

    /* JADX INFO: renamed from: b */
    public final Object f2182b;

    /* JADX INFO: renamed from: c */
    public final String f2183c;

    /* JADX INFO: renamed from: d */
    public final int f2184d;

    /* JADX INFO: renamed from: e */
    public final C0466i f2185e;

    public C0463f(Object obj, String str, C0458a c0458a, int i4) {
        Collection collectionM4591t;
        AbstractC3284h.m5898e(obj, "value");
        AbstractC3030Y.m5730a(i4, "verificationMode");
        this.f2182b = obj;
        this.f2183c = str;
        this.f2184d = i4;
        String strM2796B = AbstractC1541a.m2796B(obj, str);
        AbstractC3284h.m5898e(strM2796B, "message");
        C0466i c0466i = new C0466i(strM2796B);
        StackTraceElement[] stackTrace = c0466i.getStackTrace();
        AbstractC3284h.m5897d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            collectionM4591t = C2357t.f8136i;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                collectionM4591t = AbstractC2348k.m4541w0(stackTrace);
            } else if (length == 1) {
                collectionM4591t = AbstractC2350m.m4591t(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i5 = length2 - length; i5 < length2; i5++) {
                    arrayList.add(stackTrace[i5]);
                }
                collectionM4591t = arrayList;
            }
        }
        c0466i.setStackTrace((StackTraceElement[]) collectionM4591t.toArray(new StackTraceElement[0]));
        this.f2185e = c0466i;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: R */
    public final AbstractC1541a mo1052R(String str, InterfaceC3204c interfaceC3204c) {
        return this;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: u */
    public final Object mo1053u() throws C0466i {
        int iM5506d = AbstractC2864i.m5506d(this.f2184d);
        if (iM5506d == 0) {
            throw this.f2185e;
        }
        if (iM5506d != 1) {
            if (iM5506d == 2) {
                return null;
            }
            throw new C0017c();
        }
        String strM2796B = AbstractC1541a.m2796B(this.f2182b, this.f2183c);
        AbstractC3284h.m5898e(strM2796B, "message");
        Log.d("g", strM2796B);
        return null;
    }
}
