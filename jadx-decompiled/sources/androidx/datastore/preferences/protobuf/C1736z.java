package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: loaded from: classes.dex */
public class C1736z extends IOException {

    /* JADX INFO: renamed from: i */
    public boolean f6054i;

    /* JADX INFO: renamed from: a */
    public static C1736z m3561a() {
        return new C1736z("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static C1735y m3562b() {
        return new C1735y("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static C1736z m3563c() {
        return new C1736z("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static C1736z m3564d() {
        return new C1736z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static C1736z m3565e() {
        return new C1736z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
