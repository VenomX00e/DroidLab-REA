package p191r0;

import android.view.RenderNode;

/* JADX INFO: renamed from: r0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2981u0 {

    /* JADX INFO: renamed from: a */
    public static final C2981u0 f10272a = new C2981u0();

    /* JADX INFO: renamed from: a */
    public final int m5685a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    /* JADX INFO: renamed from: b */
    public final int m5686b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    /* JADX INFO: renamed from: c */
    public final void m5687c(RenderNode renderNode, int i4) {
        renderNode.setAmbientShadowColor(i4);
    }

    /* JADX INFO: renamed from: d */
    public final void m5688d(RenderNode renderNode, int i4) {
        renderNode.setSpotShadowColor(i4);
    }
}
