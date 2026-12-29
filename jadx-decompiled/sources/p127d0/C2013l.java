package p127d0;

import android.view.RenderNode;

/* JADX INFO: renamed from: d0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2013l {

    /* JADX INFO: renamed from: a */
    public static final C2013l f6996a = new C2013l();

    /* JADX INFO: renamed from: a */
    public final int m4254a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    /* JADX INFO: renamed from: b */
    public final int m4255b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    /* JADX INFO: renamed from: c */
    public final void m4256c(RenderNode renderNode, int i4) {
        renderNode.setAmbientShadowColor(i4);
    }

    /* JADX INFO: renamed from: d */
    public final void m4257d(RenderNode renderNode, int i4) {
        renderNode.setSpotShadowColor(i4);
    }
}
