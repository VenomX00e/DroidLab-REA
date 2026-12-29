package p162l;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: l.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2507t {

    /* JADX INFO: renamed from: k */
    public static final RectF f8690k = new RectF();

    /* JADX INFO: renamed from: l */
    public static final ConcurrentHashMap f8691l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public int f8692a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f8693b = false;

    /* JADX INFO: renamed from: c */
    public float f8694c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f8695d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f8696e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f8697f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f8698g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f8699h;

    /* JADX INFO: renamed from: i */
    public final TextView f8700i;

    /* JADX INFO: renamed from: j */
    public final Context f8701j;

    static {
        new ConcurrentHashMap();
    }

    public C2507t(TextView textView) {
        this.f8700i = textView;
        this.f8701j = textView.getContext();
    }

    /* JADX INFO: renamed from: b */
    public static int[] m4856b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i4 : iArr) {
                if (i4 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i4)) < 0) {
                    arrayList.add(Integer.valueOf(i4));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i5 = 0; i5 < size; i5++) {
                    iArr2[i5] = ((Integer) arrayList.get(i5)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public static Method m4857d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f8691l;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m4858e(Object obj, String str, Object obj2) {
        try {
            return m4857d(str).invoke(obj, null);
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e2);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4859a() {
        if (this.f8692a != 0) {
            if (this.f8693b) {
                if (this.f8700i.getMeasuredHeight() <= 0 || this.f8700i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = Build.VERSION.SDK_INT >= 29 ? this.f8700i.isHorizontallyScrollable() : ((Boolean) m4858e(this.f8700i, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue() ? 1048576 : (this.f8700i.getMeasuredWidth() - this.f8700i.getTotalPaddingLeft()) - this.f8700i.getTotalPaddingRight();
                int height = (this.f8700i.getHeight() - this.f8700i.getCompoundPaddingBottom()) - this.f8700i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f8690k;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM4860c = m4860c(rectF);
                        if (fM4860c != this.f8700i.getTextSize()) {
                            m4861f(fM4860c, 0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f8693b = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m4860c(RectF rectF) {
        TextDirectionHeuristic textDirectionHeuristic;
        CharSequence transformation;
        int length = this.f8697f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i4 = length - 1;
        int i5 = 1;
        int i6 = 0;
        while (i5 <= i4) {
            int i7 = (i5 + i4) / 2;
            int i8 = this.f8697f[i7];
            TextView textView = this.f8700i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i9 = Build.VERSION.SDK_INT;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f8699h;
            if (textPaint == null) {
                this.f8699h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f8699h.set(textView.getPaint());
            this.f8699h.setTextSize(i8);
            Layout.Alignment alignment = (Layout.Alignment) m4858e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f8699h, Math.round(rectF.right));
            builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
            if (i9 >= 29) {
                try {
                    textDirectionHeuristic = textView.getTextDirectionHeuristic();
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
            } else {
                textDirectionHeuristic = (TextDirectionHeuristic) m4858e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR);
            }
            builderObtain.setTextDirection(textDirectionHeuristic);
            StaticLayout staticLayoutBuild = builderObtain.build();
            if ((maxLines == -1 || (staticLayoutBuild.getLineCount() <= maxLines && staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) == text.length())) && staticLayoutBuild.getHeight() <= rectF.bottom) {
                int i10 = i7 + 1;
                i6 = i5;
                i5 = i10;
            } else {
                i6 = i7 - 1;
                i4 = i6;
            }
        }
        return this.f8697f[i6];
    }

    /* JADX INFO: renamed from: f */
    public final void m4861f(float f, int i4) {
        Context context = this.f8701j;
        float fApplyDimension = TypedValue.applyDimension(i4, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f8700i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f8693b = false;
                try {
                    Method methodM4857d = m4857d("nullLayouts");
                    if (methodM4857d != null) {
                        methodM4857d.invoke(textView, null);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4862g() {
        if (this.f8692a == 1) {
            if (!this.f8698g || this.f8697f.length == 0) {
                int iFloor = ((int) Math.floor((this.f8696e - this.f8695d) / this.f8694c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i4 = 0; i4 < iFloor; i4++) {
                    iArr[i4] = Math.round((i4 * this.f8694c) + this.f8695d);
                }
                this.f8697f = m4856b(iArr);
            }
            this.f8693b = true;
        } else {
            this.f8693b = false;
        }
        return this.f8693b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4863h() {
        int[] iArr = this.f8697f;
        int length = iArr.length;
        boolean z4 = length > 0;
        this.f8698g = z4;
        if (z4) {
            this.f8692a = 1;
            this.f8695d = iArr[0];
            this.f8696e = iArr[length - 1];
            this.f8694c = -1.0f;
        }
        return z4;
    }

    /* JADX INFO: renamed from: i */
    public final void m4864i(float f, float f4, float f5) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f4 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f4 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f5 + "px) is less or equal to (0px)");
        }
        this.f8692a = 1;
        this.f8695d = f;
        this.f8696e = f4;
        this.f8694c = f5;
        this.f8698g = false;
    }
}
