package p224y1;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: y1.u */
/* JADX INFO: loaded from: classes.dex */
public class C3444u extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public final Rect f11726a;

    /* JADX INFO: renamed from: b */
    public boolean f11727b;

    public C3444u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11726a = new Rect();
        this.f11727b = true;
    }

    public C3444u(int i4, int i5) {
        super(i4, i5);
        this.f11726a = new Rect();
        this.f11727b = true;
    }

    public C3444u(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f11726a = new Rect();
        this.f11727b = true;
    }

    public C3444u(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f11726a = new Rect();
        this.f11727b = true;
    }

    public C3444u(C3444u c3444u) {
        super((ViewGroup.LayoutParams) c3444u);
        this.f11726a = new Rect();
        this.f11727b = true;
    }
}
