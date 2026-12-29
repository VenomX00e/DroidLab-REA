package p117b;

import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: b.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1800n extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f6301j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1805s f6302k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1800n(C1805s c1805s, int i4) {
        super(1);
        this.f6301j = i4;
        this.f6302k = c1805s;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0290  */
    /* JADX WARN: Code duplicated, block: B:103:0x029c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:54:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0140  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177 A[LOOP:6: B:58:0x0171->B:60:0x0177, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:66:0x018e  */
    /* JADX WARN: Code duplicated, block: B:68:0x019e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b7 A[Catch: all -> 0x01e9, LOOP:8: B:72:0x01b5->B:73:0x01b7, LOOP_END, TryCatch #0 {all -> 0x01e9, blocks: (B:71:0x01ae, B:73:0x01b7, B:74:0x01c3, B:76:0x01d6, B:83:0x0204, B:82:0x01ec, B:84:0x0222, B:85:0x0228, B:87:0x0234, B:92:0x025f, B:91:0x0247, B:93:0x027d), top: B:105:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d6 A[Catch: all -> 0x01e9, TryCatch #0 {all -> 0x01e9, blocks: (B:71:0x01ae, B:73:0x01b7, B:74:0x01c3, B:76:0x01d6, B:83:0x0204, B:82:0x01ec, B:84:0x0222, B:85:0x0228, B:87:0x0234, B:92:0x025f, B:91:0x0247, B:93:0x027d), top: B:105:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ec A[Catch: all -> 0x01e9, TryCatch #0 {all -> 0x01e9, blocks: (B:71:0x01ae, B:73:0x01b7, B:74:0x01c3, B:76:0x01d6, B:83:0x0204, B:82:0x01ec, B:84:0x0222, B:85:0x0228, B:87:0x0234, B:92:0x025f, B:91:0x0247, B:93:0x027d), top: B:105:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0234 A[Catch: all -> 0x01e9, TryCatch #0 {all -> 0x01e9, blocks: (B:71:0x01ae, B:73:0x01b7, B:74:0x01c3, B:76:0x01d6, B:83:0x0204, B:82:0x01ec, B:84:0x0222, B:85:0x0228, B:87:0x0234, B:92:0x025f, B:91:0x0247, B:93:0x027d), top: B:105:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0242 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0244  */
    /* JADX WARN: Code duplicated, block: B:91:0x0247 A[Catch: all -> 0x01e9, TryCatch #0 {all -> 0x01e9, blocks: (B:71:0x01ae, B:73:0x01b7, B:74:0x01c3, B:76:0x01d6, B:83:0x0204, B:82:0x01ec, B:84:0x0222, B:85:0x0228, B:87:0x0234, B:92:0x025f, B:91:0x0247, B:93:0x027d), top: B:105:0x01ae }] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 java.lang.Object, still in use, count: 2, list:
          (r1v9 java.lang.Object) from 0x012a: PHI (r1 I:??) = (r1v2 java.lang.Object), (r1v9 java.lang.Object) binds: [B:48:0x0129, B:117:0x012a] A[DONT_GENERATE, DONT_INLINE]
          (r1v9 java.lang.Object) from 0x0122: CHECK_CAST (q1.i) (r1v9 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final java.lang.Object mo64h(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p117b.C1800n.mo64h(java.lang.Object):java.lang.Object");
    }
}
