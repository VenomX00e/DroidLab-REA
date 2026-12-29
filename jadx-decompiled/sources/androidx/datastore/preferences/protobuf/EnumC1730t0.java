package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t0 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1730t0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(C1703g.f5979k),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: i */
    public final Object f6051i;

    EnumC1730t0(Serializable serializable) {
        this.f6051i = serializable;
    }
}
