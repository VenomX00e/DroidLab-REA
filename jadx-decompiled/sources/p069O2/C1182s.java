package p069O2;

import android.util.Log;
import android.view.KeyEvent;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import p018D2.C0180F2;
import p033G2.C0641j;
import p068O1.C1125D;
import p110Z2.InterfaceC1527f;
import p110Z2.InterfaceC1528g;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: O2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1182s implements InterfaceC1184u {

    /* JADX INFO: renamed from: i */
    public final InterfaceC1528g f4417i;

    /* JADX INFO: renamed from: j */
    public final HashMap f4418j = new HashMap();

    /* JADX INFO: renamed from: k */
    public final HashMap f4419k;

    /* JADX INFO: renamed from: l */
    public final C0180F2 f4420l;

    public C1182s(InterfaceC1528g interfaceC1528g) {
        HashMap map = new HashMap();
        this.f4419k = map;
        this.f4420l = new C0180F2();
        this.f4417i = interfaceC1528g;
        C1186w c1186w = AbstractC1189z.f4428a;
        C1188y c1188y = new C1188y();
        c1188y.f4427a = false;
        C1188y c1188y2 = new C1188y[]{c1188y}[0];
        c1188y2.getClass();
        map.put(4294967556L, c1188y2);
    }

    /* JADX INFO: renamed from: a */
    public final void m2128a(C1179p c1179p, final C0641j c0641j) {
        long j4;
        long j5;
        byte[] bytes = null;
        InterfaceC1527f interfaceC1527f = c0641j == null ? null : new InterfaceC1527f() { // from class: O2.q
            @Override // p110Z2.InterfaceC1527f
            /* JADX INFO: renamed from: a */
            public final void mo2127a(ByteBuffer byteBuffer) {
                Boolean boolValueOf = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        boolValueOf = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                c0641j.m1240a(boolValueOf.booleanValue());
            }
        };
        try {
            String str = c1179p.f4410g;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
            }
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + 56);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.putLong(length);
            byteBufferAllocateDirect.putLong(c1179p.f4404a);
            int i4 = c1179p.f4405b;
            if (i4 == 1) {
                j4 = 0;
            } else if (i4 == 2) {
                j4 = 1;
            } else {
                if (i4 != 3) {
                    throw null;
                }
                j4 = 2;
            }
            byteBufferAllocateDirect.putLong(j4);
            byteBufferAllocateDirect.putLong(c1179p.f4406c);
            byteBufferAllocateDirect.putLong(c1179p.f4407d);
            byteBufferAllocateDirect.putLong(c1179p.f4408e ? 1L : 0L);
            int i5 = c1179p.f4409f;
            if (i5 == 1) {
                j5 = 0;
            } else if (i5 == 2) {
                j5 = 1;
            } else if (i5 == 3) {
                j5 = 2;
            } else if (i5 == 4) {
                j5 = 3;
            } else {
                if (i5 != 5) {
                    throw null;
                }
                j5 = 4;
            }
            byteBufferAllocateDirect.putLong(j5);
            if (bytes != null) {
                byteBufferAllocateDirect.put(bytes);
            }
            this.f4417i.mo19g("flutter/keydata", byteBufferAllocateDirect, interfaceC1527f);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2129b(boolean z4, Long l4, Long l5, long j4) {
        C1179p c1179p = new C1179p();
        c1179p.f4404a = j4;
        c1179p.f4405b = z4 ? 1 : 2;
        c1179p.f4407d = l4.longValue();
        c1179p.f4406c = l5.longValue();
        c1179p.f4410g = null;
        c1179p.f4408e = true;
        c1179p.f4409f = 1;
        if (l5.longValue() != 0 && l4.longValue() != 0) {
            if (!z4) {
                l4 = null;
            }
            m2130d(l5, l4);
        }
        m2128a(c1179p, null);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d5  */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x02c6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p069O2.InterfaceC1184u
    /* JADX INFO: renamed from: c */
    public final void mo156c(KeyEvent keyEvent, C0641j c0641j) {
        Long lValueOf;
        boolean z4;
        Long l4;
        int i4;
        String str;
        int i5;
        int i6;
        C1188y c1188y;
        int i7;
        char cCharValue;
        String str2;
        HashMap map;
        int i8;
        long j4;
        int i9;
        int i10;
        int i11;
        C1182s c1182s = this;
        if (keyEvent.getScanCode() != 0 || keyEvent.getKeyCode() != 0) {
            long scanCode = keyEvent.getScanCode();
            if (scanCode == 0) {
                lValueOf = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            } else {
                lValueOf = (Long) AbstractC1189z.f4428a.get(Long.valueOf(scanCode));
                if (lValueOf == null) {
                    lValueOf = Long.valueOf((((long) keyEvent.getScanCode()) & 4294967295L) | 73014444032L);
                }
            }
            Long l5 = lValueOf;
            Long lValueOf2 = (Long) AbstractC1189z.f4429b.get(Long.valueOf(keyEvent.getKeyCode()));
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            }
            Long l6 = lValueOf2;
            ArrayList arrayList = new ArrayList();
            C1125D[] c1125dArr = AbstractC1189z.f4430c;
            int length = c1125dArr.length;
            int i12 = 0;
            while (true) {
                int i13 = 2;
                HashMap map2 = c1182s.f4418j;
                if (i12 >= length) {
                    HashMap map3 = map2;
                    Long l7 = l6;
                    HashMap map4 = c1182s.f4419k;
                    for (C1188y c1188y2 : map4.values()) {
                        int metaState = keyEvent.getMetaState();
                        c1188y2.getClass();
                        boolean z5 = (metaState & 1048576) != 0;
                        if (4294967556L == l7.longValue() || c1188y2.f4427a == z5) {
                            map = map3;
                        } else {
                            map = map3;
                            boolean zContainsKey = map.containsKey(458809L);
                            boolean z6 = !zContainsKey;
                            if (!zContainsKey) {
                                c1188y2.f4427a = !c1188y2.f4427a;
                            }
                            c1182s.m2129b(z6, 4294967556L, 458809L, keyEvent.getEventTime());
                            if (zContainsKey) {
                                c1188y2.f4427a = !c1188y2.f4427a;
                            }
                            m2129b(zContainsKey, 4294967556L, 458809L, keyEvent.getEventTime());
                        }
                        c1182s = this;
                        map3 = map;
                    }
                    HashMap map5 = map3;
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        z4 = true;
                    } else {
                        if (action != 1) {
                            c1182s = this;
                            break;
                        }
                        z4 = false;
                    }
                    Long l8 = (Long) map5.get(l5);
                    if (!z4) {
                        c1182s = this;
                        l4 = l5;
                        if (l8 == null) {
                            break;
                        }
                        i4 = 2;
                        str = null;
                        i5 = 1;
                        i6 = 3;
                    } else {
                        if (l8 == null) {
                            i7 = 1;
                        } else {
                            if (keyEvent.getRepeatCount() > 0) {
                                i7 = 3;
                            } else {
                                c1182s = this;
                                l4 = l5;
                                c1182s.m2129b(false, l8, l4, keyEvent.getEventTime());
                                i7 = 1;
                            }
                            cCharValue = c1182s.f4420l.m458a(keyEvent.getUnicodeChar()).charValue();
                            if (cCharValue != 0) {
                                str2 = "" + cCharValue;
                            } else {
                                str2 = null;
                            }
                            i4 = i7;
                            str = str2;
                            i6 = 3;
                            i5 = 1;
                        }
                        c1182s = this;
                        l4 = l5;
                        cCharValue = c1182s.f4420l.m458a(keyEvent.getUnicodeChar()).charValue();
                        if (cCharValue != 0) {
                            str2 = "" + cCharValue;
                        } else {
                            str2 = null;
                        }
                        i4 = i7;
                        str = str2;
                        i6 = 3;
                        i5 = 1;
                    }
                    if (i4 != i6) {
                        c1182s.m2130d(l4, z4 ? l7 : null);
                    }
                    if (i4 == i5 && (c1188y = (C1188y) map4.get(l7)) != null) {
                        c1188y.f4427a = (c1188y.f4427a ? 1 : 0) ^ i5;
                    }
                    C1179p c1179p = new C1179p();
                    int source = keyEvent.getSource();
                    if (source == 513) {
                        c1179p.f4409f = 2;
                    } else if (source == 1025) {
                        c1179p.f4409f = i6;
                    } else if (source == 16777232) {
                        c1179p.f4409f = 4;
                    } else if (source != 33554433) {
                        c1179p.f4409f = 1;
                    } else {
                        c1179p.f4409f = 5;
                    }
                    c1179p.f4404a = keyEvent.getEventTime();
                    c1179p.f4405b = i4;
                    c1179p.f4407d = l7.longValue();
                    c1179p.f4406c = l4.longValue();
                    c1179p.f4410g = str;
                    c1179p.f4408e = false;
                    c1182s.m2128a(c1179p, c0641j);
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((Runnable) obj).run();
                    }
                    return;
                }
                C1125D c1125d = c1125dArr[i12];
                boolean z7 = (c1125d.f4148a & keyEvent.getMetaState()) != 0;
                long jLongValue = l6.longValue();
                long jLongValue2 = l5.longValue();
                C1187x[] c1187xArr = (C1187x[]) c1125d.f4149b;
                boolean[] zArr = new boolean[2];
                Boolean[] boolArr = new Boolean[2];
                int i15 = 0;
                boolean z8 = false;
                while (i15 < i13) {
                    C1187x c1187x = c1187xArr[i15];
                    boolean[] zArr2 = zArr;
                    boolean zContainsKey2 = map2.containsKey(Long.valueOf(c1187x.f4425a));
                    zArr2[i15] = zContainsKey2;
                    Long l9 = l6;
                    if (c1187x.f4426b == jLongValue) {
                        boolean z9 = keyEvent.getRepeatCount() > 0;
                        int action2 = keyEvent.getAction();
                        if (action2 != 0) {
                            i10 = 1;
                            if (action2 != 1) {
                                throw new AssertionError("Unexpected event type");
                            }
                            i11 = 2;
                        } else {
                            i10 = 1;
                            i11 = z9 ? 3 : 1;
                        }
                        int iM5506d = AbstractC2864i.m5506d(i11);
                        if (iM5506d == 0) {
                            map2 = map2;
                            boolArr = boolArr;
                            i8 = i15;
                            j4 = jLongValue2;
                            i9 = 2;
                            i12 = i12;
                            boolArr[i8] = Boolean.FALSE;
                            if (!z7) {
                                arrayList.add(new RunnableC1181r(this, c1187x, j4, keyEvent, 0));
                            }
                        } else if (iM5506d != i10) {
                            i9 = 2;
                            if (iM5506d != 2) {
                                i12 = i12;
                                i9 = 2;
                                map2 = map2;
                                boolArr = boolArr;
                                i8 = i15;
                                j4 = jLongValue2;
                            } else {
                                if (z7) {
                                    i8 = i15;
                                    j4 = jLongValue2;
                                } else {
                                    i8 = i15;
                                    j4 = jLongValue2;
                                    arrayList.add(new RunnableC1181r(this, c1187x, j4, keyEvent, 1));
                                }
                                boolArr[i8] = Boolean.valueOf(zArr2[i8]);
                            }
                        } else {
                            i12 = i12;
                            map2 = map2;
                            boolArr = boolArr;
                            i8 = i15;
                            j4 = jLongValue2;
                            i9 = 2;
                            boolArr[i8] = Boolean.valueOf(zArr2[i8]);
                        }
                        z8 = true;
                    } else {
                        i12 = i12;
                        map2 = map2;
                        boolArr = boolArr;
                        i8 = i15;
                        j4 = jLongValue2;
                        i9 = 2;
                        z8 = z8 || zContainsKey2;
                    }
                    i15 = i8 + 1;
                    jLongValue2 = j4;
                    i13 = i9;
                    boolArr = boolArr;
                    i12 = i12;
                    zArr = zArr2;
                    l6 = l9;
                    map2 = map2;
                }
                int i16 = i12;
                int i17 = i13;
                boolean[] zArr3 = zArr;
                Long l10 = l6;
                Boolean[] boolArr2 = boolArr;
                if (z7) {
                    for (int i18 = 0; i18 < i17; i18++) {
                        if (boolArr2[i18] == null) {
                            if (z8) {
                                boolArr2[i18] = Boolean.valueOf(zArr3[i18]);
                            } else {
                                boolArr2[i18] = Boolean.TRUE;
                                z8 = true;
                            }
                        }
                    }
                    if (!z8) {
                        boolArr2[0] = Boolean.TRUE;
                    }
                } else {
                    for (int i19 = 0; i19 < i17; i19++) {
                        if (boolArr2[i19] == null) {
                            boolArr2[i19] = Boolean.FALSE;
                        }
                    }
                }
                for (int i20 = 0; i20 < i17; i20++) {
                    if (zArr3[i20] != boolArr2[i20].booleanValue()) {
                        C1187x c1187x2 = c1187xArr[i20];
                        m2129b(boolArr2[i20].booleanValue(), Long.valueOf(c1187x2.f4426b), Long.valueOf(c1187x2.f4425a), keyEvent.getEventTime());
                    }
                }
                c1182s = this;
                i12 = i16 + 1;
                l6 = l10;
            }
        }
        c1182s.m2129b(true, 0L, 0L, 0L);
        c0641j.m1240a(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m2130d(Long l4, Long l5) {
        HashMap map = this.f4418j;
        if (l5 != null) {
            if (((Long) map.put(l4, l5)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) map.remove(l4)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
