package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class RA {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f9955a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f9956b;

    /* renamed from: c, reason: collision with root package name */
    public static final ByteBuffer f9957c;

    static {
        Charset.forName("US-ASCII");
        f9955a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f9956b = bArr;
        f9957c = ByteBuffer.wrap(bArr);
        AbstractC1370vx.e(bArr, 0, 0);
    }
}
