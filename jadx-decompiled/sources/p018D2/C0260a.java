package p018D2;

import android.graphics.ImageDecoder;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0260a implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1028a;

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        switch (this.f1028a) {
            case 0:
                AbstractC3284h.m5898e(imageDecoder, "decoder");
                AbstractC3284h.m5898e(imageInfo, "info");
                AbstractC3284h.m5898e(source, "<unused var>");
                int iMax = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (iMax > 1536) {
                    float f = 1536.0f / iMax;
                    imageDecoder.setTargetSize((int) (imageInfo.getSize().getWidth() * f), (int) (imageInfo.getSize().getHeight() * f));
                }
                imageDecoder.setAllocator(1);
                break;
            case 1:
                AbstractC3284h.m5898e(imageDecoder, "decoder");
                AbstractC3284h.m5898e(imageInfo, "info");
                AbstractC3284h.m5898e(source, "<unused var>");
                int iMax2 = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (iMax2 > 2048) {
                    float f4 = 2048.0f / iMax2;
                    int width = (int) (imageInfo.getSize().getWidth() * f4);
                    if (width < 1) {
                        width = 1;
                    }
                    int height = (int) (imageInfo.getSize().getHeight() * f4);
                    imageDecoder.setTargetSize(width, height >= 1 ? height : 1);
                }
                imageDecoder.setAllocator(1);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3284h.m5898e(imageDecoder, "decoder");
                AbstractC3284h.m5898e(imageInfo, "info");
                AbstractC3284h.m5898e(source, "<unused var>");
                int iMax3 = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (iMax3 > 2560) {
                    float f5 = 2560.0f / iMax3;
                    int width2 = (int) (imageInfo.getSize().getWidth() * f5);
                    if (width2 < 1) {
                        width2 = 1;
                    }
                    int height2 = (int) (imageInfo.getSize().getHeight() * f5);
                    imageDecoder.setTargetSize(width2, height2 >= 1 ? height2 : 1);
                }
                imageDecoder.setAllocator(1);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC3284h.m5898e(imageDecoder, "decoder");
                AbstractC3284h.m5898e(imageInfo, "info");
                AbstractC3284h.m5898e(source, "<unused var>");
                int iMax4 = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (iMax4 > 2048) {
                    float f6 = 2048.0f / iMax4;
                    imageDecoder.setTargetSize((int) (imageInfo.getSize().getWidth() * f6), (int) (imageInfo.getSize().getHeight() * f6));
                }
                imageDecoder.setAllocator(1);
                break;
            default:
                AbstractC3284h.m5898e(imageDecoder, "decoder");
                AbstractC3284h.m5898e(imageInfo, "info");
                AbstractC3284h.m5898e(source, "<unused var>");
                int iMax5 = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
                if (iMax5 > 2048) {
                    float f7 = 2048.0f / iMax5;
                    int width3 = (int) (imageInfo.getSize().getWidth() * f7);
                    if (width3 < 1) {
                        width3 = 1;
                    }
                    int height3 = (int) (imageInfo.getSize().getHeight() * f7);
                    imageDecoder.setTargetSize(width3, height3 >= 1 ? height3 : 1);
                }
                imageDecoder.setAllocator(1);
                break;
        }
    }
}
