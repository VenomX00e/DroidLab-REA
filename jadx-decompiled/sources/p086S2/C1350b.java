package p086S2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.nio.ByteBuffer;
import p003A2.C0020c;
import p019D3.AbstractC0388i;
import p074P2.C1241j;

/* JADX INFO: renamed from: S2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1350b extends C0020c {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f4868k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1350b(C1241j c1241j, int i4) {
        super(16, c1241j);
        this.f4868k = i4;
    }

    @Override // p003A2.C0020c
    /* JADX INFO: renamed from: k */
    public final Bitmap mo22k(ByteBuffer byteBuffer, C1352d c1352d) {
        switch (this.f4868k) {
            case 0:
                Bitmap bitmapMo22k = super.mo22k(byteBuffer, c1352d);
                if (bitmapMo22k != null) {
                    return bitmapMo22k;
                }
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr);
                byteBuffer.rewind();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
                if (c1352d.f4872c == 0) {
                    return AbstractC0388i.m944p(bitmapDecodeByteArray, c1352d.f4874e);
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(c1352d.f4872c);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                bitmapDecodeByteArray.recycle();
                return AbstractC0388i.m944p(bitmapCreateBitmap, c1352d.f4874e);
            default:
                return AbstractC0388i.m944p(super.mo22k(byteBuffer, c1352d), c1352d.f4874e);
        }
    }
}
