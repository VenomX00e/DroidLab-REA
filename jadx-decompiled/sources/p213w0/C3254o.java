package p213w0;

import java.util.ArrayList;
import java.util.List;
import p152i3.C2246m;
import p152i3.InterfaceC2236c;
import p156j3.AbstractC2349l;
import p159k1.C2412i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: w0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C3254o extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public static final C3254o f11045k;

    /* JADX INFO: renamed from: l */
    public static final C3254o f11046l;

    /* JADX INFO: renamed from: m */
    public static final C3254o f11047m;

    /* JADX INFO: renamed from: n */
    public static final C3254o f11048n;

    /* JADX INFO: renamed from: o */
    public static final C3254o f11049o;

    /* JADX INFO: renamed from: p */
    public static final C3254o f11050p;

    /* JADX INFO: renamed from: q */
    public static final C3254o f11051q;

    /* JADX INFO: renamed from: r */
    public static final C3254o f11052r;

    /* JADX INFO: renamed from: s */
    public static final C3254o f11053s;

    /* JADX INFO: renamed from: t */
    public static final C3254o f11054t;

    /* JADX INFO: renamed from: u */
    public static final C3254o f11055u;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11056j;

    static {
        int i4 = 2;
        f11045k = new C3254o(i4, 0);
        f11046l = new C3254o(i4, 1);
        f11047m = new C3254o(i4, 2);
        f11048n = new C3254o(i4, 3);
        f11049o = new C3254o(i4, 4);
        f11050p = new C3254o(i4, 5);
        f11051q = new C3254o(i4, 6);
        f11052r = new C3254o(i4, 7);
        f11053s = new C3254o(i4, 8);
        f11054t = new C3254o(i4, 9);
        f11055u = new C3254o(i4, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3254o(int i4, int i5) {
        super(i4);
        this.f11056j = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        String str;
        InterfaceC2236c interfaceC2236c;
        switch (this.f11056j) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListM4561g0 = AbstractC2349l.m4561g0(list);
                arrayListM4561g0.addAll(list2);
                return arrayListM4561g0;
            case 1:
                return (C2246m) obj;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C3245f c3245f = (C3245f) obj;
                ((C3245f) obj2).getClass();
                return c3245f;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return (String) obj;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListM4561g1 = AbstractC2349l.m4561g0(list3);
                arrayListM4561g1.addAll(list4);
                return arrayListM4561g1;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                Float f = (Float) obj;
                ((Number) obj2).floatValue();
                return f;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 9:
                C3240a c3240a = (C3240a) obj;
                C3240a c3240a2 = (C3240a) obj2;
                if (c3240a == null || (str = c3240a.f10994a) == null) {
                    str = c3240a2.f10994a;
                }
                if (c3240a == null || (interfaceC2236c = c3240a.f10995b) == null) {
                    interfaceC2236c = c3240a2.f10995b;
                }
                return new C3240a(str, interfaceC2236c);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
