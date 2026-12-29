package p199t;

import java.util.concurrent.CancellationException;
import p029F3.AbstractC0624y;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.C2401t;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2671h;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.K */
/* JADX INFO: loaded from: classes.dex */
public final class C3079K extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public int f10567k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f10568l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC2547h f10569m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC2671h f10570n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3079K(InterfaceC2547h interfaceC2547h, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f10569m = interfaceC2547h;
        this.f10570n = (AbstractC2671h) interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3079K) mo584k((C2401t) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [o3.h, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3079K c3079k = new C3079K(this.f10569m, this.f10570n, interfaceC2542c);
        c3079k.f10568l = obj;
        return c3079k;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:40|21|(2:24|25)|34) */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r9 == r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        r0 = r9;
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        if (r9 == r5) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, k0.t] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, k0.t] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [o3.h, v3.e] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        ?? r9;
        ?? r4;
        ?? r5;
        ?? r6 = this.f10567k;
        InterfaceC2547h interfaceC2547h = this.f10569m;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (r6 == 0) {
                AbstractC3457a.m6026U(obj);
                r9 = (C2401t) this.f10568l;
                if (AbstractC0624y.m1214q(interfaceC2547h)) {
                    return C2246m.f7694a;
                }
                r4 = this.f10570n;
                this.f10568l = r9;
                this.f10567k = 1;
                if (r4.mo63f(r9, this) != enumC2577a) {
                    r6 = r9;
                    this.f10568l = r6;
                    this.f10567k = 2;
                    Object objM4603b = AbstractC2360w.m4603b(r6, this);
                    r5 = r6;
                }
                return enumC2577a;
            }
            if (r6 == 1) {
                C2401t c2401t = (C2401t) this.f10568l;
                AbstractC3457a.m6026U(obj);
                r6 = c2401t;
                this.f10568l = r6;
                this.f10567k = 2;
                Object objM4603b2 = AbstractC2360w.m4603b(r6, this);
                r5 = r6;
            } else if (r6 == 2) {
                C2401t c2401t2 = (C2401t) this.f10568l;
                AbstractC3457a.m6026U(obj);
                r5 = c2401t2;
            } else {
                if (r6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C2401t c2401t3 = (C2401t) this.f10568l;
                AbstractC3457a.m6026U(obj);
                r5 = c2401t3;
            }
        } catch (CancellationException e2) {
            e = e2;
            if (!AbstractC0624y.m1214q(interfaceC2547h)) {
                throw e;
            }
            this.f10568l = r6;
            this.f10567k = 3;
            Object objM4603b3 = AbstractC2360w.m4603b(r6, this);
            r5 = r6;
        }
        r9 = r5;
        if (AbstractC0624y.m1214q(interfaceC2547h)) {
            return C2246m.f7694a;
        }
        r4 = this.f10570n;
        this.f10568l = r9;
        this.f10567k = 1;
        if (r4.mo63f(r9, this) != enumC2577a) {
            r6 = r9;
            this.f10568l = r6;
            this.f10567k = 2;
            Object objM4603b4 = AbstractC2360w.m4603b(r6, this);
            r5 = r6;
        }
        return enumC2577a;
    }
}
