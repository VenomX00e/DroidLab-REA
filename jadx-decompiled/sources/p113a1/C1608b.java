package p113a1;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.lightsourcelabs.droidlab.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p106Y2.C1496k;
import p119b1.C1828c;
import p119b1.C1833h;

/* JADX INFO: renamed from: a1.b */
/* JADX INFO: loaded from: classes.dex */
public class C1608b {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f5453c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f5454a = f5453c;

    /* JADX INFO: renamed from: b */
    public final C1607a f5455b = new C1607a(this);

    /* JADX INFO: renamed from: a */
    public C1496k mo3091a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f5454a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C1496k(15, accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void mo3092b(View view, AccessibilityEvent accessibilityEvent) {
        this.f5454a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: c */
    public void mo3093c(View view, C1833h c1833h) {
        this.f5454a.onInitializeAccessibilityNodeInfo(view, c1833h.f6412a);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo3094d(View view, int i4, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i5 = 0; i5 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C1828c) list.get(i5)).f6409a).getId() != i4; i5++) {
        }
        boolean zPerformAccessibilityAction = this.f5454a.performAccessibilityAction(view, i4, bundle);
        if (zPerformAccessibilityAction || i4 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i6 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i6)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i7 = 0; clickableSpanArr != null && i7 < clickableSpanArr.length; i7++) {
                if (clickableSpan.equals(clickableSpanArr[i7])) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }
        return false;
    }
}
