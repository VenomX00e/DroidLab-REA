package p033G2;

import p146h2.C2148g;
import p184p3.C2688a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 G2.e[], still in use, count: 1, list:
  (r0v1 G2.e[]) from 0x0065: CONSTRUCTOR (r0v1 G2.e[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p3.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: G2.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0636e {
    f2646k("center"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("notch"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("top_center"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("bottom_center"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("top_left"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("top_right"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("bottom_left"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("bottom_right"),
    /* JADX INFO: Fake field, exist only in values array */
    EF90("custom");


    /* JADX INFO: renamed from: j */
    public static final C2148g f2645j = new C2148g(15);

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ C2688a f2648m;

    /* JADX INFO: renamed from: i */
    public final String f2649i;

    static {
        f2648m = new C2688a(new EnumC0636e[]{r0, new EnumC0636e("notch"), new EnumC0636e("top_center"), new EnumC0636e("bottom_center"), new EnumC0636e("top_left"), new EnumC0636e("top_right"), new EnumC0636e("bottom_left"), new EnumC0636e("bottom_right"), new EnumC0636e("custom")});
    }

    public EnumC0636e(String str) {
        super(str, i);
        this.f2649i = str;
    }

    public static EnumC0636e valueOf(String str) {
        return (EnumC0636e) Enum.valueOf(EnumC0636e.class, str);
    }

    public static EnumC0636e[] values() {
        return (EnumC0636e[]) f2647l.clone();
    }
}
