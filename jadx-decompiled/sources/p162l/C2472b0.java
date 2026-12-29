package p162l;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: l.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2472b0 extends TouchDelegate {

    /* JADX INFO: renamed from: a */
    public final View f8554a;

    /* JADX INFO: renamed from: b */
    public final Rect f8555b;

    /* JADX INFO: renamed from: c */
    public final Rect f8556c;

    /* JADX INFO: renamed from: d */
    public final Rect f8557d;

    /* JADX INFO: renamed from: e */
    public final int f8558e;

    /* JADX INFO: renamed from: f */
    public boolean f8559f;

    public C2472b0(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f8558e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f8555b = rect3;
        Rect rect4 = new Rect();
        this.f8557d = rect4;
        Rect rect5 = new Rect();
        this.f8556c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i4 = -scaledTouchSlop;
        rect4.inset(i4, i4);
        rect5.set(rect2);
        this.f8554a = view;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean z5;
        int x4 = (int) motionEvent.getX();
        int y4 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z6 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z5 = this.f8559f;
                if (z5 && !this.f8557d.contains(x4, y4)) {
                    z6 = z5;
                    z4 = false;
                }
            } else if (action != 3) {
                z4 = true;
                z6 = false;
            } else {
                z5 = this.f8559f;
                this.f8559f = false;
            }
            z6 = z5;
            z4 = true;
        } else if (this.f8555b.contains(x4, y4)) {
            this.f8559f = true;
            z4 = true;
        } else {
            z4 = true;
            z6 = false;
        }
        if (!z6) {
            return false;
        }
        Rect rect = this.f8556c;
        View view = this.f8554a;
        if (!z4 || rect.contains(x4, y4)) {
            motionEvent.setLocation(x4 - rect.left, y4 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
