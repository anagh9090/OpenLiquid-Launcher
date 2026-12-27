package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class Ux {

    /* renamed from: a, reason: collision with root package name */
    public static final C0857kA f10484a = C0857kA.a(new byte[0]);

    public static final C0857kA a(int i6) {
        return C0857kA.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i6).array());
    }

    public static final C0857kA b(int i6) {
        return C0857kA.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i6).array());
    }
}
