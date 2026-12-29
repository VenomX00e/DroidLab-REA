package p158k0;

import android.os.Parcel;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p009B3.C0043c;
import p009B3.C0044d;
import p023E2.C0417j;
import p035H.C0742q0;
import p043I3.InterfaceC0879g;
import p045J0.InterfaceC0906b;
import p052K2.C0979e;
import p110Z2.C1522a;
import p141g2.C2129a;
import p141g2.C2132d;
import p150i1.InterfaceC2201h;
import p156j3.AbstractC2351n;
import p157k.InterfaceC2376n;
import p157k.MenuC2371i;
import p157k.SubMenuC2381s;
import p159k1.C2412i;
import p160k2.C2424i;
import p162l.C2481g;
import p162l.InterfaceC2487j;
import p164l1.C2520c;
import p165l2.AbstractC2526a;
import p170m2.C2536a;
import p170m2.C2539d;
import p176o.AbstractC2605n;
import p176o.C2604m;
import p179o3.AbstractC2672i;
import p180p.AbstractC2673a;
import p185q.AbstractC2699K;
import p185q.AbstractC2708U;
import p190r.AbstractC2882r;
import p190r.C2824B;
import p190r.InterfaceC2823A;
import p190r.InterfaceC2877o0;
import p190r.InterfaceC2883s;
import p191r0.C2974r;
import p193r2.AbstractC3002c;
import p193r2.BinderC3005f;
import p193r2.C3000a;
import p193r2.C3003d;
import p193r2.C3004e;
import p197s2.AbstractC3062a;
import p211v3.InterfaceC3206e;
import p214w1.InterfaceC3263d;
import p220x2.C3337b;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: k0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2396o implements InterfaceC2376n, InterfaceC2487j, InterfaceC2201h, InterfaceC2883s, InterfaceC2877o0, InterfaceC3263d {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8323i;

    /* JADX INFO: renamed from: j */
    public final Object f8324j;

    public /* synthetic */ C2396o(int i4, Object obj) {
        this.f8323i = i4;
        this.f8324j = obj;
    }

    /* JADX INFO: renamed from: m */
    public static int m4713m(int i4, int i5) {
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            i6++;
            if (i6 == i5) {
                i7++;
                i6 = 0;
            } else if (i6 > i5) {
                i7++;
                i6 = 1;
            }
        }
        return i6 + 1 > i5 ? i7 + 1 : i7;
    }

    @Override // p190r.InterfaceC2877o0, p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: a */
    public boolean mo4714a() {
        ((C0417j) this.f8324j).getClass();
        return false;
    }

    @Override // p157k.InterfaceC2376n
    /* JADX INFO: renamed from: b */
    public void mo4488b(MenuC2371i menuC2371i, boolean z4) {
        if (menuC2371i instanceof SubMenuC2381s) {
            ((SubMenuC2381s) menuC2371i).f8275v.mo4675j().m4668c(false);
        }
        InterfaceC2376n interfaceC2376n = ((C2481g) this.f8324j).f8601m;
        if (interfaceC2376n != null) {
            interfaceC2376n.mo4488b(menuC2371i, z4);
        }
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: c */
    public AbstractC2882r mo972c(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f8324j).mo972c(j4, abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    @Override // p157k.InterfaceC2376n
    /* JADX INFO: renamed from: d */
    public boolean mo4490d(MenuC2371i menuC2371i) {
        C2481g c2481g = (C2481g) this.f8324j;
        if (menuC2371i == null) {
            return false;
        }
        ((SubMenuC2381s) menuC2371i).f8276w.getClass();
        c2481g.getClass();
        InterfaceC2376n interfaceC2376n = c2481g.f8601m;
        if (interfaceC2376n != null) {
            return interfaceC2376n.mo4490d(menuC2371i);
        }
        return false;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: e */
    public AbstractC2882r mo974e(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f8324j).mo974e(j4, abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    @Override // p214w1.InterfaceC3263d
    /* JADX INFO: renamed from: f */
    public void mo4491f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: g */
    public long mo975g(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f8324j).mo975g(abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    @Override // p190r.InterfaceC2883s
    public InterfaceC2823A get(int i4) {
        switch (this.f8323i) {
            case 11:
                return (C2824B) this.f8324j;
            default:
                return (InterfaceC2823A) this.f8324j;
        }
    }

    @Override // p214w1.InterfaceC3263d
    /* JADX INFO: renamed from: h */
    public void mo4492h(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                str = "RESULT_NOT_WRITABLE";
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f8324j).setResultCode(i4);
    }

    @Override // p150i1.InterfaceC2201h
    /* JADX INFO: renamed from: i */
    public Object mo4385i(InterfaceC3206e interfaceC3206e, AbstractC2672i abstractC2672i) {
        return ((InterfaceC2201h) this.f8324j).mo4385i(new C2520c(interfaceC3206e, null), abstractC2672i);
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: j */
    public AbstractC2882r mo978j(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f8324j).mo978j(abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    @Override // p150i1.InterfaceC2201h
    /* JADX INFO: renamed from: k */
    public InterfaceC0879g mo4387k() {
        return ((InterfaceC2201h) this.f8324j).mo4387k();
    }

    /* JADX INFO: renamed from: l */
    public void m4715l(Object obj, Object obj2) {
        int i4 = this.f8323i;
        Object obj3 = this.f8324j;
        switch (i4) {
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C3337b c3337b = (C3337b) obj2;
                C2536a c2536a = (C2536a) ((C2539d) obj).m3798o();
                C2424i c2424i = (C2424i) obj3;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(c2536a.f6641c);
                int i5 = AbstractC3062a.f10511a;
                if (c2424i == null) {
                    parcelObtain.writeInt(0);
                } else {
                    parcelObtain.writeInt(1);
                    c2424i.writeToParcel(parcelObtain, 0);
                }
                try {
                    c2536a.f6640b.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    c3337b.m5928a(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            case 14:
                BinderC3005f binderC3005f = new BinderC3005f((C3337b) obj2, 0);
                C3004e c3004e = (C3004e) ((C3003d) obj).m3798o();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
                int i6 = AbstractC3002c.f10327a;
                parcelObtain2.writeStrongBinder(binderC3005f);
                parcelObtain2.writeInt(1);
                ((C2132d) obj3).writeToParcel(parcelObtain2, 0);
                c3004e.m5701a(parcelObtain2, 10);
                return;
            default:
                BinderC3005f binderC3005f2 = new BinderC3005f((C3337b) obj2, 1);
                C3004e c3004e2 = (C3004e) ((C3003d) obj).m3798o();
                Parcel parcelObtain3 = Parcel.obtain();
                parcelObtain3.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
                int i7 = AbstractC3002c.f10327a;
                parcelObtain3.writeStrongBinder(binderC3005f2);
                parcelObtain3.writeInt(1);
                ((C2129a) obj3).writeToParcel(parcelObtain3, 0);
                c3004e2.m5701a(parcelObtain3, 12);
                return;
        }
    }

    /* JADX INFO: renamed from: n */
    public C1522a m4716n(C1522a c1522a, C2974r c2974r) {
        long jM5663E;
        long j4;
        boolean z4;
        C2604m c2604m = (C2604m) this.f8324j;
        List list = (List) c1522a.f5312j;
        C2604m c2604m2 = new C2604m(list.size());
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            C2397p c2397p = (C2397p) list.get(i4);
            long j5 = c2397p.f8325a;
            C2395n c2395n = (C2395n) c2604m.m5020b(j5);
            if (c2395n == null) {
                j4 = c2397p.f8326b;
                jM5663E = c2397p.f8328d;
                z4 = false;
            } else {
                long j6 = c2395n.f8320a;
                boolean z5 = c2395n.f8322c;
                jM5663E = c2974r.m5663E(c2395n.f8321b);
                j4 = j6;
                z4 = z5;
            }
            long j7 = c2397p.f8325a;
            List list2 = list;
            int i5 = size;
            c2604m2.m5022d(j7, new C2394m(j7, c2397p.f8326b, c2397p.f8328d, c2397p.f8329e, c2397p.f8330f, j4, jM5663E, z4, c2397p.f8331g, c2397p.f8333i, c2397p.f8334j, c2397p.f8335k));
            boolean z6 = c2397p.f8329e;
            if (z6) {
                c2604m.m5022d(j5, new C2395n(c2397p.f8326b, c2397p.f8327c, z6));
            } else {
                int iM5133b = AbstractC2673a.m5133b(c2604m.f8916j, c2604m.f8918l, j5);
                if (iM5133b >= 0) {
                    Object[] objArr = c2604m.f8917k;
                    Object obj = objArr[iM5133b];
                    Object obj2 = AbstractC2605n.f8919a;
                    if (obj != obj2) {
                        objArr[iM5133b] = obj2;
                        c2604m.f8915i = true;
                    }
                }
            }
            i4++;
            list = list2;
            size = i5;
        }
        return new C1522a(11, c2604m2, c1522a, false);
    }

    public /* synthetic */ C2396o(C3000a c3000a, AbstractC2526a abstractC2526a, int i4) {
        this.f8323i = i4;
        this.f8324j = abstractC2526a;
    }

    public C2396o(InterfaceC0906b interfaceC0906b) {
        this.f8323i = 10;
        float f = AbstractC2708U.f9209a;
        C0979e c0979e = new C0979e();
        c0979e.f3758a = f;
        float fMo1705a = interfaceC0906b.mo1705a();
        float f4 = AbstractC2699K.f9189a;
        c0979e.f3759b = fMo1705a * 386.0878f * 160.0f * 0.84f;
        this.f8324j = c0979e;
    }

    public C2396o(boolean z4) {
        this.f8323i = 4;
        this.f8324j = new AtomicBoolean(z4);
    }

    public C2396o(int i4) {
        this.f8323i = i4;
        switch (i4) {
            case 9:
                this.f8324j = new LinkedHashMap(0, 0.75f, true);
                break;
            case 20:
                this.f8324j = new SparseIntArray();
                break;
            default:
                this.f8324j = new C2604m((Object) null);
                break;
        }
    }

    public C2396o(float f, AbstractC2882r abstractC2882r) {
        Object c2396o;
        this.f8323i = 13;
        if (abstractC2882r != null) {
            C0742q0 c0742q0 = new C0742q0();
            C0044d c0044dM6028W = AbstractC3457a.m6028W(0, abstractC2882r.mo5512b());
            ArrayList arrayList = new ArrayList(AbstractC2351n.m4598J(c0044dM6028W));
            Iterator it = c0044dM6028W.iterator();
            while (((C0043c) it).f112k) {
                arrayList.add(new C2824B(f, abstractC2882r.mo5511a(((C0043c) it).nextInt())));
            }
            c0742q0.f3026i = arrayList;
            c2396o = c0742q0;
        } else {
            c2396o = new C2396o(f);
        }
        this.f8324j = new C0417j(c2396o);
    }

    public C2396o(float f) {
        this.f8323i = 11;
        this.f8324j = new C2824B(f, 0.01f);
    }
}
