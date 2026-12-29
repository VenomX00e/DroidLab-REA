package p228z0;

import java.text.CharacterIterator;

/* JADX INFO: renamed from: z0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3472h implements CharacterIterator {

    /* JADX INFO: renamed from: i */
    public final CharSequence f11758i;

    /* JADX INFO: renamed from: j */
    public final int f11759j;

    /* JADX INFO: renamed from: k */
    public int f11760k = 0;

    public C3472h(CharSequence charSequence, int i4) {
        this.f11758i = charSequence;
        this.f11759j = i4;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i4 = this.f11760k;
        if (i4 == this.f11759j) {
            return (char) 65535;
        }
        return this.f11758i.charAt(i4);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f11760k = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f11759j;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f11760k;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i4 = this.f11759j;
        if (i4 == 0) {
            this.f11760k = i4;
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f11760k = i5;
        return this.f11758i.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i4 = this.f11760k + 1;
        this.f11760k = i4;
        int i5 = this.f11759j;
        if (i4 < i5) {
            return this.f11758i.charAt(i4);
        }
        this.f11760k = i5;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i4 = this.f11760k;
        if (i4 <= 0) {
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f11760k = i5;
        return this.f11758i.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i4) {
        if (i4 > this.f11759j || i4 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f11760k = i4;
        return current();
    }
}
