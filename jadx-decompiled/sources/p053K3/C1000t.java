package p053K3;

import android.text.TextUtils;
import p173n1.C2572q;
import p173n1.InterfaceC2568m;

/* JADX INFO: renamed from: K3.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1000t implements InterfaceC2568m {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3805i;

    /* JADX INFO: renamed from: j */
    public String f3806j;

    @Override // p173n1.InterfaceC2568m
    /* JADX INFO: renamed from: a */
    public Object mo1816a() {
        return this;
    }

    @Override // p173n1.InterfaceC2568m
    /* JADX INFO: renamed from: q */
    public boolean mo1817q(CharSequence charSequence, int i4, int i5, C2572q c2572q) {
        if (!TextUtils.equals(charSequence.subSequence(i4, i5), this.f3806j)) {
            return true;
        }
        c2572q.f8837c = (c2572q.f8837c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f3805i) {
            case 0:
                return "<" + this.f3806j + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1000t(int i4, String str) {
        this.f3805i = i4;
        this.f3806j = str;
    }
}
