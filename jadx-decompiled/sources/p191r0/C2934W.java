package p191r0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import p112a0.AbstractC1570n;

/* JADX INFO: renamed from: r0.W */
/* JADX INFO: loaded from: classes.dex */
public final class C2934W implements InterfaceC2932V {

    /* JADX INFO: renamed from: i */
    public final Matrix f10049i = new Matrix();

    /* JADX INFO: renamed from: j */
    public final int[] f10050j = new int[2];

    @Override // p191r0.InterfaceC2932V
    /* JADX INFO: renamed from: i */
    public void mo2757i(View view, float[] fArr) {
        Matrix matrix = this.f10049i;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f10050j;
        view.getLocationOnScreen(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i4, iArr[1] - i5);
        AbstractC1570n.m2972m(fArr, matrix);
    }
}
