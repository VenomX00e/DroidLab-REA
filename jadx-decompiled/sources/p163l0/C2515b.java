package p163l0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import p002A1.C0017c;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2350m;
import p190r.AbstractC2864i;
import p224y1.C3412B;

/* JADX INFO: renamed from: l0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2515b {

    /* JADX INFO: renamed from: a */
    public int f8721a;

    /* JADX INFO: renamed from: b */
    public int f8722b;

    /* JADX INFO: renamed from: c */
    public final Object f8723c;

    /* JADX INFO: renamed from: d */
    public final Object f8724d;

    /* JADX INFO: renamed from: e */
    public Object f8725e;

    /* JADX INFO: renamed from: f */
    public final Object f8726f;

    public C2515b() {
        int i4;
        int iM5506d = AbstractC2864i.m5506d(1);
        if (iM5506d == 0) {
            i4 = 3;
        } else {
            if (iM5506d != 1) {
                throw new C0017c();
            }
            i4 = 2;
        }
        this.f8721a = i4;
        this.f8723c = new C2514a[20];
        this.f8724d = new float[20];
        this.f8725e = new float[20];
        this.f8726f = new float[3];
    }

    /* JADX INFO: renamed from: a */
    public void m4904a(float f, long j4) {
        int i4 = (this.f8722b + 1) % 20;
        this.f8722b = i4;
        C2514a[] c2514aArr = (C2514a[]) this.f8723c;
        C2514a c2514a = c2514aArr[i4];
        if (c2514a != null) {
            c2514a.f8719a = j4;
            c2514a.f8720b = f;
        } else {
            C2514a c2514a2 = new C2514a();
            c2514a2.f8719a = j4;
            c2514a2.f8720b = f;
            c2514aArr[i4] = c2514a2;
        }
    }

    /* JADX INFO: renamed from: b */
    public float m4905b(float f) {
        float f4;
        float[] fArr;
        float fSignum;
        float f5 = f;
        float f6 = 0.0f;
        if (f5 <= 0.0f) {
            AbstractC2350m.m4566D("maximumVelocity should be a positive value. You specified=" + f5);
            throw null;
        }
        float[] fArr2 = (float[]) this.f8724d;
        float[] fArr3 = (float[]) this.f8725e;
        int i4 = this.f8722b;
        C2514a[] c2514aArr = (C2514a[]) this.f8723c;
        C2514a c2514a = c2514aArr[i4];
        if (c2514a == null) {
            f4 = 0.0f;
        } else {
            int i5 = 0;
            C2514a c2514a2 = c2514a;
            while (true) {
                C2514a c2514a3 = c2514aArr[i4];
                if (c2514a3 == null) {
                    f4 = f6;
                    fArr = fArr2;
                    break;
                }
                long j4 = c2514a.f8719a;
                long j5 = c2514a3.f8719a;
                float f7 = j4 - j5;
                f4 = f6;
                fArr = fArr2;
                float fAbs = Math.abs(j5 - c2514a2.f8719a);
                if (f7 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i5] = c2514a3.f8720b;
                fArr3[i5] = -f7;
                if (i4 == 0) {
                    i4 = 20;
                }
                i4--;
                i5++;
                if (i5 >= 20) {
                    break;
                }
                c2514a2 = c2514a3;
                f6 = f4;
                fArr2 = fArr;
            }
            if (i5 >= this.f8721a) {
                int iM5506d = AbstractC2864i.m5506d(1);
                if (iM5506d == 0) {
                    try {
                        float[] fArr4 = (float[]) this.f8726f;
                        AbstractC2517d.m4924q(fArr3, fArr, i5, fArr4);
                        fSignum = fArr4[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f4;
                    }
                } else {
                    if (iM5506d != 1) {
                        throw new C0017c();
                    }
                    int i6 = i5 - 1;
                    float f8 = fArr3[i6];
                    int i7 = i6;
                    float fAbs2 = f4;
                    while (i7 > 0) {
                        int i8 = i7 - 1;
                        float f9 = fArr3[i8];
                        if (f8 != f9) {
                            float f10 = (fArr[i7] - fArr[i8]) / (f8 - f9);
                            fAbs2 += Math.abs(f10) * (f10 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i7 == i6) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i7--;
                        f8 = f9;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f6 = fSignum * 1000;
            } else {
                f6 = f4;
            }
        }
        if (f6 == f4 || Float.isNaN(f6)) {
            return f4;
        }
        if (f6 <= f4) {
            f5 = -f5;
            if (f6 >= f5) {
                return f6;
            }
        } else if (f6 <= f5) {
            f5 = f6;
        }
        return f5;
    }

    /* JADX INFO: renamed from: c */
    public void m4906c(int i4) {
        RecyclerView recyclerView = (RecyclerView) this.f8726f;
        C3412B c3412b = recyclerView.f6204f0;
        if (i4 < 0 || i4 >= c3412b.m5975a()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i4 + "(" + i4 + "). Item count:" + c3412b.m5975a() + recyclerView.m3648h());
        }
        boolean z4 = c3412b.f11612c;
        ArrayList arrayList = (ArrayList) this.f8724d;
        ArrayList arrayList2 = (ArrayList) this.f8723c;
        if (arrayList2.size() > 0) {
            throw AbstractC1489d.m2664n(0, arrayList2);
        }
        ArrayList arrayList3 = (ArrayList) recyclerView.f6213l.f8629d;
        if (arrayList3.size() > 0) {
            RecyclerView.m3641j((View) arrayList3.get(0));
            throw null;
        }
        if (arrayList.size() > 0) {
            throw AbstractC1489d.m2664n(0, arrayList);
        }
        int iM4822c = recyclerView.f6211k.m4822c(i4, 0);
        if (iM4822c >= 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i4 + "(offset:" + iM4822c + ").state:" + c3412b.m5975a() + recyclerView.m3648h());
    }

    /* JADX INFO: renamed from: d */
    public void m4907d() {
        ArrayList arrayList = (ArrayList) this.f8724d;
        this.f8722b = this.f8721a;
        int size = arrayList.size() - 1;
        if (size < 0 || arrayList.size() <= this.f8722b) {
            return;
        }
        if (arrayList.get(size) != null) {
            throw new ClassCastException();
        }
        int[] iArr = RecyclerView.f6172p0;
        throw null;
    }

    public C2515b(RecyclerView recyclerView) {
        this.f8726f = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f8723c = arrayList;
        this.f8724d = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f8721a = 2;
        this.f8722b = 2;
    }
}
