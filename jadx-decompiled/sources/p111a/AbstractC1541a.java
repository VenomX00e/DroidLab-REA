package p111a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.foundation.layout.C1654a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.p116ui.graphics.AbstractC1661a;
import com.google.android.gms.internal.play_billing.AbstractC1896N;
import com.google.android.gms.internal.play_billing.C1881H;
import com.google.android.gms.internal.play_billing.C1894M;
import com.google.android.gms.internal.play_billing.C1919Z;
import com.google.android.gms.internal.play_billing.C1961n0;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000A.AbstractC0004e;
import p000A.C0003d;
import p005B.AbstractC0025a;
import p005B.C0026b;
import p005B.C0028d;
import p008B2.C0039g;
import p009B3.C0042b;
import p011C0.AbstractC0070q;
import p011C0.C0065l;
import p011C0.C0067n;
import p011C0.InterfaceC0057d;
import p015D.AbstractC0146b;
import p019D3.AbstractC0388i;
import p020E.AbstractC0403l;
import p024E3.AbstractC0437g;
import p028F2.C0479G;
import p028F2.C0482H0;
import p028F2.C0495U;
import p028F2.C0496V;
import p028F2.C0497W;
import p028F2.C0503b;
import p028F2.C0507d;
import p028F2.C0515h;
import p028F2.C0521k;
import p028F2.C0532p0;
import p028F2.C0539t;
import p028F2.C0543v;
import p028F2.C0545w;
import p028F2.C0547x;
import p028F2.C0549y;
import p029F3.AbstractC0624y;
import p029F3.C0606o;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p045J0.C0905a;
import p053K3.C0997q;
import p074P2.C1235d;
import p080R0.AbstractC1312d;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1354b;
import p087T.C1355c;
import p087T.C1356d;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.AbstractC1504a;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p112a0.C1582z;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p140g1.C2128a;
import p151i2.InterfaceC2225c;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;
import p152i3.C2246m;
import p155j2.C2326k;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p175n3.EnumC2577a;
import p177o0.InterfaceC2658x;
import p183p2.AbstractC2686a;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p190r.AbstractC2854d;
import p190r.AbstractC2860g;
import p190r.C2852c;
import p191r0.AbstractC2943b0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p212w.AbstractC3210A;
import p212w.AbstractC3220g;
import p212w.AbstractC3225l;
import p212w.AbstractC3230q;
import p212w.C3211B;
import p212w.C3216c;
import p212w.C3217d;
import p212w.C3232s;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p223y0.C3382A;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3497a;
import p231z3.AbstractC3500d;
import p231z3.C3501e;

/* JADX INFO: renamed from: a.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1541a {

    /* JADX INFO: renamed from: a */
    public static final int f5332a = 66305;

    /* JADX INFO: renamed from: A */
    public static final long m2795A(int i4, int i5, int i6, int i7) {
        int i8 = i7 == Integer.MAX_VALUE ? i6 : i7;
        int iM2836p = m2836p(i8);
        int i9 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iM2836p2 = m2836p(i9);
        if (iM2836p + iM2836p2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i9 + " and height of " + i8 + " in Constraints");
        }
        int i10 = i5 + 1;
        int i11 = i10 & (~(i10 >> 31));
        int i12 = i7 + 1;
        int i13 = i12 & (~(i12 >> 31));
        int i14 = 0;
        if (iM2836p2 != 13) {
            if (iM2836p2 == 18) {
                i14 = 3;
            } else if (iM2836p2 == 15) {
                i14 = 1;
            } else if (iM2836p2 == 16) {
                i14 = 2;
            }
        }
        int i15 = (((i14 & 2) >> 1) * 3) + ((i14 & 1) << 1);
        return (((long) i11) << 33) | ((long) i14) | (((long) i4) << 2) | (((long) i6) << (i15 + 15)) | (((long) i13) << (i15 + 46));
    }

    /* JADX INFO: renamed from: B */
    public static String m2796B(Object obj, String str) {
        AbstractC3284h.m5898e(obj, "value");
        return str + " value: " + obj;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m2797C(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                return Arrays.equals((byte[]) obj, (byte[]) obj2);
            }
            if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                return Arrays.equals((int[]) obj, (int[]) obj2);
            }
            if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                return Arrays.equals((long[]) obj, (long[]) obj2);
            }
            if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (dArr.length == dArr2.length) {
                    int length = dArr.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        if (m2799E(dArr[i4], dArr2[i4])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (fArr.length == fArr2.length) {
                    int length2 = fArr.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        if (m2800F(fArr[i5], fArr2[i5])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (objArr.length == objArr2.length) {
                    int length3 = objArr.length;
                    for (int i6 = 0; i6 < length3; i6++) {
                        if (m2797C(objArr[i6], objArr2[i6])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof List) && (obj2 instanceof List)) {
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() == list2.size()) {
                    Iterator it = list.iterator();
                    Iterator it2 = list2.iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        if (!m2797C(it.next(), it2.next())) {
                        }
                    }
                    return true;
                }
            } else {
                if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
                    if ((obj instanceof Double) && (obj2 instanceof Double)) {
                        return m2799E(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
                    }
                    return ((obj instanceof Float) && (obj2 instanceof Float)) ? m2800F(((Number) obj).floatValue(), ((Number) obj2).floatValue()) : obj.equals(obj2);
                }
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                if (map.size() == map2.size()) {
                    loop4: for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (m2797C(key, entry2.getKey())) {
                                if (!m2797C(entry.getValue(), entry2.getValue())) {
                                    break loop4;
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static int m2798D(Object obj) {
        int iM2798D = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int iM2798D2 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (iM2798D < length) {
                double d3 = dArr[iM2798D];
                int i4 = iM2798D2 * 31;
                if (d3 == 0.0d) {
                    d3 = 0.0d;
                }
                long jDoubleToLongBits = Double.doubleToLongBits(d3);
                iM2798D2 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                iM2798D++;
            }
            return iM2798D2;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (iM2798D < length2) {
                float f = fArr[iM2798D];
                int i5 = iM2798D2 * 31;
                if (f == 0.0f) {
                    f = 0.0f;
                }
                iM2798D2 = i5 + Float.floatToIntBits(f);
                iM2798D++;
            }
            return iM2798D2;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (iM2798D < length3) {
                iM2798D2 = (iM2798D2 * 31) + m2798D(objArr[iM2798D]);
                iM2798D++;
            }
            return iM2798D2;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM2798D2 = (iM2798D2 * 31) + m2798D(it.next());
            }
            return iM2798D2;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                iM2798D += m2798D(entry.getValue()) ^ (m2798D(entry.getKey()) * 31);
            }
            return iM2798D;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Number) obj).doubleValue();
            long jDoubleToLongBits2 = Double.doubleToLongBits(dDoubleValue != 0.0d ? dDoubleValue : 0.0d);
            return (int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32));
        }
        if (!(obj instanceof Float)) {
            return obj.hashCode();
        }
        float fFloatValue = ((Number) obj).floatValue();
        return Float.floatToIntBits(fFloatValue != 0.0f ? fFloatValue : 0.0f);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m2799E(double d3, double d4) {
        if ((d3 == 0.0d ? 0.0d : d3) == (d4 != 0.0d ? d4 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d3) && Double.isNaN(d4);
    }

    /* JADX INFO: renamed from: F */
    public static boolean m2800F(float f, float f4) {
        if ((f == 0.0f ? 0.0f : f) == (f4 != 0.0f ? f4 : 0.0f)) {
            return true;
        }
        return Float.isNaN(f) && Float.isNaN(f4);
    }

    /* JADX INFO: renamed from: G */
    public static int m2801G(Context context, int i4, int i5) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i4, typedValue, true);
        return typedValue.resourceId != 0 ? i4 : i5;
    }

    /* JADX INFO: renamed from: H */
    public static final long m2802H(long j4) {
        if (j4 != 9205357640488583168L) {
            return AbstractC2686a.m5193e(Float.intBitsToFloat((int) (j4 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j4 & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: I */
    public static GestureDetectionService m2803I() {
        return GestureDetectionService.f6738R0;
    }

    /* JADX INFO: renamed from: J */
    public static final C2128a m2804J(View view) {
        C2128a c2128a = (C2128a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (c2128a != null) {
            return c2128a;
        }
        C2128a c2128a2 = new C2128a();
        view.setTag(R.id.pooling_container_listener_holder_tag, c2128a2);
        return c2128a2;
    }

    /* JADX INFO: renamed from: K */
    public static File m2805K(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i4 = 0; i4 < 100; i4++) {
            File file = new File(cacheDir, str + i4);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m2806L(Context context, int i4) {
        AbstractC3284h.m5898e(context, "context");
        File file = new File(context.getFilesDir(), i4 <= 1 ? "side_deck_background.jpg" : AbstractC0025a.m46h(i4, "side_deck_background_profile_", ".jpg"));
        return file.isFile() && file.length() > 0;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m2807M(Context context) {
        Bundle bundle;
        Context applicationContext = context.getApplicationContext();
        try {
            bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("ContentSizingFlag", "Could not get metadata");
            bundle = null;
        }
        if (bundle != null) {
            return bundle.getBoolean("io.flutter.embedding.android.EnableContentSizing", false);
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static MappedByteBuffer m2808N(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: O */
    public static final long m2809O(long j4, int i4, int i5) {
        int iM1699j = C0905a.m1699j(j4) + i4;
        if (iM1699j < 0) {
            iM1699j = 0;
        }
        int iM1697h = C0905a.m1697h(j4);
        if (iM1697h != Integer.MAX_VALUE && (iM1697h = iM1697h + i4) < 0) {
            iM1697h = 0;
        }
        int iM1698i = C0905a.m1698i(j4) + i5;
        if (iM1698i < 0) {
            iM1698i = 0;
        }
        int iM1696g = C0905a.m1696g(j4);
        return m2822d(iM1699j, iM1697h, iM1698i, (iM1696g == Integer.MAX_VALUE || (iM1696g = iM1696g + i5) >= 0) ? iM1696g : 0);
    }

    /* JADX INFO: renamed from: P */
    public static boolean m2810P(MainActivity mainActivity, int i4) {
        AbstractC3284h.m5898e(mainActivity, "context");
        File file = new File(mainActivity.getFilesDir(), i4 <= 1 ? "action_orb_background.jpg" : AbstractC0025a.m46h(i4, "action_orb_background_profile_", ".jpg"));
        return !file.exists() || file.delete();
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m2811Q(MainActivity mainActivity, int i4) {
        AbstractC3284h.m5898e(mainActivity, "context");
        File file = new File(mainActivity.getFilesDir(), i4 <= 1 ? "side_deck_background.jpg" : AbstractC0025a.m46h(i4, "side_deck_background_profile_", ".jpg"));
        return !file.exists() || file.delete();
    }

    /* JADX INFO: renamed from: S */
    public static final Object m2812S(C0997q c0997q, C0997q c0997q2, InterfaceC3206e interfaceC3206e) throws Throwable {
        Object c0606o;
        Object objM1151S;
        try {
            AbstractC3298v.m5910d(2, interfaceC3206e);
            c0606o = interfaceC3206e.mo63f(c0997q2, c0997q);
        } catch (Throwable th) {
            c0606o = new C0606o(th, false);
        }
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (c0606o == enumC2577a || (objM1151S = c0997q.m1151S(c0606o)) == AbstractC0624y.f2604e) {
            return enumC2577a;
        }
        if (objM1151S instanceof C0606o) {
            throw ((C0606o) objM1151S).f2578a;
        }
        return AbstractC0624y.m1222y(objM1151S);
    }

    /* JADX INFO: renamed from: T */
    public static String m2813T(int i4) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i5 = i4 & 255;
        String str3 = "Invalid";
        if (i5 == 1) {
            str = "Strategy.Simple";
        } else if (i5 == 2) {
            str = "Strategy.HighQuality";
        } else if (i5 == 3) {
            str = "Strategy.Balanced";
        } else {
            str = i5 == 0 ? "Strategy.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", strictness=");
        int i6 = (i4 >> 8) & 255;
        if (i6 == 1) {
            str2 = "Strictness.None";
        } else if (i6 == 2) {
            str2 = "Strictness.Loose";
        } else if (i6 == 3) {
            str2 = "Strictness.Normal";
        } else if (i6 == 4) {
            str2 = "Strictness.Strict";
        } else {
            str2 = i6 == 0 ? "Strictness.Unspecified" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", wordBreak=");
        int i7 = (i4 >> 16) & 255;
        if (i7 == 1) {
            str3 = "WordBreak.None";
        } else if (i7 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i7 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb.append((Object) str3);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: U */
    public static final double m2814U(long j4) {
        return ((j4 >>> 11) * ((double) 2048)) + (j4 & 2047);
    }

    /* JADX INFO: renamed from: V */
    public static final void m2815V(InterfaceC1850d interfaceC1850d, float f, float f4, float f5, float f6, float f7, float f8, long j4) {
        C1565i c1565iM2964d = AbstractC1570n.m2964d();
        c1565iM2964d.m2954f(f4, f6);
        for (float f9 = 0.0f; f9 <= f5; f9 += 12.0f) {
            float fSin = (((float) Math.sin(((f9 / f5) * 6.28318f * 1.5f) + f7)) * f8) + f;
            if (f9 == 0.0f) {
                c1565iM2964d.m2953e(f4, fSin);
            } else {
                c1565iM2964d.m2953e(f4 + f9, fSin);
            }
        }
        c1565iM2964d.m2953e(f4 + f5, f6);
        c1565iM2964d.m2951c();
        InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, j4, null, 60);
    }

    /* JADX INFO: renamed from: Y */
    public static String m2816Y(C1961n0 c1961n0) {
        StringBuilder sb = new StringBuilder(c1961n0.mo4000d());
        for (int i4 = 0; i4 < c1961n0.mo4000d(); i4++) {
            byte bMo3998b = c1961n0.mo3998b(i4);
            if (bMo3998b == 34) {
                sb.append("\\\"");
            } else if (bMo3998b == 39) {
                sb.append("\\'");
            } else if (bMo3998b != 92) {
                switch (bMo3998b) {
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo3998b < 32 || bMo3998b > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo3998b >>> 6) & 3) + 48));
                            sb.append((char) (((bMo3998b >>> 3) & 7) + 48));
                            sb.append((char) ((bMo3998b & 7) + 48));
                        } else {
                            sb.append((char) bMo3998b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Z */
    public static void m2817Z(int i4, int i5) {
        String strM925X;
        if (i4 < 0 || i4 >= i5) {
            if (i4 < 0) {
                strM925X = AbstractC0388i.m925X("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i5 < 0) {
                    throw new IllegalArgumentException(AbstractC1489d.m2665o(i5, "negative size: "));
                }
                strM925X = AbstractC0388i.m925X("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i5));
            }
            throw new IndexOutOfBoundsException(strM925X);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m2818a(String str, InterfaceC1364l interfaceC1364l, C3382A c3382a, int i4, boolean z4, int i5, int i6, C0741q c0741q, int i7) {
        int i8;
        C3382A c3382a2;
        c0741q.m1447T(-1186827822);
        if ((i7 & 6) == 0) {
            i8 = (c0741q.m1465g(str) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= c0741q.m1465g(interfaceC1364l) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            c3382a2 = c3382a;
            i8 |= c0741q.m1465g(c3382a2) ? 256 : 128;
        } else {
            c3382a2 = c3382a;
        }
        if ((i7 & 3072) == 0) {
            i8 |= c0741q.m1467i(null) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i8 |= c0741q.m1462e(i4) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            i8 |= c0741q.m1466h(z4) ? 131072 : 65536;
        }
        if ((1572864 & i7) == 0) {
            i8 |= c0741q.m1462e(i5) ? 1048576 : 524288;
        }
        if ((12582912 & i7) == 0) {
            i8 |= c0741q.m1462e(i6) ? 8388608 : 4194304;
        }
        if (((i8 | 100663296) & 38347923) == 38347922 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            if (i6 <= 0 || i5 <= 0) {
                throw new IllegalArgumentException(("both minLines " + i6 + " and maxLines " + i5 + " must be greater than zero").toString());
            }
            if (i6 > i5) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i6, i5, "minLines ", " must be less than or equal to maxLines ").toString());
            }
            if (c0741q.m1470l(AbstractC0146b.f403a) != null) {
                throw new ClassCastException();
            }
            c0741q.m1446S(-1588686502);
            c0741q.m1476r(false);
            c0741q.m1446S(-1587866335);
            InterfaceC1364l interfaceC1364lMo2415d = AbstractC1661a.m3298b(interfaceC1364l, 0.0f, 0.0f, 0.0f, null, 131071).mo2415d(new TextStringSimpleElement(str, c3382a2, (InterfaceC0057d) c0741q.m1470l(AbstractC2943b0.f10078i), i4, z4, i5, i6));
            c0741q.m1476r(false);
            int i9 = c0741q.f2999P;
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lMo2415d);
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, C0028d.f68a, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i9))) {
                AbstractC1489d.m2670t(i9, c0741q, i9, c2769e);
            }
            c0741q.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0026b(str, interfaceC1364l, c3382a, i4, z4, i5, i6, i7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2819b(int i4, C0741q c0741q, int i5) {
        C0741q c0741q2;
        c0741q.m1447T(1242306541);
        if ((((c0741q.m1462e(i4) ? 4 : 2) | i5) & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
            c0741q2 = c0741q;
        } else {
            c0741q2 = c0741q;
            InterfaceC0706a1 interfaceC0706a1M5489a = AbstractC2860g.m5489a(i4 % 2 == 0 ? 1.0f : 0.2f, AbstractC2854d.m5487n(300, 6, null), "colon", null, c0741q2, 3120, 20);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
            int i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            C1361i c1361i = C1361i.f4901a;
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, c1361i);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            float f = 12;
            InterfaceC1364l interfaceC1364lM943o = AbstractC0388i.m943o(AbstractC1656c.m3287h(c1361i, f), ((Number) interfaceC0706a1M5489a.getValue()).floatValue());
            long jM2962b = AbstractC1570n.m2962b(4293783026L);
            C0003d c0003d = AbstractC0004e.f6a;
            AbstractC3225l.m5826a(AbstractC1650a.m3276b(interfaceC1364lM943o, jM2962b, c0003d), c0741q2, 0);
            AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 28));
            AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC0388i.m943o(AbstractC1656c.m3287h(c1361i, f), ((Number) interfaceC0706a1M5489a.getValue()).floatValue()), AbstractC1570n.m2962b(4293783026L), c0003d), c0741q2, 0);
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0547x(i4, i5, 0);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static void m2820b0(int i4, int i5) {
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(m2827g0(i4, i5, "index"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x017b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x027b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0299  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0335  */
    /* JADX WARN: Code duplicated, block: B:74:0x0339  */
    /* JADX WARN: Code duplicated, block: B:79:0x0354  */
    /* JADX WARN: Code duplicated, block: B:82:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:84:0x03ce  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x027b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x03b2, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public static final void m2821c(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        int i6;
        List list;
        long jM2962b;
        C2769e c2769e;
        C2769e c2769e2;
        boolean zM1465g;
        Object objM1438J;
        boolean z4;
        C0067n c0067n;
        C1361i c1361i;
        C1654a c1654a;
        C1361i c1361i2;
        int i7;
        String str;
        boolean z5;
        InterfaceC1364l interfaceC1364l2;
        int i8;
        String str2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C0482H0 c0482h0 = c0497w2.f2327d;
        boolean z6 = c0497w2.f2325b;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(2061449507);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i9 = i5 | 48;
        if ((i9 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            final C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q2);
            Object objM1438J2 = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J2 == c0702z) {
                objM1438J2 = new ArrayList();
                c0741q2.m1457b0(objM1438J2);
            }
            List list2 = (List) objM1438J2;
            Object objM1438J3 = c0741q2.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = new ArrayList();
                c0741q2.m1457b0(objM1438J3);
            }
            final List list3 = (List) objM1438J3;
            Object objM1438J4 = c0741q2.m1438J();
            if (objM1438J4 == c0702z) {
                list = list2;
                m2837s(AbstractC2517d.m4914g(11), list, list3, 0.5f, 0.0f, 1.5708f, 0.2f, 0);
                Boolean bool = Boolean.TRUE;
                c0741q2.m1457b0(bool);
                i6 = 11;
                objM1438J4 = bool;
            } else {
                i6 = 11;
                list = list2;
            }
            ((Boolean) objM1438J4).getClass();
            final float f = (((calendar.get(12) + (calendar.get(i6) * 60)) / 1440.0f) * 0.65f) + 0.35f;
            final float f4 = 8 * f;
            int i10 = calendar.get(2);
            if (2 <= i10 && i10 < 5) {
                jM2962b = AbstractC1570n.m2962b(4294158276L);
            } else if (5 > i10 || i10 >= 8) {
                jM2962b = (8 > i10 || i10 >= i6) ? AbstractC1570n.m2962b(4293781206L) : AbstractC1570n.m2962b(4292904508L);
            } else {
                jM2962b = AbstractC1570n.m2962b(4286562175L);
            }
            long jM2962b2 = AbstractC1570n.m2962b(4279045900L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b2, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i11 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e3 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e3);
            C2769e c2769e4 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e4);
            C2769e c2769e5 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                c2769e = c2769e4;
            } else {
                c2769e = c2769e4;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i11))) {
                }
                c2769e2 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e2);
                zM1465g = c0741q2.m1465g(c0724h0M6018M) | c0741q2.m1467i(list) | c0741q2.m1460d(f4) | c0741q2.m1460d(f) | c0741q2.m1467i(list3) | c0741q2.m1464f(jM2962b);
                objM1438J = c0741q2.m1438J();
                if (zM1465g || objM1438J == c0702z) {
                    final List list4 = list;
                    final long j4 = jM2962b;
                    InterfaceC3204c interfaceC3204c = new InterfaceC3204c() { // from class: F2.i
                        @Override // p211v3.InterfaceC3204c
                        /* JADX INFO: renamed from: h */
                        public final Object mo64h(Object obj) throws Throwable {
                            C0039g c0039g;
                            long j5;
                            List<C0496V> list5 = list4;
                            float f5 = f4;
                            float f6 = f;
                            List list6 = list3;
                            long j6 = j4;
                            InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                            AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                            float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                            float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.8f;
                            float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.72f;
                            float f7 = fM2737b;
                            interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4282006066L), AbstractC2686a.m5193e(0.18f * fM2739d, fM2737b), AbstractC2686a.m5193e(0.82f * fM2739d, fM2737b), 2.0f, (496 & 16) != 0 ? 0 : 0);
                            float f8 = 14.0f + f7;
                            interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4283056698L), AbstractC2686a.m5193e(0.42f * fM2739d, f8), AbstractC2686a.m5193e(0.58f * fM2739d, f8), 20.0f, (496 & 16) != 0 ? 0 : 1);
                            InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                            float fSin = ((float) Math.sin(((Number) interfaceC0706a1.getValue()).floatValue() * 0.25f)) * 0.7f;
                            long jM5193e = AbstractC2686a.m5193e(0.5f * fM2739d, f7);
                            C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                            long jM88F = c0039gMo3754y.m88F();
                            c0039gMo3754y.m87E().mo2940l();
                            try {
                                ((C1496k) c0039gMo3754y.f98j).m2687A(fSin, jM5193e);
                                for (C0496V c0496v : list5) {
                                    float fM6058o = AbstractC3457a.m6058o(f5 - c0496v.f2322c, 0.0f, 1.0f);
                                    if (fM6058o > 0.0f) {
                                        float f9 = f7;
                                        long jM2986b = C1574r.m2986b((fM6058o * 0.45f) + 0.55f, AbstractC1570n.m2962b(4285422405L));
                                        long j7 = c0496v.f2320a;
                                        long jM5193e2 = AbstractC2686a.m5193e(C1506c.m2722d(j7) * fM2739d, f9 - (C1506c.m2723e(j7) * fM2737b2));
                                        long j8 = c0496v.f2321b;
                                        long jM5193e3 = AbstractC2686a.m5193e(C1506c.m2722d(j8) * fM2739d, f9 - (C1506c.m2723e(j8) * fM2737b2));
                                        long j9 = jM88F;
                                        InterfaceC0706a1 interfaceC0706a2 = interfaceC0706a1;
                                        float f10 = f5;
                                        c0039g = c0039gMo3754y;
                                        float f11 = f6;
                                        j5 = j9;
                                        try {
                                            interfaceC1850d.mo3746N(jM2986b, jM5193e2, jM5193e3, c0496v.f2323d, (496 & 16) != 0 ? 0 : 1);
                                            c0039gMo3754y = c0039g;
                                            jM88F = j5;
                                            f6 = f11;
                                            interfaceC0706a1 = interfaceC0706a2;
                                            f5 = f10;
                                            f7 = f9;
                                        } catch (Throwable th) {
                                            th = th;
                                            c0039g.m87E().mo2939k();
                                            c0039g.m101T(j5);
                                            throw th;
                                        }
                                    }
                                }
                                float f12 = f7;
                                InterfaceC0706a1 interfaceC0706a3 = interfaceC0706a1;
                                c0039g = c0039gMo3754y;
                                j5 = jM88F;
                                float fM6058o2 = AbstractC3457a.m6058o((f6 - 0.75f) / 0.25f, 0.0f, 1.0f);
                                if (fM6058o2 > 0.0f) {
                                    Iterator it = list6.iterator();
                                    int i12 = 0;
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        int i13 = i12 + 1;
                                        if (i12 < 0) {
                                            AbstractC2350m.m4568F();
                                            throw null;
                                        }
                                        long j10 = ((C1506c) next).f5254a;
                                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.65f * fM6058o2, j6), (i12 % 3) + 4.0f, C1506c.m2726h(AbstractC2686a.m5193e(C1506c.m2722d(j10) * fM2739d, f12 - (C1506c.m2723e(j10) * fM2737b2)), AbstractC2686a.m5193e(((float) Math.sin((((Number) interfaceC0706a3.getValue()).floatValue() * 0.4f) + i12)) * 1.5f, 0.0f)), null, 120);
                                        it = it;
                                        i12 = i13;
                                        j6 = j6;
                                    }
                                }
                                c0039g.m87E().mo2939k();
                                c0039g.m101T(j5);
                                return C2246m.f7694a;
                            } catch (Throwable th2) {
                                th = th2;
                                c0039g = c0039gMo3754y;
                                j5 = jM88F;
                            }
                        }
                    };
                    c0741q2.m1457b0(interfaceC3204c);
                    objM1438J = interfaceC3204c;
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
                z4 = c0497w2.f2329f;
                c0067n = AbstractC0070q.f191b;
                c1361i = C1361i.f4901a;
                c1654a = C1654a.f5786a;
                if (z4) {
                    c0741q2.m1446S(-622651339);
                    InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4878j), 0.0f, 40, 0.0f, 13);
                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                    i8 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a, c2769e3);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                        AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e5);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e2);
                    String strM954z = AbstractC0388i.m954z(calendar, z6);
                    long jM2390v = AbstractC1312d.m2390v(110);
                    C0065l c0065l = C0065l.f178l;
                    AbstractC0403l.m958a(strM954z, null, AbstractC1570n.m2962b(4293781206L), jM2390v, null, c0065l, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                    AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(110), null, c0065l, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                    AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 14));
                    String strM949u = AbstractC0388i.m949u(calendar);
                    if (c0482h0 != null) {
                        str2 = "  ·  " + c0482h0.f2253a + "° " + c0482h0.f2254b;
                        if (str2 == null) {
                            str2 = "";
                        }
                    } else {
                        str2 = "";
                    }
                    c1361i2 = c1361i;
                    AbstractC0403l.m958a(strM949u.concat(str2), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    z5 = true;
                    c0741q2.m1476r(true);
                    c0497w2 = c0497w;
                    AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 28, 7), AbstractC1570n.m2962b(4293781206L), c0741q2, (i9 & 14) | 384, 0);
                    c0741q2.m1476r(false);
                } else {
                    c1361i2 = c1361i;
                    C2769e c2769e6 = c2769e;
                    c0741q2.m1446S(-621636151);
                    InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4883o), 28);
                    C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
                    i7 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a2, r18);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e6);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                        AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e5);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e2);
                    AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z6), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293781206L), AbstractC1312d.m2390v(64), null, C0065l.f178l, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                    String strM949u2 = AbstractC0388i.m949u(calendar);
                    if (c0482h0 != null) {
                        str = "  ·  " + c0482h0.f2253a + "° " + c0482h0.f2254b;
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                    AbstractC0403l.m958a(strM949u2.concat(str), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    z5 = true;
                    c0741q2.m1476r(true);
                    c0497w2 = c0497w;
                    AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4293781206L), c0741q2, (i9 & 14) | 384, 0);
                    c0741q2.m1476r(false);
                }
                c0741q2.m1476r(z5);
                interfaceC1364l2 = c1361i2;
            }
            AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e5);
            c2769e2 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e2);
            zM1465g = c0741q2.m1465g(c0724h0M6018M) | c0741q2.m1467i(list) | c0741q2.m1460d(f4) | c0741q2.m1460d(f) | c0741q2.m1467i(list3) | c0741q2.m1464f(jM2962b);
            objM1438J = c0741q2.m1438J();
            if (zM1465g) {
                final List list5 = list;
                final long j5 = jM2962b;
                InterfaceC3204c interfaceC3204c2 = new InterfaceC3204c() { // from class: F2.i
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        C0039g c0039g;
                        long j6;
                        List<C0496V> list6 = list5;
                        float f5 = f4;
                        float f6 = f;
                        List list7 = list3;
                        long j7 = j5;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.8f;
                        float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.72f;
                        float f7 = fM2737b;
                        interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4282006066L), AbstractC2686a.m5193e(0.18f * fM2739d, fM2737b), AbstractC2686a.m5193e(0.82f * fM2739d, fM2737b), 2.0f, (496 & 16) != 0 ? 0 : 0);
                        float f8 = 14.0f + f7;
                        interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4283056698L), AbstractC2686a.m5193e(0.42f * fM2739d, f8), AbstractC2686a.m5193e(0.58f * fM2739d, f8), 20.0f, (496 & 16) != 0 ? 0 : 1);
                        InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                        float fSin = ((float) Math.sin(((Number) interfaceC0706a1.getValue()).floatValue() * 0.25f)) * 0.7f;
                        long jM5193e = AbstractC2686a.m5193e(0.5f * fM2739d, f7);
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C1496k) c0039gMo3754y.f98j).m2687A(fSin, jM5193e);
                            for (C0496V c0496v : list6) {
                                float fM6058o = AbstractC3457a.m6058o(f5 - c0496v.f2322c, 0.0f, 1.0f);
                                if (fM6058o > 0.0f) {
                                    float f9 = f7;
                                    long jM2986b = C1574r.m2986b((fM6058o * 0.45f) + 0.55f, AbstractC1570n.m2962b(4285422405L));
                                    long j8 = c0496v.f2320a;
                                    long jM5193e2 = AbstractC2686a.m5193e(C1506c.m2722d(j8) * fM2739d, f9 - (C1506c.m2723e(j8) * fM2737b2));
                                    long j9 = c0496v.f2321b;
                                    long jM5193e3 = AbstractC2686a.m5193e(C1506c.m2722d(j9) * fM2739d, f9 - (C1506c.m2723e(j9) * fM2737b2));
                                    long j10 = jM88F;
                                    InterfaceC0706a1 interfaceC0706a2 = interfaceC0706a1;
                                    float f10 = f5;
                                    c0039g = c0039gMo3754y;
                                    float f11 = f6;
                                    j6 = j10;
                                    try {
                                        interfaceC1850d.mo3746N(jM2986b, jM5193e2, jM5193e3, c0496v.f2323d, (496 & 16) != 0 ? 0 : 1);
                                        c0039gMo3754y = c0039g;
                                        jM88F = j6;
                                        f6 = f11;
                                        interfaceC0706a1 = interfaceC0706a2;
                                        f5 = f10;
                                        f7 = f9;
                                    } catch (Throwable th) {
                                        th = th;
                                        c0039g.m87E().mo2939k();
                                        c0039g.m101T(j6);
                                        throw th;
                                    }
                                }
                            }
                            float f12 = f7;
                            InterfaceC0706a1 interfaceC0706a3 = interfaceC0706a1;
                            c0039g = c0039gMo3754y;
                            j6 = jM88F;
                            float fM6058o2 = AbstractC3457a.m6058o((f6 - 0.75f) / 0.25f, 0.0f, 1.0f);
                            if (fM6058o2 > 0.0f) {
                                Iterator it = list7.iterator();
                                int i12 = 0;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        AbstractC2350m.m4568F();
                                        throw null;
                                    }
                                    long j11 = ((C1506c) next).f5254a;
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.65f * fM6058o2, j7), (i12 % 3) + 4.0f, C1506c.m2726h(AbstractC2686a.m5193e(C1506c.m2722d(j11) * fM2739d, f12 - (C1506c.m2723e(j11) * fM2737b2)), AbstractC2686a.m5193e(((float) Math.sin((((Number) interfaceC0706a3.getValue()).floatValue() * 0.4f) + i12)) * 1.5f, 0.0f)), null, 120);
                                    it = it;
                                    i12 = i13;
                                    j7 = j7;
                                }
                            }
                            c0039g.m87E().mo2939k();
                            c0039g.m101T(j6);
                            return C2246m.f7694a;
                        } catch (Throwable th2) {
                            th = th2;
                            c0039g = c0039gMo3754y;
                            j6 = jM88F;
                        }
                    }
                };
                c0741q2.m1457b0(interfaceC3204c2);
                objM1438J = interfaceC3204c2;
            } else {
                final List list6 = list;
                final long j6 = jM2962b;
                InterfaceC3204c interfaceC3204c3 = new InterfaceC3204c() { // from class: F2.i
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        C0039g c0039g;
                        long j7;
                        List<C0496V> list7 = list6;
                        float f5 = f4;
                        float f6 = f;
                        List list8 = list3;
                        long j8 = j6;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.8f;
                        float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.72f;
                        float f7 = fM2737b;
                        interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4282006066L), AbstractC2686a.m5193e(0.18f * fM2739d, fM2737b), AbstractC2686a.m5193e(0.82f * fM2739d, fM2737b), 2.0f, (496 & 16) != 0 ? 0 : 0);
                        float f8 = 14.0f + f7;
                        interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4283056698L), AbstractC2686a.m5193e(0.42f * fM2739d, f8), AbstractC2686a.m5193e(0.58f * fM2739d, f8), 20.0f, (496 & 16) != 0 ? 0 : 1);
                        InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                        float fSin = ((float) Math.sin(((Number) interfaceC0706a1.getValue()).floatValue() * 0.25f)) * 0.7f;
                        long jM5193e = AbstractC2686a.m5193e(0.5f * fM2739d, f7);
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C1496k) c0039gMo3754y.f98j).m2687A(fSin, jM5193e);
                            for (C0496V c0496v : list7) {
                                float fM6058o = AbstractC3457a.m6058o(f5 - c0496v.f2322c, 0.0f, 1.0f);
                                if (fM6058o > 0.0f) {
                                    float f9 = f7;
                                    long jM2986b = C1574r.m2986b((fM6058o * 0.45f) + 0.55f, AbstractC1570n.m2962b(4285422405L));
                                    long j9 = c0496v.f2320a;
                                    long jM5193e2 = AbstractC2686a.m5193e(C1506c.m2722d(j9) * fM2739d, f9 - (C1506c.m2723e(j9) * fM2737b2));
                                    long j10 = c0496v.f2321b;
                                    long jM5193e3 = AbstractC2686a.m5193e(C1506c.m2722d(j10) * fM2739d, f9 - (C1506c.m2723e(j10) * fM2737b2));
                                    long j11 = jM88F;
                                    InterfaceC0706a1 interfaceC0706a2 = interfaceC0706a1;
                                    float f10 = f5;
                                    c0039g = c0039gMo3754y;
                                    float f11 = f6;
                                    j7 = j11;
                                    try {
                                        interfaceC1850d.mo3746N(jM2986b, jM5193e2, jM5193e3, c0496v.f2323d, (496 & 16) != 0 ? 0 : 1);
                                        c0039gMo3754y = c0039g;
                                        jM88F = j7;
                                        f6 = f11;
                                        interfaceC0706a1 = interfaceC0706a2;
                                        f5 = f10;
                                        f7 = f9;
                                    } catch (Throwable th) {
                                        th = th;
                                        c0039g.m87E().mo2939k();
                                        c0039g.m101T(j7);
                                        throw th;
                                    }
                                }
                            }
                            float f12 = f7;
                            InterfaceC0706a1 interfaceC0706a3 = interfaceC0706a1;
                            c0039g = c0039gMo3754y;
                            j7 = jM88F;
                            float fM6058o2 = AbstractC3457a.m6058o((f6 - 0.75f) / 0.25f, 0.0f, 1.0f);
                            if (fM6058o2 > 0.0f) {
                                Iterator it = list8.iterator();
                                int i12 = 0;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        AbstractC2350m.m4568F();
                                        throw null;
                                    }
                                    long j12 = ((C1506c) next).f5254a;
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.65f * fM6058o2, j8), (i12 % 3) + 4.0f, C1506c.m2726h(AbstractC2686a.m5193e(C1506c.m2722d(j12) * fM2739d, f12 - (C1506c.m2723e(j12) * fM2737b2)), AbstractC2686a.m5193e(((float) Math.sin((((Number) interfaceC0706a3.getValue()).floatValue() * 0.4f) + i12)) * 1.5f, 0.0f)), null, 120);
                                    it = it;
                                    i12 = i13;
                                    j8 = j8;
                                }
                            }
                            c0039g.m87E().mo2939k();
                            c0039g.m101T(j7);
                            return C2246m.f7694a;
                        } catch (Throwable th2) {
                            th = th2;
                            c0039g = c0039gMo3754y;
                            j7 = jM88F;
                        }
                    }
                };
                c0741q2.m1457b0(interfaceC3204c3);
                objM1438J = interfaceC3204c3;
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            z4 = c0497w2.f2329f;
            c0067n = AbstractC0070q.f191b;
            c1361i = C1361i.f4901a;
            c1654a = C1654a.f5786a;
            if (z4) {
                c0741q2.m1446S(-622651339);
                InterfaceC1364l interfaceC1364lM3286g2 = AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4878j), 0.0f, 40, 0.0f, 13);
                C3232s c3232sM5831a3 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g2);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a3, c2769e3);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e5);
                } else {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e5);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e2);
                String strM954z2 = AbstractC0388i.m954z(calendar, z6);
                long jM2390v2 = AbstractC1312d.m2390v(110);
                C0065l c0065l2 = C0065l.f178l;
                AbstractC0403l.m958a(strM954z2, null, AbstractC1570n.m2962b(4293781206L), jM2390v2, null, c0065l2, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(110), null, c0065l2, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 14));
                String strM949u3 = AbstractC0388i.m949u(calendar);
                if (c0482h0 != null) {
                    str2 = "  ·  " + c0482h0.f2253a + "° " + c0482h0.f2254b;
                    if (str2 == null) {
                        str2 = "";
                    }
                } else {
                    str2 = "";
                }
                c1361i2 = c1361i;
                AbstractC0403l.m958a(strM949u3.concat(str2), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                z5 = true;
                c0741q2.m1476r(true);
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 28, 7), AbstractC1570n.m2962b(4293781206L), c0741q2, (i9 & 14) | 384, 0);
                c0741q2.m1476r(false);
            } else {
                c1361i2 = c1361i;
                C2769e c2769e7 = c2769e;
                c0741q2.m1446S(-621636151);
                InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4883o), 28);
                C3232s c3232sM5831a4 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
                i7 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d2);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a4, r18);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n5, c2769e7);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e5);
                } else {
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e5);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b5, c2769e2);
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z6), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293781206L), AbstractC1312d.m2390v(64), null, C0065l.f178l, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
                String strM949u4 = AbstractC0388i.m949u(calendar);
                if (c0482h0 != null) {
                    str = "  ·  " + c0482h0.f2253a + "° " + c0482h0.f2254b;
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                AbstractC0403l.m958a(strM949u4.concat(str), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                z5 = true;
                c0741q2.m1476r(true);
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4293781206L), c0741q2, (i9 & 14) | 384, 0);
                c0741q2.m1476r(false);
            }
            c0741q2.m1476r(z5);
            interfaceC1364l2 = c1361i2;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final long m2822d(int i4, int i5, int i6, int i7) {
        boolean z4 = false;
        if (!(i5 >= i4)) {
            AbstractC0388i.m922U("maxWidth(" + i5 + ") must be >= than minWidth(" + i4 + ')');
            throw null;
        }
        if (!(i7 >= i6)) {
            AbstractC0388i.m922U("maxHeight(" + i7 + ") must be >= than minHeight(" + i6 + ')');
            throw null;
        }
        if (i4 >= 0 && i6 >= 0) {
            z4 = true;
        }
        if (z4) {
            return m2795A(i4, i5, i6, i7);
        }
        AbstractC0388i.m922U("minWidth(" + i4 + ") and minHeight(" + i6 + ") must be >= 0");
        throw null;
    }

    /* JADX INFO: renamed from: d0 */
    public static void m2823d0(int i4, int i5, int i6) {
        String strM2827g0;
        if (i4 < 0 || i5 < i4 || i5 > i6) {
            if (i4 < 0 || i4 > i6) {
                strM2827g0 = m2827g0(i4, i6, "start index");
            } else {
                strM2827g0 = (i5 < 0 || i5 > i6) ? m2827g0(i5, i6, "end index") : AbstractC0388i.m925X("end index (%s) must not be less than start index (%s)", Integer.valueOf(i5), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strM2827g0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ long m2824e(int i4, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return m2822d(0, i4, 0, i5);
    }

    /* JADX INFO: renamed from: f */
    public static final long m2825f(float f, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i4 = AbstractC1504a.f5249b;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: g */
    public static final void m2826g(char c2, C0741q c0741q, int i4) {
        C0741q c0741q2 = c0741q;
        c0741q2.m1447T(960075410);
        int i5 = i4 | (c0741q2.m1458c(c2) ? 4 : 2);
        if ((i5 & 3) == 2 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            Object objM1438J = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = C0713d.m1369G(Character.valueOf(c2), C0702Z.f2914n);
                c0741q2.m1457b0(objM1438J);
            }
            InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            Object objM1438J2 = c0741q2.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = AbstractC2854d.m5474a();
                c0741q2.m1457b0(objM1438J2);
            }
            C2852c c2852c = (C2852c) objM1438J2;
            Character chValueOf = Character.valueOf(c2);
            boolean zM1467i = ((i5 & 14) == 4) | c0741q2.m1467i(c2852c);
            Object objM1438J3 = c0741q2.m1438J();
            if (zM1467i || objM1438J3 == c0702z) {
                objM1438J3 = new C0549y(c2, c2852c, interfaceC0717e0, null);
                c0741q2.m1457b0(objM1438J3);
            }
            C0713d.m1384d(c0741q2, chValueOf, (InterfaceC3206e) objM1438J3);
            InterfaceC1364l interfaceC1364lM3288i = AbstractC1656c.m3288i(C1361i.f4901a, 110, 160);
            boolean zM1467i2 = c0741q2.m1467i(c2852c);
            Object objM1438J4 = c0741q2.m1438J();
            if (zM1467i2 || objM1438J4 == c0702z) {
                objM1438J4 = new C0543v(c2852c, 0);
                c0741q2.m1457b0(objM1438J4);
            }
            InterfaceC1364l interfaceC1364lM5198m = AbstractC2686a.m5198m(AbstractC1661a.m3297a(interfaceC1364lM3288i, (InterfaceC3204c) objM1438J4), AbstractC0004e.m3b(12));
            long jM2962b = AbstractC1570n.m2962b(4279900702L);
            C1485d c1485d = AbstractC1570n.f5392a;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(interfaceC1364lM5198m, jM2962b, c1485d);
            C1356d c1356d = C1353a.f4881m;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            AbstractC0403l.m958a(String.valueOf(((Character) interfaceC0717e0.getValue()).charValue()), null, AbstractC1570n.m2962b(4293783026L), AbstractC1312d.m2390v(96), null, C0065l.f181o, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            c0741q2 = c0741q;
            AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3280a(C1654a.f5786a.mo3279a(c1356d), 1.0f), 2), C1574r.m2986b(0.55f, C1574r.f5398b), c1485d), c0741q2, 0);
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0545w(c2, i4, 0);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static String m2827g0(int i4, int i5, String str) {
        if (i4 < 0) {
            return AbstractC0388i.m925X("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i5 >= 0) {
            return AbstractC0388i.m925X("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i5));
        }
        throw new IllegalArgumentException(AbstractC1489d.m2665o(i5, "negative size: "));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0114  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x020d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0257  */
    /* JADX WARN: Code duplicated, block: B:58:0x025b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0276  */
    /* JADX WARN: Code duplicated, block: B:65:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0338  */
    /* JADX WARN: Code duplicated, block: B:68:0x033c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0357  */
    /* JADX WARN: Code duplicated, block: B:76:0x042c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0438  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0138, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0438, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m2828h(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        Calendar calendar;
        C2769e c2769e;
        boolean z4;
        C1361i c1361i;
        C1654a c1654a;
        C1361i c1361i2;
        int i6;
        long j4;
        float f;
        C0741q c0741q2;
        boolean z5;
        C0741q c0741q3;
        boolean z6;
        C0741q c0741q4;
        InterfaceC1364l interfaceC1364l2;
        int i7;
        int i8;
        InterfaceC3202a interfaceC3202a;
        C2769e c2769e2;
        C2769e c2769e3;
        C2769e c2769e4;
        C2769e c2769e5;
        String str;
        int i9;
        C1361i c1361i3;
        int i10;
        C0741q c0741q5;
        int i11;
        InterfaceC3202a interfaceC3202a2;
        C2769e c2769e6;
        int i12;
        C0741q c0741q6;
        C0741q c0741q7 = c0741q;
        C1355c c1355c = C1353a.f4887s;
        C1356d c1356d = C1353a.f4881m;
        C0482H0 c0482h0 = c0497w.f2327d;
        Calendar calendar2 = c0497w.f2324a;
        c0741q7.m1447T(1856333185);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q7.m1467i(c0497w) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i13 = i5 | 48;
        if ((i13 & 19) == 18 && c0741q7.m1429A()) {
            c0741q7.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            c0741q6 = c0741q7;
        } else {
            String strM954z = AbstractC0388i.m954z(calendar2, c0497w.f2325b);
            String strM910I = AbstractC0388i.m910I(calendar2);
            int i14 = calendar2.get(13);
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.f5790b, AbstractC1570n.m2962b(4278913805L), AbstractC1570n.f5392a);
            C1356d c1356d2 = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d2);
            int i15 = c0741q7.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q7.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q7, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            InterfaceC3202a interfaceC3202a3 = C2771f.f9527b;
            c0741q7.m1449V();
            if (c0741q7.f2998O) {
                c0741q7.m1471m(interfaceC3202a3);
            } else {
                c0741q7.m1463e0();
            }
            C2769e c2769e7 = C2771f.f9530e;
            C0713d.m1376N(c0741q7, interfaceC2658xM5830e, c2769e7);
            C2769e c2769e8 = C2771f.f9529d;
            C0713d.m1376N(c0741q7, interfaceC0740p0M1472n, c2769e8);
            C2769e c2769e9 = C2771f.f9531f;
            if (c0741q7.f2998O) {
                calendar = calendar2;
            } else {
                calendar = calendar2;
                if (!AbstractC3284h.m5894a(c0741q7.m1438J(), Integer.valueOf(i15))) {
                }
                c2769e = C2771f.f9528c;
                C0713d.m1376N(c0741q7, interfaceC1364lM2429b, c2769e);
                z4 = c0497w.f2329f;
                c1361i = C1361i.f4901a;
                c1654a = C1654a.f5786a;
                if (z4) {
                    c0741q7.m1446S(596873245);
                    InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d);
                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q7, 48);
                    i7 = c0741q7.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q7.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q7, interfaceC1364lMo3279a);
                    c0741q7.m1449V();
                    if (c0741q7.f2998O) {
                        c0741q7.m1471m(interfaceC3202a3);
                    } else {
                        c0741q7.m1463e0();
                    }
                    C0713d.m1376N(c0741q7, c3232sM5831a, c2769e7);
                    C0713d.m1376N(c0741q7, interfaceC0740p0M1472n2, c2769e8);
                    if (c0741q7.f2998O || !AbstractC3284h.m5894a(c0741q7.m1438J(), Integer.valueOf(i7))) {
                        AbstractC1489d.m2670t(i7, c0741q7, i7, c2769e9);
                    }
                    C0713d.m1376N(c0741q7, interfaceC1364lM2429b2, c2769e);
                    if (c0482h0 == null) {
                        c0741q7.m1446S(2061856674);
                        c0741q7.m1476r(false);
                        c2769e2 = c2769e;
                        i10 = 0;
                        c2769e4 = c2769e7;
                        interfaceC3202a = interfaceC3202a3;
                        c1361i3 = c1361i;
                        c2769e3 = c2769e8;
                        c2769e5 = c2769e9;
                        str = strM954z;
                        i9 = 24;
                        i8 = 18;
                        c0741q5 = c0741q7;
                    } else {
                        c0741q7.m1446S(2061856675);
                        i8 = 18;
                        interfaceC3202a = interfaceC3202a3;
                        c2769e2 = c2769e;
                        c2769e3 = c2769e8;
                        c2769e4 = c2769e7;
                        c2769e5 = c2769e9;
                        str = strM954z;
                        i9 = 24;
                        AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°  " + c0482h0.f2254b, null, C1574r.m2986b(0.55f, C1574r.f5399c), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                        C0741q c0741q8 = c0741q;
                        c1361i3 = c1361i;
                        AbstractC2350m.m4573b(c0741q8, AbstractC1656c.m3281b(c1361i3, (float) 24));
                        i10 = 0;
                        c0741q8.m1476r(false);
                        c0741q5 = c0741q8;
                    }
                    C3216c c3216c = AbstractC3220g.f10938a;
                    C3211B c3211bM5813a = AbstractC3210A.m5813a(c3216c, c1355c, c0741q5, 48);
                    i11 = c0741q5.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q5.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q5, c1361i3);
                    c0741q5.m1449V();
                    if (c0741q5.f2998O) {
                        interfaceC3202a2 = interfaceC3202a;
                        c0741q5.m1471m(interfaceC3202a2);
                    } else {
                        interfaceC3202a2 = interfaceC3202a;
                        c0741q5.m1463e0();
                    }
                    C2769e c2769e10 = c2769e4;
                    C0713d.m1376N(c0741q5, c3211bM5813a, c2769e10);
                    C2769e c2769e11 = c2769e3;
                    C0713d.m1376N(c0741q5, interfaceC0740p0M1472n3, c2769e11);
                    if (c0741q5.f2998O && AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i11))) {
                        c2769e6 = c2769e5;
                    } else {
                        c2769e6 = c2769e5;
                        AbstractC1489d.m2670t(i11, c0741q5, i11, c2769e6);
                    }
                    C2769e c2769e12 = c2769e2;
                    C0713d.m1376N(c0741q5, interfaceC1364lM2429b3, c2769e12);
                    String str2 = str;
                    m2826g(str2.charAt(i10), c0741q5, i10);
                    float f4 = 12;
                    AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3289j(f4));
                    m2826g(str2.charAt(1), c0741q5, i10);
                    c0741q5.m1476r(true);
                    AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i3, i9));
                    C3211B c3211bM5813a2 = AbstractC3210A.m5813a(c3216c, c1355c, c0741q5, 48);
                    i12 = c0741q5.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q5.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q5, c1361i3);
                    c0741q5.m1449V();
                    if (c0741q5.f2998O) {
                        c0741q5.m1471m(interfaceC3202a2);
                    } else {
                        c0741q5.m1463e0();
                    }
                    C0713d.m1376N(c0741q5, c3211bM5813a2, c2769e10);
                    C0713d.m1376N(c0741q5, interfaceC0740p0M1472n4, c2769e11);
                    if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i12))) {
                        AbstractC1489d.m2670t(i12, c0741q5, i12, c2769e6);
                    }
                    C0713d.m1376N(c0741q5, interfaceC1364lM2429b4, c2769e12);
                    m2826g(strM910I.charAt(i10), c0741q5, i10);
                    AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3289j(f4));
                    m2826g(strM910I.charAt(1), c0741q5, i10);
                    c0741q5.m1476r(true);
                    AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i3, 32));
                    c1361i2 = c1361i3;
                    AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.55f, C1574r.f5399c), AbstractC1312d.m2390v(i8), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
                    C0741q c0741q9 = c0741q;
                    AbstractC2350m.m4573b(c0741q9, AbstractC1656c.m3281b(c1361i2, 20));
                    AbstractC3457a.m6034b(c0497w, null, 0L, c0741q9, i13 & 14, 6);
                    c0741q9.m1476r(true);
                    c0741q9.m1476r(i10);
                    z6 = true;
                    c0741q4 = c0741q9;
                } else {
                    c1361i2 = c1361i;
                    Calendar calendar3 = calendar;
                    c0741q7.m1446S(598112346);
                    InterfaceC1364l interfaceC1364lMo3279a2 = c1654a.mo3279a(c1356d);
                    C3211B c3211bM5813a3 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q7, 48);
                    i6 = c0741q7.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q7.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q7, interfaceC1364lMo3279a2);
                    c0741q7.m1449V();
                    if (c0741q7.f2998O) {
                        c0741q7.m1471m(interfaceC3202a3);
                    } else {
                        c0741q7.m1463e0();
                    }
                    C0713d.m1376N(c0741q7, c3211bM5813a3, c2769e7);
                    C0713d.m1376N(c0741q7, interfaceC0740p0M1472n5, c2769e8);
                    if (c0741q7.f2998O || !AbstractC3284h.m5894a(c0741q7.m1438J(), Integer.valueOf(i6))) {
                        AbstractC1489d.m2670t(i6, c0741q7, i6, c2769e9);
                    }
                    C0713d.m1376N(c0741q7, interfaceC1364lM2429b5, c2769e);
                    m2826g(strM954z.charAt(0), c0741q7, 0);
                    float f5 = 12;
                    AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f5));
                    m2826g(strM954z.charAt(1), c0741q7, 0);
                    float f6 = 20;
                    AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f6));
                    m2819b(i14, c0741q7, 0);
                    AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f6));
                    m2826g(strM910I.charAt(0), c0741q7, 0);
                    AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f5));
                    m2826g(strM910I.charAt(1), c0741q7, 0);
                    c0741q7.m1476r(true);
                    String strM949u = AbstractC0388i.m949u(calendar3);
                    j4 = C1574r.f5399c;
                    AbstractC0403l.m958a(strM949u, AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 56, 7), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(18), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130928);
                    f = 24;
                    c0741q2 = c0741q;
                    AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), f), 0L, c0741q2, i13 & 14, 4);
                    if (c0482h0 == null) {
                        c0741q2.m1446S(598920236);
                        c0741q2.m1476r(false);
                        z5 = false;
                        c0741q3 = c0741q2;
                    } else {
                        c0741q2.m1446S(598920237);
                        AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°  " + c0482h0.f2254b, AbstractC1656c.m3283d(c1654a.mo3279a(c1356d2), f), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                        C0741q c0741q10 = c0741q;
                        z5 = false;
                        c0741q10.m1476r(false);
                        c0741q3 = c0741q10;
                    }
                    c0741q3.m1476r(z5);
                    z6 = true;
                    c0741q4 = c0741q3;
                }
                c0741q4.m1476r(z6);
                interfaceC1364l2 = c1361i2;
                c0741q6 = c0741q4;
            }
            AbstractC1489d.m2670t(i15, c0741q7, i15, c2769e9);
            c2769e = C2771f.f9528c;
            C0713d.m1376N(c0741q7, interfaceC1364lM2429b, c2769e);
            z4 = c0497w.f2329f;
            c1361i = C1361i.f4901a;
            c1654a = C1654a.f5786a;
            if (z4) {
                c0741q7.m1446S(596873245);
                InterfaceC1364l interfaceC1364lMo3279a3 = c1654a.mo3279a(c1356d);
                C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q7, 48);
                i7 = c0741q7.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q7.m1472n();
                InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q7, interfaceC1364lMo3279a3);
                c0741q7.m1449V();
                if (c0741q7.f2998O) {
                    c0741q7.m1471m(interfaceC3202a3);
                } else {
                    c0741q7.m1463e0();
                }
                C0713d.m1376N(c0741q7, c3232sM5831a2, c2769e7);
                C0713d.m1376N(c0741q7, interfaceC0740p0M1472n6, c2769e8);
                if (c0741q7.f2998O) {
                    AbstractC1489d.m2670t(i7, c0741q7, i7, c2769e9);
                } else {
                    AbstractC1489d.m2670t(i7, c0741q7, i7, c2769e9);
                }
                C0713d.m1376N(c0741q7, interfaceC1364lM2429b6, c2769e);
                if (c0482h0 == null) {
                    c0741q7.m1446S(2061856674);
                    c0741q7.m1476r(false);
                    c2769e2 = c2769e;
                    i10 = 0;
                    c2769e4 = c2769e7;
                    interfaceC3202a = interfaceC3202a3;
                    c1361i3 = c1361i;
                    c2769e3 = c2769e8;
                    c2769e5 = c2769e9;
                    str = strM954z;
                    i9 = 24;
                    i8 = 18;
                    c0741q5 = c0741q7;
                } else {
                    c0741q7.m1446S(2061856675);
                    i8 = 18;
                    interfaceC3202a = interfaceC3202a3;
                    c2769e2 = c2769e;
                    c2769e3 = c2769e8;
                    c2769e4 = c2769e7;
                    c2769e5 = c2769e9;
                    str = strM954z;
                    i9 = 24;
                    AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°  " + c0482h0.f2254b, null, C1574r.m2986b(0.55f, C1574r.f5399c), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    C0741q c0741q11 = c0741q;
                    c1361i3 = c1361i;
                    AbstractC2350m.m4573b(c0741q11, AbstractC1656c.m3281b(c1361i3, (float) 24));
                    i10 = 0;
                    c0741q11.m1476r(false);
                    c0741q5 = c0741q11;
                }
                C3216c c3216c2 = AbstractC3220g.f10938a;
                C3211B c3211bM5813a4 = AbstractC3210A.m5813a(c3216c2, c1355c, c0741q5, 48);
                i11 = c0741q5.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q5.m1472n();
                InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q5, c1361i3);
                c0741q5.m1449V();
                if (c0741q5.f2998O) {
                    interfaceC3202a2 = interfaceC3202a;
                    c0741q5.m1471m(interfaceC3202a2);
                } else {
                    interfaceC3202a2 = interfaceC3202a;
                    c0741q5.m1463e0();
                }
                C2769e c2769e13 = c2769e4;
                C0713d.m1376N(c0741q5, c3211bM5813a4, c2769e13);
                C2769e c2769e14 = c2769e3;
                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n7, c2769e14);
                if (c0741q5.f2998O) {
                    c2769e6 = c2769e5;
                    AbstractC1489d.m2670t(i11, c0741q5, i11, c2769e6);
                } else {
                    c2769e6 = c2769e5;
                    AbstractC1489d.m2670t(i11, c0741q5, i11, c2769e6);
                }
                C2769e c2769e15 = c2769e2;
                C0713d.m1376N(c0741q5, interfaceC1364lM2429b7, c2769e15);
                String str3 = str;
                m2826g(str3.charAt(i10), c0741q5, i10);
                float f7 = 12;
                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3289j(f7));
                m2826g(str3.charAt(1), c0741q5, i10);
                c0741q5.m1476r(true);
                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i3, i9));
                C3211B c3211bM5813a5 = AbstractC3210A.m5813a(c3216c2, c1355c, c0741q5, 48);
                i12 = c0741q5.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n8 = c0741q5.m1472n();
                InterfaceC1364l interfaceC1364lM2429b8 = AbstractC1365m.m2429b(c0741q5, c1361i3);
                c0741q5.m1449V();
                if (c0741q5.f2998O) {
                    c0741q5.m1471m(interfaceC3202a2);
                } else {
                    c0741q5.m1463e0();
                }
                C0713d.m1376N(c0741q5, c3211bM5813a5, c2769e13);
                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n8, c2769e14);
                if (c0741q5.f2998O) {
                    AbstractC1489d.m2670t(i12, c0741q5, i12, c2769e6);
                } else {
                    AbstractC1489d.m2670t(i12, c0741q5, i12, c2769e6);
                }
                C0713d.m1376N(c0741q5, interfaceC1364lM2429b8, c2769e15);
                m2826g(strM910I.charAt(i10), c0741q5, i10);
                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3289j(f7));
                m2826g(strM910I.charAt(1), c0741q5, i10);
                c0741q5.m1476r(true);
                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i3, 32));
                c1361i2 = c1361i3;
                AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.55f, C1574r.f5399c), AbstractC1312d.m2390v(i8), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
                C0741q c0741q12 = c0741q;
                AbstractC2350m.m4573b(c0741q12, AbstractC1656c.m3281b(c1361i2, 20));
                AbstractC3457a.m6034b(c0497w, null, 0L, c0741q12, i13 & 14, 6);
                c0741q12.m1476r(true);
                c0741q12.m1476r(i10);
                z6 = true;
                c0741q4 = c0741q12;
            } else {
                c1361i2 = c1361i;
                Calendar calendar4 = calendar;
                c0741q7.m1446S(598112346);
                InterfaceC1364l interfaceC1364lMo3279a4 = c1654a.mo3279a(c1356d);
                C3211B c3211bM5813a6 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q7, 48);
                i6 = c0741q7.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n9 = c0741q7.m1472n();
                InterfaceC1364l interfaceC1364lM2429b9 = AbstractC1365m.m2429b(c0741q7, interfaceC1364lMo3279a4);
                c0741q7.m1449V();
                if (c0741q7.f2998O) {
                    c0741q7.m1471m(interfaceC3202a3);
                } else {
                    c0741q7.m1463e0();
                }
                C0713d.m1376N(c0741q7, c3211bM5813a6, c2769e7);
                C0713d.m1376N(c0741q7, interfaceC0740p0M1472n9, c2769e8);
                if (c0741q7.f2998O) {
                    AbstractC1489d.m2670t(i6, c0741q7, i6, c2769e9);
                } else {
                    AbstractC1489d.m2670t(i6, c0741q7, i6, c2769e9);
                }
                C0713d.m1376N(c0741q7, interfaceC1364lM2429b9, c2769e);
                m2826g(strM954z.charAt(0), c0741q7, 0);
                float f8 = 12;
                AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f8));
                m2826g(strM954z.charAt(1), c0741q7, 0);
                float f9 = 20;
                AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f9));
                m2819b(i14, c0741q7, 0);
                AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f9));
                m2826g(strM910I.charAt(0), c0741q7, 0);
                AbstractC2350m.m4573b(c0741q7, AbstractC1656c.m3289j(f8));
                m2826g(strM910I.charAt(1), c0741q7, 0);
                c0741q7.m1476r(true);
                String strM949u2 = AbstractC0388i.m949u(calendar4);
                j4 = C1574r.f5399c;
                AbstractC0403l.m958a(strM949u2, AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 56, 7), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(18), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130928);
                f = 24;
                c0741q2 = c0741q;
                AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), f), 0L, c0741q2, i13 & 14, 4);
                if (c0482h0 == null) {
                    c0741q2.m1446S(598920236);
                    c0741q2.m1476r(false);
                    z5 = false;
                    c0741q3 = c0741q2;
                } else {
                    c0741q2.m1446S(598920237);
                    AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°  " + c0482h0.f2254b, AbstractC1656c.m3283d(c1654a.mo3279a(c1356d2), f), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                    C0741q c0741q13 = c0741q;
                    z5 = false;
                    c0741q13.m1476r(false);
                    c0741q3 = c0741q13;
                }
                c0741q3.m1476r(z5);
                z6 = true;
                c0741q4 = c0741q3;
            }
            c0741q4.m1476r(z6);
            interfaceC1364l2 = c1361i2;
            c0741q6 = c0741q4;
        }
        C0752v0 c0752v0M1478t = c0741q6.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0150  */
    /* JADX WARN: Code duplicated, block: B:40:0x0154  */
    /* JADX WARN: Code duplicated, block: B:45:0x016f  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0205  */
    /* JADX WARN: Code duplicated, block: B:53:0x0208  */
    /* JADX WARN: Code duplicated, block: B:56:0x0273  */
    /* JADX WARN: Code duplicated, block: B:58:0x027b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0299  */
    /* JADX WARN: Code duplicated, block: B:68:0x0333  */
    /* JADX WARN: Code duplicated, block: B:69:0x033e  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x033e, please report this as an issue */
    /* JADX INFO: renamed from: i */
    public static final void m2829i(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        Calendar calendar;
        boolean zM1467i;
        Object objM1438J;
        C1654a c1654a;
        int i5;
        long j4;
        boolean z4;
        String str;
        float f;
        int i6;
        C0741q c0741q2;
        boolean z5;
        C0482H0 c0482h0;
        C0741q c0741q3;
        InterfaceC1364l interfaceC1364l2;
        float f4;
        C0741q c0741q4;
        C0741q c0741q5 = c0741q;
        Calendar calendar2 = c0497w.f2324a;
        C0507d c0507d = c0497w.f2326c;
        c0741q5.m1447T(1605721759);
        if (((((i4 & 6) == 0 ? i4 | (c0741q5.m1467i(c0497w) ? 4 : 2) : i4) | 48) & 19) == 18 && c0741q5.m1429A()) {
            c0741q5.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            c0741q4 = c0741q5;
        } else {
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q5);
            float fM6059p = AbstractC3457a.m6059p(c0507d.f2353a, 0, 100) / 100.0f;
            Object objM1438J2 = c0741q5.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            Object obj = objM1438J2;
            if (objM1438J2 == c0702z) {
                ArrayList arrayList = new ArrayList(14);
                for (int i7 = 0; i7 < 14; i7++) {
                    AbstractC3497a abstractC3497a = AbstractC3500d.f11821i;
                    arrayList.add(new C0521k((abstractC3497a.mo6123c() * 0.84f) + 0.08f, (abstractC3497a.mo6123c() * 70.0f) + 40.0f, (abstractC3497a.mo6123c() * 5.0f) + 3.0f, abstractC3497a.mo6123c() * 4000.0f));
                }
                c0741q5.m1457b0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            long jM2962b = AbstractC1570n.m2962b(4278456858L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            C1356d c1356d = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i8 = c0741q5.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q5.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q5.m1449V();
            if (c0741q5.f2998O) {
                c0741q5.m1471m(c2781k);
            } else {
                c0741q5.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q5, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q5, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q5.f2998O) {
                calendar = calendar2;
            } else {
                calendar = calendar2;
                if (!AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i8))) {
                }
                C2769e c2769e4 = C2771f.f9528c;
                C0713d.m1376N(c0741q5, interfaceC1364lM2429b, c2769e4);
                zM1467i = c0741q5.m1467i(c0497w) | c0741q5.m1460d(fM6059p) | c0741q5.m1465g(c0724h0M6018M) | c0741q5.m1467i(list);
                objM1438J = c0741q5.m1438J();
                if (zM1467i || objM1438J == c0702z) {
                    C0479G c0479g = new C0479G(c0497w, fM6059p, list, c0724h0M6018M, 0);
                    c0741q5.m1457b0(c0479g);
                    objM1438J = c0479g;
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q5, 6);
                C1356d c1356d2 = C1353a.f4881m;
                c1654a = C1654a.f5786a;
                InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d2);
                C1354b c1354b = C1353a.f4890v;
                C3217d c3217d = AbstractC3220g.f10939b;
                C3232s c3232sM5831a = AbstractC3230q.m5831a(c3217d, c1354b, c0741q5, 48);
                i5 = c0741q5.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q5.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lMo3279a);
                c0741q5.m1449V();
                if (c0741q5.f2998O) {
                    c0741q5.m1471m(c2781k);
                } else {
                    c0741q5.m1463e0();
                }
                C0713d.m1376N(c0741q5, c3232sM5831a, c2769e);
                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n2, c2769e2);
                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i5))) {
                    AbstractC1489d.m2670t(i5, c0741q5, i5, c2769e3);
                }
                C0713d.m1376N(c0741q5, interfaceC1364lM2429b2, c2769e4);
                String str2 = c0507d.f2353a + "%";
                long jM2390v = AbstractC1312d.m2390v(96);
                C0065l c0065l = C0065l.f177k;
                j4 = C1574r.f5399c;
                Calendar calendar3 = calendar;
                AbstractC0403l.m958a(str2, null, j4, jM2390v, null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                z4 = c0507d.f2354b;
                if (z4) {
                    f4 = c0507d.f2355c;
                    if (f4 > 0.5f) {
                        str = String.format("charging · %.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1));
                    } else if (z4) {
                        str = "charging";
                    } else {
                        str = "on battery";
                    }
                } else if (z4) {
                    str = "charging";
                } else {
                    str = "on battery";
                }
                AbstractC0403l.m958a(str, null, C1574r.m2986b(0.6f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q.m1476r(true);
                f = 24;
                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(c1654a.mo3279a(c1356d), f);
                C3232s c3232sM5831a2 = AbstractC3230q.m5831a(c3217d, C1353a.f4889u, c0741q, 0);
                i6 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3283d);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3232sM5831a2, c2769e);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n3, c2769e2);
                if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i6))) {
                    AbstractC1489d.m2670t(i6, c0741q, i6, c2769e3);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b3, c2769e4);
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar3, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar3)), null, j4, AbstractC1312d.m2390v(44), null, C0065l.f178l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                AbstractC0403l.m958a(AbstractC0388i.m949u(calendar3), null, C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                z5 = true;
                c0741q2.m1476r(true);
                c0482h0 = c0497w.f2327d;
                if (c0482h0 == null) {
                    c0741q2.m1446S(-815066887);
                    c0741q2.m1476r(false);
                    c0741q3 = c0741q2;
                } else {
                    c0741q2.m1446S(-815066886);
                    AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°", AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), f), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                    C0741q c0741q6 = c0741q;
                    c0741q6.m1476r(false);
                    z5 = true;
                    c0741q3 = c0741q6;
                }
                c0741q3.m1476r(z5);
                interfaceC1364l2 = C1361i.f4901a;
                c0741q4 = c0741q3;
            }
            AbstractC1489d.m2670t(i8, c0741q5, i8, c2769e3);
            C2769e c2769e5 = C2771f.f9528c;
            C0713d.m1376N(c0741q5, interfaceC1364lM2429b, c2769e5);
            zM1467i = c0741q5.m1467i(c0497w) | c0741q5.m1460d(fM6059p) | c0741q5.m1465g(c0724h0M6018M) | c0741q5.m1467i(list);
            objM1438J = c0741q5.m1438J();
            if (zM1467i) {
                C0479G c0479g2 = new C0479G(c0497w, fM6059p, list, c0724h0M6018M, 0);
                c0741q5.m1457b0(c0479g2);
                objM1438J = c0479g2;
            } else {
                C0479G c0479g3 = new C0479G(c0497w, fM6059p, list, c0724h0M6018M, 0);
                c0741q5.m1457b0(c0479g3);
                objM1438J = c0479g3;
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q5, 6);
            C1356d c1356d3 = C1353a.f4881m;
            c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lMo3279a2 = c1654a.mo3279a(c1356d3);
            C1354b c1354b2 = C1353a.f4890v;
            C3217d c3217d2 = AbstractC3220g.f10939b;
            C3232s c3232sM5831a3 = AbstractC3230q.m5831a(c3217d2, c1354b2, c0741q5, 48);
            i5 = c0741q5.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q5.m1472n();
            InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lMo3279a2);
            c0741q5.m1449V();
            if (c0741q5.f2998O) {
                c0741q5.m1471m(c2781k);
            } else {
                c0741q5.m1463e0();
            }
            C0713d.m1376N(c0741q5, c3232sM5831a3, c2769e);
            C0713d.m1376N(c0741q5, interfaceC0740p0M1472n4, c2769e2);
            if (c0741q5.f2998O) {
                AbstractC1489d.m2670t(i5, c0741q5, i5, c2769e3);
            } else {
                AbstractC1489d.m2670t(i5, c0741q5, i5, c2769e3);
            }
            C0713d.m1376N(c0741q5, interfaceC1364lM2429b4, c2769e5);
            String str3 = c0507d.f2353a + "%";
            long jM2390v2 = AbstractC1312d.m2390v(96);
            C0065l c0065l2 = C0065l.f177k;
            j4 = C1574r.f5399c;
            Calendar calendar4 = calendar;
            AbstractC0403l.m958a(str3, null, j4, jM2390v2, null, c0065l2, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            z4 = c0507d.f2354b;
            if (z4) {
                f4 = c0507d.f2355c;
                if (f4 > 0.5f) {
                    str = String.format("charging · %.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1));
                } else if (z4) {
                    str = "charging";
                } else {
                    str = "on battery";
                }
            } else if (z4) {
                str = "charging";
            } else {
                str = "on battery";
            }
            AbstractC0403l.m958a(str, null, C1574r.m2986b(0.6f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q.m1476r(true);
            f = 24;
            InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(c1654a.mo3279a(c1356d), f);
            C3232s c3232sM5831a4 = AbstractC3230q.m5831a(c3217d2, C1353a.f4889u, c0741q, 0);
            i6 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3283d2);
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c3232sM5831a4, c2769e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n5, c2769e2);
            if (c0741q.f2998O) {
                AbstractC1489d.m2670t(i6, c0741q, i6, c2769e3);
            } else {
                AbstractC1489d.m2670t(i6, c0741q, i6, c2769e3);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b5, c2769e5);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar4, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar4)), null, j4, AbstractC1312d.m2390v(44), null, C0065l.f178l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            AbstractC0403l.m958a(AbstractC0388i.m949u(calendar4), null, C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q2 = c0741q;
            z5 = true;
            c0741q2.m1476r(true);
            c0482h0 = c0497w.f2327d;
            if (c0482h0 == null) {
                c0741q2.m1446S(-815066887);
                c0741q2.m1476r(false);
                c0741q3 = c0741q2;
            } else {
                c0741q2.m1446S(-815066886);
                AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°", AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), f), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                C0741q c0741q7 = c0741q;
                c0741q7.m1476r(false);
                z5 = true;
                c0741q3 = c0741q7;
            }
            c0741q3.m1476r(z5);
            interfaceC1364l2 = C1361i.f4901a;
            c0741q4 = c0741q3;
        }
        C0752v0 c0752v0M1478t = c0741q4.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x02e1  */
    /* JADX INFO: renamed from: j */
    public static final void m2830j(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        float f;
        float f4;
        Object obj;
        String str;
        InterfaceC1364l interfaceC1364l2;
        String str2;
        C0741q c0741q2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q3 = c0741q;
        C0482H0 c0482h0 = c0497w2.f2327d;
        Calendar calendar = c0497w2.f2324a;
        c0741q3.m1447T(502663343);
        int i5 = ((i4 & 6) == 0 ? i4 | (c0741q3.m1467i(c0497w2) ? 4 : 2) : i4) | 48;
        if ((i5 & 19) == 18 && c0741q3.m1429A()) {
            c0741q3.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            c0741q2 = c0741q3;
        } else {
            C0724h0 c0724h0M6018M = AbstractC3457a.m6018M(c0741q3);
            Object objM1438J = c0741q3.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = AbstractC2517d.m4914g(31);
                c0741q3.m1457b0(objM1438J);
            }
            AbstractC3500d abstractC3500d = (AbstractC3500d) objM1438J;
            Object objM1438J2 = c0741q3.m1438J();
            float f5 = 26.0f;
            if (objM1438J2 == c0702z) {
                ArrayList arrayList = new ArrayList(70);
                int i6 = 0;
                for (int i7 = 70; i6 < i7; i7 = 70) {
                    arrayList.add(new C0532p0(abstractC3500d.mo6123c(), (abstractC3500d.mo6123c() * 500.0f) + 500.0f, (abstractC3500d.mo6123c() * 30.0f) + f5, abstractC3500d.mo6123c() * 4000.0f));
                    i6++;
                    f5 = f5;
                }
                f = f5;
                f4 = 4000.0f;
                c0741q3.m1457b0(arrayList);
                obj = arrayList;
            } else {
                f = 26.0f;
                f4 = 4000.0f;
                obj = objM1438J2;
            }
            List list = (List) obj;
            Object objM1438J3 = c0741q3.m1438J();
            Object obj2 = objM1438J3;
            if (objM1438J3 == c0702z) {
                ArrayList arrayList2 = new ArrayList(9);
                int i8 = 0;
                for (int i9 = 9; i8 < i9; i9 = 9) {
                    arrayList2.add(new C0495U((abstractC3500d.mo6123c() * 0.9f) + 0.05f, (abstractC3500d.mo6123c() * 34.0f) + f, (abstractC3500d.mo6123c() * 3.0f) + 3.0f, abstractC3500d.mo6123c() * f4));
                    i8++;
                }
                c0741q3.m1457b0(arrayList2);
                obj2 = arrayList2;
            }
            List list2 = (List) obj2;
            Object objM1438J4 = c0741q3.m1438J();
            Object obj3 = objM1438J4;
            if (objM1438J4 == c0702z) {
                ArrayList arrayList3 = new ArrayList(13);
                int i10 = 0;
                for (int i11 = 13; i10 < i11; i11 = 13) {
                    arrayList3.add(new C0515h(abstractC3500d.mo6123c(), (abstractC3500d.mo6123c() * 0.7f) + 0.15f, (abstractC3500d.mo6123c() * 60.0f) + f, abstractC3500d.mo6122b()));
                    i10++;
                }
                c0741q3.m1457b0(arrayList3);
                obj3 = arrayList3;
            }
            List list3 = (List) obj3;
            int i12 = (c0482h0 == null || (str2 = c0482h0.f2254b) == null || !(AbstractC0437g.m1009h0(str2, "Rain", false) || AbstractC0437g.m1009h0(str2, "Drizzle", false) || AbstractC0437g.m1009h0(str2, "Shower", false) || AbstractC0437g.m1009h0(str2, "Thunder", false))) ? 26 : 70;
            C1582z c1582zM2642m = C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4278848788L)), new C1574r(AbstractC1570n.m2962b(4279309598L))}), 0.0f, 0.0f, 14);
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3275a = AbstractC1650a.m3275a(fillElement, c1582zM2642m, null, 6);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i13 = c0741q3.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q3.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3275a);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q3.m1449V();
            if (c0741q3.f2998O) {
                c0741q3.m1471m(c2781k);
            } else {
                c0741q3.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q3, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q3, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q3.f2998O || !AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i13))) {
                AbstractC1489d.m2670t(i13, c0741q3, i13, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b, c2769e4);
            boolean zM1467i = c0741q3.m1467i(list3) | c0741q3.m1465g(c0724h0M6018M) | c0741q3.m1462e(i12) | c0741q3.m1467i(list) | c0741q3.m1467i(list2);
            Object objM1438J5 = c0741q3.m1438J();
            if (zM1467i || objM1438J5 == c0702z) {
                C0539t c0539t = new C0539t(list3, i12, list, list2, c0724h0M6018M);
                c0741q3.m1457b0(c0539t);
                objM1438J5 = c0539t;
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J5, c0741q3, 6);
            C1356d c1356d = C1353a.f4881m;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q3, 48);
            int i14 = c0741q3.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q3.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q3, interfaceC1364lMo3279a);
            c0741q3.m1449V();
            if (c0741q3.f2998O) {
                c0741q3.m1471m(c2781k);
            } else {
                c0741q3.m1463e0();
            }
            C0713d.m1376N(c0741q3, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q3, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q3.f2998O || !AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i14))) {
                AbstractC1489d.m2670t(i14, c0741q3, i14, c2769e3);
            }
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b2, c2769e4);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar)), null, C1574r.m2986b(0.95f, AbstractC1570n.m2962b(4293587711L)), AbstractC1312d.m2390v(120), null, C0065l.f177k, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            String strM949u = AbstractC0388i.m949u(calendar);
            if (c0482h0 != null) {
                str = "  Â·  " + c0482h0.f2255c + " " + c0482h0.f2253a + "Â° " + c0482h0.f2254b;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            AbstractC0403l.m958a(strM949u.concat(str), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293587711L)), AbstractC1312d.m2390v(15), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            C0741q c0741q4 = c0741q;
            c0741q4.m1476r(true);
            c0497w2 = c0497w;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q4, i5 & 14, 4);
            c0741q4.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
            c0741q2 = c0741q4;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 16);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final long m2831k(float f, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX INFO: renamed from: l */
    public static final void m2832l(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        boolean z4;
        InterfaceC1364l interfaceC1364l2;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w.f2324a;
        c0741q2.m1447T(1611475459);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i6 = i5 | 48;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            final float fLongValue = (((calendar.get(12) * 60) + (((((Number) AbstractC3457a.m6019N(c0741q2).getValue()).longValue() % 1000) / 1000.0f) + calendar.get(13))) / 3600.0f) + 2.0f;
            float f = (calendar.get(11) * 15.0f) % 360.0f;
            int i7 = C1574r.f5404h;
            final long jM2638i = C1485d.m2638i(f, 0.45f);
            long jM2962b = AbstractC1570n.m2962b(4278519048L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            C1356d c1356d = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i8 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
            boolean zM1464f = c0741q2.m1464f(jM2638i) | c0741q2.m1460d(fLongValue);
            Object objM1438J = c0741q2.m1438J();
            if (zM1464f || objM1438J == C0733m.f2959a) {
                objM1438J = new InterfaceC3204c() { // from class: F2.t0
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) {
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / 2.0f, C1509f.m2737b(interfaceC1850d.mo3767c()) / 2.0f);
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.42f;
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.14f, C1574r.f5399c), fM2737b, jM5193e, new C1853g(1.5f, 30), 104);
                        for (int i9 = 0; i9 < 180; i9++) {
                            float f4 = i9;
                            interfaceC1850d.mo3746N(C1574r.m2986b(0.13f, jM2638i), AbstractC1541a.m2833m(fM2737b, f4, jM5193e), AbstractC1541a.m2833m(fM2737b, (f4 * fLongValue) % 180, jM5193e), 1.1f, (496 & 16) != 0 ? 0 : 0);
                        }
                        C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, 180), 15);
                        int i10 = c0042bM6025T.f107i;
                        int i11 = c0042bM6025T.f108j;
                        int i12 = c0042bM6025T.f109k;
                        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                            int i13 = i10;
                            while (true) {
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.35f, C1574r.f5399c), 2.0f, AbstractC1541a.m2833m(fM2737b, i13, jM5193e), null, 120);
                                if (i13 == i11) {
                                    break;
                                }
                                i13 += i12;
                            }
                        }
                        float f5 = 0.5f * fM2737b;
                        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.9f, AbstractC1570n.m2962b(4278519048L))), new C1574r(C1574r.f5402f)}), jM5193e, f5, 8), f5, jM5193e, 0.0f, 120);
                        return C2246m.f7694a;
                    }
                };
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            C1356d c1356d2 = C1353a.f4881m;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d2);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
            int i9 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
            String strM59u = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar));
            long jM2390v = AbstractC1312d.m2390v(76);
            C0065l c0065l = C0065l.f177k;
            long j4 = C1574r.f5399c;
            AbstractC0403l.m958a(strM59u, null, j4, jM2390v, null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.5f, j4), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
            float f4 = 24;
            AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), f4), 0L, c0741q2, i6 & 14, 4);
            C0482H0 c0482h0 = c0497w.f2327d;
            if (c0482h0 == null) {
                c0741q2.m1446S(-1206551229);
                c0741q2.m1476r(false);
                z4 = true;
            } else {
                c0741q2.m1446S(-1206551228);
                AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "Â°", AbstractC1656c.m3283d(c1654a.mo3279a(c1356d), f4), C1574r.m2986b(0.5f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                c0741q2 = c0741q;
                c0741q2.m1476r(false);
                z4 = true;
            }
            c0741q2.m1476r(z4);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 21);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final long m2833m(float f, float f4, long j4) {
        double d3 = ((f4 / 180) * 6.28318f) - 1.5708f;
        return AbstractC2686a.m5193e((((float) Math.cos(d3)) * f) + C1506c.m2722d(j4), (f * ((float) Math.sin(d3))) + C1506c.m2723e(j4));
    }

    /* JADX INFO: renamed from: n */
    public static final long m2834n(float f, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX INFO: renamed from: o */
    public static final int m2835o(int i4) {
        if (i4 < 8191) {
            return 262142;
        }
        if (i4 < 32767) {
            return 65534;
        }
        if (i4 < 65535) {
            return 32766;
        }
        if (i4 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "Can't represent a size of ", " in Constraints"));
    }

    /* JADX INFO: renamed from: p */
    public static final int m2836p(int i4) {
        if (i4 < 8191) {
            return 13;
        }
        if (i4 < 32767) {
            return 15;
        }
        if (i4 < 65535) {
            return 16;
        }
        return i4 < 262143 ? 18 : 255;
    }

    /* JADX INFO: renamed from: s */
    public static final void m2837s(C3501e c3501e, List list, List list2, float f, float f4, float f5, float f6, int i4) {
        if (i4 > 7 || f6 < 0.012f) {
            list2.add(new C1506c(AbstractC2686a.m5193e(f, f4)));
            return;
        }
        double d3 = f5;
        float fCos = (((float) Math.cos(d3)) * f6) + f;
        float fSin = (((float) Math.sin(d3)) * f6) + f4;
        list.add(new C0496V(AbstractC2686a.m5193e(f, f4), AbstractC2686a.m5193e(fCos, fSin), i4, 1.5f + (7 - i4)));
        int i5 = 0;
        int iMo37f = i4 >= 2 ? 2 + c3501e.mo37f(0, 2) : 2;
        while (i5 < iMo37f) {
            float f7 = fCos;
            float f8 = fSin;
            m2837s(c3501e, list, list2, f7, f8, ((c3501e.mo6123c() - 0.5f) * 0.9f) + ((i5 - ((iMo37f - 1) / 2.0f)) * 0.55f) + f5, ((c3501e.mo6123c() * 0.16f) + 0.6f) * f6, i4 + 1);
            i5++;
            fSin = f8;
            fCos = f7;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m2838t(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static final long m2839v(long j4, long j5) {
        return AbstractC3457a.m6040e(AbstractC3457a.m6059p((int) (j5 >> 32), C0905a.m1699j(j4), C0905a.m1697h(j4)), AbstractC3457a.m6059p((int) (j5 & 4294967295L), C0905a.m1698i(j4), C0905a.m1696g(j4)));
    }

    /* JADX INFO: renamed from: w */
    public static final int m2840w(long j4, int i4) {
        return AbstractC3457a.m6059p(i4, C0905a.m1698i(j4), C0905a.m1696g(j4));
    }

    /* JADX INFO: renamed from: x */
    public static final int m2841x(long j4, int i4) {
        return AbstractC3457a.m6059p(i4, C0905a.m1699j(j4), C0905a.m1697h(j4));
    }

    /* JADX INFO: renamed from: y */
    public static boolean m2842y(File file, Resources resources, int i4) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i4);
            try {
                boolean zM2843z = m2843z(file, inputStreamOpenRawResource);
                m2838t(inputStreamOpenRawResource);
                return zM2843z;
            } catch (Throwable th) {
                th = th;
                m2838t(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m2843z(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i4 = inputStream.read(bArr);
                        if (i4 == -1) {
                            m2838t(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i4);
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    m2838t(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    m2838t(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: R */
    public abstract AbstractC1541a mo1052R(String str, InterfaceC3204c interfaceC3204c);

    /* JADX INFO: renamed from: W */
    public abstract void mo2844W(byte[] bArr, int i4, int i5);

    /* JADX INFO: renamed from: X */
    public abstract C1881H mo2845X(C1919Z c1919z);

    /* JADX INFO: renamed from: a0 */
    public abstract C1894M mo2846a0(C1919Z c1919z);

    /* JADX INFO: renamed from: c0 */
    public abstract void mo2847c0(C1894M c1894m, C1894M c1894m2);

    /* JADX INFO: renamed from: e0 */
    public abstract void mo2848e0(C1894M c1894m, Thread thread);

    /* JADX INFO: renamed from: f0 */
    public abstract boolean mo2849f0(C1919Z c1919z, C1881H c1881h, C1881H c1881h2);

    /* JADX INFO: renamed from: h0 */
    public abstract boolean mo2850h0(AbstractC1896N abstractC1896N, Object obj, Object obj2);

    /* JADX INFO: renamed from: i0 */
    public abstract boolean mo2851i0(AbstractC1896N abstractC1896N, C1894M c1894m, C1894M c1894m2);

    /* JADX INFO: renamed from: q */
    public InterfaceC2225c mo2852q(Context context, Looper looper, C1235d c1235d, Object obj, InterfaceC2229g interfaceC2229g, InterfaceC2230h interfaceC2230h) {
        return mo2853r(context, looper, c1235d, obj, (C2326k) interfaceC2229g, (C2326k) interfaceC2230h);
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC2225c mo2853r(Context context, Looper looper, C1235d c1235d, Object obj, C2326k c2326k, C2326k c2326k2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    /* JADX INFO: renamed from: u */
    public abstract Object mo1053u();
}
