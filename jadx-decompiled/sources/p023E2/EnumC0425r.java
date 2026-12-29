package p023E2;

import p184p3.C2688a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 E2.r[], still in use, count: 1, list:
  (r0v1 E2.r[]) from 0x0046: CONSTRUCTOR (r0v1 E2.r[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p3.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: E2.r */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0425r {
    f2099j("Standard"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("Rich Contrast"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("Vivid"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("Warm"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("Cool"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("Mono");


    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ C2688a f2101l;

    /* JADX INFO: renamed from: i */
    public final String f2102i;

    static {
        f2101l = new C2688a(enumC0425rArr);
    }

    public EnumC0425r(String str) {
        super(str, i);
        this.f2102i = str;
    }

    public static EnumC0425r valueOf(String str) {
        return (EnumC0425r) Enum.valueOf(EnumC0425r.class, str);
    }

    public static EnumC0425r[] values() {
        return (EnumC0425r[]) f2100k.clone();
    }
}
