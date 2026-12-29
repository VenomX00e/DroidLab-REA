package p156j3;

import java.util.AbstractList;
import java.util.List;
import p221x3.InterfaceC3342c;

/* JADX INFO: renamed from: j3.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2344g extends AbstractList implements List, InterfaceC3342c {
    /* JADX INFO: renamed from: b */
    public abstract int mo1846b();

    /* JADX INFO: renamed from: c */
    public abstract Object mo1847c(int i4);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i4) {
        return mo1847c(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo1846b();
    }
}
