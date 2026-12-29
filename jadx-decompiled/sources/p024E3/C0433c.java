package p024E3;

import java.util.Iterator;
import p019D3.InterfaceC0385f;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0433c implements InterfaceC0385f {

    /* JADX INFO: renamed from: a */
    public final CharSequence f2129a;

    /* JADX INFO: renamed from: b */
    public final int f2130b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3206e f2131c;

    public C0433c(CharSequence charSequence, int i4, InterfaceC3206e interfaceC3206e) {
        AbstractC3284h.m5898e(charSequence, "input");
        this.f2129a = charSequence;
        this.f2130b = i4;
        this.f2131c = interfaceC3206e;
    }

    @Override // p019D3.InterfaceC0385f
    public final Iterator iterator() {
        return new C0432b(this);
    }
}
