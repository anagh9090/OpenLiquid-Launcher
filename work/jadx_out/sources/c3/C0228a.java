package c3;

import com.bumptech.glide.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0228a extends d {
    @Override // com.bumptech.glide.d
    public final boolean H(Class cls) {
        return false;
    }

    @Override // com.bumptech.glide.d
    public final Method r(Class cls, Field field) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // com.bumptech.glide.d
    public final Constructor s(Class cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // com.bumptech.glide.d
    public final String[] w(Class cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }
}
