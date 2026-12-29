package p193r2;

import p146h2.C2144c;

/* JADX INFO: renamed from: r2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3001b {

    /* JADX INFO: renamed from: a */
    public static final C2144c f10323a;

    /* JADX INFO: renamed from: b */
    public static final C2144c f10324b;

    /* JADX INFO: renamed from: c */
    public static final C2144c f10325c;

    /* JADX INFO: renamed from: d */
    public static final C2144c[] f10326d;

    static {
        C2144c c2144c = new C2144c("auth_blockstore", 3L);
        C2144c c2144c2 = new C2144c("blockstore_data_transfer", 1L);
        C2144c c2144c3 = new C2144c("blockstore_notify_app_restore", 1L);
        C2144c c2144c4 = new C2144c("blockstore_store_bytes_with_options", 2L);
        f10323a = c2144c4;
        C2144c c2144c5 = new C2144c("blockstore_is_end_to_end_encryption_available", 1L);
        C2144c c2144c6 = new C2144c("blockstore_enable_cloud_backup", 1L);
        f10324b = c2144c6;
        C2144c c2144c7 = new C2144c("blockstore_delete_bytes", 2L);
        C2144c c2144c8 = new C2144c("blockstore_retrieve_bytes_with_options", 3L);
        f10325c = c2144c8;
        f10326d = new C2144c[]{c2144c, c2144c2, c2144c3, c2144c4, c2144c5, c2144c6, c2144c7, c2144c8, new C2144c("auth_clear_restore_credential", 1L), new C2144c("auth_create_restore_credential", 1L), new C2144c("auth_get_restore_credential", 1L)};
    }
}
