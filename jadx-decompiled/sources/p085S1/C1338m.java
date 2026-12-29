package p085S1;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: renamed from: S1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1338m {

    /* JADX INFO: renamed from: a */
    public final long f4856a;

    public C1338m(long j4) {
        this.f4856a = j4;
    }

    /* JADX INFO: renamed from: a */
    public static C1338m m2409a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        C1338m c1338m = new C1338m(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return c1338m;
                    }
                    C1338m c1338m2 = new C1338m(jsonReader.nextLong());
                    jsonReader.close();
                    return c1338m2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C1338m) && this.f4856a == ((C1338m) obj).f4856a;
    }

    public final int hashCode() {
        long j4 = this.f4856a;
        return ((int) ((j4 >>> 32) ^ j4)) ^ 1000003;
    }

    public final String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f4856a + "}";
    }
}
