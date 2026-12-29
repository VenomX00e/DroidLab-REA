package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p005B.AbstractC0025a;
import p159k1.C2412i;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1963o {

    /* JADX INFO: renamed from: a */
    public final AbstractC2686a f6682a;

    /* JADX INFO: renamed from: b */
    public boolean f6683b;

    /* JADX INFO: renamed from: c */
    public long f6684c;

    /* JADX INFO: renamed from: d */
    public long f6685d;

    public C1963o(AbstractC2686a abstractC2686a) {
        if (abstractC2686a == null) {
            throw new NullPointerException("ticker");
        }
        this.f6682a = abstractC2686a;
    }

    /* JADX INFO: renamed from: a */
    public final void m4015a() {
        if (this.f6683b) {
            throw new IllegalStateException("This stopwatch is already running.");
        }
        this.f6683b = true;
        this.f6685d = this.f6682a.mo3996T();
    }

    public final String toString() {
        String str;
        long jMo3996T = this.f6683b ? (this.f6682a.mo3996T() - this.f6685d) + this.f6684c : this.f6684c;
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jMo3996T, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jMo3996T, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jMo3996T, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jMo3996T, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jMo3996T, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jMo3996T, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jMo3996T / timeUnit2.convert(1L, timeUnit)));
        switch (AbstractC1960n.f6678a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                str = "μs";
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                str = "ms";
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                str = "s";
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                str = "min";
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "h";
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return AbstractC0025a.m59u(str2, " ", str);
    }
}
