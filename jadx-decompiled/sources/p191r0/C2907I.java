package p191r0;

import android.os.Looper;
import android.view.Choreographer;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p053K3.AbstractC0994n;
import p061M3.C1090e;
import p080R0.AbstractC1312d;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r0.I */
/* JADX INFO: loaded from: classes.dex */
public final class C2907I extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: A */
    public static final C2907I f9948A;

    /* JADX INFO: renamed from: B */
    public static final C2907I f9949B;

    /* JADX INFO: renamed from: C */
    public static final C2907I f9950C;

    /* JADX INFO: renamed from: D */
    public static final C2907I f9951D;

    /* JADX INFO: renamed from: E */
    public static final C2907I f9952E;

    /* JADX INFO: renamed from: F */
    public static final C2907I f9953F;

    /* JADX INFO: renamed from: G */
    public static final C2907I f9954G;

    /* JADX INFO: renamed from: H */
    public static final C2907I f9955H;

    /* JADX INFO: renamed from: I */
    public static final C2907I f9956I;

    /* JADX INFO: renamed from: J */
    public static final C2907I f9957J;

    /* JADX INFO: renamed from: K */
    public static final C2907I f9958K;

    /* JADX INFO: renamed from: k */
    public static final C2907I f9959k;

    /* JADX INFO: renamed from: l */
    public static final C2907I f9960l;

    /* JADX INFO: renamed from: m */
    public static final C2907I f9961m;

    /* JADX INFO: renamed from: n */
    public static final C2907I f9962n;

    /* JADX INFO: renamed from: o */
    public static final C2907I f9963o;

    /* JADX INFO: renamed from: p */
    public static final C2907I f9964p;

    /* JADX INFO: renamed from: q */
    public static final C2907I f9965q;

    /* JADX INFO: renamed from: r */
    public static final C2907I f9966r;

    /* JADX INFO: renamed from: s */
    public static final C2907I f9967s;

    /* JADX INFO: renamed from: t */
    public static final C2907I f9968t;

    /* JADX INFO: renamed from: u */
    public static final C2907I f9969u;

    /* JADX INFO: renamed from: v */
    public static final C2907I f9970v;

    /* JADX INFO: renamed from: w */
    public static final C2907I f9971w;

    /* JADX INFO: renamed from: x */
    public static final C2907I f9972x;

    /* JADX INFO: renamed from: y */
    public static final C2907I f9973y;

    /* JADX INFO: renamed from: z */
    public static final C2907I f9974z;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9975j;

    static {
        int i4 = 0;
        f9959k = new C2907I(i4, 0);
        f9960l = new C2907I(i4, 1);
        f9961m = new C2907I(i4, 2);
        f9962n = new C2907I(i4, 3);
        f9963o = new C2907I(i4, 4);
        f9964p = new C2907I(i4, 5);
        f9965q = new C2907I(i4, 6);
        f9966r = new C2907I(i4, 7);
        f9967s = new C2907I(i4, 8);
        f9968t = new C2907I(i4, 9);
        f9969u = new C2907I(i4, 10);
        f9970v = new C2907I(i4, 11);
        f9971w = new C2907I(i4, 12);
        f9972x = new C2907I(i4, 13);
        f9973y = new C2907I(i4, 14);
        f9974z = new C2907I(i4, 15);
        f9948A = new C2907I(i4, 16);
        f9949B = new C2907I(i4, 17);
        f9950C = new C2907I(i4, 18);
        f9951D = new C2907I(i4, 19);
        f9952E = new C2907I(i4, 20);
        f9953F = new C2907I(i4, 21);
        f9954G = new C2907I(i4, 22);
        f9955H = new C2907I(i4, 23);
        f9956I = new C2907I(i4, 24);
        f9957J = new C2907I(i4, 25);
        f9958K = new C2907I(i4, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2907I(int i4, int i5) {
        super(i4);
        this.f9975j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        Choreographer choreographer;
        switch (this.f9975j) {
            case 0:
                AbstractC2915M.m5580b("LocalConfiguration");
                throw null;
            case 1:
                AbstractC2915M.m5580b("LocalContext");
                throw null;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC2915M.m5580b("LocalImageVectorCache");
                throw null;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC2915M.m5580b("LocalResourceIdCache");
                throw null;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                AbstractC2915M.m5580b("LocalSavedStateRegistryOwner");
                throw null;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                AbstractC2915M.m5580b("LocalView");
                throw null;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    C1090e c1090e = AbstractC0557E.f2515a;
                    choreographer = (Choreographer) AbstractC0624y.m1218u(AbstractC0994n.f3799a, new C2917N(2, null));
                }
                C2923Q c2923q = new C2923Q(choreographer, AbstractC1312d.m2382j(Looper.getMainLooper()));
                return AbstractC2517d.m4923p(c2923q, c2923q.f10024t);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case 9:
                AbstractC2943b0.m5596b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC2943b0.m5596b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC2943b0.m5596b("LocalDensity");
                throw null;
            case 12:
                AbstractC2943b0.m5596b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC2943b0.m5596b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC2943b0.m5596b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC2943b0.m5596b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC2943b0.m5596b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC2943b0.m5596b("LocalInputManager");
                throw null;
            case 18:
                AbstractC2943b0.m5596b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC2943b0.m5596b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC2943b0.m5596b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC2943b0.m5596b("LocalViewConfiguration");
                throw null;
            default:
                AbstractC2943b0.m5596b("LocalWindowInfo");
                throw null;
        }
    }
}
