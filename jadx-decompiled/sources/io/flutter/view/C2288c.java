package io.flutter.view;

import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import io.flutter.plugin.platform.InterfaceC2275g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p074P2.InterfaceC1242k;
import p074P2.InterfaceC1243l;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: io.flutter.view.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2288c implements InterfaceC1242k, InterfaceC1243l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7852a;

    public /* synthetic */ C2288c(Object obj) {
        this.f7852a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m4453a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i4;
        C2293h c2293h;
        int i5;
        int i6;
        C2293h c2293h2;
        String str;
        float f;
        float f4;
        Integer num;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        C2294i c2294i = (C2294i) this.f7852a;
        HashMap map = c2294i.f7949g;
        InterfaceC2275g interfaceC2275g = c2294i.f7947e;
        ArrayList arrayList = c2294i.f7958p;
        ArrayList arrayList2 = new ArrayList();
        while (byteBuffer.hasRemaining()) {
            C2293h c2293hM4467b = c2294i.m4467b(byteBuffer.getInt());
            ArrayList arrayList3 = c2293hM4467b.f7907U;
            C2294i c2294i2 = c2293hM4467b.f7913a;
            c2293hM4467b.f7891E = true;
            c2293hM4467b.f7897K = c2293hM4467b.f7933r;
            c2293hM4467b.f7898L = c2293hM4467b.f7931p;
            c2293hM4467b.f7892F = c2293hM4467b.f7917c;
            c2293hM4467b.f7893G = c2293hM4467b.f7919d;
            c2293hM4467b.f7894H = c2293hM4467b.f7922g;
            c2293hM4467b.f7895I = c2293hM4467b.f7923h;
            c2293hM4467b.f7896J = c2293hM4467b.f7927l;
            c2293hM4467b.f7917c = byteBuffer.getLong();
            c2293hM4467b.f7919d = byteBuffer.getInt();
            c2293hM4467b.f7920e = byteBuffer.getInt();
            c2293hM4467b.f7921f = byteBuffer.getInt();
            c2293hM4467b.f7922g = byteBuffer.getInt();
            c2293hM4467b.f7923h = byteBuffer.getInt();
            c2293hM4467b.f7924i = byteBuffer.getInt();
            c2293hM4467b.f7925j = byteBuffer.getInt();
            c2293hM4467b.f7926k = byteBuffer.getInt();
            byteBuffer.getInt();
            c2293hM4467b.f7927l = byteBuffer.getFloat();
            c2293hM4467b.f7928m = byteBuffer.getFloat();
            c2293hM4467b.f7929n = byteBuffer.getFloat();
            c2293hM4467b.f7930o = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7931p = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7932q = C2293h.m4456f(byteBuffer, byteBufferArr);
            c2293hM4467b.f7933r = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7934s = C2293h.m4456f(byteBuffer, byteBufferArr);
            c2293hM4467b.f7935t = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7936u = C2293h.m4456f(byteBuffer, byteBufferArr);
            c2293hM4467b.f7937v = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7938w = C2293h.m4456f(byteBuffer, byteBufferArr);
            c2293hM4467b.f7939x = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7940y = C2293h.m4456f(byteBuffer, byteBufferArr);
            c2293hM4467b.f7941z = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7887A = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7888B = C2294i.m4465c(byteBuffer, strArr);
            c2293hM4467b.f7889C = byteBuffer.getInt();
            byteBuffer.getInt();
            c2293hM4467b.f7899M = byteBuffer.getFloat();
            c2293hM4467b.f7900N = byteBuffer.getFloat();
            c2293hM4467b.f7901O = byteBuffer.getFloat();
            c2293hM4467b.f7902P = byteBuffer.getFloat();
            float[] fArr = c2293hM4467b.f7903Q;
            if (fArr == null) {
                fArr = new float[16];
            }
            for (int i7 = 0; i7 < 16; i7++) {
                fArr[i7] = byteBuffer.getFloat();
            }
            c2293hM4467b.f7903Q = fArr;
            float[] fArr2 = c2293hM4467b.f7904R;
            if (fArr2 == null) {
                fArr2 = new float[16];
            }
            for (int i8 = 0; i8 < 16; i8++) {
                fArr2[i8] = byteBuffer.getFloat();
            }
            c2293hM4467b.f7904R = fArr2;
            c2293hM4467b.f7911Y = true;
            c2293hM4467b.f7914a0 = true;
            int i9 = byteBuffer.getInt();
            ArrayList arrayList4 = c2293hM4467b.f7906T;
            arrayList4.clear();
            for (int i10 = 0; i10 < i9; i10++) {
                C2293h c2293hM4467b2 = c2294i2.m4467b(byteBuffer.getInt());
                c2293hM4467b2.f7905S = c2293hM4467b;
                arrayList4.add(c2293hM4467b2);
            }
            int i11 = byteBuffer.getInt();
            arrayList3.clear();
            for (int i12 = 0; i12 < i11; i12++) {
                C2293h c2293hM4467b3 = c2294i2.m4467b(byteBuffer.getInt());
                c2293hM4467b3.f7905S = c2293hM4467b;
                arrayList3.add(c2293hM4467b3);
            }
            int i13 = byteBuffer.getInt();
            if (i13 == 0) {
                c2293hM4467b.f7908V = null;
            } else {
                ArrayList arrayList5 = c2293hM4467b.f7908V;
                if (arrayList5 == null) {
                    c2293hM4467b.f7908V = new ArrayList(i13);
                } else {
                    arrayList5.clear();
                }
                for (int i14 = 0; i14 < i13; i14++) {
                    C2292g c2292gM4466a = c2294i2.m4466a(byteBuffer.getInt());
                    int i15 = c2292gM4466a.f7884c;
                    if (i15 == 1) {
                        c2293hM4467b.f7909W = c2292gM4466a;
                    } else if (i15 == 2) {
                        c2293hM4467b.f7910X = c2292gM4466a;
                    } else {
                        c2293hM4467b.f7908V.add(c2292gM4466a);
                    }
                    c2293hM4467b.f7908V.add(c2292gM4466a);
                }
            }
            if (!c2293hM4467b.m4461g(14)) {
                if (c2293hM4467b.m4461g(6)) {
                    c2294i.f7955m = c2293hM4467b;
                }
                if (c2293hM4467b.f7891E) {
                    arrayList2.add(c2293hM4467b);
                }
                int i16 = c2293hM4467b.f7924i;
                if (i16 != -1 && !interfaceC2275g.mo2756f(i16)) {
                    interfaceC2275g.mo2759l(c2293hM4467b.f7924i);
                }
            }
        }
        HashSet hashSet = new HashSet();
        C2293h c2293h3 = (C2293h) map.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (c2293h3 != null) {
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            c2293h3.m4464k(fArr3, hashSet, false);
            c2293h3.m4458c(arrayList6);
        }
        int size = arrayList6.size();
        C2293h c2293h4 = null;
        int i17 = 0;
        while (i17 < size) {
            Object obj = arrayList6.get(i17);
            i17++;
            C2293h c2293h5 = (C2293h) obj;
            if (!arrayList.contains(Integer.valueOf(c2293h5.f7915b))) {
                c2293h4 = c2293h5;
            }
        }
        if (c2293h4 == null && !arrayList6.isEmpty()) {
            c2293h4 = (C2293h) arrayList6.get(arrayList6.size() - 1);
        }
        if (c2293h4 != null && (c2293h4.f7915b != c2294i.f7959q || arrayList6.size() != arrayList.size())) {
            c2294i.f7959q = c2293h4.f7915b;
            String strM4460e = c2293h4.m4460e();
            if (strM4460e == null) {
                strM4460e = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                c2294i.f7943a.setAccessibilityPaneTitle(strM4460e);
            } else {
                AccessibilityEvent accessibilityEventM4468d = c2294i.m4468d(c2293h4.f7915b, 32);
                accessibilityEventM4468d.getText().add(strM4460e);
                c2294i.m4472h(accessibilityEventM4468d);
            }
        }
        arrayList.clear();
        int size2 = arrayList6.size();
        int i18 = 0;
        while (i18 < size2) {
            Object obj2 = arrayList6.get(i18);
            i18++;
            arrayList.add(Integer.valueOf(((C2293h) obj2).f7915b));
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            C2293h c2293h6 = (C2293h) ((Map.Entry) it.next()).getValue();
            if (!hashSet.contains(c2293h6)) {
                c2293h6.f7905S = null;
                if (c2293h6.f7924i != -1 && (num = c2294i.f7952j) != null) {
                    View viewPlatformViewOfNode = c2294i.f7946d.platformViewOfNode(num.intValue());
                    interfaceC2275g.mo2759l(c2293h6.f7924i);
                    if (viewPlatformViewOfNode == null) {
                        c2294i.m4471g(c2294i.f7952j.intValue(), 65536);
                        c2294i.f7952j = null;
                    }
                }
                int i19 = c2293h6.f7924i;
                if (i19 != -1) {
                    interfaceC2275g.mo2759l(i19);
                }
                C2293h c2293h7 = c2294i.f7951i;
                if (c2293h7 == c2293h6) {
                    c2294i.m4471g(c2293h7.f7915b, 65536);
                    c2294i.f7951i = null;
                }
                if (c2294i.f7955m == c2293h6) {
                    c2294i.f7955m = null;
                }
                if (c2294i.f7957o == c2293h6) {
                    c2294i.f7957o = null;
                }
                it.remove();
            }
        }
        int i20 = 2048;
        int i21 = 0;
        AccessibilityEvent accessibilityEventM4468d2 = c2294i.m4468d(0, 2048);
        accessibilityEventM4468d2.setContentChangeTypes(1);
        c2294i.m4472h(accessibilityEventM4468d2);
        int size3 = arrayList2.size();
        int i22 = 0;
        while (i22 < size3) {
            Object obj3 = arrayList2.get(i22);
            i22++;
            C2293h c2293h8 = (C2293h) obj3;
            if (!Float.isNaN(c2293h8.f7927l) && !Float.isNaN(c2293h8.f7896J) && c2293h8.f7896J != c2293h8.f7927l) {
                AccessibilityEvent accessibilityEventM4468d3 = c2294i.m4468d(c2293h8.f7915b, 4096);
                float f5 = c2293h8.f7927l;
                float f6 = c2293h8.f7928m;
                if (Float.isInfinite(f6)) {
                    if (f5 > 70000.0f) {
                        f5 = 70000.0f;
                    }
                    f6 = 100000.0f;
                }
                if (Float.isInfinite(c2293h8.f7929n)) {
                    f = f6 + 100000.0f;
                    if (f5 < -70000.0f) {
                        f5 = -70000.0f;
                    }
                    f4 = f5 + 100000.0f;
                } else {
                    float f7 = c2293h8.f7929n;
                    f = f6 - f7;
                    f4 = f5 - f7;
                }
                int i23 = c2293h8.f7893G;
                if ((i23 & 16) != 0 || (i23 & 32) != 0) {
                    accessibilityEventM4468d3.setScrollY((int) f4);
                    accessibilityEventM4468d3.setMaxScrollY((int) f);
                } else if ((i23 & 4) != 0 || (i23 & 8) != 0) {
                    accessibilityEventM4468d3.setScrollX((int) f4);
                    accessibilityEventM4468d3.setMaxScrollX((int) f);
                }
                int i24 = c2293h8.f7925j;
                if (i24 > 0) {
                    accessibilityEventM4468d3.setItemCount(i24);
                    accessibilityEventM4468d3.setFromIndex(c2293h8.f7926k);
                    ArrayList arrayList7 = c2293h8.f7907U;
                    int size4 = arrayList7.size();
                    int i25 = i21;
                    int i26 = i25;
                    while (i26 < size4) {
                        Object obj4 = arrayList7.get(i26);
                        i26++;
                        if (!((C2293h) obj4).m4461g(14)) {
                            i25++;
                        }
                    }
                    accessibilityEventM4468d3.setToIndex((c2293h8.f7926k + i25) - 1);
                }
                c2294i.m4472h(accessibilityEventM4468d3);
            }
            if (c2293h8.m4461g(16) && (((str = c2293h8.f7931p) != null || c2293h8.f7898L != null) && (str == null || !str.equals(c2293h8.f7898L)))) {
                AccessibilityEvent accessibilityEventM4468d4 = c2294i.m4468d(c2293h8.f7915b, i20);
                accessibilityEventM4468d4.setContentChangeTypes(1);
                c2294i.m4472h(accessibilityEventM4468d4);
            }
            C2293h c2293h9 = c2294i.f7951i;
            if (c2293h9 == null || c2293h9.f7915b != c2293h8.f7915b) {
                i4 = size3;
            } else {
                i4 = size3;
                if ((((long) AbstractC1489d.m2655e(3)) & c2293h8.f7892F) == 0 && c2293h8.m4461g(3)) {
                    AccessibilityEvent accessibilityEventM4468d5 = c2294i.m4468d(c2293h8.f7915b, 4);
                    accessibilityEventM4468d5.getText().add(c2293h8.f7931p);
                    c2294i.m4472h(accessibilityEventM4468d5);
                }
            }
            C2293h c2293h10 = c2294i.f7955m;
            if (c2293h10 != null && (i5 = c2293h10.f7915b) == (i6 = c2293h8.f7915b) && ((c2293h2 = c2294i.f7956n) == null || c2293h2.f7915b != i5)) {
                c2294i.f7956n = c2293h10;
                c2294i.m4472h(c2294i.m4468d(i6, 8));
            } else if (c2293h10 == null) {
                c2294i.f7956n = null;
            }
            C2293h c2293h11 = c2294i.f7955m;
            if (c2293h11 != null && c2293h11.f7915b == c2293h8.f7915b && (c2293h8.f7892F & ((long) AbstractC1489d.m2655e(5))) != 0 && c2293h8.m4461g(5) && ((c2293h = c2294i.f7951i) == null || c2293h.f7915b == c2294i.f7955m.f7915b)) {
                String str2 = c2293h8.f7897K;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = c2293h8.f7933r;
                String str4 = str3 != null ? str3 : "";
                AccessibilityEvent accessibilityEventM4468d6 = c2294i.m4468d(c2293h8.f7915b, 16);
                accessibilityEventM4468d6.setBeforeText(str2);
                accessibilityEventM4468d6.getText().add(str4);
                int i27 = 0;
                while (i27 < str2.length() && i27 < str4.length() && str2.charAt(i27) == str4.charAt(i27)) {
                    i27++;
                }
                if (i27 < str2.length() || i27 < str4.length()) {
                    accessibilityEventM4468d6.setFromIndex(i27);
                    int length = str2.length() - 1;
                    int length2 = str4.length() - 1;
                    while (length >= i27 && length2 >= i27 && str2.charAt(length) == str4.charAt(length2)) {
                        length--;
                        length2--;
                    }
                    accessibilityEventM4468d6.setRemovedCount((length - i27) + 1);
                    accessibilityEventM4468d6.setAddedCount((length2 - i27) + 1);
                } else {
                    accessibilityEventM4468d6 = null;
                }
                if (accessibilityEventM4468d6 != null) {
                    c2294i.m4472h(accessibilityEventM4468d6);
                }
                if (c2293h8.f7894H != c2293h8.f7922g || c2293h8.f7895I != c2293h8.f7923h) {
                    AccessibilityEvent accessibilityEventM4468d7 = c2294i.m4468d(c2293h8.f7915b, 8192);
                    accessibilityEventM4468d7.getText().add(str4);
                    accessibilityEventM4468d7.setFromIndex(c2293h8.f7922g);
                    accessibilityEventM4468d7.setToIndex(c2293h8.f7923h);
                    accessibilityEventM4468d7.setItemCount(str4.length());
                    c2294i.m4472h(accessibilityEventM4468d7);
                }
            }
            size3 = i4;
            i20 = 2048;
            i21 = 0;
        }
    }
}
