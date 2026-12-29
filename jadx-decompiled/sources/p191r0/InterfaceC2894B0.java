package p191r0;

/* JADX INFO: renamed from: r0.B0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2894B0 {
    /* JADX INFO: renamed from: a */
    default float mo5552a() {
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    float mo5430b();

    /* JADX INFO: renamed from: c */
    default long mo5431c() {
        float f = 48;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }
}
