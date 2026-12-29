package androidx.compose.animation;

import p087T.AbstractC1363k;
import p087T.C1353a;
import p087T.C1356d;
import p185q.C2705Q;
import p186q0.AbstractC2751P;
import p190r.C2869k0;

/* JADX INFO: loaded from: classes.dex */
final class SizeAnimationModifierElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C2869k0 f5745a;

    public SizeAnimationModifierElement(C2869k0 c2869k0) {
        this.f5745a = c2869k0;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C2705Q(this.f5745a);
    }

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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement) || !this.f5745a.equals(((SizeAnimationModifierElement) obj).f5745a)) {
            return false;
        }
        C1356d c1356d = C1353a.f4877i;
        return c1356d.equals(c1356d);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C2705Q) abstractC1363k).f9201v = this.f5745a;
    }

    public final int hashCode() {
        return (Float.hashCode(-1.0f) + (Float.hashCode(-1.0f) * 31) + (this.f5745a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.f5745a + ", alignment=" + C1353a.f4877i + ", finishedListener=null)";
    }
}
