package p162l;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import p138g.AbstractC2126a;

/* JADX INFO: renamed from: l.C */
/* JADX INFO: loaded from: classes.dex */
public class C2446C extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public final float f8473a;

    /* JADX INFO: renamed from: b */
    public int f8474b;

    public C2446C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8474b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7370j);
        this.f8473a = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.f8474b = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public C2446C(int i4) {
        super(i4, -2);
        this.f8474b = -1;
        this.f8473a = 0.0f;
    }

    public C2446C(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f8474b = -1;
    }
}
