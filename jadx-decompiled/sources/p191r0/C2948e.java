package p191r0;

/* JADX INFO: renamed from: r0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2948e extends AbstractC2942b {

    /* JADX INFO: renamed from: c */
    public static C2948e f10100c;

    @Override // p191r0.AbstractC2942b
    /* JADX INFO: renamed from: a */
    public final int[] mo5591a(int i4) {
        int length = m5593c().length();
        if (length <= 0 || i4 >= length) {
            return null;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        while (i4 < length && m5593c().charAt(i4) == '\n' && (m5593c().charAt(i4) == '\n' || (i4 != 0 && m5593c().charAt(i4 - 1) != '\n'))) {
            i4++;
        }
        if (i4 >= length) {
            return null;
        }
        int i5 = i4 + 1;
        while (i5 < length && !m5638e(i5)) {
            i5++;
        }
        return m5592b(i4, i5);
    }

    @Override // p191r0.AbstractC2942b
    /* JADX INFO: renamed from: d */
    public final int[] mo5594d(int i4) {
        int length = m5593c().length();
        if (length <= 0 || i4 <= 0) {
            return null;
        }
        if (i4 > length) {
            i4 = length;
        }
        while (i4 > 0 && m5593c().charAt(i4 - 1) == '\n' && !m5638e(i4)) {
            i4--;
        }
        if (i4 <= 0) {
            return null;
        }
        int i5 = i4 - 1;
        while (i5 > 0 && (m5593c().charAt(i5) == '\n' || (i5 != 0 && m5593c().charAt(i5 - 1) != '\n'))) {
            i5--;
        }
        return m5592b(i5, i4);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5638e(int i4) {
        if (i4 <= 0 || m5593c().charAt(i4 - 1) == '\n') {
            return false;
        }
        return i4 == m5593c().length() || m5593c().charAt(i4) == '\n';
    }
}
