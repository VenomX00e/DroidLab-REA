package p191r0;

import android.content.Context;
import p035H.C0654A0;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.C0741q;
import p035H.C0752v0;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: r0.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2941a0 extends AbstractC2940a {

    /* JADX INFO: renamed from: q */
    public final C0732l0 f10066q;

    /* JADX INFO: renamed from: r */
    public boolean f10067r;

    public C2941a0(Context context) {
        super(context);
        this.f10066q = C0713d.m1369G(null, C0702Z.f2914n);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p191r0.AbstractC2940a
    /* JADX INFO: renamed from: a */
    public final void mo1939a(C0741q c0741q, int i4) {
        c0741q.m1447T(420213850);
        if ((((c0741q.m1467i(this) ? 4 : 2) | i4) & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            InterfaceC3206e interfaceC3206e = (InterfaceC3206e) this.f10066q.getValue();
            if (interfaceC3206e == null) {
                c0741q.m1446S(358373017);
            } else {
                c0741q.m1446S(150107752);
                interfaceC3206e.mo63f(c0741q, 0);
            }
            c0741q.m1476r(false);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0654A0(i4, 10, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C2941a0.class.getName();
    }

    @Override // p191r0.AbstractC2940a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f10067r;
    }

    public final void setContent(InterfaceC3206e interfaceC3206e) {
        this.f10067r = true;
        this.f10066q.setValue(interfaceC3206e);
        if (isAttachedToWindow()) {
            if (this.f10061l == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            m5589c();
        }
    }
}
