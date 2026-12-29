package p018D2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.Map;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0355t2 extends View {

    /* JADX INFO: renamed from: i */
    public final Paint f1779i;

    /* JADX INFO: renamed from: j */
    public final Paint f1780j;

    /* JADX INFO: renamed from: k */
    public final Paint f1781k;

    /* JADX INFO: renamed from: l */
    public final Paint f1782l;

    /* JADX INFO: renamed from: m */
    public final GestureDetector f1783m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0355t2(Context context) {
        super(context);
        AbstractC3284h.m5898e(context, "context");
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#ADC6FF"));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth((int) TypedValue.applyDimension(1, 1.5f, context.getResources().getDisplayMetrics()));
        paint.setAntiAlias(true);
        this.f1779i = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#22ADC6FF"));
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        paint2.setAntiAlias(true);
        this.f1780j = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(Color.parseColor("#FFD700"));
        paint3.setStyle(style);
        paint3.setStrokeWidth((int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics()));
        paint3.setAntiAlias(true);
        this.f1781k = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(Color.parseColor("#44FFD700"));
        paint4.setStyle(style2);
        paint4.setAntiAlias(true);
        this.f1782l = paint4;
        this.f1783m = new GestureDetector(context, new C0351s2(this));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC3284h.m5898e(canvas, "canvas");
        super.onDraw(canvas);
        int size = AbstractC0363v2.f1822c.size();
        for (int i4 = 0; i4 < size; i4++) {
            Map map = (Map) AbstractC0363v2.f1822c.get(i4);
            Object obj = map.get("left");
            Number number = obj instanceof Number ? (Number) obj : null;
            int iIntValue = number != null ? number.intValue() : 0;
            Object obj2 = map.get("top");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            int iIntValue2 = number2 != null ? number2.intValue() : 0;
            Object obj3 = map.get("right");
            Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
            int iIntValue3 = number3 != null ? number3.intValue() : 0;
            Object obj4 = map.get("bottom");
            Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
            Rect rect = new Rect(iIntValue, iIntValue2, iIntValue3, number4 != null ? number4.intValue() : 0);
            if (AbstractC0363v2.f1823d.contains(Integer.valueOf(i4))) {
                canvas.drawRect(rect, this.f1782l);
                canvas.drawRect(rect, this.f1781k);
            } else {
                canvas.drawRect(rect, this.f1780j);
                canvas.drawRect(rect, this.f1779i);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        this.f1783m.onTouchEvent(motionEvent);
        return true;
    }
}
