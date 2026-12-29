package p137f3;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.Set;
import p156j3.AbstractC2361x;

/* JADX INFO: renamed from: f3.M */
/* JADX INFO: loaded from: classes.dex */
public final class C2098M extends ObjectInputStream {
    @Override // java.io.ObjectInputStream
    public final Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException {
        Set setM4629p = AbstractC2361x.m4629p("java.util.Arrays$ArrayList", "java.util.ArrayList", "java.lang.String", "[Ljava.lang.String;");
        String name = objectStreamClass != null ? objectStreamClass.getName() : null;
        if (name == null || setM4629p.contains(name)) {
            return super.resolveClass(objectStreamClass);
        }
        throw new ClassNotFoundException(objectStreamClass.getName());
    }
}
