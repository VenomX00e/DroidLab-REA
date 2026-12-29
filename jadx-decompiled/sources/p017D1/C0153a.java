package p017D1;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import p130e.C2018a;
import p130e.C2023f;
import p132e1.C2035j;
import p141g2.C2129a;
import p141g2.C2130b;
import p141g2.C2131c;
import p141g2.C2132d;
import p146h2.C2142a;
import p146h2.C2144c;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p160k2.C2418c;
import p160k2.C2419d;
import p160k2.C2421f;
import p160k2.C2423h;
import p160k2.C2424i;
import p160k2.C2428m;
import p160k2.C2429n;
import p160k2.C2439x;
import p215w2.C3273b;
import p215w2.C3275d;
import p215w2.C3276e;
import p216w3.AbstractC3284h;
import p224y1.C3418H;
import p224y1.C3419I;
import p224y1.C3435l;

/* JADX INFO: renamed from: D1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0153a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f417a;

    public /* synthetic */ C0153a(int i4) {
        this.f417a = i4;
    }

    /* JADX INFO: renamed from: a */
    public static void m429a(C2419d c2419d, Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        int i5 = c2419d.f8381i;
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(i5);
        int i6 = c2419d.f8382j;
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(i6);
        int i7 = c2419d.f8383k;
        AbstractC2360w.m4627z(parcel, 3, 4);
        parcel.writeInt(i7);
        AbstractC2360w.m4622u(parcel, 4, c2419d.f8384l);
        IBinder iBinder = c2419d.f8385m;
        if (iBinder != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4623v(parcel, 6, c2419d.f8386n, i4);
        AbstractC2360w.m4620s(parcel, 7, c2419d.f8387o);
        AbstractC2360w.m4621t(parcel, 8, c2419d.f8388p, i4);
        AbstractC2360w.m4623v(parcel, 10, c2419d.f8389q, i4);
        AbstractC2360w.m4623v(parcel, 11, c2419d.f8390r, i4);
        boolean z4 = c2419d.f8391s;
        AbstractC2360w.m4627z(parcel, 12, 4);
        parcel.writeInt(z4 ? 1 : 0);
        int i8 = c2419d.f8392t;
        AbstractC2360w.m4627z(parcel, 13, 4);
        parcel.writeInt(i8);
        boolean z5 = c2419d.f8393u;
        AbstractC2360w.m4627z(parcel, 14, 4);
        parcel.writeInt(z5 ? 1 : 0);
        AbstractC2360w.m4622u(parcel, 15, c2419d.f8394v);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f417a) {
            case 0:
                return new ParcelImpl(parcel);
            case 1:
                AbstractC3284h.m5898e(parcel, "parcel");
                return new C2018a(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3284h.m5898e(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC3284h.m5895b(parcelable);
                return new C2023f((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C2035j c2035j = new C2035j(parcel);
                c2035j.f7053i = parcel.readInt();
                return c2035j;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                int iM4569G = AbstractC2350m.m4569G(parcel);
                String strM4582k = null;
                String strM4582k2 = null;
                String strM4582k3 = null;
                String strM4582k4 = null;
                Uri uri = null;
                String strM4582k5 = null;
                String strM4582k6 = null;
                ArrayList arrayListM4584m = null;
                String strM4582k7 = null;
                String strM4582k8 = null;
                long j4 = 0;
                int iM4595x = 0;
                while (parcel.dataPosition() < iM4569G) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            iM4595x = AbstractC2350m.m4595x(parcel, i4);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            strM4582k = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            strM4582k2 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            strM4582k3 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            strM4582k4 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            uri = (Uri) AbstractC2350m.m4581j(parcel, i4, Uri.CREATOR);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM4582k5 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            AbstractC2350m.m4571I(parcel, i4, 8);
                            j4 = parcel.readLong();
                            break;
                        case '\t':
                            strM4582k6 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case '\n':
                            arrayListM4584m = AbstractC2350m.m4584m(parcel, i4, Scope.CREATOR);
                            break;
                        case 11:
                            strM4582k7 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        case '\f':
                            strM4582k8 = AbstractC2350m.m4582k(parcel, i4);
                            break;
                        default:
                            AbstractC2350m.m4563A(parcel, i4);
                            break;
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G);
                return new GoogleSignInAccount(iM4595x, strM4582k, strM4582k2, strM4582k3, strM4582k4, uri, strM4582k5, j4, strM4582k6, arrayListM4584m, strM4582k7, strM4582k8);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                int iM4569G2 = AbstractC2350m.m4569G(parcel);
                byte[] bArr = null;
                String strM4582k9 = null;
                while (parcel.dataPosition() < iM4569G2) {
                    int i5 = parcel.readInt();
                    char c2 = (char) i5;
                    if (c2 == 1) {
                        int iM4596y = AbstractC2350m.m4596y(parcel, i5);
                        int iDataPosition = parcel.dataPosition();
                        if (iM4596y == 0) {
                            bArr = null;
                        } else {
                            byte[] bArrCreateByteArray = parcel.createByteArray();
                            parcel.setDataPosition(iDataPosition + iM4596y);
                            bArr = bArrCreateByteArray;
                        }
                    } else if (c2 != 2) {
                        AbstractC2350m.m4563A(parcel, i5);
                    } else {
                        strM4582k9 = AbstractC2350m.m4582k(parcel, i5);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G2);
                return new C2130b(bArr, strM4582k9);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                int iM4569G3 = AbstractC2350m.m4569G(parcel);
                boolean zM4594w = false;
                while (true) {
                    ArrayList<String> arrayList = null;
                    while (true) {
                        if (parcel.dataPosition() >= iM4569G3) {
                            AbstractC2350m.m4586o(parcel, iM4569G3);
                            return new C2129a(arrayList, zM4594w);
                        }
                        int i6 = parcel.readInt();
                        char c4 = (char) i6;
                        if (c4 == 1) {
                            int iM4596y2 = AbstractC2350m.m4596y(parcel, i6);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM4596y2 == 0) {
                            }
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition2 + iM4596y2);
                            arrayList = arrayListCreateStringArrayList;
                            break;
                        } else if (c4 != 2) {
                            AbstractC2350m.m4563A(parcel, i6);
                        } else {
                            zM4594w = AbstractC2350m.m4594w(parcel, i6);
                        }
                    }
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                int iM4569G4 = AbstractC2350m.m4569G(parcel);
                Bundle bundleM4579h = null;
                ArrayList arrayListM4584m2 = null;
                while (parcel.dataPosition() < iM4569G4) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        bundleM4579h = AbstractC2350m.m4579h(parcel, i7);
                    } else if (c5 != 2) {
                        AbstractC2350m.m4563A(parcel, i7);
                    } else {
                        arrayListM4584m2 = AbstractC2350m.m4584m(parcel, i7, C2130b.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G4);
                return new C2131c(bundleM4579h, arrayListM4584m2);
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                int iM4569G5 = AbstractC2350m.m4569G(parcel);
                String strM4582k10 = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
                boolean zM4594w2 = false;
                while (true) {
                    byte[] bArr2 = null;
                    while (true) {
                        if (parcel.dataPosition() >= iM4569G5) {
                            AbstractC2350m.m4586o(parcel, iM4569G5);
                            return new C2132d(bArr2, zM4594w2, strM4582k10);
                        }
                        int i8 = parcel.readInt();
                        char c6 = (char) i8;
                        if (c6 == 1) {
                            int iM4596y3 = AbstractC2350m.m4596y(parcel, i8);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iM4596y3 == 0) {
                            }
                            byte[] bArrCreateByteArray2 = parcel.createByteArray();
                            parcel.setDataPosition(iDataPosition3 + iM4596y3);
                            bArr2 = bArrCreateByteArray2;
                            break;
                        } else if (c6 == 2) {
                            zM4594w2 = AbstractC2350m.m4594w(parcel, i8);
                        } else if (c6 != 3) {
                            AbstractC2350m.m4563A(parcel, i8);
                        } else {
                            strM4582k10 = AbstractC2350m.m4582k(parcel, i8);
                        }
                    }
                }
                break;
            case 9:
                int iM4569G6 = AbstractC2350m.m4569G(parcel);
                PendingIntent pendingIntent = null;
                int iM4595x2 = 0;
                int iM4595x3 = 0;
                String strM4582k11 = null;
                while (parcel.dataPosition() < iM4569G6) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iM4595x2 = AbstractC2350m.m4595x(parcel, i9);
                    } else if (c7 == 2) {
                        iM4595x3 = AbstractC2350m.m4595x(parcel, i9);
                    } else if (c7 == 3) {
                        pendingIntent = (PendingIntent) AbstractC2350m.m4581j(parcel, i9, PendingIntent.CREATOR);
                    } else if (c7 != 4) {
                        AbstractC2350m.m4563A(parcel, i9);
                    } else {
                        strM4582k11 = AbstractC2350m.m4582k(parcel, i9);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G6);
                return new C2142a(iM4595x2, iM4595x3, pendingIntent, strM4582k11);
            case 10:
                int iM4569G7 = AbstractC2350m.m4569G(parcel);
                long j5 = -1;
                int iM4595x4 = 0;
                String strM4582k12 = null;
                while (parcel.dataPosition() < iM4569G7) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        strM4582k12 = AbstractC2350m.m4582k(parcel, i10);
                    } else if (c8 == 2) {
                        iM4595x4 = AbstractC2350m.m4595x(parcel, i10);
                    } else if (c8 != 3) {
                        AbstractC2350m.m4563A(parcel, i10);
                    } else {
                        AbstractC2350m.m4571I(parcel, i10, 8);
                        j5 = parcel.readLong();
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G7);
                return new C2144c(j5, strM4582k12, iM4595x4);
            case 11:
                int iM4569G8 = AbstractC2350m.m4569G(parcel);
                String strM4582k13 = null;
                int iM4595x5 = 0;
                while (parcel.dataPosition() < iM4569G8) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 1) {
                        iM4595x5 = AbstractC2350m.m4595x(parcel, i11);
                    } else if (c9 != 2) {
                        AbstractC2350m.m4563A(parcel, i11);
                    } else {
                        strM4582k13 = AbstractC2350m.m4582k(parcel, i11);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G8);
                return new Scope(iM4595x5, strM4582k13);
            case 12:
                int iM4569G9 = AbstractC2350m.m4569G(parcel);
                String strM4582k14 = null;
                C2142a c2142a = null;
                int iM4595x6 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iM4569G9) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        iM4595x6 = AbstractC2350m.m4595x(parcel, i12);
                    } else if (c10 == 2) {
                        strM4582k14 = AbstractC2350m.m4582k(parcel, i12);
                    } else if (c10 == 3) {
                        pendingIntent2 = (PendingIntent) AbstractC2350m.m4581j(parcel, i12, PendingIntent.CREATOR);
                    } else if (c10 != 4) {
                        AbstractC2350m.m4563A(parcel, i12);
                    } else {
                        c2142a = (C2142a) AbstractC2350m.m4581j(parcel, i12, C2142a.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G9);
                return new Status(iM4595x6, strM4582k14, pendingIntent2, c2142a);
            case 13:
                int iM4569G10 = AbstractC2350m.m4569G(parcel);
                ArrayList arrayListM4584m3 = null;
                int iM4595x7 = 0;
                while (parcel.dataPosition() < iM4569G10) {
                    int i13 = parcel.readInt();
                    char c11 = (char) i13;
                    if (c11 == 1) {
                        iM4595x7 = AbstractC2350m.m4595x(parcel, i13);
                    } else if (c11 != 2) {
                        AbstractC2350m.m4563A(parcel, i13);
                    } else {
                        arrayListM4584m3 = AbstractC2350m.m4584m(parcel, i13, C2421f.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G10);
                return new C2424i(iM4595x7, arrayListM4584m3);
            case 14:
                int iM4569G11 = AbstractC2350m.m4569G(parcel);
                int iM4595x8 = -1;
                int iM4595x9 = 0;
                int iM4595x10 = 0;
                int iM4595x11 = 0;
                int iM4595x12 = 0;
                String strM4582k15 = null;
                String strM4582k16 = null;
                long j6 = 0;
                long j7 = 0;
                while (parcel.dataPosition() < iM4569G11) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iM4595x9 = AbstractC2350m.m4595x(parcel, i14);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            iM4595x10 = AbstractC2350m.m4595x(parcel, i14);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            iM4595x11 = AbstractC2350m.m4595x(parcel, i14);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            AbstractC2350m.m4571I(parcel, i14, 8);
                            j6 = parcel.readLong();
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            AbstractC2350m.m4571I(parcel, i14, 8);
                            j7 = parcel.readLong();
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            strM4582k15 = AbstractC2350m.m4582k(parcel, i14);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM4582k16 = AbstractC2350m.m4582k(parcel, i14);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            iM4595x12 = AbstractC2350m.m4595x(parcel, i14);
                            break;
                        case '\t':
                            iM4595x8 = AbstractC2350m.m4595x(parcel, i14);
                            break;
                        default:
                            AbstractC2350m.m4563A(parcel, i14);
                            break;
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G11);
                return new C2421f(iM4595x9, iM4595x10, iM4595x11, j6, j7, strM4582k15, strM4582k16, iM4595x12, iM4595x8);
            case 15:
                int iM4569G12 = AbstractC2350m.m4569G(parcel);
                Account account = null;
                int iM4595x13 = 0;
                int iM4595x14 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iM4569G12) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        iM4595x13 = AbstractC2350m.m4595x(parcel, i15);
                    } else if (c12 == 2) {
                        account = (Account) AbstractC2350m.m4581j(parcel, i15, Account.CREATOR);
                    } else if (c12 == 3) {
                        iM4595x14 = AbstractC2350m.m4595x(parcel, i15);
                    } else if (c12 != 4) {
                        AbstractC2350m.m4563A(parcel, i15);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC2350m.m4581j(parcel, i15, GoogleSignInAccount.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G12);
                return new C2428m(iM4595x13, account, iM4595x14, googleSignInAccount);
            case 16:
                int iM4569G13 = AbstractC2350m.m4569G(parcel);
                int iM4595x15 = 0;
                boolean zM4594w3 = false;
                boolean zM4594w4 = false;
                IBinder strongBinder = null;
                C2142a c2142a2 = null;
                while (parcel.dataPosition() < iM4569G13) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 1) {
                        iM4595x15 = AbstractC2350m.m4595x(parcel, i16);
                    } else if (c13 == 2) {
                        int iM4596y4 = AbstractC2350m.m4596y(parcel, i16);
                        int iDataPosition4 = parcel.dataPosition();
                        if (iM4596y4 == 0) {
                            strongBinder = null;
                        } else {
                            strongBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(iDataPosition4 + iM4596y4);
                        }
                    } else if (c13 == 3) {
                        c2142a2 = (C2142a) AbstractC2350m.m4581j(parcel, i16, C2142a.CREATOR);
                    } else if (c13 == 4) {
                        zM4594w3 = AbstractC2350m.m4594w(parcel, i16);
                    } else if (c13 != 5) {
                        AbstractC2350m.m4563A(parcel, i16);
                    } else {
                        zM4594w4 = AbstractC2350m.m4594w(parcel, i16);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G13);
                return new C2429n(iM4595x15, strongBinder, c2142a2, zM4594w3, zM4594w4);
            case 17:
                int iM4569G14 = AbstractC2350m.m4569G(parcel);
                int iM4595x16 = 0;
                boolean zM4594w5 = false;
                boolean zM4594w6 = false;
                int iM4595x17 = 0;
                int iM4595x18 = 0;
                while (parcel.dataPosition() < iM4569G14) {
                    int i17 = parcel.readInt();
                    char c14 = (char) i17;
                    if (c14 == 1) {
                        iM4595x16 = AbstractC2350m.m4595x(parcel, i17);
                    } else if (c14 == 2) {
                        zM4594w5 = AbstractC2350m.m4594w(parcel, i17);
                    } else if (c14 == 3) {
                        zM4594w6 = AbstractC2350m.m4594w(parcel, i17);
                    } else if (c14 == 4) {
                        iM4595x17 = AbstractC2350m.m4595x(parcel, i17);
                    } else if (c14 != 5) {
                        AbstractC2350m.m4563A(parcel, i17);
                    } else {
                        iM4595x18 = AbstractC2350m.m4595x(parcel, i17);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G14);
                return new C2423h(iM4595x16, zM4594w5, zM4594w6, iM4595x17, iM4595x18);
            case 18:
                int iM4569G15 = AbstractC2350m.m4569G(parcel);
                Bundle bundleM4579h2 = null;
                C2418c c2418c = null;
                int iM4595x19 = 0;
                C2144c[] c2144cArr = null;
                while (parcel.dataPosition() < iM4569G15) {
                    int i18 = parcel.readInt();
                    char c15 = (char) i18;
                    if (c15 == 1) {
                        bundleM4579h2 = AbstractC2350m.m4579h(parcel, i18);
                    } else if (c15 == 2) {
                        c2144cArr = (C2144c[]) AbstractC2350m.m4583l(parcel, i18, C2144c.CREATOR);
                    } else if (c15 == 3) {
                        iM4595x19 = AbstractC2350m.m4595x(parcel, i18);
                    } else if (c15 != 4) {
                        AbstractC2350m.m4563A(parcel, i18);
                    } else {
                        c2418c = (C2418c) AbstractC2350m.m4581j(parcel, i18, C2418c.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G15);
                C2439x c2439x = new C2439x();
                c2439x.f8447i = bundleM4579h2;
                c2439x.f8448j = c2144cArr;
                c2439x.f8449k = iM4595x19;
                c2439x.f8450l = c2418c;
                return c2439x;
            case 19:
                int iM4569G16 = AbstractC2350m.m4569G(parcel);
                C2423h c2423h = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zM4594w7 = false;
                boolean zM4594w8 = false;
                int iM4595x20 = 0;
                while (parcel.dataPosition() < iM4569G16) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            c2423h = (C2423h) AbstractC2350m.m4581j(parcel, i19, C2423h.CREATOR);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            zM4594w7 = AbstractC2350m.m4594w(parcel, i19);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            zM4594w8 = AbstractC2350m.m4594w(parcel, i19);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            int iM4596y5 = AbstractC2350m.m4596y(parcel, i19);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iM4596y5 != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition5 + iM4596y5);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            iM4595x20 = AbstractC2350m.m4595x(parcel, i19);
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iM4596y6 = AbstractC2350m.m4596y(parcel, i19);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iM4596y6 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition6 + iM4596y6);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            AbstractC2350m.m4563A(parcel, i19);
                            break;
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G16);
                return new C2418c(c2423h, zM4594w7, zM4594w8, iArrCreateIntArray, iM4595x20, iArrCreateIntArray2);
            case 20:
                int iM4569G17 = AbstractC2350m.m4569G(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = C2419d.f8379w;
                String strM4582k17 = null;
                IBinder iBinder = null;
                Account account2 = null;
                String strM4582k18 = null;
                int iM4595x21 = 0;
                int iM4595x22 = 0;
                int iM4595x23 = 0;
                boolean zM4594w9 = false;
                int iM4595x24 = 0;
                boolean zM4594w10 = false;
                C2144c[] c2144cArr2 = C2419d.f8380x;
                C2144c[] c2144cArr3 = c2144cArr2;
                while (parcel.dataPosition() < iM4569G17) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 1:
                            iM4595x21 = AbstractC2350m.m4595x(parcel, i20);
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            iM4595x22 = AbstractC2350m.m4595x(parcel, i20);
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            iM4595x23 = AbstractC2350m.m4595x(parcel, i20);
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            strM4582k17 = AbstractC2350m.m4582k(parcel, i20);
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            int iM4596y7 = AbstractC2350m.m4596y(parcel, i20);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iM4596y7 != 0) {
                                IBinder strongBinder2 = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition7 + iM4596y7);
                                iBinder = strongBinder2;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) AbstractC2350m.m4583l(parcel, i20, Scope.CREATOR);
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            bundle = AbstractC2350m.m4579h(parcel, i20);
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            account2 = (Account) AbstractC2350m.m4581j(parcel, i20, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            AbstractC2350m.m4563A(parcel, i20);
                            break;
                        case '\n':
                            c2144cArr2 = (C2144c[]) AbstractC2350m.m4583l(parcel, i20, C2144c.CREATOR);
                            break;
                        case 11:
                            c2144cArr3 = (C2144c[]) AbstractC2350m.m4583l(parcel, i20, C2144c.CREATOR);
                            break;
                        case '\f':
                            zM4594w9 = AbstractC2350m.m4594w(parcel, i20);
                            break;
                        case '\r':
                            iM4595x24 = AbstractC2350m.m4595x(parcel, i20);
                            break;
                        case 14:
                            zM4594w10 = AbstractC2350m.m4594w(parcel, i20);
                            break;
                        case 15:
                            strM4582k18 = AbstractC2350m.m4582k(parcel, i20);
                            break;
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G17);
                return new C2419d(iM4595x21, iM4595x22, iM4595x23, strM4582k17, iBinder, scopeArr, bundle, account2, c2144cArr2, c2144cArr3, zM4594w9, iM4595x24, zM4594w10, strM4582k18);
            case 21:
                int iM4569G18 = AbstractC2350m.m4569G(parcel);
                Intent intent = null;
                int iM4595x25 = 0;
                int iM4595x26 = 0;
                while (parcel.dataPosition() < iM4569G18) {
                    int i21 = parcel.readInt();
                    char c16 = (char) i21;
                    if (c16 == 1) {
                        iM4595x25 = AbstractC2350m.m4595x(parcel, i21);
                    } else if (c16 == 2) {
                        iM4595x26 = AbstractC2350m.m4595x(parcel, i21);
                    } else if (c16 != 3) {
                        AbstractC2350m.m4563A(parcel, i21);
                    } else {
                        intent = (Intent) AbstractC2350m.m4581j(parcel, i21, Intent.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G18);
                return new C3273b(iM4595x25, iM4595x26, intent);
            case 22:
                int iM4569G19 = AbstractC2350m.m4569G(parcel);
                ArrayList<String> arrayList2 = null;
                String strM4582k19 = null;
                while (parcel.dataPosition() < iM4569G19) {
                    int i22 = parcel.readInt();
                    char c17 = (char) i22;
                    if (c17 == 1) {
                        int iM4596y8 = AbstractC2350m.m4596y(parcel, i22);
                        int iDataPosition8 = parcel.dataPosition();
                        if (iM4596y8 == 0) {
                            arrayList2 = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition8 + iM4596y8);
                            arrayList2 = arrayListCreateStringArrayList2;
                        }
                    } else if (c17 != 2) {
                        AbstractC2350m.m4563A(parcel, i22);
                    } else {
                        strM4582k19 = AbstractC2350m.m4582k(parcel, i22);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G19);
                return new C3275d(arrayList2, strM4582k19);
            case 23:
                int iM4569G20 = AbstractC2350m.m4569G(parcel);
                C2142a c2142a3 = null;
                int iM4595x27 = 0;
                C2429n c2429n = null;
                while (parcel.dataPosition() < iM4569G20) {
                    int i23 = parcel.readInt();
                    char c18 = (char) i23;
                    if (c18 == 1) {
                        iM4595x27 = AbstractC2350m.m4595x(parcel, i23);
                    } else if (c18 == 2) {
                        c2142a3 = (C2142a) AbstractC2350m.m4581j(parcel, i23, C2142a.CREATOR);
                    } else if (c18 != 3) {
                        AbstractC2350m.m4563A(parcel, i23);
                    } else {
                        c2429n = (C2429n) AbstractC2350m.m4581j(parcel, i23, C2429n.CREATOR);
                    }
                }
                AbstractC2350m.m4586o(parcel, iM4569G20);
                return new C3276e(iM4595x27, c2142a3, c2429n);
            case 24:
                C3435l c3435l = new C3435l();
                c3435l.f11709i = parcel.readInt();
                c3435l.f11710j = parcel.readInt();
                c3435l.f11711k = parcel.readInt() == 1;
                return c3435l;
            case 25:
                C3418H c3418h = new C3418H();
                c3418h.f11624i = parcel.readInt();
                c3418h.f11625j = parcel.readInt();
                c3418h.f11627l = parcel.readInt() == 1;
                int i24 = parcel.readInt();
                if (i24 > 0) {
                    int[] iArr = new int[i24];
                    c3418h.f11626k = iArr;
                    parcel.readIntArray(iArr);
                }
                return c3418h;
            default:
                C3419I c3419i = new C3419I();
                c3419i.f11628i = parcel.readInt();
                c3419i.f11629j = parcel.readInt();
                int i25 = parcel.readInt();
                c3419i.f11630k = i25;
                if (i25 > 0) {
                    int[] iArr2 = new int[i25];
                    c3419i.f11631l = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i26 = parcel.readInt();
                c3419i.f11632m = i26;
                if (i26 > 0) {
                    int[] iArr3 = new int[i26];
                    c3419i.f11633n = iArr3;
                    parcel.readIntArray(iArr3);
                }
                c3419i.f11635p = parcel.readInt() == 1;
                c3419i.f11636q = parcel.readInt() == 1;
                c3419i.f11637r = parcel.readInt() == 1;
                c3419i.f11634o = parcel.readArrayList(C3418H.class.getClassLoader());
                return c3419i;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f417a) {
            case 0:
                return new ParcelImpl[i4];
            case 1:
                return new C2018a[i4];
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C2023f[i4];
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return new C2035j[i4];
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return new GoogleSignInAccount[i4];
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return new C2130b[i4];
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C2129a[i4];
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C2131c[i4];
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return new C2132d[i4];
            case 9:
                return new C2142a[i4];
            case 10:
                return new C2144c[i4];
            case 11:
                return new Scope[i4];
            case 12:
                return new Status[i4];
            case 13:
                return new C2424i[i4];
            case 14:
                return new C2421f[i4];
            case 15:
                return new C2428m[i4];
            case 16:
                return new C2429n[i4];
            case 17:
                return new C2423h[i4];
            case 18:
                return new C2439x[i4];
            case 19:
                return new C2418c[i4];
            case 20:
                return new C2419d[i4];
            case 21:
                return new C3273b[i4];
            case 22:
                return new C3275d[i4];
            case 23:
                return new C3276e[i4];
            case 24:
                return new C3435l[i4];
            case 25:
                return new C3418H[i4];
            default:
                return new C3419I[i4];
        }
    }
}
