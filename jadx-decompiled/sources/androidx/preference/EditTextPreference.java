package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.lightsourcelabs.droidlab.R;
import p111a.AbstractC1541a;
import p155j2.C2316a;
import p209v1.AbstractC3199a;

/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iM2801G = AbstractC1541a.m2801G(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iM2801G);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3199a.f10914c, iM2801G, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            if (C2316a.f8048k == null) {
                C2316a.f8048k = new C2316a(11);
            }
            this.f6157o = C2316a.f8048k;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: c */
    public final Object mo3609c(TypedArray typedArray, int i4) {
        return typedArray.getString(i4);
    }
}
