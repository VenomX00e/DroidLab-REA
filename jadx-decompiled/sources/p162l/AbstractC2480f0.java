package p162l;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import p088T0.AbstractC1367a;
import p143h.AbstractC2135a;

/* JADX INFO: renamed from: l.f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2480f0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f8586a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final int[] f8587b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f8588c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f8589d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e */
    public static final int[] f8590e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f */
    public static final int[] f8591f = new int[0];

    /* JADX INFO: renamed from: g */
    public static final int[] f8592g = new int[1];

    /* JADX INFO: renamed from: a */
    public static int m4812a(Context context, int i4) {
        ColorStateList colorStateListM4814c = m4814c(context, i4);
        if (colorStateListM4814c != null && colorStateListM4814c.isStateful()) {
            return colorStateListM4814c.getColorForState(f8587b, colorStateListM4814c.getDefaultColor());
        }
        ThreadLocal threadLocal = f8586a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        int iM4813b = m4813b(context, i4);
        int iRound = Math.round(Color.alpha(iM4813b) * f);
        int i5 = AbstractC1367a.f4916a;
        if (iRound < 0 || iRound > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (iM4813b & 16777215) | (iRound << 24);
    }

    /* JADX INFO: renamed from: b */
    public static int m4813b(Context context, int i4) {
        int[] iArr = f8592g;
        iArr[0] = i4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x000a, B:5:0x0010, B:7:0x0016, B:10:0x001f), top: B:16:0x000a }] */
    /* JADX INFO: renamed from: c */
    public static ColorStateList m4814c(Context context, int i4) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f8592g;
        iArr[0] = i4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            } else {
                Object obj = AbstractC2135a.f7394a;
                colorStateList = context.getColorStateList(resourceId);
                if (colorStateList == null) {
                    colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
                }
            }
            return colorStateList;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
