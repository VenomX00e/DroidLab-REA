package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.play_billing.C1961n0;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1697d implements Iterator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5966i = 0;

    /* JADX INFO: renamed from: j */
    public int f5967j = 0;

    /* JADX INFO: renamed from: k */
    public final int f5968k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f5969l;

    public C1697d(C1961n0 c1961n0) {
        this.f5969l = c1961n0;
        this.f5968k = c1961n0.mo4000d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5966i) {
            case 0:
                return this.f5967j < this.f5968k;
            default:
                return this.f5967j < this.f5968k;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5966i) {
            case 0:
                int i4 = this.f5967j;
                if (i4 >= this.f5968k) {
                    throw new NoSuchElementException();
                }
                this.f5967j = i4 + 1;
                return Byte.valueOf(((C1703g) this.f5969l).mo3427h(i4));
            default:
                int i5 = this.f5967j;
                if (i5 >= this.f5968k) {
                    throw new NoSuchElementException();
                }
                this.f5967j = i5 + 1;
                return Byte.valueOf(((C1961n0) this.f5969l).mo3999c(i5));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5966i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C1697d(C1703g c1703g) {
        this.f5969l = c1703g;
        this.f5968k = c1703g.size();
    }
}
