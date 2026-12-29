package p039I;

import java.util.ArrayList;
import p035H.C0666G0;
import p035H.C0678M0;
import p035H.C0710c;
import p035H.C0751v;
import p035H.C0752v0;
import p159k1.C2412i;
import p162l.C2488j0;
import p186q0.C2736A;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: I.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0806m extends AbstractC0791C {

    /* JADX INFO: renamed from: d */
    public static final C0806m f3211d;

    /* JADX INFO: renamed from: e */
    public static final C0806m f3212e;

    /* JADX INFO: renamed from: f */
    public static final C0806m f3213f;

    /* JADX INFO: renamed from: g */
    public static final C0806m f3214g;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f3215c;

    static {
        int i4 = 1;
        f3211d = new C0806m(i4, 2, 0);
        int i5 = 1;
        f3212e = new C0806m(i5, i5, 1);
        f3213f = new C0806m(i4, 2, 2);
        int i6 = 1;
        f3214g = new C0806m(i6, i6, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0806m(int i4, int i5, int i6) {
        super(i4, i5);
        this.f3215c = i6;
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) throws NoSuchMethodException, ClassNotFoundException {
        int iM1328c;
        int iM1339o;
        switch (this.f3215c) {
            case 0:
                Object objMo135a = ((InterfaceC3202a) c0792d.m1577c(0)).mo135a();
                C0710c c0710c = (C0710c) c0792d.m1577c(1);
                c0792d.m1576b(0);
                c0710c.getClass();
                c0678m0.m1325L(c0678m0.m1328c(c0710c), objMo135a);
                c2488j0.getClass();
                c2488j0.m4821b(objMo135a);
                break;
            case 1:
                C0710c c0710c2 = (C0710c) c0792d.m1577c(0);
                int iM1576b = c0792d.m1576b(0);
                c2488j0.m4834p();
                c0710c2.getClass();
                Object objM1347w = c0678m0.m1347w(c0678m0.m1328c(c0710c2));
                c2488j0.getClass();
                ((C2736A) c2488j0.f8629d).m5263w(iM1576b, (C2736A) objM1347w);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Object objM1577c = c0792d.m1577c(0);
                C0710c c0710c3 = (C0710c) c0792d.m1577c(1);
                int iM1576b2 = c0792d.m1576b(0);
                if (objM1577c instanceof C0666G0) {
                    ((ArrayList) c0751v.f3043c).add(((C0666G0) objM1577c).f2783a);
                }
                int iM1328c2 = c0678m0.m1328c(c0710c3);
                int iM1332g = c0678m0.m1332g(c0678m0.m1319F(iM1328c2, iM1576b2));
                Object[] objArr = c0678m0.f2828c;
                Object obj = objArr[iM1332g];
                objArr[iM1332g] = objM1577c;
                if (obj instanceof C0666G0) {
                    int iM1339o2 = c0678m0.m1339o() - c0678m0.m1319F(iM1328c2, iM1576b2);
                    C0666G0 c0666g0 = (C0666G0) obj;
                    C0710c c0710c4 = c0666g0.f2784b;
                    if (c0710c4 == null || !c0710c4.m1362a()) {
                        iM1328c = -1;
                        iM1339o = -1;
                    } else {
                        iM1328c = c0678m0.m1328c(c0710c4);
                        iM1339o = c0678m0.m1339o() - c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(c0678m0.m1341q(iM1328c) + iM1328c));
                    }
                    c0751v.m1496h(c0666g0.f2783a, iM1339o2, iM1328c, iM1339o);
                } else if (obj instanceof C0752v0) {
                    ((C0752v0) obj).m1503d();
                }
                break;
            default:
                Object objM1577c2 = c0792d.m1577c(0);
                int iM1576b3 = c0792d.m1576b(0);
                if (objM1577c2 instanceof C0666G0) {
                    ((ArrayList) c0751v.f3043c).add(((C0666G0) objM1577c2).f2783a);
                }
                int iM1332g2 = c0678m0.m1332g(c0678m0.m1319F(c0678m0.f2845t, iM1576b3));
                Object[] objArr2 = c0678m0.f2828c;
                Object obj2 = objArr2[iM1332g2];
                objArr2[iM1332g2] = objM1577c2;
                if (obj2 instanceof C0666G0) {
                    c0751v.m1496h(((C0666G0) obj2).f2783a, c0678m0.m1339o() - c0678m0.m1319F(c0678m0.f2845t, iM1576b3), -1, -1);
                } else if (obj2 instanceof C0752v0) {
                    ((C0752v0) obj2).m1503d();
                }
                break;
        }
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: b */
    public final String mo1573b(int i4) {
        switch (this.f3215c) {
            case 0:
                return i4 == 0 ? "insertIndex" : super.mo1573b(i4);
            case 1:
                return i4 == 0 ? "insertIndex" : super.mo1573b(i4);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return i4 == 0 ? "groupSlotIndex" : super.mo1573b(i4);
            default:
                return i4 == 0 ? "groupSlotIndex" : super.mo1573b(i4);
        }
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        switch (this.f3215c) {
            case 0:
                if (i4 == 0) {
                    return "factory";
                }
                return i4 == 1 ? "groupAnchor" : super.mo1574c(i4);
            case 1:
                return i4 == 0 ? "groupAnchor" : super.mo1574c(i4);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (i4 == 0) {
                    return "value";
                }
                return i4 == 1 ? "anchor" : super.mo1574c(i4);
            default:
                return i4 == 0 ? "value" : super.mo1574c(i4);
        }
    }
}
