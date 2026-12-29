package p018D2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.V1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0242V1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0246W1 f915i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Bitmap f916j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f917k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f918l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f919m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f920n;

    public /* synthetic */ RunnableC0242V1(C0246W1 c0246w1, Bitmap bitmap, String str, String str2, long j4, long j5) {
        this.f915i = c0246w1;
        this.f916j = bitmap;
        this.f917k = str;
        this.f918l = str2;
        this.f919m = j4;
        this.f920n = j5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
            C0246W1 c0246w1 = this.f915i;
            Context context = tapAccessibilityService != null ? tapAccessibilityService : c0246w1.f947a;
            Object systemService = context.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            FrameLayout frameLayout = c0246w1.f954h;
            RunnableC0234T1 runnableC0234T1 = c0246w1.f957k;
            Handler handler = c0246w1.f953g;
            Bitmap bitmap = this.f916j;
            String str = this.f917k;
            String str2 = this.f918l;
            long j4 = this.f919m;
            long j5 = this.f920n;
            if (frameLayout == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, tapAccessibilityService != null ? 2032 : 2038, 280, -3);
                layoutParams.gravity = 49;
                layoutParams.y = c0246w1.m599d(48.0f);
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#E6121317"));
                gradientDrawable.setCornerRadius(c0246w1.m599d(16.0f));
                linearLayout.setBackground(gradientDrawable);
                linearLayout.setElevation(c0246w1.m599d(8.0f));
                linearLayout.setPadding(c0246w1.m599d(14.0f), c0246w1.m599d(10.0f), c0246w1.m599d(14.0f), c0246w1.m599d(10.0f));
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 17);
                layoutParams2.setMarginStart(c0246w1.m599d(24.0f));
                layoutParams2.setMarginEnd(c0246w1.m599d(24.0f));
                layoutParams2.topMargin = c0246w1.m599d(8.0f);
                layoutParams2.bottomMargin = c0246w1.m599d(8.0f);
                linearLayout.setLayoutParams(layoutParams2);
                ImageView imageView = new ImageView(context);
                imageView.setTag("artwork");
                if (bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                } else {
                    imageView.setImageResource(R.drawable.ic_play_pause);
                    imageView.setColorFilter(Color.parseColor("#adc6ff"));
                }
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(c0246w1.m599d(36.0f), c0246w1.m599d(36.0f));
                layoutParams3.setMarginEnd(c0246w1.m599d(12.0f));
                imageView.setLayoutParams(layoutParams3);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setClipToOutline(true);
                imageView.setOutlineProvider(new C0364w(3, c0246w1));
                linearLayout.addView(imageView);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(c0246w1.m599d(190.0f), -2));
                TextView textView = new TextView(context);
                textView.setTag("title");
                textView.setText(str);
                textView.setTextColor(-1);
                textView.setTextSize(12.0f);
                textView.setMaxLines(1);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setTypeface(Typeface.create("sans-serif-medium", 1));
                linearLayout2.addView(textView);
                TextView textView2 = new TextView(context);
                textView2.setTag("artist");
                textView2.setText(str2);
                textView2.setTextColor(Color.parseColor("#9aa0a6"));
                textView2.setTextSize(10.0f);
                textView2.setMaxLines(1);
                textView2.setEllipsize(truncateAt);
                textView2.setTypeface(Typeface.create("sans-serif", 0));
                linearLayout2.addView(textView2);
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                linearLayout3.setGravity(16);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.topMargin = c0246w1.m599d(4.0f);
                linearLayout3.setLayoutParams(layoutParams4);
                ProgressBar progressBar = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
                progressBar.setTag("progress");
                progressBar.setMax(j4 > 0 ? (int) j4 : 100);
                progressBar.setProgress((int) j5);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(c0246w1.m599d(2.0f));
                gradientDrawable2.setColor(Color.argb(35, 255, 255, 255));
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setCornerRadius(c0246w1.m599d(2.0f));
                gradientDrawable3.setColor(Color.parseColor("#adc6ff"));
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable2, new ClipDrawable(gradientDrawable3, 8388611, 1)});
                layerDrawable.setId(0, android.R.id.background);
                layerDrawable.setId(1, android.R.id.progress);
                progressBar.setProgressDrawable(layerDrawable);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, c0246w1.m599d(4.0f), 1.0f);
                layoutParams5.setMarginEnd(c0246w1.m599d(8.0f));
                progressBar.setLayoutParams(layoutParams5);
                linearLayout3.addView(progressBar);
                TextView textView3 = new TextView(context);
                textView3.setTag("time");
                textView3.setText(C0246W1.m592e(j5, j4));
                textView3.setTextColor(Color.parseColor("#adc6ff"));
                textView3.setTextSize(9.0f);
                textView3.setTypeface(Typeface.create("sans-serif-monospace", 1));
                linearLayout3.addView(textView3);
                linearLayout2.addView(linearLayout3);
                linearLayout.addView(linearLayout2);
                frameLayout2.addView(linearLayout);
                windowManager.addView(frameLayout2, layoutParams);
                c0246w1.f954h = frameLayout2;
            } else {
                ImageView imageView2 = (ImageView) frameLayout.findViewWithTag("artwork");
                TextView textView4 = (TextView) frameLayout.findViewWithTag("title");
                TextView textView5 = (TextView) frameLayout.findViewWithTag("artist");
                ProgressBar progressBar2 = (ProgressBar) frameLayout.findViewWithTag("progress");
                TextView textView6 = (TextView) frameLayout.findViewWithTag("time");
                if (imageView2 != null) {
                    if (bitmap != null) {
                        imageView2.setImageBitmap(bitmap);
                        imageView2.clearColorFilter();
                    } else {
                        imageView2.setImageResource(R.drawable.ic_play_pause);
                        imageView2.setColorFilter(Color.parseColor("#adc6ff"));
                    }
                }
                if (textView4 != null) {
                    textView4.setText(str);
                }
                if (textView5 != null) {
                    textView5.setText(str2);
                }
                if (progressBar2 != null) {
                    progressBar2.setMax(j4 > 0 ? (int) j4 : 100);
                    progressBar2.setProgress((int) j5);
                }
                if (textView6 != null) {
                    textView6.setText(C0246W1.m592e(j5, j4));
                }
            }
            handler.removeCallbacks(runnableC0234T1);
            handler.postDelayed(runnableC0234T1, 1500L);
        } catch (Exception e2) {
            AbstractC0025a.m54p("Failed to draw/update media HUD: ", e2.getMessage(), "SideSenseManager", e2);
        }
    }
}
