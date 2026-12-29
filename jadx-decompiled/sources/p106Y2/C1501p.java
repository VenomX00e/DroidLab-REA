package p106Y2;

import java.util.Locale;
import p023E2.C0417j;

/* JADX INFO: renamed from: Y2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1501p {

    /* JADX INFO: renamed from: a */
    public final boolean f5227a;

    /* JADX INFO: renamed from: b */
    public final boolean f5228b;

    /* JADX INFO: renamed from: c */
    public final boolean f5229c;

    /* JADX INFO: renamed from: d */
    public final boolean f5230d;

    /* JADX INFO: renamed from: e */
    public final boolean f5231e;

    /* JADX INFO: renamed from: f */
    public final int f5232f;

    /* JADX INFO: renamed from: g */
    public final C1502q f5233g;

    /* JADX INFO: renamed from: h */
    public final Integer f5234h;

    /* JADX INFO: renamed from: i */
    public final String f5235i;

    /* JADX INFO: renamed from: j */
    public final C0417j f5236j;

    /* JADX INFO: renamed from: k */
    public final String[] f5237k;

    /* JADX INFO: renamed from: l */
    public final C1501p[] f5238l;

    /* JADX INFO: renamed from: m */
    public final Locale[] f5239m;

    public C1501p(boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i4, C1502q c1502q, Integer num, String str, C0417j c0417j, String[] strArr, C1501p[] c1501pArr, Locale[] localeArr) {
        this.f5227a = z4;
        this.f5228b = z5;
        this.f5229c = z6;
        this.f5230d = z7;
        this.f5231e = z8;
        this.f5232f = i4;
        this.f5233g = c1502q;
        this.f5234h = num;
        this.f5235i = str;
        this.f5236j = c0417j;
        this.f5237k = strArr;
        this.f5238l = c1501pArr;
        this.f5239m = localeArr;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v1 Y2.p, still in use, count: 2, list:
          (r8v1 Y2.p) from 0x0220: PHI (r8v2 Y2.p) = (r8v1 Y2.p), (r8v4 Y2.p) binds: [B:120:0x0213, B:308:0x049b] A[DONT_GENERATE, DONT_INLINE]
          (r8v1 Y2.p) from 0x01ea: MOVE (r29v3 Y2.p) = (r8v1 Y2.p)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX INFO: renamed from: a */
    public static p106Y2.C1501p m2711a(org.json.JSONObject r36) {
        /*
            Method dump skipped, instruction units count: 1656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p106Y2.C1501p.m2711a(org.json.JSONObject):Y2.p");
    }
}
