package p024E3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: E3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0434d implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final CharSequence f2132i;

    /* JADX INFO: renamed from: j */
    public int f2133j;

    /* JADX INFO: renamed from: k */
    public int f2134k;

    /* JADX INFO: renamed from: l */
    public int f2135l;

    /* JADX INFO: renamed from: m */
    public int f2136m;

    public C0434d(CharSequence charSequence) {
        AbstractC3284h.m5898e(charSequence, "string");
        this.f2132i = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        int i5;
        int i6 = this.f2133j;
        if (i6 != 0) {
            return i6 == 1;
        }
        if (this.f2136m < 0) {
            this.f2133j = 2;
            return false;
        }
        CharSequence charSequence = this.f2132i;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i7 = this.f2134k; i7 < length2; i7++) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i4 = (cCharAt == '\r' && (i5 = i7 + 1) < charSequence.length() && charSequence.charAt(i5) == '\n') ? 2 : 1;
                length = i7;
                this.f2133j = 1;
                this.f2136m = i4;
                this.f2135l = length;
                return true;
            }
        }
        i4 = -1;
        this.f2133j = 1;
        this.f2136m = i4;
        this.f2135l = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2133j = 0;
        int i4 = this.f2135l;
        int i5 = this.f2134k;
        this.f2134k = this.f2136m + i4;
        return this.f2132i.subSequence(i5, i4).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
