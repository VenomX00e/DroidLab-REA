package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1935e1 extends AbstractC1985v0 {
    private static final C1935e1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private C1947i1 zzh;
    private int zzi;

    static {
        C1935e1 c1935e1 = new C1935e1();
        zzb = c1935e1;
        AbstractC1985v0.m4054k(C1935e1.class, c1935e1);
    }

    /* JADX INFO: renamed from: n */
    public static C1935e1 m3967n(byte[] bArr, AbstractC1967p0 abstractC1967p0) throws C1867C0 {
        AbstractC1985v0 abstractC1985v0 = zzb;
        int length = bArr.length;
        if (length != 0) {
            AbstractC1985v0 abstractC1985v1 = (AbstractC1985v0) abstractC1985v0.mo3806d(4);
            try {
                InterfaceC1904R0 interfaceC1904R0M3872a = C1899O0.f6595c.m3872a(abstractC1985v1.getClass());
                C1952k0 c1952k0 = new C1952k0();
                abstractC1967p0.getClass();
                interfaceC1904R0M3872a.mo3855g(abstractC1985v1, bArr, 0, length, c1952k0);
                interfaceC1904R0M3872a.mo3849a(abstractC1985v1);
                abstractC1985v0 = abstractC1985v1;
            } catch (C1867C0 e2) {
                throw e2;
            } catch (C1910U0 e4) {
                throw new C1867C0(e4.getMessage());
            } catch (IOException e5) {
                if (e5.getCause() instanceof C1867C0) {
                    throw ((C1867C0) e5.getCause());
                }
                throw new C1867C0(e5.getMessage(), e5);
            } catch (IndexOutOfBoundsException unused) {
                throw new C1867C0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC1985v0 == null || AbstractC1985v0.m4051c(abstractC1985v0, true)) {
            return (C1935e1) abstractC1985v0;
        }
        throw new C1867C0(new C1910U0().getMessage());
    }

    /* JADX INFO: renamed from: p */
    public static void m3968p(C1935e1 c1935e1, EnumC1953k1 enumC1953k1) {
        c1935e1.zzi = enumC1953k1.f6667i;
        c1935e1.zzd |= 4;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m3969q(C1935e1 c1935e1, C1947i1 c1947i1) {
        c1935e1.zzh = c1947i1;
        c1935e1.zzd |= 2;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m3970r(C1935e1 c1935e1, C1971q1 c1971q1) {
        c1935e1.zzf = c1971q1;
        c1935e1.zze = 4;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m3971s(C1935e1 c1935e1, C1983u1 c1983u1) {
        c1935e1.zzf = c1983u1;
        c1935e1.zze = 7;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m3972t(C1935e1 c1935e1, C1868C1 c1868c1) {
        c1935e1.zzf = c1868c1;
        c1935e1.zze = 6;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3973u(C1935e1 c1935e1, int i4) {
        c1935e1.zzg = i4 - 1;
        c1935e1.zzd |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static C1932d1 m3974v() {
        return (C1932d1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C1940g0.f6645c, "zzh", C1971q1.class, "zzi", C1940g0.f6647e, C1868C1.class, C1983u1.class});
        }
        if (i5 == 3) {
            return new C1935e1();
        }
        if (i5 == 4) {
            return new C1932d1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final C1983u1 m3975o() {
        return this.zze == 7 ? (C1983u1) this.zzf : C1983u1.m4049o();
    }
}
