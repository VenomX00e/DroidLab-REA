package io.flutter.view;

import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import p023E2.C0417j;
import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: io.flutter.view.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2293h {

    /* JADX INFO: renamed from: A */
    public String f7887A;

    /* JADX INFO: renamed from: B */
    public String f7888B;

    /* JADX INFO: renamed from: C */
    public int f7889C;

    /* JADX INFO: renamed from: F */
    public long f7892F;

    /* JADX INFO: renamed from: G */
    public int f7893G;

    /* JADX INFO: renamed from: H */
    public int f7894H;

    /* JADX INFO: renamed from: I */
    public int f7895I;

    /* JADX INFO: renamed from: J */
    public float f7896J;

    /* JADX INFO: renamed from: K */
    public String f7897K;

    /* JADX INFO: renamed from: L */
    public String f7898L;

    /* JADX INFO: renamed from: M */
    public float f7899M;

    /* JADX INFO: renamed from: N */
    public float f7900N;

    /* JADX INFO: renamed from: O */
    public float f7901O;

    /* JADX INFO: renamed from: P */
    public float f7902P;

    /* JADX INFO: renamed from: Q */
    public float[] f7903Q;

    /* JADX INFO: renamed from: R */
    public float[] f7904R;

    /* JADX INFO: renamed from: S */
    public C2293h f7905S;

    /* JADX INFO: renamed from: V */
    public ArrayList f7908V;

    /* JADX INFO: renamed from: W */
    public C2292g f7909W;

    /* JADX INFO: renamed from: X */
    public C2292g f7910X;

    /* JADX INFO: renamed from: Z */
    public float[] f7912Z;

    /* JADX INFO: renamed from: a */
    public final C2294i f7913a;

    /* JADX INFO: renamed from: b0 */
    public float[] f7916b0;

    /* JADX INFO: renamed from: c */
    public long f7917c;

    /* JADX INFO: renamed from: c0 */
    public Rect f7918c0;

    /* JADX INFO: renamed from: d */
    public int f7919d;

    /* JADX INFO: renamed from: e */
    public int f7920e;

    /* JADX INFO: renamed from: f */
    public int f7921f;

    /* JADX INFO: renamed from: g */
    public int f7922g;

    /* JADX INFO: renamed from: h */
    public int f7923h;

    /* JADX INFO: renamed from: i */
    public int f7924i;

    /* JADX INFO: renamed from: j */
    public int f7925j;

    /* JADX INFO: renamed from: k */
    public int f7926k;

    /* JADX INFO: renamed from: l */
    public float f7927l;

    /* JADX INFO: renamed from: m */
    public float f7928m;

    /* JADX INFO: renamed from: n */
    public float f7929n;

    /* JADX INFO: renamed from: o */
    public String f7930o;

    /* JADX INFO: renamed from: p */
    public String f7931p;

    /* JADX INFO: renamed from: q */
    public ArrayList f7932q;

    /* JADX INFO: renamed from: r */
    public String f7933r;

    /* JADX INFO: renamed from: s */
    public List f7934s;

    /* JADX INFO: renamed from: t */
    public String f7935t;

    /* JADX INFO: renamed from: u */
    public ArrayList f7936u;

    /* JADX INFO: renamed from: v */
    public String f7937v;

    /* JADX INFO: renamed from: w */
    public ArrayList f7938w;

    /* JADX INFO: renamed from: x */
    public String f7939x;

    /* JADX INFO: renamed from: y */
    public ArrayList f7940y;

    /* JADX INFO: renamed from: z */
    public String f7941z;

    /* JADX INFO: renamed from: b */
    public int f7915b = -1;

    /* JADX INFO: renamed from: D */
    public int f7890D = -1;

    /* JADX INFO: renamed from: E */
    public boolean f7891E = false;

    /* JADX INFO: renamed from: T */
    public final ArrayList f7906T = new ArrayList();

    /* JADX INFO: renamed from: U */
    public final ArrayList f7907U = new ArrayList();

    /* JADX INFO: renamed from: Y */
    public boolean f7911Y = true;

    /* JADX INFO: renamed from: a0 */
    public boolean f7914a0 = true;

    public C2293h(C2294i c2294i) {
        this.f7913a = c2294i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4454a(C2293h c2293h, EnumC2291f enumC2291f) {
        return (c2293h.f7919d & enumC2291f.f7881i) != 0;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m4455b(C2293h c2293h) {
        C0417j c0417j = new C0417j();
        c0417j.f2044j = c2293h.f7933r;
        c0417j.f2043i = c2293h.f7934s;
        c0417j.f2045k = c2293h.m4459d();
        SpannableString spannableStringM971b = c0417j.m971b();
        C0417j c0417j2 = new C0417j();
        c0417j2.f2044j = c2293h.f7931p;
        c0417j2.f2043i = c2293h.f7932q;
        c0417j2.f2046l = c2293h.f7887A;
        c0417j2.f2045k = c2293h.m4459d();
        SpannableString spannableStringM971b2 = c0417j2.m971b();
        C0417j c0417j3 = new C0417j();
        c0417j3.f2044j = c2293h.f7939x;
        c0417j3.f2043i = c2293h.f7940y;
        c0417j3.f2045k = c2293h.m4459d();
        CharSequence[] charSequenceArr = {spannableStringM971b, spannableStringM971b2, c0417j3.m971b()};
        CharSequence charSequenceConcat = null;
        for (int i4 = 0; i4 < 3; i4++) {
            CharSequence charSequence = charSequenceArr[i4];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m4456f(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i4 = byteBuffer.getInt();
        if (i4 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = byteBuffer.getInt();
            int i7 = byteBuffer.getInt();
            int i8 = AbstractC2864i.m5507e(2)[byteBuffer.getInt()];
            int iM5506d = AbstractC2864i.m5506d(i8);
            if (iM5506d == 0) {
                byteBuffer.getInt();
                C2296k c2296k = new C2296k();
                c2296k.f7967a = i6;
                c2296k.f7968b = i7;
                c2296k.f7969c = i8;
                arrayList.add(c2296k);
            } else if (iM5506d == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                C2295j c2295j = new C2295j();
                c2295j.f7967a = i6;
                c2295j.f7968b = i7;
                c2295j.f7969c = i8;
                c2295j.f7966d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(c2295j);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static void m4457j(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f = fArr[3];
        fArr[0] = fArr[0] / f;
        fArr[1] = fArr[1] / f;
        fArr[2] = fArr[2] / f;
        fArr[3] = 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final void m4458c(ArrayList arrayList) {
        if (m4461g(12)) {
            arrayList.add(this);
        }
        ArrayList arrayList2 = this.f7906T;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            ((C2293h) obj).m4458c(arrayList);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m4459d() {
        String str = this.f7888B;
        return (str == null || str.isEmpty()) ? this.f7913a.f7954l : this.f7888B;
    }

    /* JADX INFO: renamed from: e */
    public final String m4460e() {
        String str;
        if (m4461g(13) && (str = this.f7931p) != null && !str.isEmpty()) {
            return this.f7931p;
        }
        ArrayList arrayList = this.f7906T;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String strM4460e = ((C2293h) obj).m4460e();
            if (strM4460e != null && !strM4460e.isEmpty()) {
                return strM4460e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4461g(int i4) {
        return (this.f7917c & ((long) AbstractC1489d.m2655e(i4))) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final C2293h m4462h(float[] fArr, boolean z4) {
        float f = fArr[3];
        boolean z5 = false;
        float f4 = fArr[0] / f;
        float f5 = fArr[1] / f;
        if (f4 < this.f7899M || f4 >= this.f7901O || f5 < this.f7900N || f5 >= this.f7902P) {
            return null;
        }
        float[] fArr2 = new float[4];
        ArrayList arrayList = this.f7907U;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            int i5 = i4 + 1;
            C2293h c2293h = (C2293h) arrayList.get(i4);
            if (!c2293h.m4461g(14)) {
                if (c2293h.f7911Y) {
                    c2293h.f7911Y = false;
                    if (c2293h.f7912Z == null) {
                        c2293h.f7912Z = new float[16];
                    }
                    if (!Matrix.invertM(c2293h.f7912Z, 0, c2293h.f7904R, 0)) {
                        Arrays.fill(c2293h.f7912Z, 0.0f);
                    }
                }
                float[] fArr3 = fArr;
                Matrix.multiplyMV(fArr2, 0, c2293h.f7912Z, 0, fArr3, 0);
                C2293h c2293hM4462h = c2293h.m4462h(fArr2, z4);
                if (c2293hM4462h != null) {
                    return c2293hM4462h;
                }
                fArr = fArr3;
            }
            i4 = i5;
        }
        if (z4 && this.f7924i != -1) {
            z5 = true;
        }
        if (m4463i() || z5) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m4463i() {
        if (m4461g(12)) {
            return false;
        }
        if (m4461g(22)) {
            return true;
        }
        if (m4461g(32)) {
            return false;
        }
        int i4 = this.f7919d;
        int i5 = C2294i.f7942x;
        if ((i4 & (-61)) != 0 || (this.f7917c & ((long) 10682871)) != 0) {
            return true;
        }
        String str = this.f7931p;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        String str2 = this.f7933r;
        if (str2 != null && !str2.isEmpty()) {
            return true;
        }
        String str3 = this.f7939x;
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public final void m4464k(float[] fArr, HashSet hashSet, boolean z4) {
        hashSet.add(this);
        if (this.f7914a0) {
            z4 = true;
        }
        int i4 = 0;
        if (z4) {
            if (this.f7916b0 == null) {
                this.f7916b0 = new float[16];
            }
            if (this.f7903Q == null) {
                this.f7903Q = new float[16];
            }
            Matrix.multiplyMM(this.f7916b0, 0, fArr, 0, this.f7903Q, 0);
            float[] fArr2 = {this.f7899M, this.f7900N, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            m4457j(fArr3, this.f7916b0, fArr2);
            fArr2[0] = this.f7901O;
            fArr2[1] = this.f7900N;
            m4457j(fArr4, this.f7916b0, fArr2);
            fArr2[0] = this.f7901O;
            fArr2[1] = this.f7902P;
            m4457j(fArr5, this.f7916b0, fArr2);
            fArr2[0] = this.f7899M;
            fArr2[1] = this.f7902P;
            m4457j(fArr6, this.f7916b0, fArr2);
            if (this.f7918c0 == null) {
                this.f7918c0 = new Rect();
            }
            this.f7918c0.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f7914a0 = false;
        }
        ArrayList arrayList = this.f7906T;
        int size = arrayList.size();
        int i5 = -1;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            C2293h c2293h = (C2293h) obj;
            c2293h.f7890D = i5;
            i5 = c2293h.f7915b;
            c2293h.m4464k(this.f7916b0, hashSet, z4);
        }
    }
}
